# Task Tracker REST API (Spring Boot)

Simple task tracker implemented as a REST API using Spring Boot.  
Tasks are stored **in memory** (no database yet).

## Features

- Create tasks
- Get all tasks
- Filter tasks by status
- Update task description
- Delete tasks
- Change task status (`TODO`, `InProgress`, `DONE`)

Each task has:

- `id` – integer identifier  
- `description` – short text  
- `status` – `TODO`, `InProgress`, `DONE`  
- `createdAt` – creation time (`LocalDateTime`)  
- `updatedAt` – last update time (`LocalDateTime`)

## Technologies

- Java 17  
- Spring Boot 4 (Spring Web)  
- In‑memory storage (`List<Task>` in `TaskService`)

## How to run

From IntelliJ: run `TaskTrackerApplication`.  
Or with Maven:

```
mvn spring-boot:run
```

Server will start on: `http://localhost:8080`

## Endpoints

### 1. Create task

`POST /tasks`

Query params:

- `description` – required

Example:

```
curl -X POST "http://localhost:8080/tasks?description=Buy%20milk"
```

Response:

```
{
  "id": 1,
  "description": "Buy milk",
  "status": "TODO",
  "createdAt": "...",
  "updatedAt": "..."
}
```

---

### 2. Get all tasks

`GET /tasks`

```
curl "http://localhost:8080/tasks"
```

---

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

---

### 4. Update task description

`PUT /tasks/{id}`

Query params:

- `description` – new description (required)

Example:

```
curl -X PUT "http://localhost:8080/tasks/1?description=Buy%20milk%20and%20bread"
```

---

### 5. Delete task

`DELETE /tasks/{id}`

Example:

```
curl -X DELETE "http://localhost:8080/tasks/1"
```

---

### 6. Change task status

`PATCH /tasks/{id}/status`

Query params:

- `value` – new status: `todo`, `done`, `in-progress`/`in progress`

Examples:

```
curl -X PATCH "http://localhost:8080/tasks/1/status?value=done"
curl -X PATCH "http://localhost:8080/tasks/2/status?value=in-progress"
```

---

## Code structure

- `model/Task` – task entity  
- `model/StatusOfProgress` – enum (`TODO`, `InProgress`, `DONE`)  
- `service/TaskService` – in‑memory storage and business logic  
- `controller/TaskController` – REST endpoints under `/tasks`  
- `TaskTrackerApplication` – Spring Boot entry point

## Possible next steps

- Replace in‑memory storage with a database (H2/PostgreSQL)  
- Add validation and proper error responses (404/400)  
- Add tests for `TaskService` and `TaskController`  
- Document API with OpenAPI/Swagger
