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

public class ReminderPage {


    public StackPane getReminderCenter() {

        //ImageView imageView = new ImageView(new Image("assets/images/backimage.jpeg"));

        // MAIN CONTENT
        VBox content = new VBox(25);
        content.setPadding(new Insets(45, 30, 30, 30));
        content.setPrefWidth(1100);
        content.setPrefHeight(750);
        content.setStyle(   "-fx-background-image: url('assets/images/backimage.jpeg');" +
                "-fx-background-size: cover;" +
                "-fx-background-position: center center;" +
                "-fx-background-repeat: no-repeat;");


        // TITLE
        Label title = new Label("Reminders");
        title.setStyle(
                "-fx-text-fill: white;" +
                "-fx-font-size:28px;" +
                "-fx-font-weight:bold;" );


        // SUBTITLE
        Label subtitle = new Label( "Never miss a dose, a vaccine or a visit.");
        subtitle.setStyle(
                "-fx-text-fill: white;" +
                "-fx-font-size:14px;" );


        // HEADING
        VBox heading = new VBox(
                title,
                subtitle);
        heading.setSpacing(7);
        heading.setPadding(  new Insets(0, 0, 5, 0));


        // REMINDER 1 - VACCINATION
        HBox vaccinationCard = new HBox(18);
        vaccinationCard.setPrefWidth(1050);
        vaccinationCard.setPrefHeight(94);
        vaccinationCard.setAlignment(Pos.CENTER_LEFT);
        vaccinationCard.setPadding( new Insets(12, 18, 12, 18));
        vaccinationCard.setStyle(
                "-fx-background-color:white;" +
                "-fx-background-radius:22px;" +
                "-fx-border-color:#E3CDAA;" +
                "-fx-border-radius:22px;"+"-fx-border-color: black;" +
                                                        "-fx-border-width: 2px;" +
                                                        "-fx-border-radius: 20px;");

        // Vaccine icon
        Label vaccineIcon = new Label("⚕");
        vaccineIcon.setPrefWidth(46);
        vaccineIcon.setPrefHeight(46);
        vaccineIcon.setAlignment(Pos.CENTER);
        vaccineIcon.setStyle(
                "-fx-background-color:#F1E6D0;" +
                "-fx-text-fill:#92704F;" +
                "-fx-font-size:20px;" +
                "-fx-background-radius:15px;");


        // Vaccine details
        VBox vaccineDetails = new VBox(3);
        Label vaccineTitle = new Label( "VACCINATION");
        vaccineTitle.setStyle(
                "-fx-text-fill:#95694C;" +
                "-fx-font-size:11px;" +
                "-fx-font-weight:bold;");

        Label vaccineAnimal = new Label(  "Lakshmi");
        vaccineAnimal.setStyle(
                "-fx-text-fill:#432A1E;" +
                "-fx-font-size:14px;" +
                "-fx-font-weight:bold;");

        Label vaccineName = new Label( "FMD Vaccine");
        vaccineName.setStyle(
                "-fx-text-fill:#8B6A59;" +
                "-fx-font-size:13px;");

        vaccineDetails.getChildren().addAll(
                vaccineTitle,
                vaccineAnimal,
                vaccineName);


        // Spacer
        Region vaccineSpacer = new Region();
        HBox.setHgrow(
                vaccineSpacer,
                javafx.scene.layout.Priority.ALWAYS);


        // Right side
        VBox vaccineRight = new VBox(5);
        vaccineRight.setAlignment(Pos.CENTER_RIGHT);
        Label vaccineDate = new Label("10 August");
        vaccineDate.setStyle(
                "-fx-text-fill:#432A1E;" +
                "-fx-font-size:13px;" +
                "-fx-font-weight:bold;");

        Label upcoming = new Label( "UPCOMING");
        upcoming.setStyle(
                "-fx-background-color:#EAF2D7;" +
                "-fx-text-fill:#67951C;" +
                "-fx-font-size:9px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:12px;" +
                "-fx-padding:5px 10px;");

        vaccineRight.getChildren().addAll(
                vaccineDate,
                upcoming    );


        // Mark Done button
        Button vaccineDone = new Button("Mark Done");
        vaccineDone.setPrefWidth(94);
        vaccineDone.setPrefHeight(35);
        vaccineDone.setStyle(
                "-fx-background-color:white;" +
                "-fx-text-fill:#432A1E;" +
                "-fx-font-size:12px;" +
                "-fx-border-color:#DDC9A9;" +
                "-fx-border-radius:20px;" +
                "-fx-background-radius:20px;"+"-fx-border-color: black;" +
                                "-fx-border-width: 1px;" +
                                "-fx-border-radius: 20px;");

        vaccineDone.setOnAction(event -> {
                System.out.println(  "Vaccination Mark Done");

        });


        vaccinationCard.getChildren().addAll(
                vaccineIcon,
                vaccineDetails,
                vaccineSpacer,
                vaccineRight,
                vaccineDone);


        // REMINDER 2 - MEDICINE
        HBox medicineCard = new HBox(18);
        medicineCard.setPrefWidth(1050);
        medicineCard.setPrefHeight(94);
        medicineCard.setAlignment(Pos.CENTER_LEFT);
        medicineCard.setPadding( new Insets(12, 18, 12, 18));
        medicineCard.setStyle(
                "-fx-background-color:white;" +
                "-fx-background-radius:22px;" +
                "-fx-border-color:#E3CDAA;" +
                "-fx-border-radius:22px;"+"-fx-border-color: black;" +
                                                        "-fx-border-width: 2px;" +
                                                        "-fx-border-radius: 20px;");


        // Medicine icon
        Label medicineIcon = new Label("◈");
        medicineIcon.setPrefWidth(46);
        medicineIcon.setPrefHeight(46);
        medicineIcon.setAlignment(Pos.CENTER);
        medicineIcon.setStyle(
                "-fx-background-color:#F1E6D0;" +
                "-fx-text-fill:#92704F;" +
                "-fx-font-size:20px;" +
                "-fx-background-radius:15px;");


        // Medicine details
        VBox medicineDetails = new VBox(3);
        Label medicineTitle = new Label( "MEDICINE");
        medicineTitle.setStyle(
                "-fx-text-fill:#95694C;" +
                "-fx-font-size:11px;" +
                "-fx-font-weight:bold;");

        Label medicineAnimal = new Label( "Bruno");
        medicineAnimal.setStyle(
                "-fx-text-fill:#432A1E;" +
                "-fx-font-size:14px;" +
                "-fx-font-weight:bold;");

        Label medicineName = new Label( "Medicine Dose — 1 tablet");
        medicineName.setStyle(
                "-fx-text-fill:#8B6A59;" +
                "-fx-font-size:13px;");

        medicineDetails.getChildren().addAll(
                medicineTitle,
                medicineAnimal,
                medicineName );


        // Spacer
        Region medicineSpacer = new Region();
        HBox.setHgrow(
                medicineSpacer,
                javafx.scene.layout.Priority.ALWAYS);


        // Right side
        VBox medicineRight = new VBox(5);
        medicineRight.setAlignment(Pos.CENTER_RIGHT);
        Label medicineTime = new Label("Today • 8:00 PM");
        medicineTime.setStyle(
                "-fx-text-fill:#432A1E;" +
                "-fx-font-size:13px;" +
                "-fx-font-weight:bold;");

        Label dueToday = new Label( "DUE TODAY");
        dueToday.setStyle(
                "-fx-background-color:#F9EBCB;" +
                "-fx-text-fill:#D49317;" +
                "-fx-font-size:9px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:12px;" +
                "-fx-padding:5px 10px;");

        medicineRight.getChildren().addAll(
                medicineTime,
                dueToday    );


        // Mark Done
        Button medicineDone = new Button(  "Mark Done");
        medicineDone.setPrefWidth(94);
        medicineDone.setPrefHeight(35);
        medicineDone.setStyle(
                "-fx-background-color:white;" +
                "-fx-text-fill:#432A1E;" +
                "-fx-font-size:12px;" +
                "-fx-border-color:#DDC9A9;" +
                "-fx-border-radius:20px;" +
                "-fx-background-radius:20px;" +"-fx-border-color: black;" +
                                "-fx-border-width: 1px;" +
                                "-fx-border-radius: 20px;");

        medicineDone.setOnAction(event -> {
                System.out.println(  "Medicine Mark Done");
        });

               

        medicineCard.getChildren().addAll(
                medicineIcon,
                medicineDetails,
                medicineSpacer,
                medicineRight,
                medicineDone    );


        // REMINDER 3 - APPOINTMENT
        HBox appointmentCard = new HBox(18);
        appointmentCard.setPrefWidth(1050);
        appointmentCard.setPrefHeight(94);
        appointmentCard.setAlignment(Pos.CENTER_LEFT);
        appointmentCard.setPadding( new Insets(12, 18, 12, 18));
        appointmentCard.setStyle(
                "-fx-background-color:white;" +
                "-fx-background-radius:22px;" +
                "-fx-border-color:#E3CDAA;" +
                "-fx-border-radius:22px;"+"-fx-border-color: black;" +
                                                        "-fx-border-width: 2px;" +
                                                        "-fx-border-radius: 20px;");


        // Appointment icon
        Label appointmentIcon = new Label("▣");
        appointmentIcon.setPrefWidth(46);
        appointmentIcon.setPrefHeight(46);
        appointmentIcon.setAlignment(Pos.CENTER);
        appointmentIcon.setStyle(
                "-fx-background-color:#F1E6D0;" +
                "-fx-text-fill:#92704F;" +
                "-fx-font-size:20px;" +
                "-fx-background-radius:15px;");

        // Appointment details
        VBox appointmentDetails = new VBox(3);
        Label appointmentTitle = new Label(  "APPOINTMENT");
        appointmentTitle.setStyle(
                "-fx-text-fill:#95694C;" +
                "-fx-font-size:11px;" +
                "-fx-font-weight:bold;");

        Label appointmentAnimal = new Label( "Lakshmi");
        appointmentAnimal.setStyle(
                "-fx-text-fill:#432A1E;" +
                "-fx-font-size:14px;" +
                "-fx-font-weight:bold;");

        Label doctorName = new Label("Dr. Anjali Patil" );
        doctorName.setStyle(
                "-fx-text-fill:#8B6A59;" +
                "-fx-font-size:13px;");

        appointmentDetails.getChildren().addAll(
                appointmentTitle,
                appointmentAnimal,
                doctorName);


        // Spacer
        Region appointmentSpacer = new Region();
        HBox.setHgrow(
                appointmentSpacer,
                javafx.scene.layout.Priority.ALWAYS);


        // Right side
        VBox appointmentRight = new VBox(5);
        appointmentRight.setAlignment(Pos.CENTER_RIGHT);
        Label appointmentTime = new Label(  "Tomorrow • 10:30 AM");
        appointmentTime.setStyle(
                "-fx-text-fill:#432A1E;" +
                "-fx-font-size:13px;" +
                "-fx-font-weight:bold;");

        Label scheduled = new Label( "SCHEDULED");
        scheduled.setStyle(
                "-fx-background-color:#F1E6D0;" +
                "-fx-text-fill:#95694C;" +
                "-fx-font-size:9px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:12px;" +
                "-fx-padding:5px 10px;");

        appointmentRight.getChildren().addAll(
                appointmentTime,
                scheduled );


        // Mark Done button
        Button appointmentDone = new Button("Mark Done");
        appointmentDone.setPrefWidth(94);
        appointmentDone.setPrefHeight(35);
        appointmentDone.setStyle(
                "-fx-background-color:white;" +
                "-fx-text-fill:#432A1E;" +
                "-fx-font-size:12px;" +
                "-fx-border-color:#DDC9A9;" +
                "-fx-border-radius:20px;" +
                "-fx-background-radius:20px;"+"-fx-border-color: black;" +
                                "-fx-border-width: 1px;" +
                                "-fx-border-radius: 20px;");

        appointmentDone.setOnAction(event -> {
                System.out.println(  "Appointment Mark Done");

        });

        appointmentCard.getChildren().addAll(
                appointmentIcon,
                appointmentDetails,
                appointmentSpacer,
                appointmentRight,
                appointmentDone    );


        // ADD EVERYTHING
        content.getChildren().addAll(
                heading,
                vaccinationCard,
                medicineCard,
                appointmentCard);

        
                        StackPane centerPane = new StackPane();
                        centerPane.getChildren().addAll(content);
                        // centerPane.getChildren().add(pageContent);
                        //imageView.fitWidthProperty().bind(centerPane.widthProperty());
                        //imageView.fitHeightProperty().bind(centerPane.heightProperty());
                        // content.prefWidthProperty().bind(centerPane.widthProperty());
                        // content.prefHeightProperty().bind(centerPane.heightProperty());
                        // content.getChildren().add(centerPane);

                        return centerPane;
                }

        }
        