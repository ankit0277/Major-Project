# API Documentation

## Base URL
`http://localhost:8080/api`

## Authentication
All protected endpoints require JWT token in Authorization header:
```
Authorization: Bearer <token>
```

## Auth Endpoints

### POST /auth/login
Login user
```json
Request:
{
  "email": "user@example.com",
  "password": "password123"
}

Response:
{
  "token": "jwt_token_here",
  "email": "user@example.com",
  "role": "STUDENT",
  "fullName": "John Doe"
}
```

### POST /auth/register
Register new user
```json
Request:
{
  "email": "user@example.com",
  "password": "password123",
  "fullName": "John Doe",
  "role": "STUDENT",
  "phone": "1234567890"
}
```

## Student Endpoints

### GET /student/courses
Get all published courses

### POST /student/enroll/{courseId}
Enroll in a course

### GET /student/my-courses
Get enrolled courses

## Teacher Endpoints

### POST /teacher/courses
Create new course
```json
Request:
{
  "title": "Course Title",
  "description": "Course Description",
  "price": 99.99,
  "category": "Programming",
  "level": "Beginner"
}
```

### GET /teacher/courses
Get teacher's courses

### PUT /teacher/courses/{id}
Update course

### DELETE /teacher/courses/{id}
Delete course

## Admin Endpoints

### GET /admin/users
Get all users

### PUT /admin/users/{id}/toggle-status
Toggle user active status

### DELETE /admin/users/{id}
Delete user

## AI Service Endpoints (Port 5000)

### POST /api/ai/chatbot
Get chatbot response
```json
Request:
{
  "question": "What courses are available?"
}

Response:
{
  "response": "We offer various courses..."
}
```

### POST /api/ai/recommend
Get course recommendations
```json
Request:
{
  "student_id": 1
}

Response:
{
  "recommendations": [...]
}
```

### POST /api/ai/plagiarism
Check plagiarism
```json
Request:
{
  "text": "Content to check"
}

Response:
{
  "plagiarism_score": 15.5,
  "is_plagiarized": false,
  "confidence": "low"
}
```

### POST /api/ai/analyze-performance
Analyze student performance
```json
Request:
{
  "student_id": 1
}

Response:
{
  "overall_score": 78.5,
  "strengths": [...],
  "weaknesses": [...],
  "recommendations": [...]
}
```
