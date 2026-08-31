package com.impulse_code.dao.ownerdao;

import java.util.concurrent.ExecutionException;


import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.SetOptions;
import com.google.cloud.firestore.WriteResult;
import com.impulse_code.config.FirebaseConfig;
import com.impulse_code.model.ownermodel.AnimalModel;

public class AnimalDAO {

 private Firestore db = FirebaseConfig.getFirestore();

    // CREATE - Animal save
    public void saveAnimal(AnimalModel animal) {

        try {
            //String animalId = animal.getAnimalId();
            db.collection("Animal")
                .document(String.valueOf(animal.getHealthId()))
                .create(animal);

            System.out.println("Animal saved successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // READ - Animal get
    public AnimalModel getAnimal(String helthId) {

        try {

            DocumentSnapshot document =
                    db.collection("animals")
                      .document(helthId)
                      .get()
                      .get();

            if (document.exists()) {

                return document.toObject(AnimalModel.class);

            } else {

                System.out.println("Animal not found!");
                return null;
            }

        } catch (InterruptedException | ExecutionException e) {

            e.printStackTrace();
            return null;
        }
    }

    // UPDATE - Animal update
    public void updateAnimal(AnimalModel animal) {

        try {

            ApiFuture<WriteResult> future =
                    db.collection("animals")
                      .document(animal.getHealthId())
                      .set(animal, SetOptions.merge());

            future.get();

            System.out.println("Animal updated successfully!");

        } catch (InterruptedException | ExecutionException e) {

            e.printStackTrace();
        }
    }

    // DELETE - Animal delete
    public void deleteAnimal(String helthId) {

        try {

            ApiFuture<WriteResult> future =
                    db.collection("animals")
                      .document(helthId)
                      .delete();

            future.get();

            System.out.println("Animal deleted successfully!");

        } catch (InterruptedException | ExecutionException e) {

            e.printStackTrace();
        }
    }
}
    

