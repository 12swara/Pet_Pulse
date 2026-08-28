package com.impulse_code.controller.ownercontroller;

import java.util.List;

import com.impulse_code.dao.ownerdao.VaccinationDAO;
import com.impulse_code.model.ownermodel.VaccinationModel;


public class VaccinationController {

     VaccinationDAO dao = new VaccinationDAO();


    // CREATE - Add Vaccination
    public void addVaccination(
            String vaccinationId,
            String animalName,
            String healthId,
            String vaccineName,
            String vaccinationDate,
            String status) {

        VaccinationModel vaccination = new VaccinationModel(
                vaccinationId,
                animalName,
                healthId,
                vaccineName,
                vaccinationDate,
                status
        );

        dao.saveVaccination(vaccination);
    }


    // READ - Get All Vaccinations
    public List<VaccinationModel> getAllVaccinations() {

        return dao.getAllVaccinations();
    }


    // UPDATE - Update Vaccination Status
    public void updateVaccinationStatus(
            String vaccinationId,
            String status) {

        dao.updateVaccinationStatus(
                vaccinationId,
                status
        );
    }
}
    

