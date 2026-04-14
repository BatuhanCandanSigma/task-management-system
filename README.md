# Task Management System

A complete task management system built with Java 17 and Apache Maven. This project demonstrates a multi-layered application architecture with task scheduling, user management, project tracking, and notification services.

## Features

- **Task Management**: Create, update, and track tasks with priority levels and deadlines
- **User Management**: Manage users with skills and workload capacity
- **Project Organization**: Group tasks into projects and track completion progress
- **Smart Scheduling**: Automatic task prioritization based on priority and due dates
- **Notifications**: Event-driven notification system for task assignments and updates
- **Reporting**: Generate comprehensive reports on tasks, users, and projects
- **Sample Data**: Auto-generated sample data for immediate demonstration

## Project Structure

```
task-manager/
├── src/
│   ├── main/
│   │   └── java/com/taskmanager/
│   │       ├── app/              # Main application entry point
│   │       ├── model/            # Domain models (Task, User, Project, etc.)
│   │       ├── repository/       # Data access layer
│   │       ├── service/          # Business logic layer
│   │       ├── notification/     # Notification services
│   │       └── util/             # Utility classes
│   └── test/
│       └── java/com/taskmanager/ # Unit tests
└── pom.xml                       # Maven configuration
```

## Requirements

- Java 17 or higher
- Apache Maven 3.6 or higher

## Building the Project

To compile the project:

```bash
mvn clean compile
```

To run tests:

```bash
mvn test
```

To build and package:

```bash
mvn clean install
```

## Running the Application

Execute the application using Maven:

```bash
mvn exec:java
```

The application will:
1. Initialize the system with sample users and tasks
2. Display system overview and statistics
3. Show user directory and workloads
4. Display tasks organized by status
5. Show prioritized task queue
6. Display project information and completion rates
7. Simulate task workflow (start, complete, block tasks)
8. Show generated notifications
9. Display comprehensive reports

## Key Classes

### Model Layer
- **Task**: Represents a task with priority, status, assignee, and due date
- **User**: Represents a user with skills and task capacity
- **Project**: Groups related tasks together
- **Priority**: Enum for task priorities (LOW, MEDIUM, HIGH, CRITICAL)
- **Status**: Enum for task states (PENDING, IN_PROGRESS, BLOCKED, COMPLETED, CANCELLED)

### Service Layer
- **TaskService**: Core task management operations
- **UserService**: User management and skill tracking
- **ProjectService**: Project organization and tracking
- **TaskScheduler**: Intelligent task prioritization and workload balancing
- **ReportingService**: Generate statistics and reports

### Repository Layer
- **TaskRepository**: Task data access with filtering capabilities
- **UserRepository**: User data access
- **ProjectRepository**: Project data access

## Sample Output

The application demonstrates:
- 25+ auto-generated tasks
- 5 users with different skills
- 2 projects with task assignments
- Real-time notifications
- Priority-based task scheduling
- Workload analysis per user
- Project completion tracking

## Testing

The project includes JUnit 5 tests covering:
- Task repository operations
- Task lifecycle and state transitions
- Task scheduling and prioritization

Run tests with:
```bash
mvn test
```

## Design Principles

- **Separation of Concerns**: Clear separation between model, repository, and service layers
- **Single Responsibility**: Each class has a focused purpose
- **Encapsulation**: Proper use of access modifiers and immutability where appropriate
- **Clean Code**: Self-explanatory naming and minimal comments
- **Testability**: Services use dependency injection for easy testing

## Technologies Used

- Java 17 (Records, Text Blocks, Enhanced Switch)
- Maven 3.x for build management
- JUnit 5 for testing
- No heavyweight frameworks (Spring, etc.)

## Future Enhancements

Potential improvements could include:
- Persistent storage (database integration)
- RESTful API layer
- Authentication and authorization
- Task dependencies and subtasks
- Email notifications
- Web UI or CLI interface
- Task history and audit logging

## License

This is a demonstration project for educational purposes.
