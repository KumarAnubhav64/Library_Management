# Architecture

This project uses the Model-View-Controller (MVC) pattern:
- **Model**: Java classes for User, Project, Role
- **View**: JavaFX FXML files (login, dashboard, project)
- **Controller**: JavaFX controllers for each view
- **Database**: SQLite, managed via DatabaseManager

## Packages
- `upms.model`: Data models
- `upms.controller`: UI logic
- `upms.db`: Database connection
- `upms.view`: FXML UI files

## Flow
1. User logs in (LoginController)
2. Dashboard loads based on role
3. Project management via ProjectController
