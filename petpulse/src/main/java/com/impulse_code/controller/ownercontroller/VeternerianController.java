package com.impulse_code.controller.ownercontroller;

import java.util.List;

import com.impulse_code.dao.ownerdao.VeternerianDAO;
import com.impulse_code.model.ownermodel.VeternerianModel;


public class VeternerianController {

     VeternerianDAO dao = new VeternerianDAO();

    // CREATE - Add Veterinarian
    public void addVeterinarian(
            int veterinarianId,
            String doctorName,
            String specialization,
            String clinicName,
            String phone,
            String email,
            String address,
            int experience,
            String availableTime) {

        VeternerianModel veterinarian = new VeternerianModel(
                veterinarianId,
                doctorName,
                specialization,
                clinicName,
                phone,
                email,
                address,
                experience,
                availableTime
        );

        dao.saveVeterinarian(veterinarian);
    }


    // READ - Get All Veterinarians
    public List<VeternerianModel> getAllVeterinarians() {

        return dao.getAllVeterinarians();
    }


    // READ - Get Single Veterinarian
    public VeternerianModel getVeterinarian(int veterinarianId) {

        return dao.getVeterinarian(veterinarianId);
    }
}