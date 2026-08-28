package com.impulse_code.model.ownermodel;

public class ReminderModel {

    private String reminderId;

    // Reminder Details
    private String type;          // Vaccination / Medicine / Appointment
    private String animalName;
    private String title;
    private String description;

    // Date and Time
    private String reminderDate;
    private String reminderTime;

    // Status
    private String status;        // Upcoming / Due Today / Scheduled / Completed

    
    // Parameterized Constructor
    public ReminderModel(String reminderId,
                    String type,
                    String animalName,
                    String title,
                    String description,
                    String reminderDate,
                    String reminderTime,
                    String status) {

        this.reminderId = reminderId;
        this.type = type;
        this.animalName = animalName;
        this.title = title;
        this.description = description;
        this.reminderDate = reminderDate;
        this.reminderTime = reminderTime;
        this.status = status;
    }


    public String getReminderId() {
        return reminderId;
    }


    public void setReminderId(String reminderId) {
        this.reminderId = reminderId;
    }


    public String getType() {
        return type;
    }


    public void setType(String type) {
        this.type = type;
    }


    public String getAnimalName() {
        return animalName;
    }


    public void setAnimalName(String animalName) {
        this.animalName = animalName;
    }


    public String getTitle() {
        return title;
    }


    public void setTitle(String title) {
        this.title = title;
    }


    public String getDescription() {
        return description;
    }


    public void setDescription(String description) {
        this.description = description;
    }


    public String getReminderDate() {
        return reminderDate;
    }


    public void setReminderDate(String reminderDate) {
        this.reminderDate = reminderDate;
    }


    public String getReminderTime() {
        return reminderTime;
    }


    public void setReminderTime(String reminderTime) {
        this.reminderTime = reminderTime;
    }


    public String getStatus() {
        return status;
    }


    public void setStatus(String status) {
        this.status = status;
    }
}
    

