package com.mlops.resource;

import com.mlops.exception.WorkspaceNotEmptyException;
import com.mlops.model.MLWorkspace;
import com.mlops.service.DataStore;

import javax.ws.rs.Consumes;
import javax.ws.rs.DELETE;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.UriBuilder;

import java.net.URI;
import java.util.Map;
import java.util.UUID;

/**
 * REST resource for managing ML Workspaces.
 *
 * Base path : /api/v1/workspaces
 *
 * Endpoints:
 *   GET    /workspaces       — list all workspaces
 *   POST   /workspaces       — create a new workspace
 *   GET    /workspaces/{id}  — get workspace by ID
 *   DELETE /workspaces/{id}  — delete workspace (only if empty)
 */
@Path("/workspaces")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class WorkspaceResource {

    // ----------------------------------------------------------------
    // GET /workspaces
    // ----------------------------------------------------------------

    /**
     * Returns all workspaces.
     */
    @GET
    public Response getAll() {
        return Response
                .ok(DataStore.getWorkspaces().values())
                .build();
    }

    // ----------------------------------------------------------------
    // POST /workspaces
    // ----------------------------------------------------------------

    /**
     * Creates a new workspace with an auto-generated ID.
     */
    @POST
    public Response create(MLWorkspace workspace) {
        String id = UUID.randomUUID()
                .toString()
                .substring(0, 8)
                .toUpperCase();

        workspace.setId(id);
        DataStore.getWorkspaces().put(id, workspace);

        URI location = UriBuilder
                .fromPath("/api/v1/workspaces/{id}")
                .build(id);

        return Response
                .created(location)
                .entity(workspace)
                .build();
    }

    // ----------------------------------------------------------------
    // GET /workspaces/{id}
    // ----------------------------------------------------------------

    /**
     * Returns a single workspace by ID.
     * Responds with 404 if not found.
     */
    @GET
    @Path("{id}")
    public Response getOne(@PathParam("id") String id) {
        MLWorkspace workspace = DataStore.getWorkspaces().get(id);

        if (workspace == null) {
            return Response
                    .status(Response.Status.NOT_FOUND)
                    .entity(Map.of("error", "Workspace not found"))
                    .build();
        }

        return Response
                .ok(workspace)
                .build();
    }

    // ----------------------------------------------------------------
    // DELETE /workspaces/{id}
    // ----------------------------------------------------------------

    /**
     * Deletes a workspace by ID.
     * Responds with 404 if not found.
     * Throws {@link WorkspaceNotEmptyException} (→ 409) if models still exist.
     */
    @DELETE
    @Path("{id}")
    public Response delete(@PathParam("id") String id) {
        MLWorkspace workspace = DataStore.getWorkspaces().get(id);

        if (workspace == null) {
            return Response
                    .status(Response.Status.NOT_FOUND)
                    .entity(Map.of("error", "Workspace not found"))
                    .build();
        }

        if (!workspace.getModelIds().isEmpty()) {
            throw new WorkspaceNotEmptyException(
                    "Cannot delete: workspace contains models"
            );
        }

        DataStore.getWorkspaces().remove(id);

        return Response
                .noContent()
                .build();
    }

}