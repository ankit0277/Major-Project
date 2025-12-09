# Testing Guide

## Manual Testing Scenarios

### 1. Authentication Testing

#### Register New User
1. Navigate to `/register`
2. Fill form with valid data
3. Select role (Student/Teacher)
4. Click Register
5. **Expected**: Redirect to login page

#### Login
1. Navigate to `/login`
2. Enter registered credentials
3. Click Login
4. **Expected**: Redirect to role-specific dashboard

#### Invalid Login
1. Enter wrong credentials
2. **Expected**: Error message displayed

### 2. Student Module Testing

#### Browse Courses
1. Login as student
2. View all courses tab
3. **Expected**: List of published courses

#### Enroll in Course
1. Click "Enroll Now" on a course
2. **Expected**: Success message, course added to "My Courses"

#### View Enrolled Courses
1. Click "My Courses" tab
2. **Expected**: List of enrolled courses with progress

### 3. Teacher Module Testing

#### Create Course
1. Login as teacher
2. Click "Create New Course"
3. Fill course details
4. Click Create
5. **Expected**: Course appears in course list

#### Edit Course
1. Click "Edit" on a course
2. Modify details
3. Save changes
4. **Expected**: Course updated

#### Delete Course
1. Click "Delete" on a course
2. Confirm deletion
3. **Expected**: Course removed from list

### 4. Admin Module Testing

#### View All Users
1. Login as admin
2. View users table
3. **Expected**: List of all users with roles

#### Toggle User Status
1. Click "Toggle" on a user
2. **Expected**: User status changes (Active/Inactive)

#### Delete User
1. Click "Delete" on a user
2. Confirm deletion
3. **Expected**: User removed from list

### 5. AI Features Testing

#### Chatbot
```bash
curl -X POST http://localhost:5000/api/ai/chatbot \
  -H "Content-Type: application/json" \
  -d '{"question": "What courses are available?"}'
```
**Expected**: Relevant response

#### Recommendations
```bash
curl -X POST http://localhost:5000/api/ai/recommend \
  -H "Content-Type: application/json" \
  -d '{"student_id": 1}'
```
**Expected**: List of recommended courses

#### Plagiarism Check
```bash
curl -X POST http://localhost:5000/api/ai/plagiarism \
  -H "Content-Type: application/json" \
  -d '{"text": "Sample text to check"}'
```
**Expected**: Plagiarism score and analysis

## API Testing with Postman

### Setup
1. Import collection (create from API docs)
2. Set environment variables:
   - `base_url`: http://localhost:8080
   - `ai_url`: http://localhost:5000
   - `token`: (set after login)

### Test Cases

#### 1. User Registration
```
POST {{base_url}}/api/auth/register
Body:
{
  "email": "test@example.com",
  "password": "Test@123",
  "fullName": "Test User",
  "role": "STUDENT",
  "phone": "1234567890"
}
Expected: 200 OK
```

#### 2. User Login
```
POST {{base_url}}/api/auth/login
Body:
{
  "email": "test@example.com",
  "password": "Test@123"
}
Expected: 200 OK with token
Save token to environment variable
```

#### 3. Get Courses (Student)
```
GET {{base_url}}/api/student/courses
Headers:
Authorization: Bearer {{token}}
Expected: 200 OK with course list
```

#### 4. Create Course (Teacher)
```
POST {{base_url}}/api/teacher/courses
Headers:
Authorization: Bearer {{token}}
Body:
{
  "title": "Test Course",
  "description": "Test Description",
  "price": 99.99,
  "category": "Programming",
  "level": "Beginner"
}
Expected: 200 OK with created course
```

#### 5. Enroll in Course (Student)
```
POST {{base_url}}/api/student/enroll/1
Headers:
Authorization: Bearer {{token}}
Expected: 200 OK with enrollment details
```

## Unit Testing (Backend)

### Example Test Cases

```java
@SpringBootTest
class AuthServiceTest {
    
    @Test
    void testSuccessfulLogin() {
        // Arrange
        LoginRequest request = new LoginRequest();
        request.setEmail("test@example.com");
        request.setPassword("password");
        
        // Act
        AuthResponse response = authService.login(request);
        
        // Assert
        assertNotNull(response.getToken());
        assertEquals("test@example.com", response.getEmail());
    }
    
    @Test
    void testInvalidLogin() {
        // Arrange
        LoginRequest request = new LoginRequest();
        request.setEmail("test@example.com");
        request.setPassword("wrongpassword");
        
        // Act & Assert
        assertThrows(RuntimeException.class, () -> {
            authService.login(request);
        });
    }
}
```

