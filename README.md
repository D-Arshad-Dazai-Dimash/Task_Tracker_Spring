```markdown
# Task Tracker REST API (Spring Boot)

Simple task tracker implemented as a REST API using Spring Boot.  
Tasks are stored in memory for now (no database).

## Features

- Create tasks (status `TODO` by default)
- Get all tasks
- Filter tasks by status (`todo`, `done`, `in-progress`)

Each task has:

- `id` – integer identifier
- `description` – short text
- `status` – `TODO`, `InProgress`, `DONE`
- `createdAt` – creation time (`LocalDateTime`)
- `updatedAt` – last update time (`LocalDateTime`)

## Technologies

- Java 17
- Spring Boot 4 (Spring Web)
- In‑memory storage (List<Task> in `TaskService`)

## Run

Build and run from IntelliJ or via Maven:

```
mvn spring-boot:run
```

Server starts on: `http://localhost:8080`

## Endpoints

### 1. Create task

`POST /tasks`

Query parameter:

- `description` – required

Example:

```
curl -X POST "http://localhost:8080/tasks?description=Buy%20milk"
```

Response (JSON):

```
{
  "id": 1,
  "description": "Buy milk",
  "status": "TODO",
  "createdAt": "2025-12-07T23:25:58.7094716",
  "updatedAt": "2025-12-07T23:25:58.7094716"
}
```

### 2. Get all tasks

`GET /tasks`

```
curl "http://localhost:8080/tasks"
```

Response:

```
[
  {
    "id": 1,
    "description": "Buy milk",
    "status": "TODO",
    "createdAt": "...",
    "updatedAt": "..."
  }
]
```

### 3. Get tasks by status

`GET /tasks?status=<value>`

Supported values (case-insensitive):

- `todo`
- `done`
- `in-progress` or `in progress`

Example:

```
curl "http://localhost:8080/tasks?status=todo"
```

Returns only tasks with status `TODO`.

## Code structure

- `model/Task` – task entity
- `model/StatusOfProgress` – enum with `TODO`, `InProgress`, `DONE`
- `service/TaskService` – in‑memory storage and business logic
- `controller/TaskController` – REST controller (`/tasks` endpoints)
- `TaskTrackerApplication` – Spring Boot entry point

## Future improvements

- Add update/delete endpoints
- Add endpoints to change status (`mark-done`, `mark-in-progress`)
- Persist data in a database (H2/PostgreSQL) instead of memory
- Add validation and error handling (e.g. `@ExceptionHandler`)
- Add tests for `TaskService` and `TaskController`
```
