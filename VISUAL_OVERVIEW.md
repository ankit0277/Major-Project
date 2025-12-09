# 📊 Visual Project Overview

## 🏗️ System Architecture

```
┌─────────────────────────────────────────────────────────────┐
│                        USER INTERFACE                        │
│                     React Frontend (Port 3000)               │
│  ┌──────────┐  ┌──────────┐  ┌──────────┐  ┌──────────┐   │
│  │  Login   │  │ Student  │  │ Teacher  │  │  Admin   │   │
│  │ Register │  │Dashboard │  │Dashboard │  │Dashboard │   │
│  └──────────┘  └──────────┘  └──────────┘  └──────────┘   │
└────────────────────────┬────────────────────────────────────┘
                         │ HTTP/REST + JWT
                         ▼
┌─────────────────────────────────────────────────────────────┐
│                    BACKEND API LAYER                         │
│              Spring Boot (Port 8080)                         │
│  ┌──────────────────────────────────────────────────────┐  │
│  │  Controllers (REST Endpoints)                        │  │
│  │  ┌────────┐ ┌────────┐ ┌────────┐ ┌────────┐       │  │
│  │  │  Auth  │ │Student │ │Teacher │ │ Admin  │       │  │
│  │  └────────┘ └────────┘ └────────┘ └────────┘       │  │
│  └──────────────────────────────────────────────────────┘  │
│  ┌──────────────────────────────────────────────────────┐  │
│  │  Services (Business Logic)                           │  │
│  │  • Authentication  • Course Management               │  │
│  │  • Enrollment      • User Management                 │  │
│  └──────────────────────────────────────────────────────┘  │
│  ┌──────────────────────────────────────────────────────┐  │
│  │  Security Layer                                       │  │
│  │  • JWT Generation  • Token Validation                │  │
│  │  • Role-based Access Control (RBAC)                  │  │
│  └──────────────────────────────────────────────────────┘  │
│  ┌──────────────────────────────────────────────────────┐  │
│  │  Repositories (Data Access)                          │  │
│  │  • User  • Course  • Enrollment  • Test              │  │
│  └──────────────────────────────────────────────────────┘  │
└────────────────────┬────────────────────┬───────────────────┘
                     │                    │ HTTP/REST
                     │ JPA/Hibernate      ▼
                     ▼              ┌─────────────────┐
            ┌─────────────────┐    │   AI SERVICE    │
            │   PostgreSQL    │    │  Flask (5000)   │
            │    Database     │    │  ┌───────────┐  │
            │                 │    │  │ Chatbot   │  │
            │  • users        │    │  │ Recommend │  │
            │  • courses      │    │  │ Plagiarism│  │
            │  • enrollments  │    │  │ Analytics │  │
            │  • tests        │    │  └───────────┘  │
            │  • videos       │    └─────────────────┘
            └─────────────────┘
```

## 📁 File Structure Visualization

```
📦 pbl-project
│
├── 📂 backend (Spring Boot)
│   ├── 📂 src/main/java/com/eduplatform
│   │   ├── 📄 EduPlatformApplication.java ⭐ Main Entry
│   │   ├── 📂 controller (4 files)
│   │   │   ├── AuthController.java
│   │   │   ├── StudentController.java
│   │   │   ├── TeacherController.java
│   │   │   └── AdminController.java
│   │   ├── 📂 service (3 files)
│   │   │   ├── AuthService.java
│   │   │   ├── CourseService.java
│   │   │   └── EnrollmentService.java
│   │   ├── 📂 repository (5 files)
│   │   │   ├── UserRepository.java
│   │   │   ├── CourseRepository.java
│   │   │   ├── EnrollmentRepository.java
│   │   │   ├── TestRepository.java
│   │   │   └── TestResultRepository.java
│   │   ├── 📂 model (7 files)
│   │   │   ├── User.java
│   │   │   ├── Course.java
│   │   │   ├── Video.java
│   │   │   ├── Enrollment.java
│   │   │   ├── Test.java
│   │   │   ├── Question.java
│   │   │   └── TestResult.java
│   │   ├── 📂 security (2 files)
│   │   │   ├── JwtUtil.java
│   │   │   └── JwtAuthFilter.java
│   │   ├── 📂 config (1 file)
│   │   │   └── SecurityConfig.java
│   │   └── 📂 dto (2 files)
│   │       ├── LoginRequest.java
│   │       └── AuthResponse.java
│   ├── 📂 src/main/resources
│   │   └── 📄 application.yml
│   └── 📄 pom.xml
│
├── 📂 frontend (React)
│   ├── 📂 src
│   │   ├── 📄 App.js ⭐ Main Component
│   │   ├── 📄 index.js ⭐ Entry Point
│   │   ├── 📂 pages (5 files)
│   │   │   ├── Login.js
│   │   │   ├── Register.js
│   │   │   ├── StudentDashboard.js
│   │   │   ├── TeacherDashboard.js
│   │   │   └── AdminDashboard.js
│   │   ├── 📂 context
│   │   │   └── AuthContext.js
│   │   ├── 📂 services
│   │   │   └── api.js
│   │   └── 📂 components
│   │       ├── student/
│   │       ├── teacher/
│   │       ├── admin/
│   │       └── common/
│   ├── 📂 public
│   │   └── index.html
│   ├── 📄 package.json
│   └── 📄 tailwind.config.js
│
├── 📂 ai-module (Python/Flask)
│   ├── 📄 app.py ⭐ Main Flask App
│   ├── 📂 chatbot
│   │   └── chatbot_service.py
│   ├── 📂 recommendation
│   │   └── recommendation_service.py
│   ├── 📂 plagiarism
│   │   └── plagiarism_checker.py
│   ├── 📂 analytics
│   │   └── performance_analyzer.py
│   └── 📄 requirements.txt
│
├── 📂 database
│   ├── 📄 schema.sql
│   └── 📄 sample_data.sql
│
├── 📂 docs (5 documentation files)
│   ├── 📄 API_DOCUMENTATION.md
│   ├── 📄 ARCHITECTURE.md
│   ├── 📄 DEPLOYMENT_GUIDE.md
│   ├── 📄 FEATURES.md
│   └── 📄 TESTING_GUIDE.md
│
└── 📄 Documentation Files
    ├── README.md
    ├── GET_STARTED.md ⭐ Start Here
    ├── QUICK_START.md
    ├── SETUP_CHECKLIST.md
    ├── PROJECT_STRUCTURE.md
    └── IMPLEMENTATION_SUMMARY.md
```

