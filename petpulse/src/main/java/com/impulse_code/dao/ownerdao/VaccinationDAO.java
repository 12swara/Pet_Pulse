package com.impulse_code.dao.ownerdao;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;
import com.impulse_code.config.FirebaseConfig;
import com.impulse_code.model.ownermodel.VaccinationModel;


public class VaccinationDAO {
    private Firestore db = FirebaseConfig.getFirestore();


    // CREATE - Save Vaccination
    public void saveVaccination(VaccinationModel vaccination) {

        try {

            db.collection("Vaccination")
                    .document(vaccination.getVaccinationId())
                    .set(vaccination)
                    .get();

            System.out.println(
                    "Vaccination saved successfully!"
            );

        } catch (InterruptedException | ExecutionException e) {

            e.printStackTrace();
        }
    }


    // READ - Get All Vaccinations
    public List<VaccinationModel> getAllVaccinations() {

        List<VaccinationModel> vaccinationList =
                new ArrayList<>();

        try {

            QuerySnapshot documents =
                    db.collection("Vaccination")
                            .get()
                            .get();

            for (QueryDocumentSnapshot document
                    : documents.getDocuments()) {

                VaccinationModel vaccination =
                        document.toObject(VaccinationModel.class);

                vaccinationList.add(vaccination);
            }

        } catch (InterruptedException | ExecutionException e) {

            e.printStackTrace();
        }

        return vaccinationList;
    }


    // UPDATE - Update Vaccination Status
    public void updateVaccinationStatus(
            String vaccinationId,
            String status) {

        try {

            db.collection("Vaccination")
                    .document(vaccinationId)
                    .update("status", status)
                    .get();

            System.out.println(
                    "Vaccination status updated successfully!"
            );

        } catch (InterruptedException | ExecutionException e) {

            e.printStackTrace();
        }
    }
}