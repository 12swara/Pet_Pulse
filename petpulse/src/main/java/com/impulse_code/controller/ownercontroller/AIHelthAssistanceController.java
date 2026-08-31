package com.impulse_code.controller.ownercontroller;

import com.impulse_code.dao.ownerdao.AIHelthAssistanceDAO;
import com.impulse_code.model.ownermodel.AIHelthAssistanceModel;

public class AIHelthAssistanceController {
    
     private AIHelthAssistanceDAO dao = new AIHelthAssistanceDAO();


    // CREATE - Save AI Health Assistance
    public void saveAIHelthAssistance(
            AIHelthAssistanceModel assistance) {

        dao.saveAIHelthAssistance(assistance);
    }

    // READ - Get AI Health Assistanc
    public AIHelthAssistanceModel getAIHelthAssistance(
            String animalId) {

        return dao.getAIHelthAssistance(animalId);
    }
}
