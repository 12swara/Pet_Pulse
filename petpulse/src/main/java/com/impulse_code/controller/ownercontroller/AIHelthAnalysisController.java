package com.impulse_code.controller.ownercontroller;

import java.util.List;

import com.impulse_code.dao.ownerdao.AIHelthAnalysisDAO;
import com.impulse_code.model.ownermodel.AIHelthAnalysisModel;


public class AIHelthAnalysisController {

     private AIHelthAnalysisDAO dao =  new AIHelthAnalysisDAO();

    // CREATE - Save AI Analysis
    public void saveAnalysis(
            String analysisId,
            String healthId,
            String symptoms,
            String otherSymptoms,
            String analysisResult) {

        AIHelthAnalysisModel analysis = new AIHelthAnalysisModel(
                        analysisId,
                        healthId,
                        symptoms,
                        otherSymptoms,
                        analysisResult
                );

        dao.saveAnalysis(analysis);
    }


    // READ - Get Single Analysis
    public AIHelthAnalysisModel getAnalysis(
            String analysisId) {

        return dao.getAnalysis(analysisId);
    }


    // READ - Get All Analysis of One Animal
    public List<AIHelthAnalysisModel> getAnimalAnalysis(
            String healthId) {

        return dao.getAnimalAnalysis(healthId);
    }
}
    
