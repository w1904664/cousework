package com.mlops.resource;

import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Discovery resource — returns API metadata and available endpoints.
 *
 * Base path: /api/v1/
 */
@Path("/")
@Produces(MediaType.APPLICATION_JSON)
public class DiscoveryResource {

    /**
     * Returns API version, contact info, and a map of available resource paths.
     */
    @GET
    public Map<String, Object> getApiInfo() {
        Map<String, Object> info = new LinkedHashMap<>();
        info.put("apiVersion", "v1");
        info.put("contact",    "ai-lab@university.ac.uk");

        Map<String, String> resources = new LinkedHashMap<>();
        resources.put("workspaces", "/api/v1/workspaces");
        resources.put("models",     "/api/v1/models");

        info.put("resources", resources);

        return info;
    }

}
