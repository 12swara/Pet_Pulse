package com.impulse_code.view.pet_owner;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class AnimalHelthProfileScanner {

    public StackPane getAnimalHelthProfileScanner(Runnable callBack) {

        ImageView imageView = new ImageView(new Image("assets/images/backimage.jpeg"));

        VBox popup = new VBox(15);
    popup.setAlignment(Pos.CENTER);
    popup.setPadding(new Insets(30));
    popup.setPrefWidth(380);
    popup.setPrefHeight(390);
    popup.setStyle("-fx-background-size: cover;" +
        "-fx-background-position: center center;" +
        "-fx-background-repeat: no-repeat;" );

        VBox profileCard = new VBox(18);
                profileCard.setPadding( new Insets(20));
                //profileCard.setPrefWidth(10);
                //profileCard.setPrefHeight(200);
                 profileCard.setMaxHeight(100);
                profileCard.setAlignment(Pos.TOP_CENTER);
                //profileCard.setMaxWidth(Double.MAX_VALUE);
                profileCard.setStyle("-fx-background-color:white;" +
                                                "-fx-background-radius:2px;" +
                                                "-fx-border-color:#E3CDAA;" +
                                                "-fx-border-radius:22px;"+"-fx-border-color: black;" +
                                                        "-fx-border-width: 1px;" +
                                                        "-fx-border-radius: 20px;");


       
    // Tick Icon
    Label tick = new Label("✓");
    tick.setStyle(
            "-fx-font-size: 22px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #66851E;" +
            "-fx-background-color: #EEF3E7;" +
            "-fx-background-radius: 50%;" +
            "-fx-padding: 10px 15px;"
    );


    // Title
    Label title = new Label("Welcome to PetPulse, Lakshmi!");
    title.setStyle(
            "-fx-font-size: 18px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: black;"
    );


    // Subtitle
    Label subtitle = new Label("Her digital health identity is ready.");
    subtitle.setStyle(
            "-fx-font-size: 13px;" +
            "-fx-text-fill:;"
    );


    // Pet ID
    Label petId = new Label("PP-COW-1024");
    petId.setStyle(
            "-fx-background-color: #F1EEE8;" +
            "-fx-background-radius: 20;" +
            "-fx-padding: 8px 18px;" +
            "-fx-font-size: 12px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #777777;"
    );


    // Close Button
    Button closeButton = new Button("Close");
    closeButton.setStyle(
            "-fx-background-color: white;" +
            "-fx-border-color: #D8D0C8;" +
            "-fx-border-radius: 25;" +
            "-fx-background-radius: 25;" +
            "-fx-padding: 10px 22px;"+"-fx-border-color: black;" +
                                                        "-fx-border-width: 1px;" +
                                                        "-fx-border-radius: 20px;");
        closeButton.setOnAction(e->{
                callBack.run();
        });



    // View Health Profile Button
    Button viewButton = new Button("View Health Profile");

    viewButton.setStyle(
            "-fx-background-color: #66851E;" +
            "-fx-text-fill: white;" +
            "-fx-font-weight: bold;" +
            "-fx-background-radius: 25;" +
            "-fx-padding: 10px 22px;"+"-fx-border-color: black;" +
                                                        "-fx-border-width: 1px;" +
                                                        "-fx-border-radius: 20px;"
    );


    HBox hb1 = new HBox(closeButton,viewButton);
    hb1.setAlignment(Pos.CENTER);
    hb1.setSpacing(10);

    profileCard.getChildren().addAll(
        tick,
        title,
        subtitle,
        petId,hb1
    );


    popup.getChildren().addAll(
            profileCard
    );

     StackPane centerPane = new StackPane();
                centerPane.getChildren().add(imageView);
                centerPane.getChildren().addAll(popup);
                // centerPane.getChildren().add(pageContent);
                imageView.fitWidthProperty().bind(centerPane.widthProperty());
                imageView.fitHeightProperty().bind(centerPane.heightProperty());
                // content.prefWidthProperty().bind(centerPane.widthProperty());
                // content.prefHeightProperty().bind(centerPane.heightProperty());
                // content.getChildren().add(centerPane);

                return centerPane;
}
}
       