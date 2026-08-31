package com.impulse_code.model.ownermodel;

public class ApointmentModel {

    private String appointmentId;

    // Animal Details
    private String animalName;
    private String animalBreed;
    private String animalHealthId;
    private String animalImage;

    // Veterinarian Details
    private String veterinarianName;
    private String veterinarianSpecialization;

    // Appointment Details
    private String appointmentDate;
    private String appointmentTime;
    private String appointmentStatus;



    // Parameterized Constructor
    public  ApointmentModel (String appointmentId,
                       String animalName,
                       String animalBreed,
                       String animalHealthId,
                       String animalImage,
                       String veterinarianName,
                       String veterinarianSpecialization,
                       String appointmentDate,
                       String appointmentTime,
                       String appointmentStatus) {

        this.appointmentId = appointmentId;
        this.animalName = animalName;
        this.animalBreed = animalBreed;
        this.animalHealthId = animalHealthId;
        this.animalImage = animalImage;
        this.veterinarianName = veterinarianName;
        this.veterinarianSpecialization = veterinarianSpecialization;
        this.appointmentDate = appointmentDate;
        this.appointmentTime = appointmentTime;
        this.appointmentStatus = appointmentStatus;
    }

    public String getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(String appointmentId) {
        this.appointmentId = appointmentId;
    }

    public String getAnimalName() {
        return animalName;
    }

    public void setAnimalName(String animalName) {
        this.animalName = animalName;
    }

    public String getAnimalBreed() {
        return animalBreed;
    }

    public void setAnimalBreed(String animalBreed) {
        this.animalBreed = animalBreed;
    }

    public String getAnimalHealthId() {
        return animalHealthId;
    }

    public void setAnimalHealthId(String animalHealthId) {
        this.animalHealthId = animalHealthId;
    }

    public String getAnimalImage() {
        return animalImage;
    }

    public void setAnimalImage(String animalImage) {
        this.animalImage = animalImage;
    }

    public String getVeterinarianName() {
        return veterinarianName;
    }

    public void setVeterinarianName(String veterinarianName) {
        this.veterinarianName = veterinarianName;
    }

    public String getVeterinarianSpecialization() {
        return veterinarianSpecialization;
    }

    public void setVeterinarianSpecialization(String veterinarianSpecialization) {
        this.veterinarianSpecialization = veterinarianSpecialization;
    }

    public String getAppointmentDate() {
        return appointmentDate;
    }

    public void setAppointmentDate(String appointmentDate) {
        this.appointmentDate = appointmentDate;
    }

    public String getAppointmentTime() {
        return appointmentTime;
    }

    public void setAppointmentTime(String appointmentTime) {
        this.appointmentTime = appointmentTime;
    }

    public String getAppointmentStatus() {
        return appointmentStatus;
    }

    public void setAppointmentStatus(String appointmentStatus) {
        this.appointmentStatus = appointmentStatus;
    }
}
    

