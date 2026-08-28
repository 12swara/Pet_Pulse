package com.impulse_code.model.ownermodel;

public class VeternerianModel {
    
private int veterinarianId;
    private String doctorName;
    private String specialization;
    private String clinicName;
    private String phone;
    private String email;
    private String address;
    private int experience;
    private String availableTime;



    // Parameterized Constructor
    public VeternerianModel(
            int veterinarianId,
            String doctorName,
            String specialization,
            String clinicName,
            String phone,
            String email,
            String address,
            int experience,
            String availableTime) {

        this.veterinarianId = veterinarianId;
        this.doctorName = doctorName;
        this.specialization = specialization;
        this.clinicName = clinicName;
        this.phone = phone;
        this.email = email;
        this.address = address;
        this.experience = experience;
        this.availableTime = availableTime;
    }


    public int getVeterinarianId() {
        return veterinarianId;
    }

    public void setVeterinarianId(int veterinarianId) {
        this.veterinarianId = veterinarianId;
    }


    public String getDoctorName() {
        return doctorName;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
    }


    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }


    public String getClinicName() {
        return clinicName;
    }

    public void setClinicName(String clinicName) {
        this.clinicName = clinicName;
    }


    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }


    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }


    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }


    public int getExperience() {
        return experience;
    }

    public void setExperience(int experience) {
        this.experience = experience;
    }


    public String getAvailableTime() {
        return availableTime;
    }

    public void setAvailableTime(String availableTime) {
        this.availableTime = availableTime;
    }
}