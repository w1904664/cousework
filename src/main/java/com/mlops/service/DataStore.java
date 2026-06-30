package com.mlops.service;

import com.mlops.model.EvaluationMetric;
import com.mlops.model.MachineLearningModel;
import com.mlops.model.MLWorkspace;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * In-memory data store for the MLOps platform.
 *
 * Acts as a simple shared state across all resources.
 * All maps are keyed by their respective entity IDs.
 *
 * Note: data is not persisted — restarting the server clears all entries.
 */
public class DataStore {

    // ----------------------------------------------------------------
    // Collections
    // ----------------------------------------------------------------

    private static final Map<String, MLWorkspace>            workspaces = new HashMap<>();
    private static final Map<String, MachineLearningModel>   models     = new HashMap<>();
    private static final Map<String, List<EvaluationMetric>> metrics    = new HashMap<>();

    // ----------------------------------------------------------------
    // Getters
    // ----------------------------------------------------------------

    public static Map<String, MLWorkspace> getWorkspaces() {
        return workspaces;
    }

    public static Map<String, MachineLearningModel> getModels() {
        return models;
    }

    public static Map<String, List<EvaluationMetric>> getMetrics() {
        return metrics;
    }

}