package com.impulse_code.dao.ownerdao;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;
import com.google.cloud.firestore.SetOptions;
import com.impulse_code.config.FirebaseConfig;
import com.impulse_code.model.ownermodel.ReminderModel;

public class ReminderDAO {
 private Firestore db = FirebaseConfig.getFirestore();


    // CREATE - Save Reminder
    public void saveReminder(ReminderModel reminder) {

        try {

            db.collection("Reminder")
                    .document(reminder.getReminderId())
                    .set(reminder)
                    .get();

            System.out.println("Reminder saved successfully!");

        } catch (InterruptedException | ExecutionException e) {

            e.printStackTrace();
        }
    }


    // READ - Get All Reminders
    public List<ReminderModel> getAllReminders() {

        List<ReminderModel> reminderList = new ArrayList<>();

        try {

            QuerySnapshot documents =
                    db.collection("Reminder")
                            .get()
                            .get();

            for (QueryDocumentSnapshot document
                    : documents.getDocuments()) {

                ReminderModel reminder =
                        document.toObject(ReminderModel.class);

                reminderList.add(reminder);
            }

        } catch (InterruptedException | ExecutionException e) {

            e.printStackTrace();
        }

        return reminderList;
    }


    // UPDATE - Mark Reminder as Completed
    public void updateReminderStatus(
            String reminderId,
            String status) {

        try {

            db.collection("Reminder")
                    .document(reminderId)
                    .update("status", status)
                    .get();

            System.out.println(
                    "Reminder status updated successfully!"
            );

        } catch (InterruptedException | ExecutionException e) {

            e.printStackTrace();
        }
    }
}