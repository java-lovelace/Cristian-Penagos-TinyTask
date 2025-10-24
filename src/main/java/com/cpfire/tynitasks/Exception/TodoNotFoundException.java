package com.cpfire.tynitasks.Exception;

// Esta excepción la lanzaremos cuando no encontremos un Todo
public class TodoNotFoundException extends RuntimeException {
    public TodoNotFoundException(String message) {
        super(message);
    }
}