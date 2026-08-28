package com.impulse_code.dao.ownerdao;

import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;
import com.impulse_code.config.FirebaseConfig;
import com.impulse_code.model.ownermodel.AIHelthAssistanceModel;


public class AIHelthAssistanceDAO {


 private Firestore db = FirebaseConfig.getFirestore();

 
    // SAVE AI HEALTH ASSISTANCE
    public void saveAIHelthAssistance(AIHelthAssistanceModel assistance) {

        try {
            db.collection("AIHelthAssistance")
                    .document(assistance.getAnimalId())
                    .set(assistance)
                    .get();

            System.out.println( "AI Health Assistance saved successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    // GET AI HEALTH ASSISTANCE
    public AIHelthAssistanceModel getAIHelthAssistance(
            String animalId) {

        try {

            DocumentSnapshot document =
                    db.collection("AIHelthAssistance")
                            .document(animalId)
                            .get()
                            .get();

            if (document.exists()) {

                return document.toObject(
                        AIHelthAssistanceModel.class
                );

            } else {
                System.out.println("AI Health Assistance not found!");
                return null;
            }

        } catch (Exception e) {
            e.printStackTrace();

            return null;
        }
    }
}