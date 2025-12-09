# Complete Project Structure

```
pbl-project/
│
├── backend/                                    # Spring Boot Backend
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/eduplatform/
│   │   │   │   ├── EduPlatformApplication.java    # Main application
│   │   │   │   ├── controller/                    # REST Controllers
│   │   │   │   │   ├── AuthController.java
│   │   │   │   │   ├── StudentController.java
│   │   │   │   │   ├── TeacherController.java
│   │   │   │   │   └── AdminController.java
│   │   │   │   ├── service/                       # Business Logic
│   │   │   │   │   ├── AuthService.java
│   │   │   │   │   ├── CourseService.java
│   │   │   │   │   └── EnrollmentService.java
│   │   │   │   ├── repository/                    # Data Access
│   │   │   │   │   ├── UserRepository.java
│   │   │   │   │   ├── CourseRepository.java
│   │   │   │   │   ├── EnrollmentRepository.java
│   │   │   │   │   ├── TestRepository.java
│   │   │   │   │   └── TestResultRepository.java
│   │   │   │   ├── model/                         # Entity Models
│   │   │   │   │   ├── User.java
│   │   │   │   │   ├── Course.java
│   │   │   │   │   ├── Video.java
│   │   │   │   │   ├── Enrollment.java
│   │   │   │   │   ├── Test.java
│   │   │   │   │   ├── Question.java
│   │   │   │   │   └── TestResult.java
│   │   │   │   ├── dto/                           # Data Transfer Objects
│   │   │   │   │   ├── LoginRequest.java
│   │   │   │   │   └── AuthResponse.java
│   │   │   │   ├── security/                      # Security Config
│   │   │   │   │   ├── JwtUtil.java
│   │   │   │   │   └── JwtAuthFilter.java
│   │   │   │   ├── config/                        # Configuration
│   │   │   │   │   └── SecurityConfig.java
│   │   │   │   ├── exception/                     # Exception Handling
│   │   │   │   └── util/                          # Utility Classes
│   │   │   └── resources/
│   │   │       └── application.yml                # Application Config
│   │   └── test/                                  # Unit Tests
│   └── pom.xml                                    # Maven Dependencies
│
├── frontend/                                   # React Frontend
│   ├── public/
│   │   └── index.html                             # HTML Template
│   ├── src/
│   │   ├── components/                            # React Components
│   │   │   ├── common/                            # Shared Components
│   │   │   ├── student/                           # Student Components
│   │   │   ├── teacher/                           # Teacher Components
│   │   │   └── admin/                             # Admin Components
│   │   ├── pages/                                 # Page Components
│   │   │   ├── Login.js
│   │   │   ├── Register.js
│   │   │   ├── StudentDashboard.js
│   │   │   ├── TeacherDashboard.js
│   │   │   └── AdminDashboard.js
│   │   ├── services/                              # API Services
│   │   │   └── api.js
│   │   ├── context/                               # React Context
│   │   │   └── AuthContext.js
│   │   ├── hooks/                                 # Custom Hooks
│   │   ├── utils/                                 # Utility Functions
│   │   ├── App.js                                 # Main App Component
│   │   ├── index.js                               # Entry Point
│   │   └── index.css                              # Global Styles
│   ├── package.json                               # NPM Dependencies
│   └── tailwind.config.js                         # Tailwind Config
│
├── ai-module/                                  # Python AI/ML Service
│   ├── chatbot/
│   │   └── chatbot_service.py                     # AI Chatbot
│   ├── recommendation/
│   │   └── recommendation_service.py              # Course Recommendations
│   ├── plagiarism/
│   │   └── plagiarism_checker.py                  # Plagiarism Detection
│   ├── analytics/
│   │   └── performance_analyzer.py                # Performance Analytics
│   ├── models/                                    # ML Models
│   ├── utils/                                     # Utility Functions
│   ├── app.py                                     # Flask Application
│   └── requirements.txt                           # Python Dependencies
│
├── database/                                   # Database Scripts
│   └── schema.sql                                 # Database Schema
│
├── docs/                                       # Documentation
│   ├── API_DOCUMENTATION.md                       # API Docs
│   ├── ARCHITECTURE.md                            # System Architecture
│   ├── DEPLOYMENT_GUIDE.md                        # AWS Deployment
│   └── FEATURES.md                                # Feature List
│
├── .gitignore                                  # Git Ignore File
├── README.md                                   # Project Overview
├── QUICK_START.md                              # Setup Instructions
└── PROJECT_STRUCTURE.md                        # This File

```

## File Count Summary

- **Backend**: 20+ Java files
- **Frontend**: 10+ React components
- **AI Module**: 5+ Python services
- **Database**: 1 SQL schema
- **Documentation**: 5+ MD files

## Key Technologies by Module

### Backend
- Spring Boot 3.2
- Spring Security + JWT
- Spring Data JPA
- PostgreSQL Driver
- Lombok

### Frontend
- React 18
- React Router
- Axios
- Tailwind CSS
- Context API

### AI Module
- Flask
- Transformers (Hugging Face)
- Sentence Transformers
- Scikit-learn
- PyTorch

### Database
- PostgreSQL 14+
- JPA/Hibernate

## Module Interactions

1. **Frontend ↔ Backend**: REST API calls with JWT authentication
2. **Backend ↔ Database**: JPA/Hibernate ORM
3. **Backend ↔ AI Service**: HTTP REST calls
4. **Frontend ↔ AI Service**: Direct API calls (optional)

## Development Workflow

1. Start PostgreSQL database
2. Run Spring Boot backend (port 8080)
3. Run Flask AI service (port 5000)
4. Run React frontend (port 3000)
5. Access application at http://localhost:3000