## 🔄 Data Flow Diagram

### Student Enrollment Flow
```
┌─────────┐      ┌──────────┐      ┌──────────┐      ┌──────────┐
│ Student │─────▶│ Frontend │─────▶│ Backend  │─────▶│ Database │
│ Browser │      │  React   │      │  Spring  │      │PostgreSQL│
└─────────┘      └──────────┘      └──────────┘      └──────────┘
     │                │                  │                  │
     │  1. Click      │                  │                  │
     │  "Enroll"      │                  │                  │
     │                │  2. POST         │                  │
     │                │  /enroll/{id}    │                  │
     │                │  + JWT Token     │                  │
     │                │                  │  3. Validate     │
     │                │                  │  Token & Role    │
     │                │                  │                  │
     │                │                  │  4. Create       │
     │                │                  │  Enrollment      │
     │                │                  │                  │
     │                │                  │  5. Save to DB   │
     │                │                  │ ────────────────▶│
     │                │                  │                  │
     │                │  6. Return       │  7. Confirm      │
     │                │  Success         │ ◀────────────────│
     │  8. Update     │ ◀────────────────│                  │
     │  UI            │                  │                  │
     │ ◀──────────────│                  │                  │
```

### AI Recommendation Flow
```
┌─────────┐      ┌──────────┐      ┌──────────┐      ┌──────────┐
│ Student │─────▶│ Frontend │─────▶│ Backend  │─────▶│AI Service│
│ Browser │      │  React   │      │  Spring  │      │  Flask   │
└─────────┘      └──────────┘      └──────────┘      └──────────┘
     │                │                  │                  │
     │  1. Request    │                  │                  │
     │  Recommend.    │                  │                  │
     │                │  2. GET          │                  │
     │                │  /recommend      │                  │
     │                │                  │  3. POST         │
     │                │                  │  /ai/recommend   │
     │                │                  │  {student_id}    │
     │                │                  │                  │
     │                │                  │                  │  4. Analyze
     │                │                  │                  │  - History
     │                │                  │                  │  - Preferences
     │                │                  │                  │  - ML Model
     │                │                  │  5. Return       │
     │                │  6. Format       │  Courses         │
     │                │  Response        │ ◀────────────────│
     │  7. Display    │ ◀────────────────│                  │
     │  Recommend.    │                  │                  │
     │ ◀──────────────│                  │                  │
```

## 🎭 User Role Hierarchy

```
                    ┌─────────┐
                    │  ADMIN  │
                    │ (Level 3)│
                    └────┬────┘
                         │
            ┌────────────┴────────────┐
            │                         │
       ┌────▼────┐              ┌────▼────┐
       │ TEACHER │              │ STUDENT │
       │(Level 2)│              │(Level 1)│
       └─────────┘              └─────────┘

Admin Can:
  ✓ Manage all users
  ✓ View all courses
  ✓ Platform analytics
  ✓ Content moderation

Teacher Can:
  ✓ Create courses
  ✓ Manage own courses
  ✓ View enrolled students
  ✓ Create tests

Student Can:
  ✓ Browse courses
  ✓ Enroll in courses
  ✓ Take tests
  ✓ View progress
```

