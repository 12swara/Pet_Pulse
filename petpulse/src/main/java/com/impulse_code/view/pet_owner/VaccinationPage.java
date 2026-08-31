package com.impulse_code.view.pet_owner;

import java.util.ArrayList;
import java.util.List;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class VaccinationPage {

    public VBox getVaccinationCenter() {

        // MAIN CONTENT
        VBox content = new VBox(20);
        content.setPadding(new Insets(30));
        content.setStyle(
                "-fx-background-image: url('assets/images/backimage.jpeg');" +
                "-fx-background-size: cover;" +
                "-fx-background-position: center center;" +
                "-fx-background-repeat: no-repeat;");

        // TITLE + SCHEDULE BUTTON
        HBox top = new HBox();
        top.setAlignment(Pos.CENTER_LEFT);
        VBox titleBox = new VBox(5);

        Label title = new Label("Vaccinations");
        title.setStyle("-fx-font-size:28px;" +"-fx-font-weight:bold;" + "-fx-text-fill: white;");

        Label subtitle = new Label("A complete immunisation history for every animal.");
        subtitle.setStyle( "-fx-font-size:14px;" +"-fx-text-fill: white;");
        titleBox.getChildren().addAll(
                title,
                subtitle);


        Button scheduleButton = new Button("💉  Schedule Vaccination");
        scheduleButton.setStyle(
                "-fx-background-color: #ea3434;" +
                "-fx-text-fill:white;" +
                "-fx-font-size:14px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:25;" +
                "-fx-padding:12 22 12 22;"+"-fx-border-color: black;" +
                                "-fx-border-width: 1px;" +
                                "-fx-border-radius: 20px;");

        HBox.setMargin( scheduleButton, new Insets(0, 0, 0, 650));
        top.getChildren().addAll(
                titleBox,
                scheduleButton);

        // SUMMARY CARDS
        HBox summary = new HBox(15);
        summary.setPrefHeight(80);
        
        VBox completedCard = createSummaryCard(
                        "Completed this year",
                        "12");

        
        VBox dueCard = createSummaryCard(
                        "Due this month",
                        "2");
        
        VBox overdueCard =  createSummaryCard(
                        "Overdue",
                        "0");
        
        summary.getChildren().addAll(
                completedCard,
                dueCard,
                overdueCard);

        // VACCINATION TABLE
        VBox table = new VBox();
        table.setStyle(
                "-fx-background-color:white;" +
                "-fx-border-color:#E5D5B8;" +
                "-fx-border-radius:20;" +
                "-fx-background-radius:20;"+"fx-border-color: black;" +
                                                "-fx-border-width: 1;" +
                                                "-fx-border-radius: 20px;");

        // TABLE HEADER
        HBox header = new HBox();
        header.setAlignment(Pos.CENTER_LEFT);
        header.setPrefHeight(40);
        header.setPadding(  new Insets(0, 20, 0, 20));
        header.setStyle("-fx-background-color:#FBF7EE;" +
        "-fx-background-radius:20 20 0 0;"+
        "-fx-border-color: black;" +
                "-fx-border-width: 2px;" +
                "-fx-border-radius: 20px;"+"fx-border-color: black;" +
                                                "-fx-border-width: 1;" +
                                                "-fx-border-radius: 20px;");
        

        Label animalHeader = createHeader("ANIMAL");
        animalHeader.setPrefWidth(220);
        Label vaccineHeader = createHeader("VACCINE");
        vaccineHeader.setPrefWidth(290);


        Label dateHeader = createHeader("DATE");
        dateHeader.setPrefWidth(285);

        Label statusHeader = createHeader("STATUS");

        header.getChildren().addAll(
                animalHeader,
                vaccineHeader,
                dateHeader,
                statusHeader);

        table.getChildren().add(header);


        // DYNAMIC VACCINATION DATA
        List<String[]> vaccinationData = new ArrayList<>();

        vaccinationData.add(
                new String[]{
                        "Lakshmi",
                        "FMD Vaccine",
                        "10 Aug 2026",
                        "Due"
                });

        vaccinationData.add(
                new String[]{
                        "Gauri",
                        "PPR Vaccine",
                        "14 Aug 2026",
                        "Due"
                });


        vaccinationData.add(
                new String[]{
                        "Bruno",
                        "Anti-Rabies",
                        "02 Jun 2026",
                        "Completed"
                }
        );

        vaccinationData.add(
                new String[]{
                        "Lakshmi",
                        "HS Vaccine",
                        "18 Apr 2026",
                        "Completed"
                }
        );

        // CREATE CARDS DYNAMICALLY
        for (String[] data : vaccinationData) {

                HBox card =
                        createVaccinationCard(
                                data[0],
                                data[1],
                                data[2],
                                data[3]
                        );

                table.getChildren().add(card);
        }

        // BOTTOM INFORMATION
        HBox info = new HBox(8);
        info.setAlignment(Pos.CENTER_LEFT);
        

        Label icon = new Label("✓");
        icon.setStyle(
                "-fx-text-fill:#6B8E23;" +
                "-fx-font-size:16px;" +
                "-fx-font-weight:bold;");


        Label infoText = new Label("All records sync automatically to each animal's digital health identity.");
        infoText.setStyle(
                "-fx-font-size:13px;" +
                "-fx-text-fill:#946B52;");

        info.getChildren().addAll(
                icon,
                infoText);

        // ADD EVERYTHING
        content.getChildren().addAll(
                top,
                summary,
                table,
                info );

        return content;
        }


        // SUMMARY CARD METHOD
        private VBox createSummaryCard(
                String text,
                String number) {

        VBox card = new VBox();
        card.setPrefWidth(360);
        card.setPrefHeight(70);
        card.setAlignment(Pos.CENTER_LEFT);
        card.setPadding( new Insets(10, 20, 10, 20));
        card.setStyle(
                "-fx-background-color:white;" +
                "-fx-border-color:#E5D5B8;" +
                "-fx-border-radius:20;" +
                "-fx-background-radius:20;");

        HBox row = new HBox();
        row.setAlignment(Pos.CENTER_LEFT);
        Label name = new Label(text);
        name.setStyle("-fx-font-size:13px;" +"-fx-text-fill:#765858;");

        Label value = new Label(number);
        value.setStyle("-fx-font-size:24px;" +"-fx-font-weight:bold;" +"-fx-text-fill:#3E2A2A;");

        HBox.setMargin(
                value,
                new Insets(0, 0, 0, 170));

        row.getChildren().addAll(
                name,
                value);

        card.getChildren().add(row);
        return card;
        }

        // VACCINATION CARD METHOD
        private HBox createVaccinationCard(
                String animal,
                String vaccine,
                String date,
                String status) {

        HBox card = new HBox();
        card.setAlignment( Pos.CENTER_LEFT);
        card.setPrefHeight(50);
        card.setPadding( new Insets(0, 20, 0, 20));
        card.setStyle( "-fx-background-color:white;" +"-fx-border-color:#E5D5B8;" + "-fx-border-width:0 0 1 0;");

        // ANIMAL
        Label animalLabel = new Label(animal);
        animalLabel.setPrefWidth(220);
        animalLabel.setStyle(
                "-fx-font-size:14px;" +
                "-fx-font-weight:bold;" +
                "-fx-text-fill:#3E2A2A;");


        // VACCINE
        Label vaccineLabel = new Label(vaccine);
        vaccineLabel.setPrefWidth(290);
        vaccineLabel.setStyle( "-fx-font-size:14px;" +"-fx-text-fill:#765858;");

        // DATE
        Label dateLabel = new Label(date);
        dateLabel.setPrefWidth(285);
        dateLabel.setStyle("-fx-font-size:14px;" + "-fx-text-fill:#765858;");

        // STATUS
        Label statusLabel = new Label("●  " + status);
        statusLabel.setPadding(  new Insets(4, 10, 4, 10));

        if (status.equalsIgnoreCase("Completed")) {
                statusLabel.setStyle(
                        "-fx-background-color:#E8F1D9;" +
                        "-fx-text-fill:#638B19;" +
                        "-fx-background-radius:15;" +
                        "-fx-font-size:12px;" +
                        "-fx-font-weight:bold;");

        } else {
                statusLabel.setStyle(
                        "-fx-background-color:#F9EBCB;" +
                        "-fx-text-fill:#C78A0A;" +
                        "-fx-background-radius:15;" +
                        "-fx-font-size:12px;" +
                        "-fx-font-weight:bold;");
        }


        // ADD TO CARD
        card.getChildren().addAll(
                animalLabel,
                vaccineLabel,
                dateLabel,
                statusLabel);

        return card;
        }

        // HEADER METHOD
        private Label createHeader(String text) {
        Label label =  new Label(text);
        label.setStyle(
                "-fx-font-size:11px;" +
                "-fx-font-weight:bold;" +
                "-fx-text-fill:#946B52;");

        return label;
        }
}