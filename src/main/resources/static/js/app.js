document.addEventListener("DOMContentLoaded", () => {

    const API_URL = "http://localhost:8080/api/todos";

    const todoList = document.getElementById("todo-list");
    const todoForm = document.getElementById("add-todo-form");
    const todoTitleInput = document.getElementById("todo-title");
    const errorMessageDiv = document.getElementById("error-message");

    const fetchTodos = async () => {
        try {
            const response = await fetch(API_URL);
            if (!response.ok) throw new Error("Failed to fetch todos");

            const todos = await response.json();
            renderTodos(todos);
        } catch (error) {
            showError("Error loading tasks. Is the backend running?");
        }
    };

    const addTodo = async (title) => {
        try {
            const response = await fetch(API_URL, {
                method: "POST",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify({ title: title })
            });

            if (response.status === 400) {
                const errorData = await response.json();
                throw new Error(errorData.error);
            }
            if (!response.ok) {
                throw new Error("Failed to create todo");
            }

            todoTitleInput.value = "";
            hideError();
            fetchTodos();
        } catch (error) {
            showError(error.message);
        }
    };

    const toggleTodo = async (id) => {
        try {
            const response = await fetch(`${API_URL}/${id}/toggle`, {
                method: "PUT"
            });

            if (response.status === 404) throw new Error("Task not found");
            if (!response.ok) throw new Error("Failed to update task");

            fetchTodos();
        } catch (error) {
            showError(error.message);
        }
    };

    const deleteTodo = async (id) => {
        try {
            const response = await fetch(`${API_URL}/${id}`, {
                method: "DELETE"
            });

            if (response.status === 404) throw new Error("Task not found");
            if (response.status !== 204) throw new Error("Failed to delete task");

            fetchTodos();
        } catch (error) {
            showError(error.message);
        }
    };

    const renderTodos = (todos) => {
        todoList.innerHTML = "";
        if (todos.length === 0) {
            todoList.innerHTML = '<li class="list-group-item text-center text-muted">No tasks yet!</li>';
            return;
        }

        todos.forEach(todo => {
            const li = document.createElement("li");
            li.className = "list-group-item d-flex justify-content-between align-items-center";

            const titleSpan = document.createElement("span");
            titleSpan.textContent = todo.title;
            if (todo.done) {
                titleSpan.className = "todo-done";
            }
            li.appendChild(titleSpan);

            const buttonsDiv = document.createElement("div");

            const toggleButton = document.createElement("button");
            toggleButton.textContent = todo.done ? "Undo" : "Done";
            toggleButton.className = `btn btn-sm ${todo.done ? 'btn-warning' : 'btn-success'} me-2`;
            toggleButton.dataset.id = todo.id;
            toggleButton.addEventListener("click", () => toggleTodo(todo.id));

            const deleteButton = document.createElement("button");
            deleteButton.textContent = "Delete";
            deleteButton.className = "btn btn-sm btn-danger";
            deleteButton.dataset.id = todo.id;
            deleteButton.addEventListener("click", () => deleteTodo(todo.id));

            buttonsDiv.appendChild(toggleButton);
            buttonsDiv.appendChild(deleteButton);
            li.appendChild(buttonsDiv);

            todoList.appendChild(li);
        });
    };

    const showError = (message) => {
        errorMessageDiv.textContent = message;
        errorMessageDiv.classList.remove("d-none");
    };
    const hideError = () => {
        errorMessageDiv.classList.add("d-none");
    };

    todoForm.addEventListener("submit", (e) => {
        e.preventDefault();
        const title = todoTitleInput.value.trim();

        if (title) {
            addTodo(title);
        }
    });

    fetchTodos();
});