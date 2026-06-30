package com.mlops.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents an ML Workspace in the MLOps platform.
 *
 * A workspace belongs to a team, has a storage quota,
 * and tracks the IDs of all models registered within it.
 */
public class MLWorkspace {

    // ----------------------------------------------------------------
    // Fields
    // ----------------------------------------------------------------

    private String       id;
    private String       teamName;
    private int          storageQuotaGb;
    private List<String> modelIds = new ArrayList<>();

    // ----------------------------------------------------------------
    // Getters & Setters
    // ----------------------------------------------------------------

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTeamName() {
        return teamName;
    }

    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }

    public int getStorageQuotaGb() {
        return storageQuotaGb;
    }

    public void setStorageQuotaGb(int storageQuotaGb) {
        this.storageQuotaGb = storageQuotaGb;
    }

    public List<String> getModelIds() {
        return modelIds;
    }

    public void setModelIds(List<String> modelIds) {
        this.modelIds = modelIds;
    }

}