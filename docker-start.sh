#!/bin/bash

# Task Manager - Docker Quick Start Script

echo "🚀 Task Manager Docker Quick Start"
echo "=================================="

# Function to show usage
show_usage() {
    echo "Usage: $0 [COMMAND] [OPTIONS]"
    echo ""
    echo "Commands:"
    echo "  build         Build the Docker image"
    echo "  run           Run with Docker commands"
    echo "  compose       Run with docker-compose"
    echo "  stop          Stop running containers"
    echo "  logs          Show application logs"
    echo "  clean         Remove containers and images"
    echo "  help          Show this help message"
    echo ""
    echo "Examples:"
    echo "  $0 build              # Build the image"
    echo "  $0 run                # Run with docker"
    echo "  $0 compose            # Run with docker-compose"
    echo "  $0 logs               # Show logs"
    echo "  $0 stop               # Stop containers"
    echo ""
}

# Build the image
build_image() {
    echo "🔨 Building Task Manager Docker image..."
    docker build -t taskmanager:latest .
    if [ $? -eq 0 ]; then
        echo "✅ Build successful!"
        echo "📦 Image: taskmanager:latest"
    else
        echo "❌ Build failed!"
        exit 1
    fi
}

# Run with Docker
run_docker() {
    echo "🐳 Starting Task Manager with Docker..."
    docker run -d \
        --name task-manager \
        -p 8081:8081 \
        -v "$(pwd)/logs:/app/logs" \
        taskmanager:latest
    
    if [ $? -eq 0 ]; then
        echo "✅ Container started successfully!"
        echo "🌐 Application: http://localhost:8081"
        echo "🩺 Health Check: http://localhost:8081/actuator/health"
        echo ""
        echo "To view logs: $0 logs"
        echo "To stop: $0 stop"
    else
        echo "❌ Failed to start container!"
        exit 1
    fi
}

# Run with docker-compose
run_compose() {
    echo "🎼 Starting Task Manager with Docker Compose..."
    docker-compose up -d
    
    if [ $? -eq 0 ]; then
        echo "✅ Services started successfully!"
        echo "🌐 Application: http://localhost:8081"
        echo "🩺 Health Check: http://localhost:8081/actuator/health"
        echo ""
        echo "To view logs: docker-compose logs -f"
        echo "To stop: docker-compose down"
    else
        echo "❌ Failed to start services!"
        exit 1
    fi
}

# Show logs
show_logs() {
    if docker ps --format '{{.Names}}' | grep -q "task-manager"; then
        echo "📋 Task Manager Docker logs:"
        docker logs -f task-manager
    elif docker ps --format '{{.Names}}' | grep -q "task-manager-app"; then
        echo "📋 Task Manager Compose logs:"
        docker-compose logs -f taskmanager
    else
        echo "❌ No running Task Manager containers found!"
        exit 1
    fi
}

# Stop containers
stop_containers() {
    echo "🛑 Stopping Task Manager containers..."
    
    # Stop docker run container
    if docker ps --format '{{.Names}}' | grep -q "task-manager"; then
        docker stop task-manager
        docker rm task-manager
        echo "✅ Docker container stopped and removed"
    fi
    
    # Stop docker-compose services
    if docker ps --format '{{.Names}}' | grep -q "task-manager-app"; then
        docker-compose down
        echo "✅ Docker Compose services stopped"
    fi
    
    if ! docker ps --format '{{.Names}}' | grep -q "task-manager"; then
        echo "ℹ️  No Task Manager containers were running"
    fi
}

# Clean up
clean_all() {
    echo "🧹 Cleaning up Task Manager Docker resources..."
    
    # Stop containers first
    stop_containers
    
    # Remove images
    if docker images --format '{{.Repository}}:{{.Tag}}' | grep -q "taskmanager:latest"; then
        docker rmi taskmanager:latest
        echo "✅ Task Manager image removed"
    fi
    
    # Clean up volumes
    docker volume prune -f
    echo "✅ Cleanup completed"
}

# Main script logic
case "${1:-help}" in
    "build")
        build_image
        ;;
    "run")
        build_image
        run_docker
        ;;
    "compose")
        build_image
        run_compose
        ;;
    "logs")
        show_logs
        ;;
    "stop")
        stop_containers
        ;;
    "clean")
        clean_all
        ;;
    "help"|*)
        show_usage
        ;;
esac
