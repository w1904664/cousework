package com.mlops.exception;

/**
 * Thrown when an operation is attempted on a workspace
 * that still contains models or artifacts.
 *
 * Mapped to HTTP 409 Conflict by WorkspaceNotEmptyMapper.
 */
public class WorkspaceNotEmptyException extends RuntimeException {

    public WorkspaceNotEmptyException(String message) {
        super(message);
    }

    public WorkspaceNotEmptyException(String message, Throwable cause) {
        super(message, cause);
    }

}