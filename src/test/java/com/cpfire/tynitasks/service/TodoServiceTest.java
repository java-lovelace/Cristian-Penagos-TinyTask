package com.cpfire.tynitasks.service;

import com.cpfire.tynitasks.Model.Todo;
import com.cpfire.tynitasks.Repository.TodoRepository;
import com.cpfire.tynitasks.Service.TodoService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TodoServiceTest {

    @Mock
    private TodoRepository repository;

    @InjectMocks
    private TodoService service;

    private Todo sampleTodo;

    @BeforeEach
    void setUp() {
        sampleTodo = new Todo(1L, "Test Todo", false);
    }

    @Test
    void createTodo_ShouldReturnSavedTodo() {
        when(repository.save(any(Todo.class))).thenReturn(sampleTodo);

        Todo created = service.createTodo("Test Todo");

        assertNotNull(created);
        assertEquals("Test Todo", created.getTitle());
        assertFalse(created.isDone());
        verify(repository, times(1)).save(any(Todo.class));
    }

    @Test
    void toggleTodoStatus_ShouldToggleDoneState() {
        when(repository.findById(1L)).thenReturn(Optional.of(sampleTodo));

        Optional<Todo> result = service.toggleTodoStatus(1L);

        assertTrue(result.isPresent());
        assertTrue(result.get().isDone());
        verify(repository, times(1)).save(sampleTodo);
    }

    @Test
    void toggleTodoStatus_ShouldReturnEmptyWhenNotFound() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        Optional<Todo> result = service.toggleTodoStatus(99L);

        assertTrue(result.isEmpty());
        verify(repository, never()).save(any(Todo.class));
    }

    @Test
    void deleteTodo_ShouldReturnTrueWhenDeleted() {
        when(repository.deleteById(1L)).thenReturn(true);

        boolean result = service.deleteTodo(1L);

        assertTrue(result);
        verify(repository, times(1)).deleteById(1L);
    }

    @Test
    void deleteTodo_ShouldReturnFalseWhenNotFound() {
        when(repository.deleteById(99L)).thenReturn(false);

        boolean result = service.deleteTodo(99L);

        assertFalse(result);
        verify(repository, times(1)).deleteById(99L);
    }
}