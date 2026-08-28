package com.impulse_code.controller.ownercontroller;

import java.util.List;

import com.impulse_code.dao.ownerdao.ReminderDAO;
import com.impulse_code.model.ownermodel.ReminderModel;

public class ReminderController {

    ReminderDAO dao = new ReminderDAO();


    // CREATE - Add Reminder
    public void addReminder(
            String reminderId,
            String type,
            String animalName,
            String title,
            String description,
            String reminderDate,
            String reminderTime,
            String status) {

        ReminderModel reminder = new ReminderModel(
                reminderId,
                type,
                animalName,
                title,
                description,
                reminderDate,
                reminderTime,
                status
        );

        dao.saveReminder(reminder);
    }


    // READ - Get All Reminders
    public List<ReminderModel> getAllReminders() {

        return dao.getAllReminders();
    }


    // UPDATE - Update Reminder Status
    public void updateReminderStatus(
            String reminderId,
            String status) {

        dao.updateReminderStatus(
                reminderId,
                status
        );
    }
}
    

