@echo off
REM Task Manager - Docker Quick Start Script (Windows)

echo 🚀 Task Manager Docker Quick Start
echo ==================================

if "%1"=="" goto show_usage
if "%1"=="help" goto show_usage
if "%1"=="build" goto build_image
if "%1"=="run" goto run_docker
if "%1"=="compose" goto run_compose
if "%1"=="logs" goto show_logs
if "%1"=="stop" goto stop_containers
if "%1"=="clean" goto clean_all
goto show_usage

:show_usage
echo Usage: %0 [COMMAND]
echo.
echo Commands:
echo   build         Build the Docker image
echo   run           Run with Docker commands
echo   compose       Run with docker-compose
echo   stop          Stop running containers
echo   logs          Show application logs
echo   clean         Remove containers and images
echo   help          Show this help message
echo.
echo Examples:
echo   %0 build              # Build the image
echo   %0 run                # Run with docker
echo   %0 compose            # Run with docker-compose
echo   %0 logs               # Show logs
echo   %0 stop               # Stop containers
echo.
goto end

:build_image
echo 🔨 Building Task Manager Docker image...
docker build -t taskmanager:latest .
if %errorlevel%==0 (
    echo ✅ Build successful!
    echo 📦 Image: taskmanager:latest
) else (
    echo ❌ Build failed!
    exit /b 1
)
goto end

:run_docker
call :build_image
if %errorlevel% neq 0 goto end

echo 🐳 Starting Task Manager with Docker...
docker run -d --name task-manager -p 8081:8081 -v "%cd%/logs:/app/logs" taskmanager:latest

if %errorlevel%==0 (
    echo ✅ Container started successfully!
    echo 🌐 Application: http://localhost:8081
    echo 🩺 Health Check: http://localhost:8081/actuator/health
    echo.
    echo To view logs: %0 logs
    echo To stop: %0 stop
) else (
    echo ❌ Failed to start container!
    exit /b 1
)
goto end

:run_compose
call :build_image
if %errorlevel% neq 0 goto end

echo 🎼 Starting Task Manager with Docker Compose...
docker-compose up -d

if %errorlevel%==0 (
    echo ✅ Services started successfully!
    echo 🌐 Application: http://localhost:8081
    echo 🩺 Health Check: http://localhost:8081/actuator/health
    echo.
    echo To view logs: docker-compose logs -f
    echo To stop: docker-compose down
) else (
    echo ❌ Failed to start services!
    exit /b 1
)
goto end

:show_logs
docker ps --format "{{.Names}}" | findstr "task-manager" >nul
if %errorlevel%==0 (
    echo 📋 Task Manager logs:
    docker logs -f task-manager
) else (
    docker ps --format "{{.Names}}" | findstr "task-manager-app" >nul
    if %errorlevel%==0 (
        echo 📋 Task Manager Compose logs:
        docker-compose logs -f taskmanager
    ) else (
        echo ❌ No running Task Manager containers found!
        exit /b 1
    )
)
goto end

:stop_containers
echo 🛑 Stopping Task Manager containers...

docker ps --format "{{.Names}}" | findstr "task-manager" >nul
if %errorlevel%==0 (
    docker stop task-manager
    docker rm task-manager
    echo ✅ Docker container stopped and removed
)

docker ps --format "{{.Names}}" | findstr "task-manager-app" >nul
if %errorlevel%==0 (
    docker-compose down
    echo ✅ Docker Compose services stopped
)
goto end

:clean_all
echo 🧹 Cleaning up Task Manager Docker resources...

call :stop_containers

docker images --format "{{.Repository}}:{{.Tag}}" | findstr "taskmanager:latest" >nul
if %errorlevel%==0 (
    docker rmi taskmanager:latest
    echo ✅ Task Manager image removed
)

docker volume prune -f
echo ✅ Cleanup completed
goto end

:end
