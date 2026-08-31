package com.impulse_code.model.ownermodel;

import java.util.List;

public class AIHelthAssistanceModel {

   private String animalId;
    private String animalName;
    private String animalType;
    private String breed;
   private String imagePath;

    // Health Information
    List<String> symptoms;
     String additionalInformation;

    // AI Analysis Result
    String possibleCondition;
    String recommendation;

    public AIHelthAssistanceModel() {

}

    // Parameterized Constructor
    public AIHelthAssistanceModel(String animalId, 
          String animalName,
            String animalType,
            String breed,
            String imagePath,
            List<String> symptoms,
            String additionalInformation,
            String possibleCondition,
            String recommendation) {

        this.animalId = animalId;
        this.animalName = animalName;
        this.animalType = animalType;
        this.breed = breed;
        this.imagePath = imagePath;
        this.symptoms = symptoms;
        this.additionalInformation = additionalInformation;
        this.possibleCondition = possibleCondition;
        this.recommendation = recommendation;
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


    public String getAnimalType() {
        return animalType;
    }


    public void setAnimalType(String animalType) {
        this.animalType = animalType;
    }


    public String getBreed() {
        return breed;
    }


    public void setBreed(String breed) {
        this.breed = breed;
    }


    public String getImagePath() {
        return imagePath;
    }


    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }


    public List<String> getSymptoms() {
        return symptoms;
    }


    public void setSymptoms(List<String> symptoms) {
        this.symptoms = symptoms;
    }


    public String getAdditionalInformation() {
        return additionalInformation;
    }


    public void setAdditionalInformation(String additionalInformation) {
        this.additionalInformation = additionalInformation;
    }


    public String getPossibleCondition() {
        return possibleCondition;
    }


    public void setPossibleCondition(String possibleCondition) {
        this.possibleCondition = possibleCondition;
    }


    public String getRecommendation() {
        return recommendation;
    }


    public void setRecommendation(String recommendation) {
        this.recommendation = recommendation;
    }

}