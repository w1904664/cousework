package com.mlops.mapper;

import com.mlops.exception.LinkedWorkspaceNotFoundException;

import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.ext.ExceptionMapper;
import javax.ws.rs.ext.Provider;

import java.util.Map;

/**
 * Maps {@link LinkedWorkspaceNotFoundException} to a 422 Unprocessable
 * Entity HTTP response.
 *
 * Triggered when a client attempts to create a Model referencing a
 * workspaceId that does not exist in the system.
 */
@Provider
public class LinkedWorkspaceNotFoundMapper implements ExceptionMapper<LinkedWorkspaceNotFoundException> {

    @Override
    public Response toResponse(LinkedWorkspaceNotFoundException e) {
        return Response
                .status(422)
                .type(MediaType.APPLICATION_JSON)
                .entity(Map.of("error", e.getMessage()))
                .build();
    }

}