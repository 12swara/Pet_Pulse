package com.impulse_code.model.ownermodel;

public class AIHelthAnalysisModel {

    private String analysisId;
    private String healthId;
    private String symptoms;
    private String otherSymptoms;
    private String analysisResult;


    // Parameterized constructor
    public AIHelthAnalysisModel (
            String analysisId,
            String healthId,
            String symptoms,
            String otherSymptoms,
            String analysisResult) {

        this.analysisId = analysisId;
        this.healthId = healthId;
        this.symptoms = symptoms;
        this.otherSymptoms = otherSymptoms;
        this.analysisResult = analysisResult;
    }

    public String getAnalysisId() {
        return analysisId;
    }

    public void setAnalysisId(String analysisId) {
        this.analysisId = analysisId;
    }

    public String getHealthId() {
        return healthId;
    }

    public void setHealthId(String healthId) {
        this.healthId = healthId;
    }

    public String getSymptoms() {
        return symptoms;
    }

    public void setSymptoms(String symptoms) {
        this.symptoms = symptoms;
    }

    public String getOtherSymptoms() {
        return otherSymptoms;
    }

    public void setOtherSymptoms(String otherSymptoms) {
        this.otherSymptoms = otherSymptoms;
    }

    public String getAnalysisResult() {
        return analysisResult;
    }

    public void setAnalysisResult(String analysisResult) {
        this.analysisResult = analysisResult;
    }
}
    

