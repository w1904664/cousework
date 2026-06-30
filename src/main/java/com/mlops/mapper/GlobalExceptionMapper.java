package com.mlops.mapper;

import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.ext.ExceptionMapper;
import javax.ws.rs.ext.Provider;

import java.util.Map;

/**
 * Catch-all exception mapper for any unhandled {@link Throwable}.
 *
 * Acts as the API's "global safety net" — ensures unexpected runtime
 * errors (e.g. NullPointerException, IndexOutOfBoundsException) never
 * leak a raw Java stack trace to the client. Always returns a generic
 * 500 Internal Server Error with a safe, non-revealing JSON body.
 *
 * JAX-RS resolves the most specific matching ExceptionMapper for a
 * thrown exception, so custom exceptions like WorkspaceNotEmptyException
 * are always handled by their own dedicated mapper first; this mapper
 * only fires when no more specific mapper exists for the exception type.
 */
@Provider
public class GlobalExceptionMapper implements ExceptionMapper<Throwable> {

    @Override
    public Response toResponse(Throwable t) {
        return Response
                .status(Response.Status.INTERNAL_SERVER_ERROR)
                .type(MediaType.APPLICATION_JSON)
                .entity(Map.of("error", "An internal server error occurred"))
                .build();
    }

}