## 📊 Database Schema Visualization

```
┌──────────────┐         ┌──────────────┐         ┌──────────────┐
│    USERS     │         │   COURSES    │         │ ENROLLMENTS  │
├──────────────┤         ├──────────────┤         ├──────────────┤
│ id (PK)      │◀───┐    │ id (PK)      │◀───┐    │ id (PK)      │
│ email        │    │    │ title        │    │    │ student_id   │
│ password     │    │    │ description  │    │    │ course_id    │
│ full_name    │    │    │ teacher_id   │────┘    │ progress     │
│ role         │    │    │ price        │         │ enrolled_at  │
│ phone        │    │    │ category     │         └──────────────┘
│ is_active    │    │    │ is_published │
└──────────────┘    │    └──────────────┘
                    │
                    │    ┌──────────────┐
                    │    │    VIDEOS    │
                    │    ├──────────────┤
                    │    │ id (PK)      │
                    │    │ course_id    │
                    │    │ title        │
                    │    │ video_url    │
                    │    │ duration     │
                    │    └──────────────┘
                    │
                    │    ┌──────────────┐         ┌──────────────┐
                    │    │    TESTS     │         │  QUESTIONS   │
                    │    ├──────────────┤         ├──────────────┤
                    │    │ id (PK)      │◀────────│ id (PK)      │
                    │    │ course_id    │         │ test_id      │
                    │    │ title        │         │ question_text│
                    │    │ duration     │         │ options      │
                    │    │ total_marks  │         │ correct_ans  │
                    │    └──────────────┘         └──────────────┘
                    │
                    │    ┌──────────────┐
                    └────│TEST_RESULTS  │
                         ├──────────────┤
                         │ id (PK)      │
                         │ student_id   │
                         │ test_id      │
                         │ score        │
                         │ percentage   │
                         │ passed       │
                         └──────────────┘
```

## 🚦 API Endpoint Map

```
Backend API (Port 8080)
│
├── /api/auth
│   ├── POST /login          → Authenticate user
│   └── POST /register       → Create new account
│
├── /api/student (🔒 STUDENT role)
│   ├── GET  /courses        → List all courses
│   ├── POST /enroll/{id}    → Enroll in course
│   └── GET  /my-courses     → View enrollments
│
├── /api/teacher (🔒 TEACHER role)
│   ├── POST   /courses      → Create course
│   ├── GET    /courses      → List my courses
│   ├── PUT    /courses/{id} → Update course
│   └── DELETE /courses/{id} → Delete course
│
└── /api/admin (🔒 ADMIN role)
    ├── GET    /users        → List all users
    ├── PUT    /users/{id}/toggle-status
    └── DELETE /users/{id}   → Delete user

AI Service (Port 5000)
│
├── POST /api/ai/chatbot           → Ask questions
├── POST /api/ai/recommend         → Get recommendations
├── POST /api/ai/plagiarism        → Check plagiarism
└── POST /api/ai/analyze-performance → Get insights
```

## 📈 Project Statistics

```
┌─────────────────────────────────────────┐
│         PROJECT METRICS                 │
├─────────────────────────────────────────┤
│ Total Files:           50+              │
│ Lines of Code:         3,000+           │
│ Backend Classes:       20+              │
│ Frontend Components:   10+              │
│ AI Services:           4                │
│ Database Tables:       8                │
│ API Endpoints:         15+              │
│ Documentation Pages:   10+              │
└─────────────────────────────────────────┘
```

## 🎯 Feature Coverage

```
✅ Student Module      [████████████████████] 100%
✅ Teacher Module      [████████████████████] 100%
✅ Admin Module        [████████████████████] 100%
✅ AI Features         [████████████████████] 100%
✅ Authentication      [████████████████████] 100%
✅ Database Schema     [████████████████████] 100%
✅ Documentation       [████████████████████] 100%
✅ Deployment Ready    [████████████████████] 100%
```

## 🔗 Quick Links

- 🚀 **[GET_STARTED.md](GET_STARTED.md)** - Start here!
- 📖 **[README.md](README.md)** - Project overview
- 🔧 **[QUICK_START.md](QUICK_START.md)** - Detailed setup
- ✅ **[SETUP_CHECKLIST.md](SETUP_CHECKLIST.md)** - Verify setup
- 📚 **[docs/](docs/)** - Full documentation

---

**Ready to build?** Open [GET_STARTED.md](GET_STARTED.md) and follow the 5-minute setup! 🚀
