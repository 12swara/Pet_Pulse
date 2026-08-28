package com.impulse_code.model.ownermodel;

public class AnimalModel {

   private String name;
   private String breed;
   private String healthId;
   private String category;
   private String healthStatus;
   private String vaccinationStatus;
   private  String imagePath;

    // Parameterized Constructor
    public AnimalModel(String name, String breed, String healthId,
                  String category, String healthStatus,
                  String vaccinationStatus, String imagePath) {

        this.name = name;
        this.breed = breed;
        this.healthId = healthId;
        this.category = category;
        this.healthStatus = healthStatus;
        this.vaccinationStatus = vaccinationStatus;
        this.imagePath = imagePath;
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBreed() {
        return breed;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }

    public String getHealthId() {
        return healthId;
    }

    public void setHealthId(String healthId) {
        this.healthId = healthId;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getHealthStatus() {
        return healthStatus;
    }

    public void setHealthStatus(String healthStatus) {
        this.healthStatus = healthStatus;
    }

    public String getVaccinationStatus() {
        return vaccinationStatus;
    }

    public void setVaccinationStatus(String vaccinationStatus) {
        this.vaccinationStatus = vaccinationStatus;
    }

    public String getImagePath() {
        return imagePath;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }

    
}
    

