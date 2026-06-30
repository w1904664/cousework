package com.mlops.exception;

/**
 * Thrown when a POST request attempts to add an evaluation metric
 * to a model whose status is DEPRECATED.
 *
 * Mapped to HTTP 403 Forbidden by its corresponding ExceptionMapper.
 */
public class ModelDeprecatedException extends RuntimeException {

    public ModelDeprecatedException(String message) {
        super(message);
    }

    public ModelDeprecatedException(String message, Throwable cause) {
        super(message, cause);
    }

}
