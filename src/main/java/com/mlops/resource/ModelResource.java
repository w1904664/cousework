package com.mlops.resource;

import com.mlops.exception.LinkedWorkspaceNotFoundException;
import com.mlops.model.MachineLearningModel;
import com.mlops.model.MLWorkspace;
import com.mlops.service.DataStore;

import javax.ws.rs.Consumes;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.QueryParam;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.UriBuilder;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * REST resource for managing Machine Learning Models.
 *
 * Base path : /api/v1/models
 *
 * Endpoints:
 *   GET  /models                  — list all models (optional status filter)
 *   POST /models                  — create a model, validating its workspace
 *   GET  /models/{id}/metrics     — sub-resource locator for evaluation metrics
 */
@Path("/models")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ModelResource {

    // ----------------------------------------------------------------
    // GET /models
    // ----------------------------------------------------------------

    /**
     * Returns all models, optionally filtered by status.
     */
    @GET
    public Response getAll(@QueryParam("status") String status) {
        List<MachineLearningModel> list = new ArrayList<>(DataStore.getModels().values());

        if (status != null && !status.isBlank()) {
            list = list.stream()
                    .filter(m -> status.equalsIgnoreCase(m.getStatus()))
                    .collect(Collectors.toList());
        }

        return Response
                .ok(list)
                .build();
    }

    // ----------------------------------------------------------------
    // POST /models
    // ----------------------------------------------------------------

    /**
     * Creates a new model after validating its referenced workspace.
     * Throws {@link LinkedWorkspaceNotFoundException} (→ 422) if the
     * workspace does not exist.
     */
    @POST
    public Response create(MachineLearningModel model) {
        MLWorkspace workspace = DataStore.getWorkspaces().get(model.getWorkspaceId());

        if (workspace == null) {
            throw new LinkedWorkspaceNotFoundException(
                    "Workspace ID " + model.getWorkspaceId() + " does not exist"
            );
        }

        String id = UUID.randomUUID()
                .toString()
                .substring(0, 8)
                .toUpperCase();

        model.setId(id);
        DataStore.getModels().put(id, model);
        workspace.getModelIds().add(id);

        URI location = UriBuilder
                .fromPath("/api/v1/models/{id}")
                .build(id);

        return Response
                .created(location)
                .entity(model)
                .build();
    }

    // ----------------------------------------------------------------
    // Sub-resource locator: /models/{modelId}/metrics
    // ----------------------------------------------------------------

    /**
     * Delegates all {modelId}/metrics requests to a dedicated
     * EvaluationMetricResource scoped to this model.
     */
    @Path("/{modelId}/metrics")
    public EvaluationMetricResource getMetrics(@PathParam("modelId") String modelId) {
        return new EvaluationMetricResource(modelId);
    }

}
