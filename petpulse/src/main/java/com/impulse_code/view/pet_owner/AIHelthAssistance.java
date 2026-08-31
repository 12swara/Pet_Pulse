package com.impulse_code.view.pet_owner;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;


public class AIHelthAssistance {


        public StackPane getAIhelthAssistance() {

         ImageView imageView = new ImageView(new Image("assets/images/backimage.jpeg"));

        // CENTER CONTENT
                        VBox content = new VBox(25);
                        content.setPadding(new Insets(30));
                        content.setStyle(
                        "-fx-background-image: url('assets/images/backimage.jpeg');" +
                        "-fx-background-size: cover;" +
                        "-fx-background-position: center center;" +
                        "-fx-background-repeat: no-repeat;");

                        // AI HEADER CARD
                VBox aiHeader = new VBox(7);
                aiHeader.setPadding( new Insets(25, 28, 25, 28));
                aiHeader.setPrefWidth(1000);
                aiHeader.setPrefHeight(160);
                aiHeader.setStyle(
                        "-fx-background-color:white;" +
                        "-fx-background-radius:22px;" +
                        "-fx-border-color:#E3CDAA;" +
                        "-fx-border-radius:22px;"+"-fx-border-color: black;" +
                                "-fx-border-width: 2px;" +
                                "-fx-border-radius: 20px;");


                // Small green label
                Label aiTag = new Label( "✣  PetPulse Intelligence");
                aiTag.setStyle(
                        "-fx-text-fill:#67921C;" +
                        "-fx-background-color:#EEF5DF;" +
                        "-fx-background-radius:15px;" +
                        "-fx-padding:6px 12px;" +
                        "-fx-font-size:11px;" +
                        "-fx-font-weight:bold;");

                // Main title
                Label aiTitle = new Label( "PetPulse AI Health Assistant");
                aiTitle.setStyle(
                        "-fx-text-fill:#432A1E;" +
                        "-fx-font-size:28px;" +
                        "-fx-font-weight:bold;");


                // Subtitle
                Label aiSubtitle = new Label( "Understand symptoms. Act earlier.");
                aiSubtitle.setStyle(
                        "-fx-text-fill:#806557;" +
                        "-fx-font-size:14px;");

                aiHeader.getChildren().addAll(
                        aiTag,
                        aiTitle,
                        aiSubtitle);


                // MAIN ROW
                HBox mainRow = new HBox(22);
                mainRow.setAlignment( Pos.TOP_LEFT);



                // LEFT SYMPTOMS CARD
                VBox symptomsCard = new VBox(18);
                symptomsCard.setPadding(new Insets(28));
                symptomsCard.setPrefWidth(755);
                symptomsCard.setPrefHeight(405);
                symptomsCard.setStyle(
                        "-fx-background-color:white;" +
                        "-fx-background-radius:22px;" +
                        "-fx-border-color:#E3CDAA;" +
                        "-fx-border-radius:22px;"+"-fx-border-color: black;" +
                                "-fx-border-width: 2px;" +
                                "-fx-border-radius: 20px;");


                // Heading
                Label symptomsTitle = new Label("Select observed symptoms" );
                symptomsTitle.setStyle(
                        "-fx-text-fill:#432A1E;" +
                        "-fx-font-size:17px;" +
                        "-fx-font-weight:bold;");


                // SYMPTOM BUTTONS
                Button fever = new Button("Fever");
                Button weakness = new Button("Weakness");
                Button appetite = new Button("Loss of Appetite");
                Button diarrhea = new Button("Diarrhea");
                Button cough = new Button("Cough");
                Button skin = new Button("Skin Problem");
                Button limping = new Button("Limping");
                Button milk = new Button("Reduced Milk Production");
                Button breathing = new Button("Breathing Difficulty");


                // Selected buttons
                fever.setStyle(
                        "-fx-background-color: white;" +
                        "-fx-text-fill:#67921C;" +
                        "-fx-border-color:#67921C;" +
                        "-fx-border-radius:20px;" +
                        "-fx-background-radius:20px;" +
                        "-fx-font-size:12px;" +
                        "-fx-padding:9px 15px;"+"-fx-border-color: black;" +
                                "-fx-border-width: 1px;" +
                                "-fx-border-radius: 20px;");

                weakness.setStyle(
                        "-fx-background-color: white;" +
                        "-fx-text-fill:#67921C;" +
                        "-fx-border-color:#67921C;" +
                        "-fx-border-radius:20px;" +
                        "-fx-background-radius:20px;" +
                        "-fx-font-size:12px;" +
                        "-fx-padding:9px 15px;"+"-fx-border-color: black;" +
                                "-fx-border-width: 1px;" +
                                "-fx-border-radius: 20px;");


                // Normal symptom buttons
                String normalSymptomStyle =
                        "-fx-background-color:white;" +
                        "-fx-text-fill:#765C4E;" +
                        "-fx-border-color:#DFCBA9;" +
                        "-fx-border-radius:20px;" +
                        "-fx-background-radius:20px;" +
                        "-fx-font-size:12px;" +
                        "-fx-padding:9px 15px;"+"-fx-border-color: black;" +
                                "-fx-border-width: 1px;" +
                                "-fx-border-radius: 20px;";

                appetite.setStyle(normalSymptomStyle);
                diarrhea.setStyle(normalSymptomStyle);
                cough.setStyle(normalSymptomStyle);
                skin.setStyle(normalSymptomStyle);
                limping.setStyle(normalSymptomStyle);
                milk.setStyle(normalSymptomStyle);
                breathing.setStyle(normalSymptomStyle);

                Button[] allButtons = {
        fever,
        weakness,
        appetite,
        diarrhea,
        cough,
        skin,
        limping,
        milk,
        breathing
};

for (Button button : allButtons) {

    button.setOnAction(e -> {

        if (button.getStyle().contains("#8ecca0")) {

            button.setStyle(
                "-fx-background-color: white;" +
                "-fx-text-fill:#765C4E;" +
                "-fx-border-color: #d9d9d9;" +
                "-fx-background-radius: 20px;" +
                "-fx-border-radius: 20px;" +
                "-fx-font-size:12px;" +
                "-fx-padding:9px 15px;"
            );

        } else {

            button.setStyle(
                "-fx-background-color: #7fbb90;" +
                "-fx-text-fill: white;" +
                "-fx-border-color:#68c983;" +
                "-fx-background-radius: 20px;" +
                "-fx-border-radius: 20px;" +
                "-fx-font-size:12px;" +
                "-fx-padding:9px 15px;"
            );
        }
    });
}



                // SYMPTOM ROW 1
                HBox symptomRow1 = new HBox(10);
                symptomRow1.setAlignment(  Pos.CENTER_LEFT);
                symptomRow1.getChildren().addAll(
                        fever,
                        weakness,
                        appetite,
                        diarrhea,
                        cough,
                        skin,
                        limping);


                // SYMPTOM ROW 2
                HBox symptomRow2 = new HBox(10);
                symptomRow2.setAlignment(Pos.CENTER_LEFT);
                symptomRow2.getChildren().addAll(
                        milk,
                        breathing);


                // ANYTHING ELSE
                Label anythingElse = new Label(  "Anything else?" );
                anythingElse.setStyle(
                        "-fx-text-fill:#432A1E;" +
                        "-fx-font-size:13px;" +
                        "-fx-font-weight:bold;");


                TextArea otherSymptoms = new TextArea();
                otherSymptoms.setPromptText( "Tell us anything else you've noticed..." );
                otherSymptoms.setPrefWidth(700);
                otherSymptoms.setPrefHeight(105);
                otherSymptoms.setWrapText(true);
                otherSymptoms.setStyle(
                        "-fx-background-color:white;" +
                        "-fx-border-color:#DFCBA9;" +
                        "-fx-border-radius:18px;" +
                        "-fx-background-radius:18px;" +
                        "-fx-text-fill:#432A1E;" +
                        "-fx-prompt-text-fill:#A88C79;" +
                        "-fx-font-size:13px;" +
                        "-fx-padding:12px;"+"-fx-border-color: black;" +
                                "-fx-border-width: 1px;" +
                                "-fx-border-radius: 20px;");


                // ANALYZE BUTTON
                Button analyzeButton = new Button("✣  Analyze Symptoms");
                analyzeButton.setMaxWidth( Double.MAX_VALUE);
                analyzeButton.setPrefHeight(45);
                analyzeButton.setStyle(
                        "-fx-background-color:#67921C;" +
                        "-fx-text-fill:white;" +
                        "-fx-background-radius:20px;" +
                        "-fx-font-size:13px;" +
                        "-fx-font-weight:bold;"+"-fx-border-color: black;" +
                                "-fx-border-width: 1px;" +
                                "-fx-border-radius: 20px;");

                // ANALYZE ACTION
                analyzeButton.setOnAction(event -> {
                        System.out.println(  "Analyze Symptoms clicked");
                        BookVeternery bookVeternery = new BookVeternery();
                        StackPane bookveternerypage = bookVeternery.getBooVeterneryanalyzeSymptoms();
                        //content.getChildren().setAll(bookveternerypage.getChildren());
                        content.getChildren().clear();
                        content.getChildren().add(bookveternerypage);  
                });



                // ADD LEFT CARD CONTEN
                symptomsCard.getChildren().addAll(
                        symptomsTitle,
                        symptomRow1,
                        symptomRow2,
                        anythingElse,
                        otherSymptoms,
                        analyzeButton);



                // RIGHT SELECTED ANIMAL CARD
                VBox animalCard = new VBox(10);
                animalCard.setPadding( new Insets(20) );
                animalCard.setPrefWidth(300);
                animalCard.setPrefHeight(335);
                animalCard.setStyle(
                        "-fx-background-color:white;" +
                        "-fx-background-radius:22px;" +
                        "-fx-border-color:#E3CDAA;" +
                        "-fx-border-radius:22px;"+
                        "-fx-border-color: black;" +
                                "-fx-border-width: 1px;" +
                                "-fx-border-radius: 20px;");


                // Selected animal label
                Label selectedAnimal = new Label("SELECTED ANIMAL");
                selectedAnimal.setStyle(
                        "-fx-text-fill:#806557;" +
                        "-fx-font-size:11px;" +
                        "-fx-font-weight:bold;");


                // COW IMAGE
                ImageView cowImage = new ImageView();
                Image cow = new Image( "assets/images/cow.png");
                cowImage.setImage(cow);
                cowImage.setFitWidth(300);
                cowImage.setFitHeight(155);
                cowImage.setPreserveRatio(false);
                cowImage.setStyle( "-fx-background-radius:18px;");

                // ANIMAL NAME
                Label animalName = new Label(  "Lakshmi");
                animalName.setStyle(
                        "-fx-text-fill:#432A1E;" +
                        "-fx-font-size:17px;" +
                        "-fx-font-weight:bold;" );


                // Animal type
                Label animalType = new Label( "Gir Cow");
                animalType.setStyle(
                        "-fx-text-fill:#806557;" +
                        "-fx-font-size:13px;");


                // ANIMAL ID
                Label animalId = new Label( "PP-COW-1024");
                animalId.setStyle(
                        "-fx-text-fill:#86674F;" +
                        "-fx-background-color:#F1E8D7;" +
                        "-fx-background-radius:12px;" +
                        "-fx-font-size:10px;" +
                        "-fx-padding:5px 9px;");


                // CHANGE / VIEW PROFILE BUTTON
                Button viewProfile = new Button("Change / View Profile");
                viewProfile.setMaxWidth(  Double.MAX_VALUE);
                viewProfile.setPrefHeight(35);
                viewProfile.setStyle(
                        "-fx-background-color:white;" +
                        "-fx-border-color:#DDC9A9;" +
                        "-fx-border-radius:20px;" +
                        "-fx-background-radius:20px;" +
                        "-fx-text-fill:#432A1E;" +
                        "-fx-font-size:12px;" +
                        "-fx-font-weight:bold;"+"-fx-border-color: black;" +
                                "-fx-border-width: 1px;" +
                                "-fx-border-radius: 20px;");

                viewProfile.setOnAction(event -> {
                        System.out.println(  "Change / View Profile");
                        LakshmiDigitalHelthprofile lakshmi = new LakshmiDigitalHelthprofile();
                        StackPane  LDH = lakshmi.getlakshmiHealthProfile();
                         content.getChildren().clear();
                        content.getChildren().add(LDH);

                });

        

                // ADD RIGHT CARD CONTENT
                animalCard.getChildren().addAll(
                        selectedAnimal,
                        cowImage,
                        animalName,
                        animalType,
                        animalId,
                        viewProfile);


                // ADD BOTH CARDS
                mainRow.getChildren().addAll(
                        symptomsCard,
                        animalCard);

                // ADD EVERYTHING
                content.getChildren().addAll(
                        aiHeader,
                        mainRow);


                StackPane centerPane = new StackPane();
                                centerPane.getChildren().addAll(content);
                                imageView.fitWidthProperty().bind(centerPane.widthProperty());
                                imageView.fitHeightProperty().bind(centerPane.heightProperty());
                                // content.prefWidthProperty().bind(centerPane.widthProperty());
                                // content.prefHeightProperty().bind(centerPane.heightProperty());
                                // content.getChildren().add(centerPane);

                                return centerPane;
                }
}