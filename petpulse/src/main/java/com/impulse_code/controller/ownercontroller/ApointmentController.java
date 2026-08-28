package com.impulse_code.controller.ownercontroller;

import java.util.List;

import com.impulse_code.dao.ownerdao.ApointmentDAO;
import com.impulse_code.model.ownermodel.ApointmentModel;


public class ApointmentController {

     ApointmentDAO dao = new ApointmentDAO();


    public void addAppointment(
            String appointmentId,
            String animalName,
            String animalBreed,
            String animalHealthId,
            String animalImage,
            String veterinarianName,
            String veterinarianSpecialization,
            String appointmentDate,
            String appointmentTime,
            String appointmentStatus) {

        ApointmentModel appointment = new ApointmentModel(
                appointmentId,
                animalName,
                animalBreed,
                animalHealthId,
                animalImage,
                veterinarianName,
                veterinarianSpecialization,
                appointmentDate,
                appointmentTime,
                appointmentStatus
        );

        dao.saveAppointment(appointment);
    }


    public ApointmentModel getAppointment(
            String appointmentId) {

        return dao.getAppointment(appointmentId);
    }


    public List<ApointmentModel> getAnimalAppointments(
            String animalHealthId) {

        return dao.getAnimalAppointments(animalHealthId);
    }


    public void updateAppointmentStatus(
            String appointmentId,
            String appointmentStatus) {

        dao.updateAppointmentStatus(
                appointmentId,
                appointmentStatus
        );
    }
}
    
