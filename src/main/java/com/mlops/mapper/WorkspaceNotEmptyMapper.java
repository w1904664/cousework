package com.mlops.mapper;

import com.mlops.exception.WorkspaceNotEmptyException;

import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.ext.ExceptionMapper;
import javax.ws.rs.ext.Provider;

import java.util.Map;

/**
 * Maps {@link WorkspaceNotEmptyException} to a 409 Conflict HTTP response.
 *
 * Triggered automatically by JAX-RS when the exception is thrown
 * from any resource method.
 */
@Provider
public class WorkspaceNotEmptyMapper implements ExceptionMapper<WorkspaceNotEmptyException> {

    @Override
    public Response toResponse(WorkspaceNotEmptyException e) {
        return Response
                .status(Response.Status.CONFLICT)
                .type(MediaType.APPLICATION_JSON)
                .entity(Map.of("error", e.getMessage()))
                .build();
    }

}
