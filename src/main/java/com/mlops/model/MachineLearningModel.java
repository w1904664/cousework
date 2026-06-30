package com.mlops.model;

/**
 * Represents a Machine Learning model registered in the MLOps platform.
 *
 * Each model belongs to a workspace and tracks its framework,
 * deployment status, and latest evaluation accuracy.
 */
public class MachineLearningModel {

    // ----------------------------------------------------------------
    // Fields
    // ----------------------------------------------------------------

    private String id;
    private String framework;
    private String status;
    private double latestAccuracy;
    private String workspaceId;

    // ----------------------------------------------------------------
    // Constructors
    // ----------------------------------------------------------------

    public MachineLearningModel() {}

    public MachineLearningModel(
            String framework,
            String status,
            double latestAccuracy,
            String workspaceId) {

        this.framework       = framework;
        this.status          = status;
        this.latestAccuracy  = latestAccuracy;
        this.workspaceId     = workspaceId;
    }

    // ----------------------------------------------------------------
    // Getters & Setters
    // ----------------------------------------------------------------

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getFramework() {
        return framework;
    }

    public void setFramework(String framework) {
        this.framework = framework;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double getLatestAccuracy() {
        return latestAccuracy;
    }

    public void setLatestAccuracy(double latestAccuracy) {
        this.latestAccuracy = latestAccuracy;
    }

    public String getWorkspaceId() {
        return workspaceId;
    }

    public void setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
    }

}
