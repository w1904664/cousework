package com.mlops;

import javax.ws.rs.ApplicationPath;

import com.mlops.mapper.GlobalExceptionMapper;
import org.glassfish.jersey.server.ResourceConfig;
import com.mlops.filter.LoggingFilter;
import com.mlops.mapper.LinkedWorkspaceNotFoundMapper;
import com.mlops.mapper.WorkspaceNotEmptyMapper;
import com.mlops.resource.DiscoveryResource;
import com.mlops.resource.ModelResource;
import com.mlops.resource.WorkspaceResource;
import com.mlops.mapper.ModelDeprecatedMapper;

/**
 * JAX-RS Application entry point.
 *
 * All REST resources, filters, and exception mappers are
 * explicitly registered here for clarity and predictability.
 *
 * Base path: /api/v1
 */
@ApplicationPath("/api/v1")
public class ApiApplication extends ResourceConfig {

    public ApiApplication() {

        // Resources
        register(DiscoveryResource.class);
        register(WorkspaceResource.class);
        register(ModelResource.class);

        // Exception Mappers
        register(WorkspaceNotEmptyMapper.class);
        register(LinkedWorkspaceNotFoundMapper.class);
        register(ModelDeprecatedMapper.class);
        register(GlobalExceptionMapper.class);

        // Filters
        register(LoggingFilter.class);
    }
}