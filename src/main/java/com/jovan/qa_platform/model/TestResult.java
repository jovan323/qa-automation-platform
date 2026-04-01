package com.jovan.qa_platform.model;

public class TestResult {

    private String status;
    private int stepsExecuted;
    private String failedStep;
    private String error;
    private String screenshot;

    public TestResult() {}

    public TestResult(String status, int stepsExecuted, String failedStep, String error, String screenshot) {
        this.status = status;
        this.stepsExecuted = stepsExecuted;
        this.failedStep = failedStep;
        this.error = error;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getStepsExecuted() {
        return stepsExecuted;
    }

    public void setStepsExecuted(int stepsExecuted) {
        this.stepsExecuted = stepsExecuted;
    }

    public String getFailedStep() {
        return failedStep;
    }

    public void setFailedStep(String failedStep) {
        this.failedStep = failedStep;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }

    public String getScreenshot() {
        return screenshot;
    }

    public void setScreenshot(String screenshot) {
        this.screenshot = screenshot;
    }
}
