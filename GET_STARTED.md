# 🚀 Get Started - AI-Powered Smart Education Platform

Welcome! This guide will help you get your education platform up and running in minutes.

## 📋 What You Have

A complete, production-ready education platform with:
- ✅ Spring Boot Backend (Java)
- ✅ React Frontend (JavaScript)
- ✅ AI/ML Services (Python)
- ✅ PostgreSQL Database
- ✅ Complete Documentation

## ⚡ Quick Start (5 Minutes)

### Step 1: Install Prerequisites (One-time)

**Windows Users:**
```bash
# Install Chocolatey first (if not installed)
# Then run:
choco install openjdk17 nodejs python postgresql maven
```

**Verify installations:**
```bash
java -version    # Should show Java 17+
node -v          # Should show Node 18+
python --version # Should show Python 3.9+
psql --version   # Should show PostgreSQL 14+
```

### Step 2: Setup Database (2 minutes)

```bash
# Start PostgreSQL (if not running)
# Open command prompt and run:

psql -U postgres
# Enter your postgres password

# Create database
CREATE DATABASE eduplatform;
\q

# Load schema
cd "c:\Users\Ankit U\Desktop\pbl broject"
psql -U postgres -d eduplatform -f database\schema.sql

# Load sample data (optional)
psql -U postgres -d eduplatform -f database\sample_data.sql
```

### Step 3: Start Backend (1 minute)

```bash
# Open new terminal
cd "c:\Users\Ankit U\Desktop\pbl broject\backend"

# First time only: Install dependencies
mvn clean install

# Start backend
mvn spring-boot:run

# Wait for: "Started EduPlatformApplication"
# Backend running at: http://localhost:8080
```

### Step 4: Start Frontend (1 minute)

```bash
# Open new terminal
cd "c:\Users\Ankit U\Desktop\pbl broject\frontend"

# First time only: Install dependencies
npm install

# Start frontend
npm start

# Browser opens automatically at: http://localhost:3000
```

### Step 5: Start AI Service (1 minute)

```bash
# Open new terminal
cd "c:\Users\Ankit U\Desktop\pbl broject\ai-module"

# First time only: Install dependencies
pip install -r requirements.txt

# Start AI service
python app.py

# AI service running at: http://localhost:5000
```

## 🎉 You're Ready!

Open http://localhost:3000 in your browser and:

1. **Register** a new account (Student or Teacher)
2. **Login** with your credentials
3. **Explore** the dashboard

### Test Accounts (if you loaded sample data)

| Email | Password | Role |
|-------|----------|------|
| admin@edu.com | Password@123 | Admin |
| teacher1@edu.com | Password@123 | Teacher |
| student1@edu.com | Password@123 | Student |

## 📚 What to Do Next

### As a Student:
1. Browse available courses
2. Enroll in a course
3. View your enrolled courses
4. Check your progress

### As a Teacher:
1. Create a new course
2. Add course details
3. View your courses
4. Manage course content

### As an Admin:
1. View all users
2. Manage user accounts
3. Monitor platform activity

## 🔧 Common Issues

### Backend won't start?
- Check if PostgreSQL is running
- Verify database credentials in `backend/src/main/resources/application.yml`
- Ensure port 8080 is free

### Frontend won't start?
- Delete `node_modules` folder
- Run `npm install` again
- Ensure port 3000 is free

### AI service errors?
- Make sure Python 3.9+ is installed
- Try installing packages individually
- Check if port 5000 is free

### Database connection failed?
- Verify PostgreSQL is running: `pg_isready`
- Check username/password
- Ensure database 'eduplatform' exists

## 📖 Documentation

Explore detailed documentation:

- **[README.md](README.md)** - Project overview
- **[QUICK_START.md](QUICK_START.md)** - Detailed setup
- **[API_DOCUMENTATION.md](docs/API_DOCUMENTATION.md)** - API endpoints
- **[ARCHITECTURE.md](docs/ARCHITECTURE.md)** - System design
- **[FEATURES.md](docs/FEATURES.md)** - Feature list
- **[DEPLOYMENT_GUIDE.md](docs/DEPLOYMENT_GUIDE.md)** - AWS deployment
- **[TESTING_GUIDE.md](docs/TESTING_GUIDE.md)** - Testing scenarios
- **[SETUP_CHECKLIST.md](SETUP_CHECKLIST.md)** - Verification checklist

## 🎯 Project Structure

```
pbl-project/
├── backend/          # Spring Boot API (Port 8080)
├── frontend/         # React UI (Port 3000)
├── ai-module/        # Python AI Services (Port 5000)
├── database/         # SQL schemas and sample data
└── docs/            # Comprehensive documentation
```

## 💡 Key Features

### Student Module
- Course browsing and enrollment
- Video learning
- Online tests
- Performance tracking
- AI recommendations

### Teacher Module
- Course creation and management
- Student analytics
- Earnings dashboard
- Content management

### Admin Module
- User management
- Platform analytics
- Content moderation

### AI Features
- Intelligent chatbot
- Course recommendations
- Plagiarism detection
- Performance analysis

## 🚀 Deployment

Ready to deploy? Check out:
- **[DEPLOYMENT_GUIDE.md](docs/DEPLOYMENT_GUIDE.md)** for AWS deployment
- Includes EC2, RDS, S3 setup
- CloudFront CDN configuration
- Auto-scaling setup

## 🤝 Development Tips

1. **Keep all 3 services running** during development
2. **Check console logs** for errors
3. **Use Postman** to test APIs
4. **Read documentation** before making changes
5. **Test thoroughly** before deploying

## 📞 Need Help?

1. Check the **[TROUBLESHOOTING](QUICK_START.md#common-issues--solutions)** section
2. Review **[TESTING_GUIDE.md](docs/TESTING_GUIDE.md)**
3. Verify with **[SETUP_CHECKLIST.md](SETUP_CHECKLIST.md)**
4. Read relevant documentation in `/docs`

## ✨ Success Indicators

You're all set when you see:

✅ Backend console: "Started EduPlatformApplication"
✅ Frontend: Login page loads at http://localhost:3000
✅ AI Service: "Running on http://0.0.0.0:5000"
✅ No errors in any console
✅ Can register and login successfully

## 🎓 Learning Path

1. **Week 1**: Setup and explore existing features
2. **Week 2**: Understand the codebase
3. **Week 3**: Add custom features
4. **Week 4**: Deploy to AWS

## 🔐 Security Notes

- Change default JWT secret in production
- Use environment variables for sensitive data
- Enable HTTPS in production
- Regular security updates
- Backup database regularly

## 📊 Tech Stack

| Component | Technology |
|-----------|-----------|
| Backend | Spring Boot 3.2, Java 17 |
| Frontend | React 18, Tailwind CSS |
| AI/ML | Python 3.9, Flask, Transformers |
| Database | PostgreSQL 14 |
| Auth | JWT |
| Cloud | AWS (EC2, RDS, S3) |

## 🎉 Congratulations!

You now have a fully functional AI-powered education platform!

Start building amazing features and happy coding! 🚀

---

**Questions?** Check the documentation in `/docs` folder
**Issues?** Review the troubleshooting guides
**Ready to deploy?** See DEPLOYMENT_GUIDE.md
