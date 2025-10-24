# CRUDACTIVITY — Crudzaso TinyTasks

`TinyTasks` is a micro-application designed to practice the minimal structure of a full-stack project using **Spring Boot** for the backend and native **HTML + JS** for the frontend.

The challenge is to build a simple REST API with a layered architecture (controller, service, repository) that uses **in-memory data persistence** (no database). The system manages a basic "To-Do" list.

---

## 🛠️ Tech Stack

* **Backend:** Java 21, Spring Boot (Spring Web, Spring Validation)
* **Frontend:** HTML5, JavaScript (ES6+ Fetch API), Bootstrap 5
* **Testing:** JUnit 5
* **Build:** Apache Maven

---

## ✨ Features (User Stories)

* **HU-01:** List all registered tasks.
* **HU-02:** Create a new task (title must be at least 3 characters long).
* **HU-03:** Mark or unmark a task as completed.
* **HU-04:** Delete a task from the list.
* **HU-05:** Unit tests that validate the business logic (Service/Repository).

---

## 🔌 API Endpoints

All endpoints are prefixed with `http://localhost:8080/api/todos`.

### `GET /api/todos`

* **Description:** Returns the list of all tasks.
* **Response (200 OK):**
    ```json
    [
      {
        "id": 1,
        "title": "Learn Spring Boot",
        "done": false
      }
    ]
    ```

### `POST /api/todos`

* **Description:** Creates a new task.
* **Body (Request):**
    ```json
    {
      "title": "Learn DTOs"
    }
    ```
* **Response (201 Created):**
    ```json
    {
      "id": 2,
      "title": "Learn DTOs",
      "done": false
    }
    ```
* **Error Response (400 Bad Request):**
    ```json
    {
      "error": "Title must be at least 3 characters long"
    }
    ```

### `PUT /api/todos/{id}/toggle`

* **Description:** Toggles the `done` state (complete/incomplete) of a task.
* **Response (200 OK):**
    ```json
    {
      "id": 1,
      "title": "Learn Spring Boot",
      "done": true
    }
    ```
* **Error Response (404 Not Found):**
    ```json
    {
      "error": "Not found"
    }
    ```

### `DELETE /api/todos/{id}`

* **Description:** Deletes a task by its ID.
* **Response (204 No Content):** (No body is returned)
* **Error Response (404 Not Found):**
    ```json
    {
      "error": "Not found"
    }
    ```

---

## 📂 Project Structure
```
src
 ├─ main
 │   ├─ java
 │   │   └─ com.cpfire.tynitasks
 │   │       ├─ Controller
 │   │       │   ├─ Dto
 │   │       │   │   └─ CreateTodoRequest
 │   │       │   └─ TodoController
 │   │       ├─ Exception
 │   │       │   ├─ GlobalExceptionHandler
 │   │       │   └─ TodoNotFoundException
 │   │       ├─ Model
 │   │       │   └─ Todo
 │   │       ├─ Repository
 │   │       │   └─ TodoRepository
 │   │       ├─ Service
 │   │       │   └─ TodoService
 │   │       └─ TynitasksApplication
 │   └─ resources
 │       ├─ static
 │       │   ├─ js
 │       │   │   └─ app.js
 │       │   └─ index.html
 │       ├─ templates
 │       └─ application.properties
 └─ test
     └─ java
         └─ com.cpfire.tynitasks
             ├─ service
             │   └─ TodoServiceTest
             └─ TynitasksApplicationTests
```
---

## 🚀 How to Get Started

### Prerequisites

* Java 21 (JDK)
* Apache Maven 3.x+

### 1. Run the Backend (API)

1.  **Open**
    ```
    src/main/java/com/cpfire/tynitasks
    ```

2.  **Run**
    ```
    TinytasksApplication.java
    ```

3.  The API will be live and listening at `http://localhost:8080/api/todos`.

### 2. Run the Frontend (UI)

1.  Open your browser and enter `http://localhost:8080/index.html`.
4.  The application is ready! You can now start adding tasks.

---

## 🧪 Running Tests (JUnit)

To validate that all business logic works correctly:

1.  **Open**
    ```
    src/test/java/com/cpfire/tynitasks/service
    ```

2.  **Run**
    ```
    TodoServiceTest.java
    ```
3.  **All tests defined should pass successfully.**