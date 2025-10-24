package com.cpfire.tynitasks.Controller;

import com.cpfire.tynitasks.Controller.Dto.CreateTodoRequest;
import com.cpfire.tynitasks.Exception.TodoNotFoundException;
import com.cpfire.tynitasks.Model.Todo;
import com.cpfire.tynitasks.Service.TodoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
@RequestMapping("/api/todos")
@CrossOrigin("*")
public class TodoController {

    private final TodoService service;

    public TodoController(TodoService service) {
        this.service = service;
    }

    // GET /api/todos
    @GetMapping
    public Collection<Todo> getAllTodos() {
        return service.getAllTodos();
    }

    // POST /api/todos
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Todo createTodo(@Valid @RequestBody CreateTodoRequest request) {
        return service.createTodo(request.title());
    }

    // PUT /api/todos/{id}/toggle
    @PutMapping("/{id}/toggle")
    public Todo toggleTodo(@PathVariable Long id) {
        return service.toggleTodoStatus(id)
                .orElseThrow(() -> new TodoNotFoundException("Todo not found with id: " + id));
    }

    // DELETE /api/todos/{id}
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteTodo(@PathVariable Long id) {
        boolean deleted = service.deleteTodo(id);
        if (!deleted) {
            throw new TodoNotFoundException("Todo not found with id: " + id);
        }
    }
}