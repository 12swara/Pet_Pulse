package com.impulse_code.view.pet_owner;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class Apointment {

        private int currentStep = 1;

        private Label step1;
        private Label step2;
        private Label step3;
        private Label step4;

        private void updateSteps() {

        Label[] allSteps = {
                step1,
                step2,
                step3,
                step4
        };

        for (int i = 0; i < allSteps.length; i++) {

                allSteps[i].setPrefSize(35, 35);
                allSteps[i].setAlignment(Pos.CENTER);

                if (i < currentStep) {

                // GREEN CIRCLE
                allSteps[i].setStyle(
                        "-fx-background-color:#6B8E23;" +
                        "-fx-background-radius:50;" +
                        "-fx-text-fill:white;" +
                        "-fx-font-weight:bold;"
                );

                } else {

                // WHITE CIRCLE
                allSteps[i].setStyle(
                        "-fx-background-color:white;" +
                        "-fx-background-radius:50;" +
                        "-fx-text-fill:black;" +
                        "-fx-font-weight:bold;"
                );
                }
        }
}

        public StackPane getapointment() {
                step1 = new Label("1");
                step2 = new Label("2");
                step3 = new Label("3");
                step4 = new Label("4");

                ImageView imageView = new ImageView(new Image("assets/images/backimage.jpeg"));

                VBox content = new VBox(20);
                content.setPadding(new Insets(30));
                content.setStyle(
                                "-fx-background-image: url('assets/images/backimage.jpeg');" +
                                                "-fx-background-size: cover;" +
                                                "-fx-background-position: center center;" +
                                                "-fx-background-repeat: no-repeat;");

                // TITLE
                Label title = new Label("Appointments");
                title.setStyle( "-fx-font-size:28px;" +
                                                "-fx-font-weight:bold;" +
                                                "-fx-text-fill:white;");

                Label subtitle = new Label("Book a verified veterinarian in a few steps.");
                subtitle.setStyle(  "-fx-font-size:18px;" + "-fx-text-fill:white;");

                VBox heading = new VBox(5);
                heading.getChildren().addAll(
                                title,
                                subtitle);

                // STEP BAR
                HBox steps = new HBox(15);
                steps.setAlignment(Pos.CENTER_LEFT);

                                // STEP 1
                step1 = new Label("1");
                step1.setPrefSize(35, 35);
                step1.setAlignment(Pos.CENTER);

                Label step1Text = new Label("Select Animal");
                step1Text.setStyle(
                        "-fx-text-fill:white;" +
                        "-fx-font-weight:bold;"
                );

                Separator s1 = new Separator();
                s1.setPrefWidth(180);

                // STEP 2
                step2 = new Label("2");
                step2.setPrefSize(35, 35);
                step2.setAlignment(Pos.CENTER);

                Label step2Text = new Label("Select Veterinarian");
                step2Text.setStyle(
                        "-fx-text-fill:white;" +
                        "-fx-font-weight:bold;"
                );

                Separator s2 = new Separator();
                s2.setPrefWidth(180);


                // STEP 3
                step3 = new Label("3");
                step3.setPrefSize(35, 35);
                step3.setAlignment(Pos.CENTER);

                Label step3Text = new Label("Date & Time");
                step3Text.setStyle(
                        "-fx-text-fill:white;" +
                        "-fx-font-weight:bold;"
                );

                Separator s3 = new Separator();
                s3.setPrefWidth(180);


                // STEP 4
                step4 = new Label("4");
                step4.setPrefSize(35, 35);
                step4.setAlignment(Pos.CENTER);

                Label step4Text = new Label("Confirm");
                step4Text.setStyle(
                        "-fx-text-fill:white;" +
                        "-fx-font-weight:bold;"
                );


                updateSteps();

                steps.getChildren().addAll(
                        step1,
                        step1Text,
                        s1,
                        step2,
                        step2Text,
                        s2,
                        step3,
                        step3Text,
                        s3,
                        step4,
                        step4Text
                );



                // WHITE MAIN CARD
                VBox mainCard = new VBox(25);
                mainCard.setPadding(new Insets(26));
                mainCard.setStyle(   "-fx-background-color:white;" +
                                                "-fx-border-color:#E1CFAC;" +
                                                "-fx-border-radius:22;" +
                                                "-fx-background-radius:22;" +
                                                "-fx-border-color: black;" +
                                                "-fx-border-width: 1;" +
                                                "-fx-border-radius: 20px;");
  
                // ANIMAL CARDS
                HBox animalCards = new HBox(15);
                animalCards.setAlignment(Pos.CENTER_LEFT);
                animalCards.setStyle("-fx-background-color: white;" +
                                "-fx-background-radius:20px;" +
                                "-fx-padding:22px;" +
                                "-fx-border-color: black;" +
                                "-fx-border-width: 1;" +
                                "-fx-border-radius: 20px;");

                // LAKSHMI
                VBox lakshmi = createAnimalCard(
                                "Lakshmi",
                                "Gir Cow",
                                "assets\\images\\cow.png",
                                true);
                lakshmi.setStyle("-fx-background-color: white;" +
                                "-fx-background-radius:20px;" +
                                "-fx-padding:22px;" +
                                "-fx-border-color: black;" +
                                "-fx-border-width: 1;" +
                                "-fx-border-radius: 20px;");

                // GAURI
                VBox gauri = createAnimalCard(
                                "Gauri",
                                "Osmanabadi Goat",
                                "assets\\images\\Goat.png",
                                false);
                gauri.setStyle("-fx-background-color: white;" +
                                "-fx-background-radius:20px;" +
                                "-fx-padding:22px;" +
                                "-fx-border-color: black;" +
                                "-fx-border-width: 1;" +
                                "-fx-border-radius: 20px;");

                // BRUNO
                VBox bruno = createAnimalCard(
                                "Bruno",
                                "Labrador Dog",
                                "assets\\images\\dog.png",
                                false);
                bruno.setStyle("-fx-background-color: white;" +
                                "-fx-background-radius:20px;" +
                                "-fx-padding:22px;" +
                                "-fx-border-color: black;" +
                                "-fx-border-width: 1;" +
                                "-fx-border-radius: 20px;");

                animalCards.getChildren().addAll(
                                lakshmi,
                                gauri,
                                bruno);

                                lakshmi.setOnMouseClicked(e -> {

    lakshmi.setStyle(
        "-fx-background-color:#EAF2D9;" +
        "-fx-border-color:#6B8E23;" +
        "-fx-border-width:1;" +
        "-fx-border-radius:20;" +
        "-fx-background-radius:20;"
    );

    gauri.setStyle(
        "-fx-background-color:white;" +
        "-fx-border-color:black;" +
        "-fx-border-width:1;" +
        "-fx-border-radius:20;" +
        "-fx-background-radius:20;"
    );

    bruno.setStyle(
        "-fx-background-color:white;" +
        "-fx-border-color:black;" +
        "-fx-border-width:1;" +
        "-fx-border-radius:20;" +
        "-fx-background-radius:20;"
    );
});


gauri.setOnMouseClicked(e -> {

    lakshmi.setStyle("-fx-background-color:white; -fx-border-color:black; -fx-border-width:1; -fx-border-radius:20; -fx-background-radius:20;");

    gauri.setStyle("-fx-background-color:#EAF2D9; -fx-border-color:#6B8E23; -fx-border-width:1; -fx-border-radius:20; -fx-background-radius:20;");

    bruno.setStyle("-fx-background-color:white; -fx-border-color:black; -fx-border-width:1; -fx-border-radius:20; -fx-background-radius:20;");
});


bruno.setOnMouseClicked(e -> {

    lakshmi.setStyle("-fx-background-color:white; -fx-border-color:black; -fx-border-width:1; -fx-border-radius:20; -fx-background-radius:20;");

    gauri.setStyle("-fx-background-color:white; -fx-border-color:black; -fx-border-width:1; -fx-border-radius:20; -fx-background-radius:20;");

    bruno.setStyle("-fx-background-color:#EAF2D9; -fx-border-color:#6B8E23; -fx-border-width:1; -fx-border-radius:20; -fx-background-radius:20;");
});

                // DIVIDER
                Region divider = new Region();
                divider.setPrefHeight(1);
                divider.setMaxWidth(Double.MAX_VALUE);
                divider.setStyle("-fx-background-color:#E5D5B8;");

                // BACK + CONTINUE
                HBox buttons = new HBox();
                buttons.setAlignment(Pos.CENTER_LEFT);

                Button back = new Button("Back");
                back.setPrefWidth(72);
                back.setPrefHeight(40);
                back.setStyle("-fx-background-color: #b83c0b;" +
                                                "-fx-text-fill: white;" +
                                                "-fx-font-size:13px;" +
                                                "-fx-border-color:#E1CFAC;" +
                                                "-fx-border-radius:20;" +
                                                "-fx-background-radius:20;");

                Region space = new Region();
                HBox.setHgrow(space, Priority.ALWAYS);

                Button continueButton = new Button("Continue");
                continueButton.setPrefWidth(95);
                continueButton.setPrefHeight(40);
                continueButton.setStyle(  "-fx-background-color:  #b83c0b;" +
                                                "-fx-text-fill:white;" +
                                                "-fx-font-size:13px;" +
                                                "-fx-font-weight:bold;" +
                                                "-fx-background-radius:20;");
                continueButton.setOnAction(e -> {
                        currentStep = 2;
                        updateSteps();

                        System.out.println("go to select Veternerian page ");
                        SelectVeternerian sv = new SelectVeternerian();

                        Runnable callBack = new Runnable() {

                                public void run() {
                                        Apointment apointment = new Apointment();
                                        OwnerDashboard.root.setCenter(apointment.getapointment());
                                }
                        };
                        StackPane SelectVeternerianpage = sv.getApointmentselectveternerian(callBack);
                        content.getChildren().clear();
                        content.getChildren().add(SelectVeternerianpage);
                });

                buttons.getChildren().addAll(
                                back,
                                space,
                                continueButton);

                // ADD TO MAIN CARD
                mainCard.getChildren().addAll(
                                animalCards,
                                divider,
                                buttons);

                // ADD EVERYTHING TO CONTENT
                content.getChildren().addAll(
                                heading,
                                steps,
                                mainCard);

                StackPane centerPane = new StackPane();
                centerPane.getChildren().addAll(content);
                // centerPane.getChildren().add(pageContent);
                imageView.fitWidthProperty().bind(centerPane.widthProperty());
                imageView.fitHeightProperty().bind(centerPane.heightProperty());
                // content.prefWidthProperty().bind(centerPane.widthProperty());
                // content.prefHeightProperty().bind(centerPane.heightProperty());
                // content.getChildren().add(centerPane);

                return centerPane;
        }

        // ANIMAL CARD METHOD
        private VBox createAnimalCard(
                        String animalName,
                        String animalType,
                        String imageName,
                        boolean selected) {

                VBox card = new VBox(8);
                card.setPrefWidth(340);
                card.setPrefHeight(78);
                card.setPadding(new Insets(10));
                card.setAlignment(Pos.CENTER_LEFT);

                // IMAGE
                ImageView imageView = null;
                try {
                        Image image = new Image(
                                        getClass()
                                         .getResourceAsStream( "/" + imageName));

                        imageView = new ImageView(image);
                        imageView.setFitWidth(52);
                        imageView.setFitHeight(52);
                        imageView.setPreserveRatio(true);

                } catch (Exception e) {

                }

                // ANIMAL NAME + TYPE
                Label name = new Label(animalName);
                name.setStyle( "-fx-font-size:14px;" + "-fx-font-weight:bold;" +  "-fx-text-fill:#3E2A2A;");

                Label type = new Label(animalType);
                type.setStyle("-fx-font-size:12px;" + "-fx-text-fill:#946B52;");

                VBox details = new VBox(2);
                details.getChildren().addAll(
                                name,
                                type);

                HBox inside = new HBox(12);
                inside.setAlignment(  Pos.CENTER_LEFT);

                if (imageView != null) {
                        inside.getChildren().add( imageView);
                }

                inside.getChildren().add(
                                details);

                card.getChildren().add(
                                inside);


                // SELECTED / UNSELECTED STYLE
                if (selected) {
                        card.setStyle(  "-fx-background-color:#EAF2D9;" +
                                                        "-fx-border-color:#6B8E23;" +
                                                        "-fx-border-width:1;" +
                                                        "-fx-border-radius:20;" +
                                                        "-fx-background-radius:20;");

                } else {
                        card.setStyle(  "-fx-background-color:white;" +
                                                        "-fx-border-color:#E1CFAC;" +
                                                        "-fx-border-width:1;" +
                                                        "-fx-border-radius:20;" +
                                                        "-fx-background-radius:20;");
                }

                return card;
        }
}