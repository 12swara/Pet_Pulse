package com.impulse_code.controller.ownercontroller;

import com.impulse_code.dao.ownerdao.UserDAO;
import com.impulse_code.model.ownermodel.UserModel;

public class UserController {

     UserDAO dao = new UserDAO();

    // CREATE - Add User
    public void addUser(
            int userId,
            String name,
            String email,
            String phone,
            String address) {

        UserModel user = new UserModel(
                userId,
                name,
                email,
                phone,
                address);

        dao.saveUser(user);
    }


    // READ - Get User
    public UserModel getUser(int userId) {

        return dao.getUser(userId);
    }

    // UPDATE - Update User
    public void updateUser(
            int userId,
            String name,
            String email,
            String phone,
            String address) {

        UserModel user = new UserModel(
                userId,
                name,
                email,
                phone,
                address);

        dao.updateUser(user);
    }
}
    

