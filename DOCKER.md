# Task Manager - Docker Deployment Guide

## 📋 Overview
This guide explains how to run the Task Manager application using Docker.

## 🐳 Docker Files Included

### 1. **Dockerfile**
- Multi-stage build for optimized image size
- Uses Gradle 8.6 with OpenJDK 21
- Security: Runs as non-root user
- Includes health checks
- Optimized for containerized environments

### 2. **docker-compose.yml**
- Complete orchestration setup
- Health checks and restart policies
- Network configuration
- Optional PostgreSQL database setup (commented)

### 3. **.dockerignore**
- Optimized build context
- Excludes unnecessary files

## 🚀 Quick Start

### Option 1: Using Docker Compose (Recommended)
```bash
# Build and run the application
docker-compose up --build

# Run in detached mode
docker-compose up --build -d

# View logs
docker-compose logs -f

# Stop the application
docker-compose down
```

### Option 2: Using Docker Commands
```bash
# Build the image
docker build -t taskmanager:latest .

# Run the container
docker run -d \
  --name task-manager \
  -p 8081:8081 \
  taskmanager:latest

# View logs
docker logs -f task-manager

# Stop and remove
docker stop task-manager
docker rm task-manager
```

## 🔧 Configuration

### Environment Variables
You can override application settings using environment variables:

```bash
# Example with custom configuration
docker run -d \
  --name task-manager \
  -p 8081:8081 \
  -e SPRING_PROFILES_ACTIVE=production \
  -e SERVER_PORT=8081 \
  -e LOGGING_LEVEL_COM_PRTRACKER=INFO \
  taskmanager:latest
```

### Available Environment Variables
- `SPRING_PROFILES_ACTIVE` - Spring profile (default: docker)
- `SERVER_PORT` - Application port (default: 8081)
- `SPRING_DATASOURCE_URL` - Database URL
- `SPRING_DATASOURCE_USERNAME` - Database username
- `SPRING_DATASOURCE_PASSWORD` - Database password
- `LOGGING_LEVEL_COM_PRTRACKER` - Application logging level

## 🏥 Health Checks

The application includes health check endpoints:
- Health Check: `http://localhost:8081/actuator/health`
- Application Info: `http://localhost:8081/actuator/info`

## 🗄️ Database Options

### Option 1: H2 In-Memory (Default)
- Perfect for development and testing
- Data is lost when container stops
- No additional setup required

### Option 2: PostgreSQL (Production)
Uncomment the PostgreSQL service in `docker-compose.yml` and update environment variables:

```yaml
environment:
  - SPRING_DATASOURCE_URL=jdbc:postgresql://taskmanager-db:5432/taskmanager
  - SPRING_DATASOURCE_USERNAME=taskuser
  - SPRING_DATASOURCE_PASSWORD=taskpass
  - SPRING_JPA_DATABASE_PLATFORM=org.hibernate.dialect.PostgreSQLDialect
```

## 📊 Monitoring

### View Application Logs
```bash
# Docker Compose
docker-compose logs -f taskmanager

# Docker
docker logs -f task-manager
```

### Container Stats
```bash
docker stats task-manager
```

### Health Check Status
```bash
# Check health endpoint
curl http://localhost:8081/actuator/health

# Check if container is healthy
docker inspect --format='{{.State.Health.Status}}' task-manager
```

## 🔧 Troubleshooting

### Common Issues

1. **Port Already in Use**
   ```bash
   # Check what's using port 8081
   netstat -tulpn | grep 8081
   
   # Use different port
   docker run -p 8082:8081 taskmanager:latest
   ```

2. **Container Won't Start**
   ```bash
   # Check logs
   docker logs task-manager
   
   # Check container status
   docker ps -a
   ```

3. **Health Check Failing**
   ```bash
   # Check health endpoint manually
   curl http://localhost:8081/actuator/health
   
   # Increase health check timeout in docker-compose.yml
   ```

## 🏗️ Development

### Building for Development
```bash
# Build with development profile
docker build --build-arg SPRING_PROFILES_ACTIVE=dev -t taskmanager:dev .

# Run with volume mounting for development
docker run -d \
  --name task-manager-dev \
  -p 8081:8081 \
  -v $(pwd)/logs:/app/logs \
  taskmanager:dev
```

### Rebuilding After Changes
```bash
# Rebuild and restart
docker-compose down
docker-compose up --build
```

## 📦 Production Deployment

### Best Practices
1. Use specific image tags (not `latest`)
2. Set resource limits
3. Use external database (PostgreSQL)
4. Configure proper logging
5. Set up monitoring and alerting
6. Use secrets management for sensitive data

### Example Production docker-compose.yml
```yaml
version: '3.8'
services:
  taskmanager:
    image: taskmanager:1.0.0
    restart: always
    environment:
      - SPRING_PROFILES_ACTIVE=production
    deploy:
      resources:
        limits:
          memory: 512M
          cpus: '0.5'
    networks:
      - taskmanager-network
```

## 🔗 Access Points

After running the application:
- **Main Application**: http://localhost:8081
- **Health Check**: http://localhost:8081/actuator/health
- **H2 Console** (if enabled): http://localhost:8081/h2-console

## 📝 Notes

- The Dockerfile uses multi-stage builds to minimize image size
- Security: Application runs as non-root user
- Health checks are configured for container orchestration
- JVM is optimized for container environments
- Build artifacts are excluded via .dockerignore for faster builds
