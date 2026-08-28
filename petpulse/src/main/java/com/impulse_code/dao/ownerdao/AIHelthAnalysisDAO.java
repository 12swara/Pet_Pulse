package com.impulse_code.dao.ownerdao;

import java.util.ArrayList;
import java.util.List;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;
import com.impulse_code.config.FirebaseConfig;
import com.impulse_code.model.ownermodel.AIHelthAnalysisModel;

public class AIHelthAnalysisDAO {

     private Firestore db = FirebaseConfig.getFirestore();


    // CREATE - Save AI Analysis
    public void saveAnalysis(AIHelthAnalysisModel analysis) {

        try {

            db.collection("AIHealthAnalysis")
                    .document(analysis.getAnalysisId())
                    .set(analysis)
                    .get();

            System.out.println("AI Analysis saved successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    // READ - Get Single Analysis
    public AIHelthAnalysisModel getAnalysis(String analysisId) {

        try {

            DocumentSnapshot document =
                    db.collection("AIHealthAnalysis")
                            .document(analysisId)
                            .get()
                            .get();

            if (document.exists()) {

                return document.toObject(AIHelthAnalysisModel.class);

            } else {

                System.out.println("Analysis not found!");
                return null;
            }

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }


    // READ - Get Analysis History of One Animal
    public List<AIHelthAnalysisModel> getAnimalAnalysis(String analysisId) {

        List<AIHelthAnalysisModel> analysisList = new ArrayList<>();

        try {

            QuerySnapshot documents =
                    db.collection("AIHealthAnalysis")
                            .whereEqualTo("healthId", analysisId)
                            .get()
                            .get();

            for (QueryDocumentSnapshot document
                    : documents.getDocuments()) {

                AIHelthAnalysisModel analysis =
                        document.toObject(AIHelthAnalysisModel.class);

                analysisList.add(analysis);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return analysisList;
    }
}
    
