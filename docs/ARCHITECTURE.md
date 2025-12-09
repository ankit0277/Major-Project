# System Architecture

## High-Level Architecture

```
┌─────────────────┐
│   React Frontend│
│   (Port 3000)   │
└────────┬────────┘
         │
         ├──────────────────┐
         │                  │
         ▼                  ▼
┌─────────────────┐  ┌──────────────┐
│  Spring Boot    │  │  Flask AI    │
│  Backend API    │  │  Service     │
│  (Port 8080)    │  │  (Port 5000) │
└────────┬────────┘  └──────────────┘
         │
         ▼
┌─────────────────┐
│   PostgreSQL    │
│   Database      │
└─────────────────┘
```

## Component Details

### Frontend (React)
- **Technology**: React 18, Tailwind CSS
- **Features**:
  - Role-based routing
  - JWT authentication
  - Responsive design
  - Real-time updates

### Backend (Spring Boot)
- **Technology**: Java 17, Spring Boot 3.2
- **Layers**:
  - Controller: REST endpoints
  - Service: Business logic
  - Repository: Data access
  - Security: JWT authentication
- **Features**:
  - RESTful API
  - JWT-based auth
  - Role-based access control
  - Exception handling

### AI Module (Python/Flask)
- **Technology**: Python 3.9, Flask, TensorFlow
- **Services**:
  - Chatbot (Transformers)
  - Recommendation (Collaborative filtering)
  - Plagiarism detection (Sentence transformers)
  - Performance analytics (ML models)

### Database (PostgreSQL)
- **Tables**:
  - users
  - courses
  - videos
  - enrollments
  - tests
  - questions
  - test_results

## Security Architecture

### Authentication Flow
1. User submits credentials
2. Backend validates and generates JWT
3. Frontend stores token
4. Token sent with each request
5. Backend validates token

### Authorization
- Role-based access control (RBAC)
- Three roles: STUDENT, TEACHER, ADMIN
- Route protection at both frontend and backend

## Data Flow

### Student Enrollment Flow
1. Student browses courses
2. Clicks enroll
3. Frontend sends POST to /student/enroll/{id}
4. Backend creates enrollment record
5. Returns updated enrollment list

### Course Creation Flow
1. Teacher fills course form
2. Frontend sends POST to /teacher/courses
3. Backend validates teacher role
4. Creates course with teacher reference
5. Returns created course

### AI Recommendation Flow
1. Student requests recommendations
2. Backend calls AI service
3. AI service analyzes student data
4. Returns personalized recommendations
5. Frontend displays results

## Scalability Considerations

### Horizontal Scaling
- Multiple backend instances behind load balancer
- Stateless architecture (JWT)
- Database connection pooling

### Caching Strategy
- Redis for session management
- CDN for static assets
- Database query caching

### Microservices (Future)
- Separate services for:
  - User management
  - Course management
  - Payment processing
  - Analytics

## Technology Stack Summary

| Layer | Technology |
|-------|-----------|
| Frontend | React, Tailwind CSS |
| Backend | Spring Boot, Java 17 |
| AI/ML | Python, Flask, TensorFlow |
| Database | PostgreSQL |
| Authentication | JWT |
| Cloud | AWS (EC2, RDS, S3) |
| CI/CD | GitHub Actions |
