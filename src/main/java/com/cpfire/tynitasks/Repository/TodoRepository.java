package com.cpfire.tynitasks.Repository;
import com.cpfire.tynitasks.Model.Todo;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class TodoRepository {

    private final Map<Long, Todo> todos = new ConcurrentHashMap<>();
    private final AtomicLong idCounter = new AtomicLong();

    public Collection<Todo> findAll() {
        return todos.values();
    }

    public Optional<Todo> findById(Long id) {
        return Optional.ofNullable(todos.get(id));
    }

    public Todo save(Todo todo) {
        if (todo.getId() == null) {
            long newId = idCounter.incrementAndGet();
            todo.setId(newId);
        }
        todos.put(todo.getId(), todo);
        return todo;
    }

    public boolean deleteById(Long id) {
        return todos.remove(id) != null;
    }
}