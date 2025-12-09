# Quick Start Guide

## Prerequisites Installation

### 1. Install Java 17
```bash
# Windows: Download from Oracle or use Chocolatey
choco install openjdk17

# Verify
java -version
```

### 2. Install Node.js 18+
```bash
# Windows: Download from nodejs.org or use Chocolatey
choco install nodejs

# Verify
node -v
npm -v
```

### 3. Install Python 3.9+
```bash
# Windows: Download from python.org or use Chocolatey
choco install python

# Verify
python --version
```

### 4. Install PostgreSQL 14+
```bash
# Windows: Download from postgresql.org
# During installation, set password for postgres user

# Verify
psql --version
```

### 5. Install Maven
```bash
# Windows: Download from maven.apache.org or use Chocolatey
choco install maven

# Verify
mvn -version
```

## Database Setup

```bash
# Open PostgreSQL command line
psql -U postgres

# Run the schema
\i database/schema.sql

# Or manually create database
CREATE DATABASE eduplatform;
```

## Backend Setup

```bash
# Navigate to backend folder
cd backend

# Install dependencies
mvn clean install

# Run the application
mvn spring-boot:run

# Backend will start on http://localhost:8080
```

## Frontend Setup

```bash
# Navigate to frontend folder
cd frontend

# Install dependencies
npm install

# Start development server
npm start

# Frontend will start on http://localhost:3000
```

## AI Module Setup

```bash
# Navigate to ai-module folder
cd ai-module

# Create virtual environment (recommended)
python -m venv venv

# Activate virtual environment
# Windows:
venv\Scripts\activate

# Install dependencies
pip install -r requirements.txt

# Run Flask application
python app.py

# AI service will start on http://localhost:5000
```

## Testing the Application

### 1. Create Admin User (via Database)
```sql
INSERT INTO users (email, password, full_name, role, is_active)
VALUES ('admin@edu.com', '$2a$10$encrypted_password', 'Admin User', 'ADMIN', true);
```

### 2. Register as Student/Teacher
- Open http://localhost:3000/register
- Fill the form
- Select role (Student/Teacher)
- Click Register

### 3. Login
- Open http://localhost:3000/login
- Enter credentials
- You'll be redirected based on role

### 4. Test Features

**As Teacher:**
- Create a course
- Add course details
- View your courses

**As Student:**
- Browse courses
- Enroll in a course
- View enrolled courses

**As Admin:**
- View all users
- Toggle user status
- Manage platform

## API Testing with Postman

### 1. Login
```
POST http://localhost:8080/api/auth/login
Body:
{
  "email": "user@example.com",
  "password": "password123"
}
```

### 2. Get Courses (with token)
```
GET http://localhost:8080/api/student/courses
Headers:
Authorization: Bearer <your_token>
```

### 3. Test AI Chatbot
```
POST http://localhost:5000/api/ai/chatbot
Body:
{
  "question": "What courses are available?"
}
```

## Common Issues & Solutions

### Issue: Port already in use
```bash
# Windows: Find and kill process
netstat -ano | findstr :8080
taskkill /PID <process_id> /F
```

### Issue: Database connection failed
- Check PostgreSQL is running
- Verify credentials in application.yml
- Ensure database 'eduplatform' exists

### Issue: Maven build fails
```bash
# Clear Maven cache
mvn clean
mvn dependency:purge-local-repository
mvn install
```

### Issue: React app won't start
```bash
# Clear node_modules and reinstall
rm -rf node_modules package-lock.json
npm install
```

### Issue: Python dependencies fail
```bash
# Upgrade pip
python -m pip install --upgrade pip

# Install dependencies one by one
pip install flask
pip install flask-cors
# ... etc
```

## Development Tips

1. **Hot Reload**: All three services support hot reload during development
2. **Logging**: Check console logs for errors
3. **Database**: Use pgAdmin for database management
4. **API Testing**: Use Postman or Thunder Client
5. **Code Editor**: VS Code recommended with extensions:
   - Java Extension Pack
   - ES7+ React/Redux snippets
   - Python extension

## Next Steps

1. Explore the codebase
2. Read API documentation (docs/API_DOCUMENTATION.md)
3. Review architecture (docs/ARCHITECTURE.md)
4. Check features list (docs/FEATURES.md)
5. Plan AWS deployment (docs/DEPLOYMENT_GUIDE.md)

## Support

For issues or questions:
- Check documentation in /docs folder
- Review code comments
- Test with provided examples
