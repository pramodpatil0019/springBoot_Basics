package com.study.springBootDemo.exception;

/**
 * Custom Exception for Resource Not Found scenarios
 *
 * RuntimeException vs Exception:
 * - RuntimeException: Unchecked exception (no need to declare in method signature)
 * - Exception: Checked exception (must be declared or caught)
 */
public class ResourceNotFoundException extends RuntimeException {

    /**
     * Constructor with message
     */
    public ResourceNotFoundException(String message) {
        super(message);
    }

    /**
     * Constructor with message and cause
     */
    public ResourceNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}