# Task Manager - Google Tasks Style

A modern task management application built with Spring Boot 3.5.4, Java 21, and Gradle, featuring a Google Tasks-inspired user interface.

## Features

- 📱 **Google Tasks-like UI** with clean, modern design
- ✅ **Task Management**: Create, edit, delete, and organize tasks
- 🌟 **Star Tasks**: Mark important tasks for quick access
- 📅 **Due Dates**: Set and track task deadlines
- 🚩 **Priority Levels**: Low, Medium, High priority tasks
- 📊 **Status Tracking**: Pending, In Progress, Completed, Cancelled
- 🔍 **Search**: Find tasks by title or description
- 🚨 **Smart Flagging**: Automatic detection of overdue and long-pending tasks
- 📈 **Dashboard Analytics**: Task statistics and completion rates

## Technology Stack

- **Java 21**
- **Spring Boot 3.5.4**
- **Gradle 8.5** (Build Tool)
- **H2 Database** (In-memory)
- **Thymeleaf** (Template Engine)
- **Bootstrap 5.3.3** (UI Framework)
- **Font Awesome 6.5.1** (Icons)
- **JPA/Hibernate** (Data Persistence)

## Quick Start

### Prerequisites
- Java 21 or higher
- Gradle 8.5 or higher

### Running the Application

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd prtracker
   ```

2. **Run with Gradle**
   ```bash
   ./gradlew bootRun
   ```
   Or on Windows:
   ```cmd
   gradlew.bat bootRun
   ```

3. **Access the application**
   - Main Application: http://localhost:8080
   - H2 Database Console: http://localhost:8080/h2-console
     - JDBC URL: `jdbc:h2:mem:taskdb`
     - Username: `sa`
     - Password: (leave empty)

### Building the Application

```bash
# Build the application
./gradlew build

# Clean build artifacts
./gradlew clean

# Run tests
./gradlew test
```

## Usage

### Task Management
- **Create Tasks**: Use the quick-add form at the top of the dashboard
- **Edit Tasks**: Click the edit button on any task card
- **Complete Tasks**: Click the circle/checkmark button
- **Star Tasks**: Click the star icon to mark important tasks
- **Delete Tasks**: Use the delete button in edit mode or task actions

### Filtering and Search
- **Sidebar Filters**: All, Pending, Completed, Starred, Overdue, etc.
- **Time-based Filters**: Due Today, Due This Week
- **Priority Filters**: High Priority tasks
- **Smart Filters**: Long Pending tasks (pending >3 days)
- **Search**: Use the search box to find tasks by title or description

### Smart Features
- **Overdue Detection**: Tasks past their due date are automatically flagged
- **Long Pending Alert**: Tasks pending for more than 3 days are highlighted
- **Priority Visualization**: Color-coded priority indicators
- **Status Tracking**: Visual status badges and progress indicators

## Project Structure

```
src/
├── main/
│   ├── java/com/prtracker/
│   │   ├── TaskManagerApplication.java
│   │   ├── config/
│   │   │   └── DataLoader.java
│   │   ├── controller/
│   │   │   └── TaskController.java
│   │   ├── model/
│   │   │   └── Task.java
│   │   ├── repository/
│   │   │   └── TaskRepository.java
│   │   └── service/
│   │       └── TaskService.java
│   └── resources/
│       ├── application.properties
│       └── templates/
│           ├── dashboard.html
│           └── edit-task.html
└── test/
```

## Configuration

The application uses H2 in-memory database by default. Configuration can be modified in `src/main/resources/application.properties`.

### Default Configuration:
- **Server Port**: 8080
- **Database**: H2 (in-memory)
- **H2 Console**: Enabled at `/h2-console`
- **Thymeleaf**: Template caching disabled for development

## Sample Data

The application comes pre-loaded with sample tasks demonstrating:
- Different priority levels and statuses
- Overdue tasks for testing flagging system
- Long pending tasks
- Completed tasks for statistics

## Development

### IDE Setup
- Import as Gradle project
- Ensure Java 21 is configured
- Run `TaskManagerApplication.java` main method

### Hot Reload
The application includes Spring Boot DevTools for automatic restart during development.

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Test thoroughly
5. Submit a pull request

## License

This project is licensed under the MIT License.
