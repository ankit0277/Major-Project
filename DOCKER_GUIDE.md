# Docker Setup Guide

## Prerequisites
- Docker Desktop installed
- Docker Compose installed

## Quick Start

### Start All Services
```bash
docker-compose up -d
```

### Check Status
```bash
docker-compose ps
```

### View Logs
```bash
# All services
docker-compose logs -f

# Specific service
docker-compose logs -f backend
docker-compose logs -f frontend
docker-compose logs -f ai-service
```

### Stop All Services
```bash
docker-compose down
```

### Rebuild After Code Changes
```bash
docker-compose up -d --build
```

## Access Services

- Frontend: http://localhost:3000
- Backend API: http://localhost:8080
- AI Service: http://localhost:5000
- PostgreSQL: localhost:5432

## Troubleshooting

### Port Already in Use
```bash
# Stop conflicting services
docker-compose down
netstat -ano | findstr :8080
taskkill /PID <process_id> /F
```

### Database Not Ready
```bash
# Wait for health check
docker-compose logs postgres
```

### Rebuild Specific Service
```bash
docker-compose up -d --build backend
```

### Clean Everything
```bash
docker-compose down -v
docker system prune -a
```

## Production Deployment

```bash
# Build for production
docker-compose -f docker-compose.prod.yml up -d
```
