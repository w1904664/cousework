package com.mlops.exception;

/**
 * Thrown when a referenced workspace ID does not correspond
 * to an existing workspace (e.g. when creating a model with
 * an invalid or non-existent workspaceId).
 *
 * Mapped to an appropriate HTTP error response by its
 * corresponding ExceptionMapper.
 */
public class LinkedWorkspaceNotFoundException extends RuntimeException {

    public LinkedWorkspaceNotFoundException(String message) {
        super(message);
    }

    public LinkedWorkspaceNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }

}