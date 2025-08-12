# 📋 Task Manager - Modern Task Management Application

[![Java](https://img.shields.io/badge/Java-21-orange.svg)](https://openjdk.org/projects/jdk/21/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.4-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![Docker](https://img.shields.io/badge/Docker-Ready-blue.svg)](https://www.docker.com/)
[![License](https://img.shields.io/badge/License-MIT-green.svg)](LICENSE)

A beautiful, modern task management application inspired by Google Tasks, built with Spring Boot 3.5.4, Java 21, and featuring a sleek, responsive UI with glassmorphism design elements.

![Task Manager Screenshot](https://via.placeholder.com/800x400/6366f1/ffffff?text=Task+Manager+Dashboard)

## ✨ Features

### 🎨 **Modern UI/UX**
- **Google Tasks-inspired Design** with clean, intuitive interface
- **Glassmorphism Effects** with beautiful gradients and transparency
- **Responsive Layout** that works on desktop, tablet, and mobile
- **Dark/Light Theme** with smooth transitions
- **Icon-based Navigation** with Font Awesome 6.5.1 icons
- **Prominent Priority Colors** with enhanced visual indicators

### 📝 **Task Management**
- ✅ **Create, Edit, Delete** tasks with ease
- 🌟 **Star Important Tasks** for quick access
- 📅 **Due Date Management** with overdue detection
- 🚩 **Priority Levels**: Low (Green), Medium (Orange), High (Red)
- 📊 **Status Tracking**: Pending, In Progress, Completed, Cancelled
- ⏱️ **Time Estimation** with hours tracking
- � **Assignee Management** with auto-suggestions

### �🔍 **Smart Filtering & Search**
- **Advanced Search** by title, description, or assignee
- **Sidebar Filters**: All, Pending, Completed, Starred, Overdue
- **Time-based Filters**: Due Today, Due This Week
- **Priority Filters**: High Priority tasks
- **Smart Detection**: Long Pending tasks (>3 days)
- **Assignee-based Filtering** with dynamic lists

### 📊 **Analytics & Insights**
- **Real-time Statistics** with completion rates
- **Visual Progress Indicators** on task cards
- **Overdue Task Alerts** with day counters
- **Performance Metrics** in dashboard cards
- **Task Distribution** by status and priority

### 🐳 **Docker Support**
- **Multi-stage Dockerfile** for optimized builds
- **Docker Compose** for easy orchestration
- **Health Checks** with Spring Boot Actuator
- **Production-ready** container configuration
- **Quick Start Scripts** for Windows and Linux

## 🚀 Quick Start

### Option 1: Docker (Recommended)

```bash
# Using the quick start script (Windows)
docker-start.bat run

# Using the quick start script (Linux/Mac)
./docker-start.sh run

# Or manually with Docker
docker build -t taskmanager:latest .
docker run -d --name task-manager -p 8081:8081 taskmanager:latest

# Or with Docker Compose
docker-compose up -d
```

### Option 2: Local Development

#### Prerequisites
- ☕ **Java 21** or higher
- 🔧 **Gradle 8.6** or higher
- 🐳 **Docker** (optional)

#### Setup & Run

1. **Clone the repository**
   ```bash
   git clone https://github.com/ramdas-bhagat/tasksapp.git
   cd tasksapp
   ```

2. **Run with Gradle Wrapper**
   ```bash
   # Linux/Mac
   ./gradlew bootRun
   
   # Windows
   .\gradlew.bat bootRun
   ```

3. **Access the application**
   - 🌐 **Main Application**: http://localhost:8081
   - 🩺 **Health Check**: http://localhost:8081/actuator/health
   - 🗄️ **H2 Console**: http://localhost:8081/h2-console
     - JDBC URL: `jdbc:h2:mem:taskdb`
     - Username: `sa`
     - Password: (leave empty)

## 🛠️ Technology Stack

### Backend
- **Java 21** - Latest LTS version with performance improvements
- **Spring Boot 3.5.4** - Enterprise-grade framework
- **Spring Data JPA** - Data persistence layer
- **H2 Database** - In-memory database for development
- **Spring Boot Actuator** - Health monitoring and metrics
- **Gradle 8.6** - Build automation tool

### Frontend
- **Thymeleaf** - Server-side template engine
- **Bootstrap 5.3.3** - Responsive CSS framework
- **Font Awesome 6.5.1** - Beautiful icon library
- **jQuery 3.7.1** - JavaScript library for interactions
- **Custom CSS** - Modern glassmorphism design

### DevOps & Deployment
- **Docker** - Containerization platform
- **Docker Compose** - Multi-container orchestration
- **Spring Boot DevTools** - Development hot reload
- **Multi-stage Builds** - Optimized Docker images

## 📱 User Interface

### 🎨 Modern Design Elements
- **Glassmorphism** with frosted glass effects
- **Gradient Backgrounds** for visual depth
- **Smooth Animations** and hover effects
- **Color-coded Priorities** with enhanced visibility
- **Responsive Grid Layout** for all screen sizes
- **Icon-only Search** with streamlined interface

### 🖱️ User Experience
- **One-click Task Creation** with smart form
- **Drag-and-drop** interface (coming soon)
- **Keyboard Shortcuts** for power users
- **Auto-save** functionality
- **Instant Search** with real-time filtering
- **Mobile-optimized** touch interactions

## 🐳 Docker Deployment

### Files Included
- `Dockerfile` - Multi-stage production build
- `docker-compose.yml` - Complete orchestration
- `.dockerignore` - Optimized build context
- `docker-start.sh` - Linux/Mac quick start script
- `docker-start.bat` - Windows quick start script
- `DOCKER.md` - Comprehensive deployment guide

### Quick Commands
```bash
# Build and run
docker-start.bat run

# View logs
docker-start.bat logs

# Stop containers
docker-start.bat stop

# Clean up everything
docker-start.bat clean
```

### Production Deployment
See [DOCKER.md](DOCKER.md) for detailed production deployment instructions.

## 📋 Usage Guide

### Creating Tasks
1. Use the **modern task form** at the top of the dashboard
2. Fill in title (required), priority, assignee, due date, and description
3. Click **"Create Task"** to add to your list

### Managing Tasks
- **✅ Complete**: Click the circular check button
- **⭐ Star**: Click the star icon for important tasks
- **✏️ Edit**: Click the edit button to modify
- **🗑️ Delete**: Use the delete button in actions
- **▶️ Start**: Mark pending tasks as "In Progress"

### Filtering & Search
- **Sidebar Navigation**: Quick access to filtered views
- **Search Box**: Find tasks by title, description, or assignee
- **Assignee Filter**: Filter by specific team members
- **Smart Filters**: Overdue, Long Pending, High Priority

### Visual Indicators
- **Priority Colors**: Red (High), Orange (Medium), Green (Low)
- **Status Badges**: Color-coded status indicators
- **Progress Bars**: Visual completion tracking
- **Overdue Alerts**: Red highlighting for overdue tasks

## 🏗️ Project Structure

```
tasksapp/
├── 📁 src/main/java/com/prtracker/
│   ├── 🚀 TaskManagerApplication.java
│   ├── 📁 config/
│   │   └── 📄 DataLoader.java
│   ├── 📁 controller/
│   │   └── 🎮 TaskController.java
│   ├── 📁 model/
│   │   └── 📊 Task.java
│   ├── 📁 repository/
│   │   └── 🗄️ TaskRepository.java
│   └── 📁 service/
│       └── ⚙️ TaskService.java
├── 📁 src/main/resources/
│   ├── ⚙️ application.properties
│   ├── 📁 static/
│   │   ├── 🎨 css/app.css
│   │   └── 💫 js/app.js
│   └── 📁 templates/
│       ├── 🏠 dashboard.html
│       └── ✏️ edit-task.html
├── 🐳 Docker Files
│   ├── 📦 Dockerfile
│   ├── 🎼 docker-compose.yml
│   ├── 🚫 .dockerignore
│   ├── 🚀 docker-start.sh
│   ├── 🚀 docker-start.bat
│   └── 📚 DOCKER.md
├── 🔧 build.gradle
├── ⚙️ settings.gradle
└── 📖 README.md
```

## ⚙️ Configuration

### Application Properties
Located in `src/main/resources/application.properties`:

```properties
# Server Configuration
server.port=8081

# Database Configuration (H2 In-Memory)
spring.datasource.url=jdbc:h2:mem:taskdb
spring.datasource.username=sa
spring.datasource.password=

# JPA Configuration
spring.jpa.hibernate.ddl-auto=create-drop
spring.jpa.show-sql=false

# Thymeleaf Configuration
spring.thymeleaf.cache=false

# Actuator for Health Checks
management.endpoints.web.exposure.include=health,info
```

### Environment Variables
For Docker deployment, you can override settings:

```bash
SPRING_PROFILES_ACTIVE=production
SERVER_PORT=8081
SPRING_DATASOURCE_URL=jdbc:postgresql://db:5432/taskmanager
LOGGING_LEVEL_COM_PRTRACKER=INFO
```

## 🧪 Development

### Setting Up Development Environment

1. **IDE Setup** (IntelliJ IDEA / VS Code)
   ```bash
   # Import as Gradle project
   # Ensure Java 21 is configured
   # Install required plugins
   ```

2. **Run in Development Mode**
   ```bash
   ./gradlew bootRun --args='--spring.profiles.active=dev'
   ```

3. **Hot Reload**
   - Spring Boot DevTools enabled for automatic restart
   - Thymeleaf cache disabled for template changes
   - CSS/JS changes reflected immediately

### Building & Testing

```bash
# Clean build
./gradlew clean build

# Run tests
./gradlew test

# Generate JAR
./gradlew bootJar

# Run with profile
./gradlew bootRun --args='--spring.profiles.active=prod'
```

### Code Quality
- **Spring Boot Best Practices** followed
- **RESTful API** design patterns
- **Responsive Design** principles
- **Security** considerations implemented
- **Performance** optimizations applied

## 📊 Sample Data

The application comes with pre-loaded sample data including:
- ✅ **Completed Tasks** for testing statistics
- ⏳ **Pending Tasks** with various priorities
- 🚨 **Overdue Tasks** for alert testing
- 🔄 **In-Progress Tasks** for workflow testing
- 🌟 **Starred Tasks** for favorites functionality

## 🤝 Contributing

We welcome contributions! Please follow these steps:

1. **Fork** the repository
2. **Create** a feature branch (`git checkout -b feature/amazing-feature`)
3. **Commit** your changes (`git commit -m 'Add amazing feature'`)
4. **Push** to the branch (`git push origin feature/amazing-feature`)
5. **Open** a Pull Request

### Development Guidelines
- Follow **Java coding standards**
- Write **unit tests** for new features
- Update **documentation** as needed
- Ensure **responsive design** compatibility
- Test **Docker builds** before submitting

## 📄 License

This project is licensed under the **MIT License** - see the [LICENSE](LICENSE) file for details.

## 🆘 Support & Troubleshooting

### Common Issues

1. **Port 8081 already in use**
   ```bash
   # Check what's using the port
   netstat -tulpn | grep 8081
   # Or run on different port
   ./gradlew bootRun --args='--server.port=8082'
   ```

2. **Docker build fails**
   ```bash
   # Clean Docker cache
   docker system prune -f
   # Rebuild without cache
   docker build --no-cache -t taskmanager:latest .
   ```

3. **Database connection issues**
   - Check H2 console at http://localhost:8081/h2-console
   - Verify JDBC URL: `jdbc:h2:mem:taskdb`

### Getting Help
- 📖 Check [DOCKER.md](DOCKER.md) for deployment issues
- 🐛 Open an issue on GitHub
- 💬 Start a discussion for questions

## 🙏 Acknowledgments

- **Spring Boot Team** for the amazing framework
- **Bootstrap Team** for the responsive CSS framework
- **Font Awesome** for the beautiful icons
- **H2 Database** for the lightweight database solution
- **Docker** for containerization platform

---

<div align="center">

**Made with ❤️ by [Ramdas Bhagat](https://github.com/ramdas-bhagat)**

⭐ **Star this repository if you found it helpful!** ⭐

</div>
