package com.impulse_code.dao.ownerdao;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;

import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;
import com.impulse_code.config.FirebaseConfig;
import com.impulse_code.model.ownermodel.VeternerianModel;


public class VeternerianDAO {


    private Firestore db = FirebaseConfig.getFirestore();


    // CREATE - Save Veterinarian
    public void saveVeterinarian(VeternerianModel veterinarian) {

        try {

            db.collection("Veterinarian")
                    .document(String.valueOf(
                            veterinarian.getVeterinarianId()
                    ))
                    .set(veterinarian)
                    .get();

            System.out.println(
                    "Veterinarian saved successfully!"
            );

        } catch (InterruptedException | ExecutionException e) {

            e.printStackTrace();
        }
    }


    // READ - Get All Veterinarians
    public List<VeternerianModel> getAllVeterinarians() {

        List<VeternerianModel> veterinarianList =
                new ArrayList<>();

        try {

            QuerySnapshot documents =
                    db.collection("Veterinarian")
                            .get()
                            .get();

            for (QueryDocumentSnapshot document
                    : documents.getDocuments()) {

                VeternerianModel veterinarian =
                        document.toObject(VeternerianModel.class);

                veterinarianList.add(veterinarian);
            }

        } catch (InterruptedException | ExecutionException e) {

            e.printStackTrace();
        }

        return veterinarianList;
    }


    // READ - Get Single Veterinarian
    public VeternerianModel getVeterinarian(int veterinarianId) {

        try {

            DocumentSnapshot document =
                    db.collection("Veterinarian")
                            .document(
                                    String.valueOf(veterinarianId)
                            )
                            .get()
                            .get();

            if (document.exists()) {

                return document.toObject(
                        VeternerianModel.class
                );

            } else {

                System.out.println(
                        "Veterinarian not found!"
                );

                return null;
            }

        } catch (InterruptedException | ExecutionException e) {

            e.printStackTrace();

            return null;
        }
    }
    }
