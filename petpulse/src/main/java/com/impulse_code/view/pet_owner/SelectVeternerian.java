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

public class SelectVeternerian {
        private int currentStep = 2;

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

        public StackPane getApointmentselectveternerian(Runnable callBack) {
                step1 = new Label("1");
                step2 = new Label("2");
                step3 = new Label("3");
                step4 = new Label("4");

                ImageView imageView = new ImageView(new Image("assets/images/backimage.jpeg"));

                VBox content = new VBox(25);
                content.setPadding(new Insets(30));
                content.setStyle("-fx-background-size: cover;" +
                                                "-fx-background-position: center center;" +
                                                "-fx-background-repeat: no-repeat;");

                // TITLE
                Label title = new Label("Appointments");
                title.setStyle( "-fx-text-fill:white;" + "-fx-font-size:40px;" + "-fx-font-weight:bold;");

                Label subtitle = new Label("Book a verified veterinarian in a few steps.");
                subtitle.setStyle( "-fx-text-fill:white;" +"-fx-font-size:18px;");

                VBox heading = new VBox(5);
                heading.getChildren().addAll(title, subtitle);

               /// STEP BAR
                HBox steps = new HBox(20);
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


                /*Label step1 = new Label("1");
                step1.setPrefSize(35, 35);
                step1.setAlignment(Pos.CENTER);
                step1.setStyle("-fx-background-color:white;" +
                                                "-fx-background-radius:50px;" +
                                                "-fx-text-fill:black;" +
                                                "-fx-font-weight:bold;");

                Label selectAnimal = new Label("  Select Animal   ");
                selectAnimal.setStyle("-fx-text-fill:white;" +
                                                "-fx-font-weight:bold;");

                Separator s1 = new Separator();
                s1.setPrefWidth(180);

                Label step2 = new Label("2");
                step2.setPrefSize(35, 35);
                step2.setAlignment(Pos.CENTER);
                step2.setStyle(
                                "-fx-background-color:white;" +
                                                "-fx-background-radius:50px;" +
                                                "-fx-text-fill: black;" +
                                                "-fx-font-weight:bold;");

                Label selectVet = new Label("Select Veterinarian");
                selectVet.setStyle(
                                "-fx-text-fill:white;" +
                                                "-fx-font-weight:bold;");

                Separator s2 = new Separator();
                s2.setPrefWidth(180);

                Label step3 = new Label("3");
                step3.setPrefSize(35, 35);
                step3.setAlignment(Pos.CENTER);
                step3.setStyle(
                                "-fx-background-color: white ;" +
                                                "-fx-background-radius:50px;" +
                                                "-fx-text-fill:black;" +
                                                "-fx-font-weight:bold;");

                Label date = new Label("Date & Time");
                date.setStyle(
                                "-fx-text-fill:white;" +
                                                "-fx-font-weight:bold;");

                Separator s3 = new Separator();
                s3.setPrefWidth(180);

                Label step4 = new Label("4");
                step4.setPrefSize(35, 35);
                step4.setAlignment(Pos.CENTER);
                step4.setStyle(
                                "-fx-background-color:white;" +
                                                "-fx-background-radius:50px;" +
                                                "-fx-text-fill:black;" +
                                                "-fx-font-weight:bold;");

                Label confirm = new Label("Confirm");
                confirm.setStyle(
                                "-fx-text-fill:white;" +
                                                "-fx-font-weight:bold;");

                steps.getChildren().addAll(
                                step1,
                                selectAnimal,
                                s1,
                                step2,
                                selectVet,
                                s2,
                                step3,
                                date,
                                s3,
                                step4,
                                confirm);*/

                // MAIN BOX
                VBox doctorContainer = new VBox(25);
                doctorContainer.setPadding(new Insets(30));
                doctorContainer.setStyle(
                                "-fx-background-color:white;" +
                                                "-fx-background-radius:30px;" +
                                                "-fx-border-color:#DCC9B3;" +
                                                "-fx-border-radius:30px;" + "fx-border-color: black;" +
                                                "-fx-border-width: 1;" +
                                                "-fx-border-radius: 20px;");

                // FIRST CARD
                VBox doctor1 = new VBox(20);
                doctor1.setPrefSize(520, 230);
                doctor1.setPadding(new Insets(20));
                doctor1.setStyle(
                                "-fx-background-color:#F7F8ED;" +
                                                "-fx-background-radius:25px;" +
                                                "-fx-border-color:#7AA121;" +
                                                "-fx-border-radius:25px;" +
                                                "-fx-border-color: black;" +
                                                "-fx-border-width: 1;" +
                                                "-fx-border-radius: 20px;");

                Label d1 = new Label("Dr. Anjali Patil");
                d1.setStyle(
                                "-fx-font-size:24px;" +
                                                "-fx-font-weight:bold;");

                Label d11 = new Label("Verified Veterinarian");
                d11.setStyle("-fx-text-fill:#7AA121;");

                Label d12 = new Label("Large Animal Specialist");
                Label d13 = new Label("7 Years Experience");
                Label d14 = new Label("Available Today");

                Button selected = new Button("Selected");
                selected.setPrefWidth(480);
                selected.setPrefHeight(45);
                selected.setStyle(
                                "-fx-background-color:#7AA121;" +
                                                "-fx-text-fill:white;" +
                                                "-fx-background-radius:25px;" +
                                                "-fx-font-weight:bold;");

                doctor1.getChildren().addAll(
                                d1,
                                d11,
                                d12,
                                d13,
                                d14,
                                selected);

                // SECOND CARD
                VBox doctor2 = new VBox(20);
                doctor2.setPrefSize(520, 230);
                doctor2.setPadding(new Insets(20));
                doctor2.setStyle(
                                "-fx-background-color:white;" +
                                                "-fx-background-radius:25px;" +
                                                "-fx-border-color:#DCC9B3;" +
                                                "-fx-border-radius:25px;" +
                                                "-fx-border-color: black;" +
                                                "-fx-border-width: 1;" +
                                                "-fx-border-radius: 20px;");

                Label d2 = new Label("Dr. Suresh Kale");
                d2.setStyle(
                                "-fx-font-size:24px;" +
                                                "-fx-font-weight:bold;");

                Label d21 = new Label("Verified Veterinarian");
                d21.setStyle("-fx-text-fill:#7AA121;");

                Label d22 = new Label("Small Animal & Pets");
                Label d23 = new Label("11 Years Experience");
                Label d24 = new Label("Available from Tomorrow");

                Button selectDoctor = new Button("Select Doctor");
                selectDoctor.setPrefWidth(480);
                selectDoctor.setPrefHeight(45);

                selectDoctor.setStyle(
                                "-fx-background-color:transparent;" +
                                                "-fx-border-color:#DCC9B3;" +
                                                "-fx-border-radius:25px;" +
                                                "-fx-background-radius:25px;");

                doctor2.getChildren().addAll(
                                d2,
                                d21,
                                d22,
                                d23,
                                d24,
                                selectDoctor);

                HBox cards = new HBox(20);
                cards.getChildren().addAll(
                                doctor1,
                                doctor2);
                          
                selectDoctor.setOnAction(e -> {

                // DOCTOR 1 CARD - NORMAL
                doctor1.setStyle(
                        "-fx-background-color:white;" +
                        "-fx-background-radius:25px;" +
                        "-fx-border-color:#DCC9B3;" +
                        "-fx-border-width:1;" +
                        "-fx-border-radius:20px;"
                );

                // DOCTOR 1 BUTTON - NORMAL
                selected.setText("Select Doctor");
                selected.setStyle(
                        "-fx-background-color:transparent;" +
                        "-fx-border-color:#DCC9B3;" +
                        "-fx-border-radius:25px;" +
                        "-fx-background-radius:25px;" +
                        "-fx-text-fill:black;"
                );


                // DOCTOR 2 CARD - FAINT GREEN
                doctor2.setStyle(
                        "-fx-background-color:#F7F8ED;" +
                        "-fx-background-radius:25px;" +
                        "-fx-border-color:#7AA121;" +
                        "-fx-border-width:1;" +
                        "-fx-border-radius:20px;"
                );

                // DOCTOR 2 BUTTON - DARK GREEN
                selectDoctor.setText("Selected");
                selectDoctor.setStyle(
                        "-fx-background-color:#7AA121;" +
                        "-fx-text-fill:white;" +
                        "-fx-background-radius:25px;" +
                        "-fx-font-weight:bold;"
                );
                });

                selected.setOnAction(e -> {

                // DOCTOR 1 CARD - FAINT GREEN
                doctor1.setStyle(
                        "-fx-background-color:#F7F8ED;" +
                        "-fx-background-radius:25px;" +
                        "-fx-border-color:#7AA121;" +
                        "-fx-border-width:1;" +
                        "-fx-border-radius:20px;"
                );

                // DOCTOR 1 BUTTON - DARK GREEN
                selected.setText("Selected");
                selected.setStyle(
                        "-fx-background-color:#7AA121;" +
                        "-fx-text-fill:white;" +
                        "-fx-background-radius:25px;" +
                        "-fx-font-weight:bold;"
                );


                // DOCTOR 2 CARD - NORMAL
                doctor2.setStyle(
                        "-fx-background-color:white;" +
                        "-fx-background-radius:25px;" +
                        "-fx-border-color:#DCC9B3;" +
                        "-fx-border-width:1;" +
                        "-fx-border-radius:20px;"
                );

                // DOCTOR 2 BUTTON - NORMAL
                selectDoctor.setText("Select Doctor");
                selectDoctor.setStyle(
                        "-fx-background-color:transparent;" +
                        "-fx-border-color:#DCC9B3;" +
                        "-fx-border-radius:25px;" +
                        "-fx-background-radius:25px;" +
                        "-fx-text-fill:black;"
                );
                });

                Separator line = new Separator();

                Button back = new Button("Back");
                back.setPrefSize(80, 40);
                back.setStyle(
                                "-fx-background-color:  #b83c0b;" +
                                                "-fx-text-fill : white;" +
                                                "-fx-border-color:#DCC9B3;" +
                                                "-fx-border-radius:20px;" +
                                                "-fx-background-radius:20px;");
                back.setOnAction(e -> {
                        // System.out.println("back to apoint ment page ");
                        // Apointment ca = new Apointment();
                        // StackPane SelectVeternerianpage = ca.getapointment();
                        // content.getChildren().clear();
                        // content.getChildren().add(SelectVeternerianpage);

                        callBack.run();

                });

                Region space = new Region();
                HBox.setHgrow(space, Priority.ALWAYS);

                Button continueBtn = new Button("Continue");
                continueBtn.setPrefSize(100, 40);
                continueBtn.setStyle(
                                "-fx-background-color: #b83c0b;" +
                                                "-fx-text-fill:white;" +
                                                "-fx-background-radius:20px;" +
                                                "-fx-font-weight:bold;");
                continueBtn.setOnAction(e -> {
                        currentStep = 3;
                        updateSteps();

                        System.out.println("go to Myanimal page ");
                        DateTime sv = new DateTime();
                        StackPane SelectVeternerianpage = sv.getAppointmentDateTimeCenter();
                        content.getChildren().clear();
                        content.getChildren().add(SelectVeternerianpage);
                });

                HBox buttons = new HBox(
                                back,
                                continueBtn);
                buttons.setSpacing(800);

                doctorContainer.getChildren().addAll(
                                cards,
                                line,
                                buttons);

                content.getChildren().addAll(
                                heading,
                                steps,
                                doctorContainer);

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
}