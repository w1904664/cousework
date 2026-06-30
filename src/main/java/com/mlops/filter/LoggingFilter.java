package com.mlops.filter;

import javax.ws.rs.container.ContainerRequestContext;
import javax.ws.rs.container.ContainerRequestFilter;
import javax.ws.rs.container.ContainerResponseContext;
import javax.ws.rs.container.ContainerResponseFilter;
import javax.ws.rs.ext.Provider;

import java.util.logging.Logger;

/**
 * Provides API observability by logging the HTTP method, URI, and
 * status code for every incoming request and outgoing response.
 *
 * Registered automatically via {@code @Provider} — applies to all
 * endpoints in the application.
 */
@Provider
public class LoggingFilter implements ContainerRequestFilter, ContainerResponseFilter {

    private static final Logger LOG = Logger.getLogger(LoggingFilter.class.getName());

    // ----------------------------------------------------------------
    // Request Logging
    // ----------------------------------------------------------------

    @Override
    public void filter(ContainerRequestContext requestContext) {
        LOG.info("REQUEST: "
                + requestContext.getMethod()
                + " "
                + requestContext.getUriInfo().getPath());
    }

    // ----------------------------------------------------------------
    // Response Logging
    // ----------------------------------------------------------------

    @Override
    public void filter(ContainerRequestContext requestContext,
                       ContainerResponseContext responseContext) {

        LOG.info("RESPONSE: "
                + requestContext.getMethod()
                + " "
                + requestContext.getUriInfo().getPath()
                + " -> Status "
                + responseContext.getStatus());
    }

}