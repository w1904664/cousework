package com.mlops.model;

import java.time.Instant;

/**
 * Represents a single evaluation metric entry for a Machine Learning Model.
 *
 * Used to build a historical log of model performance over time,
 * enabling tracking of concept drift and accuracy trends.
 */
public class EvaluationMetric {

    // ----------------------------------------------------------------
    // Fields
    // ----------------------------------------------------------------

    private double  accuracy;
    private Instant recordedAt = Instant.now();

    // ----------------------------------------------------------------
    // Constructors
    // ----------------------------------------------------------------

    public EvaluationMetric() {}

    public EvaluationMetric(double accuracy) {
        this.accuracy = accuracy;
    }

    // ----------------------------------------------------------------
    // Getters & Setters
    // ----------------------------------------------------------------

    public double getAccuracy() {
        return accuracy;
    }

    public void setAccuracy(double accuracy) {
        this.accuracy = accuracy;
    }

    public Instant getRecordedAt() {
        return recordedAt;
    }

    public void setRecordedAt(Instant recordedAt) {
        this.recordedAt = recordedAt;
    }

}
