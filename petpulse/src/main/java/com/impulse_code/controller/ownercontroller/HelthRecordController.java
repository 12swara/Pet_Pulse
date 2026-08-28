package com.impulse_code.controller.ownercontroller;

import java.util.List;

import com.impulse_code.dao.ownerdao.HelthRecordDAO;
import com.impulse_code.model.ownermodel.HelthRecordModel;



public class HelthRecordController {

     HelthRecordDAO dao = new HelthRecordDAO();


    public void addHealthRecord(
            String healthId,
            String animalId,
            String animalName,
            double weight,
            double temperature,
            String symptoms,
            String diagnosis,
            String healthStatus,
            String treatment,
            String recommendation,
            String recordDate) {

        HelthRecordModel healthRecord = new HelthRecordModel(
                healthId,
                animalId,
                animalName,
                weight,
                temperature,
                symptoms,
                diagnosis,
                healthStatus,
                treatment,
                recommendation,
                recordDate
        );

        dao.saveHealthRecord(healthRecord);
    }


    public HelthRecordModel getHealthRecord(String healthId) {

        return dao.getHealthRecord(healthId);
    }


    public List<HelthRecordModel> getAnimalHealthRecords(
            String animalId) {

        return dao.getAnimalHealthRecords(animalId);
    }
}
    

