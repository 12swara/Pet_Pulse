package com.impulse_code.model.ownermodel;

public class HelthRecordModel {

    private String healthId;
    private String animalId;
    private String animalName;
    private double weight;
    private double temperature;
    private String symptoms;
    private String diagnosis;
    private String healthStatus;
    private String treatment;
    private String recommendation;
    private String recordDate;


    // Parameterized Constructor
    public HelthRecordModel(
            String healthId,
            String animalId,
            String animalName,
            double weight,
            double temperature,
            String symptoms,
            String diagnosis,
            String healthStatus,
            String treatment,
            String recommendation,
            String recordDate) {

        this.healthId = healthId;
        this.animalId = animalId;
        this.animalName = animalName;
        this.weight = weight;
        this.temperature = temperature;
        this.symptoms = symptoms;
        this.diagnosis = diagnosis;
        this.healthStatus = healthStatus;
        this.treatment = treatment;
        this.recommendation = recommendation;
        this.recordDate = recordDate;
    }


    public String getHealthId() {
        return healthId;
    }


    public void setHealthId(String healthId) {
        this.healthId = healthId;
    }


    public String getAnimalId() {
        return animalId;
    }


    public void setAnimalId(String animalId) {
        this.animalId = animalId;
    }


    public String getAnimalName() {
        return animalName;
    }


    public void setAnimalName(String animalName) {
        this.animalName = animalName;
    }


    public double getWeight() {
        return weight;
    }


    public void setWeight(double weight) {
        this.weight = weight;
    }


    public double getTemperature() {
        return temperature;
    }


    public void setTemperature(double temperature) {
        this.temperature = temperature;
    }


    public String getSymptoms() {
        return symptoms;
    }


    public void setSymptoms(String symptoms) {
        this.symptoms = symptoms;
    }


    public String getDiagnosis() {
        return diagnosis;
    }


    public void setDiagnosis(String diagnosis) {
        this.diagnosis = diagnosis;
    }


    public String getHealthStatus() {
        return healthStatus;
    }


    public void setHealthStatus(String healthStatus) {
        this.healthStatus = healthStatus;
    }


    public String getTreatment() {
        return treatment;
    }


    public void setTreatment(String treatment) {
        this.treatment = treatment;
    }


    public String getRecommendation() {
        return recommendation;
    }


    public void setRecommendation(String recommendation) {
        this.recommendation = recommendation;
    }


    public String getRecordDate() {
        return recordDate;
    }


    public void setRecordDate(String recordDate) {
        this.recordDate = recordDate;
    }

    
}
