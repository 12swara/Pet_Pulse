package com.impulse_code.dao.ownerdao;

import java.util.ArrayList;
import java.util.List;

import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;
import com.google.cloud.firestore.SetOptions;
import com.impulse_code.config.FirebaseConfig;
import com.impulse_code.model.ownermodel.ApointmentModel;

public class ApointmentDAO {


    private Firestore db = FirebaseConfig.getFirestore();


    // CREATE - Save Appointment
    public void saveAppointment(ApointmentModel appointment) {

        try {

            db.collection("Apointment")
                    .document(appointment.getAppointmentId())
                    .set(appointment)
                    .get();

            System.out.println("Appointment saved successfully!");

        } catch (Exception e) {

            e.printStackTrace();
        }
    }


    // READ - Get Single Appointment
    public ApointmentModel getAppointment(String appointmentId) {

        try {

            DocumentSnapshot document =
                    db.collection("Apointment")
                            .document(appointmentId)
                            .get()
                            .get();

            if (document.exists()) {

                return document.toObject(ApointmentModel.class);

            } else {

                System.out.println("Appointment not found!");
                return null;
            }

        } catch (Exception e) {

            e.printStackTrace();
            return null;
        }
    }


    // READ - Get All Appointments of One Animal
    public List<ApointmentModel> getAnimalAppointments(
            String animalHealthId) {

        List<ApointmentModel> appointmentList =
                new ArrayList<>();

        try {

            QuerySnapshot documents =
                    db.collection("Apointment")
                            .whereEqualTo(
                                    "animalHealthId",
                                    animalHealthId
                            )
                            .get()
                            .get();

            for (QueryDocumentSnapshot document
                    : documents.getDocuments()) {

                ApointmentModel appointment =
                        document.toObject(ApointmentModel.class);

                appointmentList.add(appointment);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return appointmentList;
    }


    // UPDATE - Update Appointment Status
    public void updateAppointmentStatus(
            String appointmentId,
            String appointmentStatus) {

        try {

            db.collection("Apointment")
                    .document(appointmentId)
                    .update(
                            "appointmentStatus",
                            appointmentStatus
                    )
                    .get();

            System.out.println(
                    "Appointment status updated successfully!"
            );

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}