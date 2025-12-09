# 🐳 Docker Quick Start

## One-Command Setup

### Windows
```bash
start.bat
```

### Linux/Mac
```bash
docker-compose up -d
```

## What Gets Started

✅ PostgreSQL Database (Port 5432)
✅ Spring Boot Backend (Port 8080)
✅ Python AI Service (Port 5000)
✅ React Frontend (Port 3000)

## Access Your Platform

🌐 **Open Browser**: http://localhost:3000

## Useful Commands

```bash
# View all running services
docker-compose ps

# View logs
docker-compose logs -f

# Stop everything
docker-compose down

# Restart after code changes
docker-compose up -d --build

# Stop everything (Windows)
stop.bat
```

## First Time Setup

1. Install Docker Desktop
2. Run `start.bat` (Windows) or `docker-compose up -d`
3. Wait 30 seconds for services to start
4. Open http://localhost:3000
5. Register and login

## Troubleshooting

**Services not starting?**
- Ensure Docker Desktop is running
- Check ports 3000, 5000, 8080, 5432 are free

**Need to rebuild?**
```bash
docker-compose down
docker-compose up -d --build
```

**Clean everything?**
```bash
docker-compose down -v
docker system prune -a
```

## That's It!

Your entire platform runs with one command. No manual setup needed! 🚀
