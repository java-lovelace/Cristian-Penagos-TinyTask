package com.cpfire.tynitasks.Service;

import com.cpfire.tynitasks.Repository.TodoRepository;
import com.cpfire.tynitasks.Model.Todo;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Optional;

@Service
public class TodoService {

    private final TodoRepository repository;

    // Inyección de dependencias
    public TodoService(TodoRepository repository) {
        this.repository = repository;
    }

    public Collection<Todo> getAllTodos() {
        return repository.findAll();
    }

    public Todo createTodo(String title) {
        Todo newTodo = new Todo(title);
        return repository.save(newTodo);
    }

    public Optional<Todo> toggleTodoStatus(Long id) {
        Optional<Todo> optionalTodo = repository.findById(id);

        if (optionalTodo.isEmpty()) {
            return Optional.empty();
        }

        Todo todo = optionalTodo.get();
        todo.setDone(!todo.isDone());

        repository.save(todo);
        return Optional.of(todo);
    }

    public boolean deleteTodo(Long id) {
        return repository.deleteById(id);
    }
}