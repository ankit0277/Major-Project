# AI-Powered Smart Education & Learning Platform

## 🚀 Project Overview
A comprehensive education platform with AI-driven features for students, teachers, and administrators.

## 📁 Project Structure
```
pbl-project/
├── backend/          # Spring Boot REST API
├── frontend/         # React.js UI
├── ai-module/        # Python AI/ML services
├── database/         # SQL schemas and migrations
└── docs/            # Documentation
```

## 🔧 Tech Stack
- **Backend**: Java Spring Boot, JWT Authentication
- **Frontend**: React.js, Tailwind CSS
- **AI/ML**: Python, TensorFlow, scikit-learn
- **Database**: PostgreSQL
- **Cloud**: AWS (EC2, S3, RDS)

## 🛠️ Setup Instructions

### Option 1: Docker (Recommended - 1 Command)
```bash
docker-compose up -d
```
That's it! All services will start automatically.

### Option 2: Manual Setup

#### Prerequisites
- Java 17+
- Node.js 18+
- Python 3.9+
- PostgreSQL 14+
- Maven 3.8+

#### Backend Setup
```bash
cd backend
mvn clean install
mvn spring-boot:run
```

#### Frontend Setup
```bash
cd frontend
npm install
npm start
```

#### AI Module Setup
```bash
cd ai-module
pip install -r requirements.txt
python app.py
```

#### Database Setup
```bash
psql -U postgres -f database/schema.sql
```

## 🌐 API Endpoints
- Backend API: http://localhost:8080
- Frontend: http://localhost:3000
- AI Service: http://localhost:5000

## 👥 User Roles
- **Student**: Course enrollment, tests, performance tracking
- **Teacher**: Course management, student analytics, earnings
- **Admin**: Platform management, content moderation

## 📊 Features
- AI Chatbot for doubt clearing
- Personalized course recommendations
- Plagiarism detection
- Performance analytics
- Live & recorded sessions
- Role-based access control

## 🔐 Security
- JWT-based authentication
- Role-based authorization
- Password encryption (BCrypt)
- CORS configuration

## 📝 License
MIT License
