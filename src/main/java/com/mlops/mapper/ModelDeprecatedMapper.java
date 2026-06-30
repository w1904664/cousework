package com.mlops.mapper;

import com.mlops.exception.ModelDeprecatedException;

import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.ext.ExceptionMapper;
import javax.ws.rs.ext.Provider;

import java.util.Map;

/**
 * Maps {@link ModelDeprecatedException} to a 403 Forbidden HTTP response.
 *
 * Triggered when a client attempts to POST a new evaluation metric
 * to a model whose status is DEPRECATED.
 */
@Provider
public class ModelDeprecatedMapper implements ExceptionMapper<ModelDeprecatedException> {

    @Override
    public Response toResponse(ModelDeprecatedException e) {
        return Response
                .status(Response.Status.FORBIDDEN)
                .type(MediaType.APPLICATION_JSON)
                .entity(Map.of("error", e.getMessage()))
                .build();
    }

}
