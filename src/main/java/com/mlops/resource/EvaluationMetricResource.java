package com.mlops.resource;

import com.mlops.exception.ModelDeprecatedException;
import com.mlops.model.EvaluationMetric;
import com.mlops.model.MachineLearningModel;
import com.mlops.service.DataStore;

import javax.ws.rs.Consumes;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Sub-resource for managing the evaluation metric history of a single
 * Machine Learning Model.
 *
 * Instantiated via {@link ModelResource}'s sub-resource locator at
 * /api/v1/models/{modelId}/metrics — never registered directly with
 * JAX-RS, so it has no {@code @Path} of its own.
 */
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class EvaluationMetricResource {

    private final String modelId;

    /**
     * @param modelId the parent model's ID, supplied by the locator method
     *                in {@link ModelResource}.
     */
    public EvaluationMetricResource(String modelId) {
        this.modelId = modelId;
    }

    // ----------------------------------------------------------------
    // GET /models/{modelId}/metrics
    // ----------------------------------------------------------------

    /**
     * Returns the historical list of evaluation metrics for this model.
     */
    @GET
    public Response getMetrics() {
        List<EvaluationMetric> list = DataStore.getMetrics()
                .getOrDefault(modelId, new ArrayList<>());

        return Response
                .ok(list)
                .build();
    }

    // ----------------------------------------------------------------
    // POST /models/{modelId}/metrics
    // ----------------------------------------------------------------

    /**
     * Appends a new evaluation metric to this model's history.
     *
     * Side effect: updates the parent model's {@code latestAccuracy}
     * field to keep data consistent across the API.
     *
     * Responds with 404 if the model does not exist.
     * Throws {@link ModelDeprecatedException} (→ 403) if the model's
     * status is DEPRECATED.
     */
    @POST
    public Response addMetric(EvaluationMetric metric) {
        MachineLearningModel model = DataStore.getModels().get(modelId);

        if (model == null) {
            return Response
                    .status(Response.Status.NOT_FOUND)
                    .entity(Map.of("error", "Model not found"))
                    .build();
        }

        if ("DEPRECATED".equalsIgnoreCase(model.getStatus())) {
            throw new ModelDeprecatedException(
                    "Cannot add metrics to a deprecated model"
            );
        }

        DataStore.getMetrics()
                .computeIfAbsent(modelId, k -> new ArrayList<>())
                .add(metric);

        model.setLatestAccuracy(metric.getAccuracy());

        return Response
                .ok(metric)
                .build();
    }

}