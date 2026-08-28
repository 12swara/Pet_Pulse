package com.impulse_code.view.pet_owner;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class ProfilePage {

    public VBox getProfileCenter() {


        // CENTER CONTENT
        VBox content = new VBox(25);
        content.setPadding(new Insets(30));
        content.setStyle(
                "-fx-background-image: url('assets/images/backimage.jpeg');" +
                "-fx-background-size: cover;" +
                "-fx-background-position: center center;" +
                "-fx-background-repeat: no-repeat;"
        );
        
        // TITLE
        Label title = new Label("My Profile");
        title.setStyle("-fx-text-fill:white;" + "-fx-font-size:40px;" + "-fx-font-weight:bold;");

        
        // SUBTITLE
        Label subtitle = new Label("Keep your details up to date.");
        subtitle.setStyle( "-fx-text-fill: white;"+ "-fx-font-size:18px;");

        
        // HEADING
        VBox heading = new VBox(
                title,
                subtitle);
        heading.setSpacing(8);

        
        // PROFILE CARD
        VBox profileCard = new VBox(30);
        profileCard.setPadding( new Insets(35));
        profileCard.setPrefWidth(950);
        profileCard.setStyle( "-fx-background-color:white;" + 
                                "-fx-background-radius:30px;"+
                                        "-fx-border-color: black;" +
                                        "-fx-border-width: 1px;" +
                                        "-fx-border-radius: 20px;");

        
        // USER INFO
        HBox userInfo = new HBox(20);
        Label profileImage = new Label( "RP");
        profileImage.setPrefSize( 80,80);
        profileImage.setAlignment( Pos.CENTER);
        profileImage.setStyle(
                "-fx-background-color: #7a7676;"
                        + "-fx-background-radius:50px;"
                        + "-fx-text-fill: black;"
                        + "-fx-font-size:25px;"
                        + "-fx-font-weight:bold;");

        Label name = new Label( "Ramesh Patil");
        name.setStyle( "-fx-text-fill: black;"  + "-fx-font-size:22px;" + "-fx-font-weight:bold;");

        Label details = new Label(  "Farmer / Pet Owner • Baramati, Pune");
        details.setStyle( "-fx-text-fill: #545050;" + "-fx-font-size:16px;");

        VBox userDetails = new VBox(
                name,
                details);

        userDetails.setSpacing(8);
        userInfo.getChildren().addAll(
                profileImage,
                userDetails);

        // FORM ROW 1
        HBox row1 = new HBox(25);
        VBox nameBox = new VBox(10);
        Label fullNameLabel = new Label(  "Full Name");
        fullNameLabel.setStyle(
                "-fx-text-fill:black;"
                        + "-fx-font-size:16px;"
                        + "-fx-font-weight:bold;");

        TextField fullName = new TextField(  "Ramesh Patil");
        fullName.setPrefSize(430,55);
        fullName.setStyle(
                "-fx-background-color: white;"
                        + "-fx-border-color:#243252;"
                        + "-fx-border-radius:25px;"
                        + "-fx-background-radius:25px;"
                        + "-fx-text-fill: black;"
                        + "-fx-font-size:16px;"+"-fx-border-color: black;" +
                                        "-fx-border-width: 1px;" +
                                        "-fx-border-radius: 20px;");

        nameBox.getChildren().addAll(
                fullNameLabel,
                fullName);

        VBox emailBox = new VBox(10);
        Label emailLabel = new Label("Email");
        emailLabel.setStyle("-fx-text-fill:black;"
                        + "-fx-font-size:16px;"
                        + "-fx-font-weight:bold;");

        TextField email = new TextField("ramesh@petpulse.in");
        email.setPrefSize(430, 55);
        email.setStyle(
                "-fx-background-color: white;"
                        + "-fx-border-color:#243252;"
                        + "-fx-border-radius:25px;"
                        + "-fx-background-radius:25px;"
                        + "-fx-text-fill:black;"
                        + "-fx-font-size:16px;"+"-fx-border-color: black;" +
                                        "-fx-border-width: 1px;" +
                                        "-fx-border-radius: 20px;");

        emailBox.getChildren().addAll(
                emailLabel,
                email);

        row1.getChildren().addAll(
                nameBox,
                emailBox);


        // FORM ROW 2
        HBox row2 = new HBox(25);
        VBox phoneBox = new VBox(10);
        Label phoneLabel = new Label(  "Phone");
        phoneLabel.setStyle(
                "-fx-text-fill:black;"
                        + "-fx-font-size:16px;"
                        + "-fx-font-weight:bold;");

        TextField phone = new TextField("+91 98765 43210");
        phone.setPrefSize( 430,55);
        phone.setStyle(
                "-fx-background-color: white;"
                        + "-fx-border-color:#243252;"
                        + "-fx-border-radius:25px;"
                        + "-fx-background-radius:25px;"
                        + "-fx-text-fill:black;"
                        + "-fx-font-size:16px;"+"-fx-border-color: black;" +
                                        "-fx-border-width: 1px;" +
                                        "-fx-border-radius: 20px;");

        phoneBox.getChildren().addAll(
                phoneLabel,
                phone);

        VBox cityBox = new VBox(10);
        Label cityLabel = new Label(  "Village / City");
        cityLabel.setStyle(
                "-fx-text-fill:black;"
                        + "-fx-font-size:16px;"
                        + "-fx-font-weight:bold;");

        TextField city = new TextField( "Baramati, Pune");
        city.setPrefSize(  430,55);
        city.setStyle(
                "-fx-background-color: white;"
                        + "-fx-border-color:#243252;"
                        + "-fx-border-radius:25px;"
                        + "-fx-background-radius:25px;"
                        + "-fx-text-fill: black;"
                        + "-fx-font-size:16px;"+"-fx-border-color: black;" +
                                        "-fx-border-width: 1px;" +
                                        "-fx-border-radius: 20px;");

        cityBox.getChildren().addAll(
                cityLabel,
                city);

        row2.getChildren().addAll(
                phoneBox,
                cityBox);


        // BUTTONS

        HBox buttons = new HBox(15);
        buttons.setAlignment(   Pos.CENTER_RIGHT);
        Button cancel = new Button( "Cancel");
        cancel.setPrefSize(120,55);
        cancel.setStyle(
                "-fx-background-color:  #9f2e12;"
                        + "-fx-border-color:#3B4668;"
                        + "-fx-border-radius:25px;"
                        + "-fx-background-radius:25px;"
                        + "-fx-text-fill:white;"
                        + "-fx-font-size:16px;"
                        + "-fx-font-weight:bold;"+"-fx-border-color: black;" +
                                        "-fx-border-width: 2px;" +
                                        "-fx-border-radius: 20px;");

        Button save = new Button(  "Save Changes");
        save.setPrefSize( 170,55);
        save.setStyle(
                "-fx-background-color: #9f2e12;"
                        + "-fx-background-radius:25px;"
                        + "-fx-text-fill:white;"
                        + "-fx-font-size:16px;"
                        + "-fx-font-weight:bold;"+"-fx-border-color: black;" +
                                        "-fx-border-width: 2px;" +
                                        "-fx-border-radius: 20px;" );

        buttons.getChildren().addAll(
                cancel,
                save);


        // ADD TO PROFILE CARD
        profileCard.getChildren().addAll(
                userInfo,
                row1,
                row2,
                buttons);

        // ADD TO CONTENT
        content.getChildren().addAll(
                heading,
                profileCard);

        return content;
        }
        
}
