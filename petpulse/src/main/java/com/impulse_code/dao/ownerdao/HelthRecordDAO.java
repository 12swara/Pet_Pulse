package com.impulse_code.dao.ownerdao;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;

import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;
import com.impulse_code.config.FirebaseConfig;
import com.impulse_code.model.ownermodel.HelthRecordModel;


public class HelthRecordDAO {

    private Firestore db = FirebaseConfig.getFirestore();


    // CREATE - Save Health Record
    public void saveHealthRecord(HelthRecordModel healthRecord) {

        try {

            db.collection("HelthRecord")
                    .document(healthRecord.getHealthId())
                    .set(healthRecord)
                    .get();

            System.out.println(
                    "Health Record saved successfully!"
            );

        } catch (InterruptedException | ExecutionException e) {

            e.printStackTrace();
        }
    }


    // READ - Get Single Health Record
    public HelthRecordModel getHealthRecord(String healthId) {

        try {

            DocumentSnapshot document =
                    db.collection("HelthRecord")
                            .document(healthId)
                            .get()
                            .get();

            if (document.exists()) {

                return document.toObject(HelthRecordModel.class);

            } else {

                System.out.println("Health Record not found!");
                return null;
            }

        } catch (InterruptedException | ExecutionException e) {

            e.printStackTrace();
            return null;
        }
    }


    // READ - Get All Health Records of One Animal
    public List<HelthRecordModel> getAnimalHealthRecords(
            String animalId) {

        List<HelthRecordModel> healthRecordList =
                new ArrayList<>();

        try {

            QuerySnapshot documents =
                    db.collection("HelthRecord")
                            .whereEqualTo(
                                    "animalId",
                                    animalId
                            )
                            .get()
                            .get();

            for (QueryDocumentSnapshot document
                    : documents.getDocuments()) {

                HelthRecordModel healthRecord =
                        document.toObject(HelthRecordModel.class);
                healthRecordList.add(healthRecord);
            }

        } catch (InterruptedException | ExecutionException e) {

            e.printStackTrace();
        }

        return healthRecordList;
    }
}

    