## Integration Testing

### Database Integration
```java
@DataJpaTest
class UserRepositoryTest {
    
    @Autowired
    private UserRepository userRepository;
    
    @Test
    void testFindByEmail() {
        // Arrange
        User user = new User();
        user.setEmail("test@example.com");
        user.setFullName("Test User");
        userRepository.save(user);
        
        // Act
        Optional<User> found = userRepository.findByEmail("test@example.com");
        
        // Assert
        assertTrue(found.isPresent());
        assertEquals("Test User", found.get().getFullName());
    }
}
```

## Frontend Testing

### Component Testing (Jest + React Testing Library)

```javascript
import { render, screen, fireEvent } from '@testing-library/react';
import Login from './Login';

test('renders login form', () => {
  render(<Login />);
  expect(screen.getByText('Login')).toBeInTheDocument();
  expect(screen.getByLabelText('Email')).toBeInTheDocument();
  expect(screen.getByLabelText('Password')).toBeInTheDocument();
});

test('submits login form', async () => {
  render(<Login />);
  
  fireEvent.change(screen.getByLabelText('Email'), {
    target: { value: 'test@example.com' }
  });
  fireEvent.change(screen.getByLabelText('Password'), {
    target: { value: 'password' }
  });
  
  fireEvent.click(screen.getByText('Login'));
  
  // Assert API call was made
});
```

## Performance Testing

### Load Testing with JMeter
1. Create test plan
2. Add thread group (100 users)
3. Add HTTP requests
4. Run test
5. Analyze results

### Expected Performance
- API response time: < 200ms
- Page load time: < 2s
- Concurrent users: 100+

## Security Testing

### Test Cases
1. **SQL Injection**: Try malicious SQL in inputs
2. **XSS**: Try script tags in text fields
3. **CSRF**: Test without CSRF tokens
4. **JWT Expiration**: Use expired tokens
5. **Role Access**: Try accessing unauthorized endpoints

### Example Security Tests
```bash
# Test unauthorized access
curl http://localhost:8080/api/student/courses
# Expected: 401 Unauthorized

# Test with invalid token
curl -H "Authorization: Bearer invalid_token" \
  http://localhost:8080/api/student/courses
# Expected: 401 Unauthorized

# Test role-based access (student accessing admin endpoint)
curl -H "Authorization: Bearer student_token" \
  http://localhost:8080/api/admin/users
# Expected: 403 Forbidden
```

## Test Data Setup

### Sample Users
```sql
-- Admin
INSERT INTO users (email, password, full_name, role, is_active)
VALUES ('admin@edu.com', '$2a$10$...', 'Admin User', 'ADMIN', true);

-- Teacher
INSERT INTO users (email, password, full_name, role, is_active)
VALUES ('teacher@edu.com', '$2a$10$...', 'Teacher User', 'TEACHER', true);

-- Student
INSERT INTO users (email, password, full_name, role, is_active)
VALUES ('student@edu.com', '$2a$10$...', 'Student User', 'STUDENT', true);
```

### Sample Courses
```sql
INSERT INTO courses (title, description, teacher_id, price, category, is_published)
VALUES 
('Python Basics', 'Learn Python from scratch', 2, 49.99, 'Programming', true),
('Web Development', 'Full stack web development', 2, 99.99, 'Programming', true);
```

## Continuous Testing

### CI/CD Pipeline
```yaml
# .github/workflows/test.yml
name: Run Tests
on: [push, pull_request]
jobs:
  test:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v2
      - name: Set up JDK 17
        uses: actions/setup-java@v2
        with:
          java-version: '17'
      - name: Run tests
        run: mvn test
```

## Test Coverage Goals

- Backend: > 80%
- Frontend: > 70%
- AI Module: > 60%

## Reporting Issues

When reporting bugs, include:
1. Steps to reproduce
2. Expected behavior
3. Actual behavior
4. Screenshots/logs
5. Environment details
