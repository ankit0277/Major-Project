@echo off
echo ========================================
echo  Starting Education Platform
echo ========================================
echo.

echo Checking Docker...
docker --version >nul 2>&1
if errorlevel 1 (
    echo ERROR: Docker is not installed or not running
    echo Please install Docker Desktop and try again
    pause
    exit /b 1
)

echo Starting all services with Docker Compose...
docker-compose up -d

echo.
echo ========================================
echo  Services Starting...
echo ========================================
echo.
echo Waiting for services to be ready...
timeout /t 10 /nobreak >nul

echo.
echo ========================================
echo  Platform Ready!
echo ========================================
echo.
echo Frontend:  http://localhost:3000
echo Backend:   http://localhost:8080
echo AI Service: http://localhost:5000
echo.
echo To view logs: docker-compose logs -f
echo To stop: docker-compose down
echo.
pause
