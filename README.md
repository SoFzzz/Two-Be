# Corporate Document Approval Workflow Engine

A Java-based Document Approval Workflow Engine that demonstrates the application of the **State Design Pattern** in a Domain-Driven Design (DDD) architecture. The project uses Javalin for the lightweight web server, Thymeleaf for server-side rendering, and HTMX for dynamic frontend interactions without the complexity of a Single Page Application (SPA).

## Features

- **State Pattern Implementation**: Strict document lifecycle management (`Draft` -> `PendingApproval` -> `Approved` / `Rejected`).
- **Clean Architecture**: Clear separation of Domain, Application, Infrastructure, and Web layers.
- **Dynamic UI with HTMX**: Real-time component updates (Server-Side Rendering fragments) without full page reloads.
- **Corporate Dashboard**: Visual statistics, recent activity timeline, and rich document metadata (dates, author, history).

## Tech Stack

- **Backend**: Java 17+, Javalin, Gradle
- **Frontend**: HTML5, Vanilla CSS, Thymeleaf, HTMX
- **Design Pattern**: State Pattern (Gang of Four)

## Project Structure

```text
workflow-engine/
├── build.gradle
├── src/main/java/com/company/workflow/
│   ├── domain/           # Core business logic and State Pattern classes
│   ├── application/      # Orchestrators and Use Cases
│   ├── infrastructure/   # Repositories (In-Memory)
│   └── web/              # Javalin Controllers and Web setup
└── src/main/resources/
    ├── static/css/       # Vanilla CSS styling
    └── templates/        # Thymeleaf HTML and Fragments
```

## How to Run

1. Ensure you have **Java 17+** installed.
2. Clone this repository.
3. Open your terminal and navigate to the `workflow-engine` directory.
4. Run the application using your Gradle installation:
   ```powershell
   C:\Gradle\gradle-9.4.1\bin\gradle.bat run
   ```
   *(Note: If `gradle` is added to your environment variables, you can simply use `gradle run`)*

5. Open your browser and navigate to [http://localhost:8080](http://localhost:8080).

## Workflow Rules

- **Draft**: The initial state. Can only be *Submitted for Approval*.
- **Pending Approval**: The document is under review. Can be *Approved* or *Rejected*.
- **Approved / Rejected**: Terminal states. No further actions can be taken.
