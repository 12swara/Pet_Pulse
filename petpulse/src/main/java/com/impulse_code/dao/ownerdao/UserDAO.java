package com.impulse_code.dao.ownerdao;

import java.util.concurrent.ExecutionException;


import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;
import com.impulse_code.config.FirebaseConfig;
import com.impulse_code.model.ownermodel.UserModel;


public class UserDAO {

      private Firestore db = FirebaseConfig.getFirestore();


    // CREATE - Save User
    public void saveUser(UserModel user) {

        try {

            db.collection("User")
                    .document(String.valueOf(user.getUserId()))
                    .set(user)
                    .get();

            System.out.println("User saved successfully!");

        } catch (InterruptedException | ExecutionException e) {

            e.printStackTrace();
        }
    }


    // READ - Get User
    public UserModel getUser(int userId) {

        try {

            DocumentSnapshot document =
                    db.collection("User")
                            .document(String.valueOf(userId))
                            .get()
                            .get();

            if (document.exists()) {

                return document.toObject(UserModel.class);

            } else {

                System.out.println("User not found!");
                return null;
            }

        } catch (InterruptedException | ExecutionException e) {

            e.printStackTrace();
            return null;
        }
    }


    // UPDATE - Update User Profile
    public void updateUser(UserModel user) {

        try {

            db.collection("User")
                    .document(String.valueOf(user.getUserId()))
                    .set(user)
                    .get();

            System.out.println("User updated successfully!");

        } catch (InterruptedException | ExecutionException e) {

            e.printStackTrace();
        }
    }
}