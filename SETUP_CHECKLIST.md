# Setup Checklist

Use this checklist to set up and verify your AI-Powered Smart Education Platform.

## ☑️ Prerequisites Installation

- [ ] Java 17 or higher installed
  ```bash
  java -version
  ```

- [ ] Node.js 18+ and npm installed
  ```bash
  node -v
  npm -v
  ```

- [ ] Python 3.9+ installed
  ```bash
  python --version
  ```

- [ ] PostgreSQL 14+ installed and running
  ```bash
  psql --version
  ```

- [ ] Maven 3.8+ installed
  ```bash
  mvn -version
  ```

## ☑️ Database Setup

- [ ] PostgreSQL service is running
- [ ] Created database named 'eduplatform'
  ```sql
  CREATE DATABASE eduplatform;
  ```
- [ ] Executed schema.sql successfully
  ```bash
  psql -U postgres -d eduplatform -f database/schema.sql
  ```
- [ ] Verified tables are created
  ```sql
  \dt
  ```

## ☑️ Backend Setup

- [ ] Navigated to backend folder
  ```bash
  cd backend
  ```

- [ ] Updated application.yml with correct database credentials
  - Database URL
  - Username
  - Password

- [ ] Installed Maven dependencies
  ```bash
  mvn clean install
  ```

- [ ] Backend builds successfully (no errors)

- [ ] Started Spring Boot application
  ```bash
  mvn spring-boot:run
  ```

- [ ] Backend is running on http://localhost:8080

- [ ] Tested health endpoint
  ```bash
  curl http://localhost:8080/api/auth/login
  ```

## ☑️ Frontend Setup

- [ ] Navigated to frontend folder
  ```bash
  cd frontend
  ```

- [ ] Installed npm dependencies
  ```bash
  npm install
  ```

- [ ] No installation errors

- [ ] Started React development server
  ```bash
  npm start
  ```

- [ ] Frontend is running on http://localhost:3000

- [ ] Browser opens automatically with login page

## ☑️ AI Module Setup

- [ ] Navigated to ai-module folder
  ```bash
  cd ai-module
  ```

- [ ] Created virtual environment (optional but recommended)
  ```bash
  python -m venv venv
  venv\Scripts\activate  # Windows
  ```

- [ ] Installed Python dependencies
  ```bash
  pip install -r requirements.txt
  ```

- [ ] All packages installed successfully

- [ ] Started Flask application
  ```bash
  python app.py
  ```

- [ ] AI service is running on http://localhost:5000

- [ ] Tested AI endpoint
  ```bash
  curl -X POST http://localhost:5000/api/ai/chatbot -H "Content-Type: application/json" -d "{\"question\":\"test\"}"
  ```

## ☑️ Functional Testing

### Authentication
- [ ] Can access registration page
- [ ] Can register new student account
- [ ] Can register new teacher account
- [ ] Can login with registered credentials
- [ ] Invalid login shows error message
- [ ] Redirects to correct dashboard based on role

### Student Features
- [ ] Student dashboard loads
- [ ] Can view all courses
- [ ] Can enroll in a course
- [ ] Enrolled course appears in "My Courses"
- [ ] Can view course progress

### Teacher Features
- [ ] Teacher dashboard loads
- [ ] Can create new course
- [ ] Created course appears in course list
- [ ] Can edit course details
- [ ] Can delete course

### Admin Features
- [ ] Admin dashboard loads
- [ ] Can view all users
- [ ] Can toggle user status
- [ ] Can delete users
- [ ] Changes reflect immediately

### AI Features
- [ ] Chatbot responds to questions
- [ ] Recommendations are generated
- [ ] Plagiarism checker returns results
- [ ] Performance analyzer provides insights

## ☑️ Integration Testing

- [ ] Frontend can communicate with backend
- [ ] Backend can communicate with database
- [ ] Backend can communicate with AI service
- [ ] JWT tokens are generated and validated
- [ ] Role-based access control works
- [ ] CORS is configured correctly

## ☑️ Code Verification

- [ ] All Java files compile without errors
- [ ] All React components render without errors
- [ ] All Python services run without errors
- [ ] No console errors in browser
- [ ] No errors in backend logs
- [ ] No errors in AI service logs

## ☑️ Documentation Review

- [ ] Read README.md
- [ ] Read QUICK_START.md
- [ ] Reviewed API_DOCUMENTATION.md
- [ ] Reviewed ARCHITECTURE.md
- [ ] Reviewed FEATURES.md
- [ ] Reviewed PROJECT_STRUCTURE.md

## ☑️ Optional Enhancements

- [ ] Set up Git repository
  ```bash
  git init
  git add .
  git commit -m "Initial commit"
  ```

- [ ] Create .env files for sensitive data
- [ ] Set up IDE (VS Code, IntelliJ)
- [ ] Install recommended IDE extensions
- [ ] Configure code formatter
- [ ] Set up ESLint for frontend
- [ ] Set up Checkstyle for backend

## ☑️ Deployment Preparation

- [ ] Reviewed DEPLOYMENT_GUIDE.md
- [ ] AWS account created (if deploying)
- [ ] Environment variables documented
- [ ] Security configurations reviewed
- [ ] Database backup strategy planned

## 🎯 Success Criteria

Your setup is complete when:

✅ All three services are running simultaneously:
- Backend on port 8080
- Frontend on port 3000
- AI service on port 5000

✅ You can:
- Register and login
- Create courses as teacher
- Enroll in courses as student
- Manage users as admin
- Get AI recommendations

✅ No errors in:
- Browser console
- Backend terminal
- AI service terminal
- Database logs

## 🆘 Troubleshooting

If you encounter issues, check:

1. **Port conflicts**: Ensure ports 3000, 5000, 8080, 5432 are available
2. **Database connection**: Verify PostgreSQL is running and credentials are correct
3. **Dependencies**: Ensure all dependencies are installed correctly
4. **Environment variables**: Check all configuration files
5. **Logs**: Review console output for error messages

## 📞 Next Steps After Setup

1. Create sample data (users, courses)
2. Test all features thoroughly
3. Customize UI/UX as needed
4. Add additional features
5. Prepare for deployment

## ✨ Congratulations!

Once all items are checked, your AI-Powered Smart Education Platform is ready for development and testing!

---

**Last Updated**: Check IMPLEMENTATION_SUMMARY.md for latest changes
**Support**: Refer to documentation in /docs folder
