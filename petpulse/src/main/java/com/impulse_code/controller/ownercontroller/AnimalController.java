package com.impulse_code.controller.ownercontroller;

import com.impulse_code.dao.ownerdao.AnimalDAO;
import com.impulse_code.model.ownermodel.AnimalModel;

public class AnimalController {
    
    AnimalDAO dao = new AnimalDAO();

    public void addAnimal(
            String name,
            String breed,
            String healthId,
            String category,
            String healthStatus,
            String vaccinationStatus,
            String imagePath) {

        AnimalModel animal = new AnimalModel(
                name,
                breed,
                healthId,
                category,
                healthStatus,
                vaccinationStatus,
                imagePath);

        dao.saveAnimal(animal);
    }

    // GET SINGLE ANIMAL
    public AnimalModel getAnimal(String animalId) {

        return dao.getAnimal(animalId);
    }


    // UPDATE ANIMAL
    public void updateAnimal(
            String name,
            String breed,
            String healthId,
            String category,
            String healthStatus,
            String vaccinationStatus,
            String imagePath) {

        AnimalModel animal = new AnimalModel(
                name,
                breed,
                healthId,
                category,
                healthStatus,
                vaccinationStatus,
                imagePath
        );

        dao.updateAnimal(animal);
    }


    // DELETE ANIMAL
    public void deleteAnimal(String animalId) {

        dao.deleteAnimal(animalId);
    }
}



