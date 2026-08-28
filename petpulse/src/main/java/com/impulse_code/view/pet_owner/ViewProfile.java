package com.impulse_code.view.pet_owner;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class ViewProfile {


        public StackPane getCreateAnimalHealthProfile() {

                ImageView imageView = new ImageView(new Image("assets/images/backimage.jpeg"));

                // MAIN CONTENT
                VBox content = new VBox(18);
                content.setPadding(new Insets(28, 30, 30, 30));
                content.setPrefWidth(1100);
                content.setPrefHeight(750);
                VBox.setVgrow(content, Priority.ALWAYS);
                content.setStyle("-fx-background-size: cover;" +
                                                "-fx-background-position: center center;" +
                                                "-fx-background-repeat: no-repeat;");


                // TITLE
                Label title = new Label("Create Animal Health Profile");
                title.setStyle("-fx-text-fill: white;" +
                                                "-fx-font-size:28px;" +
                                                "-fx-font-weight:bold;");

                // SUBTITLE
                Label subtitle = new Label( "One profile, a lifetime of health history.");
                subtitle.setStyle( "-fx-text-fill: white;" +  "-fx-font-size:14px;");

                // HEADING
                VBox heading = new VBox(
                                title,
                                subtitle);
                heading.setSpacing(6);


                // PROFILE CARD
                VBox profileCard = new VBox(18);
                profileCard.setPadding(  new Insets(28));
                profileCard.setPrefWidth(1000);
                profileCard.setPrefHeight(600);
                profileCard.setMaxWidth(Double.MAX_VALUE);
                profileCard.setStyle("-fx-background-color:white;" +
                                                "-fx-background-radius:22px;" +
                                                "-fx-border-color:#E3CDAA;" +
                                                "-fx-border-radius:22px;"+"-fx-border-color: black;" +
                                                        "-fx-border-width: 1px;" +
                                                        "-fx-border-radius: 20px;");

                // TOP FORM AREA
                HBox formArea = new HBox(30);
                formArea.setAlignment(  Pos.TOP_LEFT);

                // ANIMAL PHOTO
                VBox photoSection = new VBox(10);
                photoSection.setPrefWidth(205);
               
                Label photoLabel = new Label(  "Animal Photo");
                photoLabel.setStyle( "-fx-text-fill:#432A1E;" +
                                                "-fx-font-size:13px;" +
                                                "-fx-font-weight:bold;");

                // Upload photo box
                VBox uploadBox = new VBox(12);
                uploadBox.setPrefWidth(207);
                uploadBox.setPrefHeight(205);
                uploadBox.setAlignment(Pos.CENTER);
                uploadBox.setStyle(  "-fx-background-color:#F9F5EC;" +
                                                "-fx-border-color:#DFCBA9;" +
                                                "-fx-border-style:dashed;" +
                                                "-fx-border-radius:22px;" +
                                                "-fx-background-radius:22px;"+"-fx-border-color: black;" +
                                                        "-fx-border-width: 1px;" +
                                                        "-fx-border-radius: 20px;");

                Label imageIcon = new Label("▧+");
                imageIcon.setStyle( "-fx-text-fill:#806557;" + "-fx-font-size:28px;");

                Label uploadText = new Label("Upload photo");
                uploadText.setStyle(  "-fx-text-fill:#765C4E;" +
                                                "-fx-font-size:12px;" +
                                                "-fx-font-weight:bold;");

                uploadBox.getChildren().addAll(
                                imageIcon,
                                uploadText);

                photoSection.getChildren().addAll(
                                photoLabel,
                                uploadBox);

        
                // FORM COLUMN
                HBox formColumns = new HBox(20);
                formColumns.setPrefWidth(815);

                // LEFT FORM COLUMN
                VBox leftColumn = new VBox(18);
                leftColumn.setPrefWidth(398);

                // ANIMAL NAME
                Label nameLabel = new Label(  "Animal Name");
                nameLabel.setStyle(   "-fx-text-fill:#432A1E;" +"-fx-font-size:13px;" +"-fx-font-weight:bold;");

                TextField nameField = new TextField("Lakshmi");
                nameField.setPrefHeight(41);
                nameField.setStyle( "-fx-background-color:white;" +
                                                "-fx-border-color:#DFCBA9;" +
                                                "-fx-border-radius:22px;" +
                                                "-fx-background-radius:22px;" +
                                                "-fx-text-fill:#806557;" +
                                                "-fx-font-size:13px;" +
                                                "-fx-padding:0 14px;"+
                                                "-fx-border-color: black;" +
                                                "-fx-border-width: 1px;" +
                                                "-fx-border-radius: 20px;");

                VBox nameBox = new VBox(7);
                nameBox.getChildren().addAll(
                                nameLabel,
                                nameField);

                

                // BREED
                Label breedLabel = new Label( "Breed");
                breedLabel.setStyle( "-fx-text-fill:#432A1E;" + "-fx-font-size:13px;" +"-fx-font-weight:bold;");

                TextField breedField = new TextField("Gir");
                breedField.setPrefHeight(41);
                breedField.setStyle( "-fx-background-color:white;" +
                                                "-fx-border-color:#DFCBA9;" +
                                                "-fx-border-radius:22px;" +
                                                "-fx-background-radius:22px;" +
                                                "-fx-text-fill:#806557;" +
                                                "-fx-font-size:13px;" +
                                                "-fx-padding:0 14px;"+"-fx-border-color: black;" +
                                                        "-fx-border-width: 1px;" +
                                                        "-fx-border-radius: 20px;");

                VBox breedBox = new VBox(7);
                breedBox.getChildren().addAll(
                                breedLabel,
                                breedField);

                // GENDER
                Label genderLabel = new Label("Gender");
                genderLabel.setStyle("-fx-text-fill:#432A1E;" +"-fx-font-size:13px;" + "-fx-font-weight:bold;");

                ComboBox<String> genderCombo = new ComboBox<>();
                genderCombo.getItems().addAll("Female","Male");
                genderCombo.setValue("Female");
                genderCombo.setPrefWidth(398);
                genderCombo.setPrefHeight(41);
                genderCombo.setStyle("-fx-background-color:white;" +
                                                "-fx-border-color:#DFCBA9;" +
                                                "-fx-border-radius:22px;" +
                                                "-fx-background-radius:22px;" +
                                                "-fx-font-size:13px;"+"-fx-border-color: black;" +
                                                        "-fx-border-width: 1px;" +
                                                        "-fx-border-radius: 20px;");

                VBox genderBox = new VBox(7);
                genderBox.getChildren().addAll(
                                genderLabel,
                                genderCombo);

                // COLOR
                Label colorLabel = new Label("Color");
                colorLabel.setStyle("-fx-text-fill:#432A1E;" + "-fx-font-size:13px;" +  "-fx-font-weight:bold;");

                TextField colorField = new TextField("Reddish brown");
                colorField.setPrefHeight(41);
                colorField.setStyle( "-fx-background-color:white;" +
                                                "-fx-border-color:#DFCBA9;" +
                                                "-fx-border-radius:22px;" +
                                                "-fx-background-radius:22px;" +
                                                "-fx-text-fill:#806557;" +
                                                "-fx-font-size:13px;" +
                                                "-fx-padding:0 14px;"+"-fx-border-color: black;" +
                                                        "-fx-border-width: 1px;" +
                                                        "-fx-border-radius: 20px;");

                VBox colorBox = new VBox(7);
                colorBox.getChildren().addAll(
                                colorLabel,
                                colorField);

                leftColumn.getChildren().addAll(
                                nameBox,
                                breedBox,
                                genderBox,
                                colorBox);


                // RIGHT FORM COLUMN
                VBox rightColumn = new VBox(18);
                rightColumn.setPrefWidth(398);

        
                // ANIMAL TYPE
                Label typeLabel = new Label(  "Animal Type");
                typeLabel.setStyle("-fx-text-fill:#432A1E;" +
                                                "-fx-font-size:13px;" +
                                                "-fx-font-weight:bold;");

                ComboBox<String> typeCombo = new ComboBox<>();
                typeCombo.getItems().addAll(
                                "Cow",
                                "Goat",
                                "Dog",
                                "Cat",
                                "Other");

                typeCombo.setValue( "Cow");
                typeCombo.setPrefWidth(398);
                typeCombo.setPrefHeight(41);
                typeCombo.setStyle( "-fx-background-color:white;" +
                                                "-fx-border-color:#DFCBA9;" +
                                                "-fx-border-radius:22px;" +
                                                "-fx-background-radius:22px;" +
                                                "-fx-font-size:13px;"+"-fx-border-color: black;" +
                                                        "-fx-border-width: 1px;" +
                                                        "-fx-border-radius: 20px;");

                VBox typeBox = new VBox(7);
                typeBox.getChildren().addAll(
                                typeLabel,
                                typeCombo);

                
                // DATE OF BIRTH
                Label dobLabel = new Label("Date of Birth");
                dobLabel.setStyle("-fx-text-fill:#432A1E;" +
                                                "-fx-font-size:13px;" +
                                                "-fx-font-weight:bold;");

                DatePicker dobPicker = new DatePicker();
                dobPicker.setPromptText(   "dd-mm-yyyy");
                dobPicker.setPrefWidth(398);
                dobPicker.setPrefHeight(41);
                dobPicker.setStyle("-fx-background-color:white;" +
                                                "-fx-border-color:#DFCBA9;" +
                                                "-fx-border-radius:22px;" +
                                                "-fx-background-radius:22px;" +
                                                "-fx-font-size:13px;"+"-fx-border-color: black;" +
                                                        "-fx-border-width: 1px;" +
                                                        "-fx-border-radius: 20px;");

                VBox dobBox = new VBox(7);
                dobBox.getChildren().addAll(
                                dobLabel,
                                dobPicker);


                // WEIGHT
                Label weightLabel = new Label("Weight (kg)");
                weightLabel.setStyle( "-fx-text-fill:#432A1E;" +
                                                "-fx-font-size:13px;" +
                                                "-fx-font-weight:bold;");

                TextField weightField = new TextField( "380");
                weightField.setPrefHeight(41);
                weightField.setStyle( "-fx-background-color:white;" +
                                                "-fx-border-color:#DFCBA9;" +
                                                "-fx-border-radius:22px;" +
                                                "-fx-background-radius:22px;" +
                                                "-fx-text-fill:#806557;" +
                                                "-fx-font-size:13px;" +
                                                "-fx-padding:0 14px;"+"-fx-border-color: black;" +
                                                        "-fx-border-width: 1px;" +
                                                        "-fx-border-radius: 20px;");

                VBox weightBox = new VBox(7);
                weightBox.getChildren().addAll(
                                weightLabel,
                                weightField);

                
                // IDENTIFICATION MARKS
                Label marksLabel = new Label("Identification Marks");
                marksLabel.setStyle( "-fx-text-fill:#432A1E;" +
                                                "-fx-font-size:13px;" +
                                                "-fx-font-weight:bold;");

                TextField marksField = new TextField(  "White patch on forehead");
                marksField.setPrefHeight(41);
                marksField.setStyle(  "-fx-background-color:white;" +
                                                "-fx-border-color:#DFCBA9;" +
                                                "-fx-border-radius:22px;" +
                                                "-fx-background-radius:22px;" +
                                                "-fx-text-fill:#806557;" +
                                                "-fx-font-size:13px;" +
                                                "-fx-padding:0 14px;"+"-fx-border-color: black;" +
                                                        "-fx-border-width: 1px;" +
                                                        "-fx-border-radius: 20px;");

                VBox marksBox = new VBox(7);
                marksBox.getChildren().addAll(
                                marksLabel,
                                marksField);

                rightColumn.getChildren().addAll(
                                typeBox,
                                dobBox,
                                weightBox,
                                marksBox);

        
                // ADD FORM COLUMN
                formColumns.getChildren().addAll(
                                leftColumn,
                                rightColumn);

                formArea.getChildren().addAll(
                                photoSection,
                                formColumns);

                // KNOWN ALLERGIES
                Label allergiesLabel = new Label("Known Allergies");
                allergiesLabel.setStyle( "-fx-text-fill:#432A1E;" +
                                                "-fx-font-size:13px;" +
                                                "-fx-font-weight:bold;");

                TextArea allergiesArea = new TextArea();
                allergiesArea.setText( "None known");
                allergiesArea.setPrefWidth(  815);
                allergiesArea.setPrefHeight(90);
                allergiesArea.setWrapText(true);
                allergiesArea.setStyle("-fx-background-color:white;" +
                                                "-fx-border-color:#DFCBA9;" +
                                                "-fx-border-radius:18px;" +
                                                "-fx-background-radius:18px;" +
                                                "-fx-text-fill:#806557;" +
                                                "-fx-font-size:13px;" +
                                                "-fx-padding:10px;"+"-fx-border-color: black;" +
                                                        "-fx-border-width: 1px;" +
                                                        "-fx-border-radius: 20px;");

                VBox allergiesBox = new VBox(7);
                allergiesBox.setPadding(new Insets(0, 0, 0, 237));
                allergiesBox.getChildren().addAll(
                                allergiesLabel,
                                allergiesArea);

                // SEPARATOR
                Separator separator = new Separator();
                separator.setStyle( "-fx-background-color:#E3CDAA;");

                  StackPane centerPane = new StackPane();

                // BUTTONS
                Button cancelButton = new Button("Cancel");
                cancelButton.setPrefWidth(85);
                cancelButton.setPrefHeight(42);
                cancelButton.setStyle( "-fx-background-color:white;" +
                                                "-fx-border-color:#DDC9A9;" +
                                                "-fx-border-radius:20px;" +
                                                "-fx-background-radius:20px;" +
                                                "-fx-text-fill:#432A1E;" +
                                                "-fx-font-size:12px;" +
                                                "-fx-font-weight:bold;"+"-fx-border-color: black;" +
                                                        "-fx-border-width: 1px;" +
                                                        "-fx-border-radius: 20px;");

                cancelButton.setOnAction(e -> {
                        System.out.println("go to Myanimal page ");
                        MyAnimals animals = new MyAnimals();
                        StackPane myanimalpage = animals.getMyAnimalscenter();
                
                         centerPane.getChildren().setAll(myanimalpage);

                });

                

                Button createButton = new Button(  "Create Health Profile");
                createButton.setPrefWidth(170);
                createButton.setPrefHeight(42);
                createButton.setStyle("-fx-background-color:#67921C;" +
                                                "-fx-background-radius:20px;" +
                                                "-fx-text-fill:white;" +
                                                "-fx-font-size:12px;" +
                                                "-fx-font-weight:bold;"+"-fx-border-color: black;" +
                                                        "-fx-border-width: 1px;" +
                                                        "-fx-border-radius: 20px;");
               createButton.setOnAction(event -> {
                                 System.out.println("Create Health Profile clicked");

                                         AnimalHelthProfileScanner aScanner = new AnimalHelthProfileScanner();

                                        Runnable callBack = new Runnable() {

                                                @Override
                                                public void run() {

                                                ViewProfile appointment =
                                                        new ViewProfile();

                                                StackPane previousPage =
                                                        appointment.getCreateAnimalHealthProfile();

                                                centerPane.getChildren().setAll(
                                                        previousPage
                                                );
                                                }
                                        };


                                        StackPane animalPane =  aScanner.getAnimalHelthProfileScanner(callBack);

                                        centerPane.getChildren().setAll(
                                                animalPane
                                        );
                                        });


                // BUTTON ROW
                HBox buttonRow = new HBox(12);
                buttonRow.setAlignment(Pos.CENTER_RIGHT);
                buttonRow.getChildren().addAll(
                                cancelButton,
                                createButton);

        
                // ADD EVERYTHING TO CARD
                profileCard.getChildren().addAll(
                                formArea,
                                allergiesBox,
                                separator,
                                buttonRow);

                // ADD TO MAIN CONTENT
                VBox pageContent = new VBox(18);
                pageContent.setPadding(new Insets(28, 30, 30, 30));
                pageContent.setMaxWidth(Double.MAX_VALUE);
                pageContent.setMaxHeight(Double.MAX_VALUE);
                pageContent.setFillWidth(true);
                pageContent.setStyle("-fx-background-color: transparent;");
                VBox.setVgrow(profileCard, Priority.ALWAYS);
                pageContent.getChildren().addAll(heading,profileCard);


                

                // STACKPANE
               
                 centerPane.getChildren().addAll(imageView);
                centerPane.getChildren().addAll( pageContent);
                // centerPane.getChildren().add(pageContent);
                imageView.fitWidthProperty().bind(centerPane.widthProperty());
                imageView.fitHeightProperty().bind(centerPane.heightProperty());
                pageContent.prefWidthProperty().bind(centerPane.widthProperty());
                pageContent.prefHeightProperty().bind(centerPane.heightProperty());
                content.getChildren().add(centerPane);

                // VBox return
                return centerPane;

        }
}