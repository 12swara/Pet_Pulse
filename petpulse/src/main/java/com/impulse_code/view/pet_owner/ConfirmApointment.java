package com.impulse_code.view.pet_owner;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class ConfirmApointment {
        private int currentStep = 4;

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
                        "-fx-font-weight:bold;");}
        }
 }


        public StackPane getAppointmentConfirmpage() {

                step1 = new Label("1");
                step2 = new Label("2");
                step3 = new Label("3");
                step4 = new Label("4");
                 StackPane centerPane = new StackPane();


                ImageView imageView = new ImageView(new Image("assets/images/backimage.jpeg"));


                VBox content = new VBox(25);
                content.setPadding(new Insets(30));
                content.setStyle( "-fx-background-size: cover;" +
                                                "-fx-background-position: center center;" +
                                                "-fx-background-repeat: no-repeat;");
                // TITLE
                Label title = new Label("Appointments");
                title.setStyle( "-fx-text-fill:white;" +
                                                "-fx-font-size:40px;" +
                                                "-fx-font-weight:bold;");

                Label subtitle = new Label("Book a verified veterinarian in a few steps.");
                subtitle.setStyle( "-fx-text-fill: white;" +"-fx-font-size:18px;");

                VBox heading = new VBox(5);
                heading.getChildren().addAll(title, subtitle);

                // STEP BAR
                HBox steps = new HBox(15);
                steps.setAlignment(Pos.CENTER_LEFT);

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


                // CONFIRMATION BOX
                VBox confirmBox = new VBox(20);
                confirmBox.setPrefHeight(260);
                confirmBox.setPadding(new Insets(60));
                confirmBox.setAlignment(Pos.CENTER);
                confirmBox.setStyle(
                                "-fx-background-color:white;" +
                                                "-fx-background-radius:30px;" +
                                                "-fx-border-color:#DCC9B3;" +
                                                "-fx-border-radius:30px;" + "-fx-border-color: black;" +
                                                "-fx-border-width: 2px;" +
                                                "-fx-border-radius: 20px;");

                // SUCCESS ICON
                Label successIcon = new Label("✓");
                successIcon.setPrefSize(55, 55);
                successIcon.setAlignment(Pos.CENTER);
                successIcon.setStyle(
                                "-fx-background-color:#EDF5D9;" +
                                                "-fx-background-radius:50px;" +
                                                "-fx-border-color:#7AA121;" +
                                                "-fx-border-radius:50px;" +
                                                "-fx-text-fill:#7AA121;" +
                                                "-fx-font-size:26px;" +
                                                "-fx-font-weight:bold;");

                // CONFIRM TEXT
                Label confirmed = new Label("Appointment Confirmed");
                confirmed.setStyle(
                                "-fx-font-size:22px;" +
                                                "-fx-font-weight:bold;" +
                                                "-fx-text-fill:#3E2A1F;");

                Label details = new Label("Lakshmi with Dr. Anjali Patil — 2 August, 10:30 AM");
                details.setStyle(
                                "-fx-text-fill: #e85252;" +
                                                "-fx-font-size:16px;");

                // BUTTONS
                Button reminders = new Button("View Reminders");
                reminders.setPrefWidth(140);
                reminders.setPrefHeight(42);
                reminders.setStyle(
                                "-fx-background-color: #b83c0b;" +
                                                "-fx-border-color:#DCC9B3;" +
                                                "-fx-text-fill:white;" +
                                                "-fx-border-radius:20px;" +
                                                "-fx-background-radius:20px;" +
                                                "-fx-font-size:15px;"+"-fx-border-color: black;" +
                                "-fx-border-width: 1px;" +
                                "-fx-border-radius: 20px;");
                reminders.setOnAction(e -> {
                        System.out.println("go to reminder page");
                        ReminderPage ca = new ReminderPage();
                        //StackPane SelectVeternerianpage = ca.getReminderCenter();
                        //content.getChildren().clear();
                        //content.getChildren().add(SelectVeternerianpage);
                         OwnerDashboard.root.setCenter(ca.getReminderCenter());
                        });
                

                Button backdashboard = new Button("Back to Dashboard");
                backdashboard.setPrefWidth(160);
                backdashboard.setPrefHeight(42);
                backdashboard.setStyle(
                                "-fx-background-color: #b83c0b;" +
                                                "-fx-text-fill:white;" +
                                                "-fx-font-size:15px;" +
                                                "-fx-font-weight:bold;" +
                                                "-fx-background-radius:20px;"+"-fx-border-color: black;" +
                                "-fx-border-width: 1px;" +
                                "-fx-border-radius: 20px;");
                backdashboard.setOnAction(e -> {

                                System.out.println("Back to Dashboard");
                                OwnerDashboard ownerDashboard = new OwnerDashboard();
                                 OwnerDashboard.root.setCenter(
                                ownerDashboard.getDashboard()
    );
});

        

                HBox buttons = new HBox(15);
                buttons.setAlignment(Pos.CENTER);
                buttons.getChildren().addAll(
                                reminders,
                                backdashboard);

                confirmBox.getChildren().addAll(
                                successIcon,
                                confirmed,
                                details,
                                buttons);

                content.getChildren().addAll(
                                heading,
                                steps,
                                confirmBox);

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