package com.impulse_code.model.ownermodel;

public class VaccinationModel {

    private String vaccinationId;

    // Animal Details
    private String animalName;
    private String healthId;

    // Vaccine Details
    private String vaccineName;
    private String vaccinationDate;
    private String status;

    
    // Parameterized Constructor
    public VaccinationModel(String vaccinationId,
                       String animalName,
                       String healthId,
                       String vaccineName,
                       String vaccinationDate,
                       String status) {

        this.vaccinationId = vaccinationId;
        this.animalName = animalName;
        this.healthId = healthId;
        this.vaccineName = vaccineName;
        this.vaccinationDate = vaccinationDate;
        this.status = status;
    }


    public String getVaccinationId() {
        return vaccinationId;
    }


    public void setVaccinationId(String vaccinationId) {
        this.vaccinationId = vaccinationId;
    }


    public String getAnimalName() {
        return animalName;
    }


    public void setAnimalName(String animalName) {
        this.animalName = animalName;
    }


    public String getHealthId() {
        return healthId;
    }


    public void setHealthId(String healthId) {
        this.healthId = healthId;
    }


    public String getVaccineName() {
        return vaccineName;
    }


    public void setVaccineName(String vaccineName) {
        this.vaccineName = vaccineName;
    }


    public String getVaccinationDate() {
        return vaccinationDate;
    }


    public void setVaccinationDate(String vaccinationDate) {
        this.vaccinationDate = vaccinationDate;
    }


    public String getStatus() {
        return status;
    }


    public void setStatus(String status) {
        this.status = status;
    }
}
    
