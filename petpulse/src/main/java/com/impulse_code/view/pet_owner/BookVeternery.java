package com.impulse_code.view.pet_owner;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;


public class BookVeternery {


   public StackPane getBooVeterneryanalyzeSymptoms() {

        StackPane centerPane = new StackPane();
        ImageView imageView = new ImageView(new Image("assets/images/backimage.jpeg"));


        // MAIN CONTENT
        VBox content = new VBox(22);
        content.setPadding(new Insets(28));
        content.setPrefWidth(1100);
        content.setPrefHeight(750);
        content.setStyle(
                "-fx-background-size: cover;" +
                "-fx-background-position: center center;" +
                "-fx-background-repeat: no-repeat;");


        // TOP AI HEADER
        VBox aiHeader = new VBox(10);
        aiHeader.setPrefWidth(1100);
        aiHeader.setPrefHeight(158);
        aiHeader.setPadding(new Insets(25));
        aiHeader.setStyle(
                "-fx-background-color:white;" +
                "-fx-background-radius:22px;" +
                "-fx-border-color:#E4D2AE;" +
                "-fx-border-radius:22px;"+"-fx-border-color: black;" +
                                                        "-fx-border-width: 2px;" +
                                                        "-fx-border-radius: 20px;");

        // PetPulse Intelligence badge
        Label intelligence = new Label("✧  PetPulse Intelligence");
        intelligence.setStyle(
                "-fx-background-color:#EEF5D8;" +
                "-fx-text-fill:#68951C;" +
                "-fx-font-size:13px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:18px;" +
                "-fx-padding:7px 12px;");


        // Main title
        Label aiTitle = new Label("PetPulse AI Health Assistant");
        aiTitle.setStyle(
                "-fx-text-fill:#432A1E;" +
                "-fx-font-size:27px;" +
                "-fx-font-weight:bold;");


        // Subtitle
        Label aiSubtitle = new Label( "Understand symptoms. Act earlier.");
        aiSubtitle.setStyle(
                "-fx-text-fill:#806557;" +
                "-fx-font-size:14px;");

        aiHeader.getChildren().addAll(
                intelligence,
                aiTitle,
                aiSubtitle);

        
        // MAIN AREA
        HBox mainArea = new HBox(22);
        mainArea.setPrefWidth(1100);
        mainArea.setPrefHeight(525);


        // LEFT - AI HEALTH SUMMARY
        VBox healthSummary = new VBox(18);
        healthSummary.setPrefWidth(785);
        healthSummary.setPrefHeight(525);
        healthSummary.setPadding(new Insets(25));
        healthSummary.setStyle(
                "-fx-background-color:white;" +
                "-fx-background-radius:22px;" +
                "-fx-border-color:#E4D2AE;" +
                "-fx-border-radius:22px;" +"-fx-border-color: black;" +
                                                        "-fx-border-width: 2px;" +
                                                        "-fx-border-radius: 20px;");


        // SUMMARY TITLE ROW
        HBox summaryTitleRow = new HBox();
        summaryTitleRow.setAlignment(Pos.CENTER_LEFT);
        Label summaryTitle = new Label("AI Health Summary");
        summaryTitle.setStyle(
                "-fx-text-fill:#432A1E;" +
                "-fx-font-size:18px;" +
                "-fx-font-weight:bold;");

        Region titleSpacer = new Region();
        HBox.setHgrow(titleSpacer,javafx.scene.layout.Priority.ALWAYS);

        Label urgency = new Label("⚠  URGENCY: MODERATE");
        urgency.setStyle(
                "-fx-background-color:#F9EBCB;" +
                "-fx-text-fill:#D49317;" +
                "-fx-font-size:12px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:18px;" +
                "-fx-padding:7px 13px;");

        summaryTitleRow.getChildren().addAll(
                summaryTitle,
                titleSpacer,
                urgency);


        // DESCRIPTIO
        Label description = new Label(
                "Based on fever and weakness reported for Lakshmi (Gir Cow), "
                + "the symptoms suggest an active infection process that "
                + "should be examined soon."
        );

        description.setWrapText(true);
        description.setPrefWidth(720);
        description.setStyle(
                "-fx-text-fill:#765C4E;" +
                "-fx-font-size:14px;" +
                "-fx-line-spacing:3px;");


        // POSSIBLE CONDITIONS
        Label possibleConditions = new Label( "POSSIBLE CONDITIONS");
        possibleConditions.setStyle(
                "-fx-text-fill:#95694C;" +
                "-fx-font-size:13px;" +
                "-fx-font-weight:bold;");


        // Condition 1
        HBox condition1 = createCondition(
                "General Infection",
                "High likelihood");


        // Condition 2
        HBox condition2 = createCondition(
                "Mastitis-related Condition",
                "Moderate likelihood");

        // Condition 3
        HBox condition3 = createCondition(
                "Metabolic Condition",
                "Low likelihood");


        // RECOMMENDATION
        Label recommendation = new Label("We recommend consulting a veterinarian within 24 hours.");
        recommendation.setMaxWidth(Double.MAX_VALUE);
        recommendation.setPadding( new Insets(13, 15, 13, 15));
        recommendation.setStyle(
                "-fx-background-color:#EAF2D7;" +
                "-fx-text-fill:#67951C;" +
                "-fx-font-size:13px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:18px;" );


        // ACTION BUTTONS
        Button bookVet = new Button( "♧  Book Veterinarian");
        bookVet.setPrefWidth(174);
        bookVet.setPrefHeight(42);
        bookVet.setStyle(
                "-fx-background-color:#67951C;" +
                "-fx-text-fill:white;" +
                "-fx-font-size:13px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:22px;"+"-fx-border-color: black;" +
                                                        "-fx-border-width: 1px;" +
                                                        "-fx-border-radius: 20px;");
                bookVet.setOnAction(e->{
                System.out.println(  "Gauri Profile");
                Apointment ca = new Apointment();
                OwnerDashboard.root.setCenter(ca.getapointment());
                               // StackPane SelectVeternerianpage = ca.getapointment();
                               // content.getChildren().clear();
                               // content.getChildren().add(SelectVeternerianpage);
                
                });


        Button nearbyHospital = new Button( "⌖ Find Nearby Hospital");
        nearbyHospital.setPrefWidth(195);
        nearbyHospital.setPrefHeight(42);
        nearbyHospital.setStyle(
                "-fx-background-color:white;" +
                "-fx-text-fill:#432A1E;" +
                "-fx-font-size:13px;" +
                "-fx-border-color:#DDC9A9;" +
                "-fx-border-radius:22px;" +
                "-fx-background-radius:22px;"+"-fx-border-color: black;" +
                                                        "-fx-border-width: 1px;" +
                                                        "-fx-border-radius: 20px;");
                nearbyHospital.setOnAction(e->{
                        System.out.println(  "Gauri Profile");
                        NearbyCarePage ca = new NearbyCarePage();
                        OwnerDashboard.root.setCenter(ca.getNearbyCare());
                        
                
                });


        Button newAnalysis = new Button("New Analysis");
        newAnalysis.setPrefWidth(120);
        newAnalysis.setPrefHeight(42);
        newAnalysis.setStyle(
                "-fx-background-color: white;" +
                "-fx-text-fill:#432A1E;" +
                "-fx-font-size:13px;" +
                "-fx-font-weight:bold;"+"-fx-border-color: black;" +
                                                        "-fx-border-width: 1;" +
                                                        "-fx-border-radius: 20px;");
                nearbyHospital.setOnAction(e->{
                        

                });


        HBox actionButtons = new HBox(10);

        actionButtons.setAlignment(Pos.CENTER_LEFT);

        actionButtons.getChildren().addAll(
                bookVet,
                nearbyHospital,
                newAnalysis
        );


        // DIVIDER
        Region divider = new Region();
        divider.setPrefHeight(1);
        divider.setMaxWidth(Double.MAX_VALUE);
        divider.setStyle(
                "-fx-background-color:#E5D4B8;");



        // DISCLAIMER
        Label disclaimer = new Label(
                "ⓘ  PetPulse AI provides preliminary health assistance "
                + "and does not replace professional veterinary diagnosis."
        );

        disclaimer.setStyle(
                "-fx-text-fill:#9A7563;" +
                "-fx-font-size:11px;"
        );

        // ADD EVERYTHING TO LEFT CARD
        healthSummary.getChildren().addAll(
                summaryTitleRow,
                description,
                possibleConditions,
                condition1,
                condition2,
                condition3,
                recommendation,
                actionButtons,
                divider,
                disclaimer);


        // RIGHT - SELECTED ANIMAL
        VBox selectedAnimal = new VBox(10);
        selectedAnimal.setPrefWidth(300);
        selectedAnimal.setPrefHeight(335);
        selectedAnimal.setPadding(new Insets(20));
        selectedAnimal.setStyle(
                "-fx-background-color:white;" +
                "-fx-background-radius:22px;" +
                "-fx-border-color:#E4D2AE;" +
                "-fx-border-radius:22px;"+"-fx-border-color: black;" +
                                                        "-fx-border-width: 1px;" +
                                                        "-fx-border-radius: 20px;");


        // SELECTED ANIMAL TITLE
        Label selectedTitle = new Label( "SELECTED ANIMAL");
        selectedTitle.setStyle(
                "-fx-text-fill:#95694C;" +
                "-fx-font-size:12px;" +
                "-fx-font-weight:bold;" );

        // COW IMAGE
        ImageView cowImage = new ImageView();
        Image cow = new Image("assets/images/cow.png");
        cowImage.setImage(cow);
        cowImage.setFitWidth(300);
        cowImage.setFitHeight(155);
        cowImage.setPreserveRatio(false);
        cowImage.setStyle("-fx-background-radius:18px;");


        // ANIMAL NAME
        Label animalName = new Label(  "Lakshmi");
        animalName.setStyle(
                "-fx-text-fill:#432A1E;" +
                "-fx-font-size:18px;" +
                "-fx-font-weight:bold;");


        // Animal type
        Label animalType = new Label("Gir Cow");
        animalType.setStyle(
                "-fx-text-fill:#806557;" +
                "-fx-font-size:13px;");


        // Animal ID
        Label animalId = new Label( "PP-COW-1024");
        animalId.setStyle(
                "-fx-background-color:#F1E8D7;" +
                "-fx-text-fill:#86674F;" +
                "-fx-font-size:10px;" +
                "-fx-background-radius:12px;" +
                "-fx-padding:6px 9px;"
        );


        
        // CHANGE / VIEW PROFILE BUTTON
        Button changeProfile = new Button("Change / View Profile");
        changeProfile.setMaxWidth(Double.MAX_VALUE);
        changeProfile.setPrefHeight(36);
        changeProfile.setStyle(
                "-fx-background-color:white;" +
                "-fx-text-fill:#432A1E;" +
                "-fx-font-size:12px;" +
                "-fx-font-weight:bold;" +
                "-fx-border-color:#DDC9A9;" +
                "-fx-border-radius:20px;" +
                "-fx-background-radius:20px;"+"-fx-border-color: black;" +
                                                        "-fx-border-width: 1px;" +
                                                        "-fx-border-radius: 20px;");
                changeProfile.setOnAction(event -> {
                        System.out.println(  "Change / View Profile");
                        LakshmiDigitalHelthprofile lakshmi = new LakshmiDigitalHelthprofile();
                        StackPane  LDH = lakshmi.getlakshmiHealthProfile();
                        content.getChildren().clear();
                        content.getChildren().add(LDH);

                });

        // ADD RIGHT CARD
        selectedAnimal.getChildren().addAll(
                selectedTitle,
                cowImage,
                animalName,
                animalType,
                animalId,
                changeProfile);


        
        // ADD LEFT + RIGHT
        mainArea.getChildren().addAll(
                healthSummary,
                selectedAnimal);

        // ADD EVERYTHING TO MAIN CONTENT
        content.getChildren().addAll(
                aiHeader,
                mainArea);

        
                        centerPane.getChildren().addAll(content);
                        // centerPane.getChildren().add(pageContent);
                        imageView.fitWidthProperty().bind(centerPane.widthProperty());
                        imageView.fitHeightProperty().bind(centerPane.heightProperty());
                        // content.prefWidthProperty().bind(centerPane.widthProperty());
                        // content.prefHeightProperty().bind(centerPane.heightProperty());
                        // content.getChildren().add(centerPane);

                        return centerPane;
        }



        // CONDITION ROW METHOD
        private HBox createCondition(
                String conditionName,
                String likelihood
        ) {

        HBox condition = new HBox();
        condition.setPrefWidth(730);
        condition.setPrefHeight(42);
        condition.setAlignment(Pos.CENTER_LEFT);
        condition.setPadding( new Insets(0, 15, 0, 15));
        condition.setStyle(
                "-fx-background-color:#FCF9F2;" +
                "-fx-border-color:#E3CFAE;" +
                "-fx-border-radius:20px;" +
                "-fx-background-radius:20px;"+"-fx-border-color: black;" +
                                                        "-fx-border-width: 1;" +
                                                        "-fx-border-radius: 20px;");

        Label name = new Label( conditionName);
        name.setStyle(
                "-fx-text-fill:#432A1E;" +
                "-fx-font-size:13px;" +
                "-fx-font-weight:bold;");


        Region spacer = new Region();
        HBox.setHgrow(
                spacer,
                javafx.scene.layout.Priority.ALWAYS);


        Label chance = new Label(likelihood);
        chance.setStyle(
                "-fx-text-fill:#95694C;" +
                "-fx-font-size:11px;");

        condition.getChildren().addAll(
                name,
                spacer,
                chance);

        return condition;
        }
}