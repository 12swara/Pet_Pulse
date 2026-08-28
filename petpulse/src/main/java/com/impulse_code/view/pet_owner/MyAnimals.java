package com.impulse_code.view.pet_owner;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class MyAnimals {


    public StackPane getMyAnimalscenter() {

        ImageView imageView = new ImageView(new Image("assets/images/backimage.jpeg"));


        // CENTER CONTENT
        VBox content = new VBox(20);
        content.setPadding(new Insets(30, 30, 30, 30));
        content.setPrefWidth(1100);
        content.setPrefHeight(750);
        content.setStyle(
                "-fx-background-image: url('assets/images/backimage.jpeg');" +
                "-fx-background-size: cover;" +
                "-fx-background-position: center center;" +
                "-fx-background-repeat: no-repeat;");

        // TITLE
        Label title = new Label("My Animals");
        title.setStyle(
                "-fx-text-fill:white;" +
                "-fx-font-size:28px;" +
                "-fx-font-weight:bold;");


        // SUBTITLE
        Label subtitle = new Label( "Every animal. One health identity.");
        subtitle.setStyle(
                "-fx-text-fill:white;" +
                "-fx-font-size:14px;");

        // HEADING
        VBox heading = new VBox(
                title,
                subtitle);
        heading.setSpacing(6);


        
        // TITLE ROW
        HBox titleRow = new HBox(heading);
        titleRow.setAlignment(Pos.CENTER_LEFT );

        Region titleSpacer = new Region();
        HBox.setHgrow( titleSpacer, javafx.scene.layout.Priority.ALWAYS );

        titleRow.getChildren().addAll(
                titleSpacer);


        // ANIMAL CARDS
        HBox cards = new HBox(20);
        cards.setPadding( new Insets(0, 0, 5, 0));
        cards.setAlignment( Pos.TOP_LEFT);


        // LAKSHMI CARD
        VBox lakshmiCard = new VBox(0);
        lakshmiCard.setPrefWidth(355);
        lakshmiCard.setPrefHeight(333);
        lakshmiCard.setMinWidth(355);
        lakshmiCard.setMaxWidth(355);
        lakshmiCard.setStyle(
                "-fx-background-color:white;" +
                "-fx-background-radius:22px;" +
                "-fx-border-color:#E3CDAA;" +
                "-fx-border-radius:22px;"+"-fx-border-color: black;" +
                                "-fx-border-width: 2px;" +
                                "-fx-border-radius: 20px;");


        // COW IMAGE
        ImageView cowImage = new ImageView();
        Image cow = new Image( "assets\\images\\cow.png");
        cowImage.setImage(cow);
        cowImage.setFitWidth(355);
        cowImage.setFitHeight(165);
        cowImage.setPreserveRatio(false);


        // LAKSHMI DETAILS
        VBox cowDetails = new VBox(5);
        cowDetails.setPadding(  new Insets(12, 18, 15, 18));


        // Name + health
        HBox cowNameRow = new HBox();
        cowNameRow.setAlignment(    Pos.CENTER_LEFT);

        Label lakshmi = new Label( "Lakshmi" );
        lakshmi.setStyle(
                "-fx-text-fill:#432A1E;" +
                "-fx-font-size:16px;" +
                "-fx-font-weight:bold;" );


        Region cowNameSpacer = new Region();
        HBox.setHgrow(cowNameSpacer,  javafx.scene.layout.Priority.ALWAYS);

        Label cowHealth = new Label( "●  Healthy");
        cowHealth.setStyle(
                "-fx-text-fill:#67921C;" +
                "-fx-background-color:#EAF2D7;" +
                "-fx-font-size:11px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:14px;" +
                "-fx-padding:5px 9px;");

        cowNameRow.getChildren().addAll(
                lakshmi,
                cowNameSpacer,
                cowHealth    );


        // Cow type
        Label cowType = new Label(  "Gir Cow");
        cowType.setStyle(
                "-fx-text-fill:#806557;" +
                "-fx-font-size:13px;");


        // Cow ID
        Label cowId = new Label( "PP-COW-1024");
        cowId.setStyle(
                "-fx-text-fill:#86674F;" +
                "-fx-background-color:#F1E8D7;" +
                "-fx-background-radius:12px;" +
                "-fx-font-size:10px;" +
                "-fx-padding:5px 9px;");


        // View Profile
        Button cowProfile = new Button("View Profile");
        cowProfile.setMaxWidth( Double.MAX_VALUE);
        cowProfile.setPrefHeight(35);
        cowProfile.setStyle(
                "-fx-background-color:white;" +
                "-fx-border-color:#DDC9A9;" +
                "-fx-border-radius:20px;" +
                "-fx-background-radius:20px;" +
                "-fx-text-fill:#432A1E;" +
                "-fx-font-size:12px;" +
                "-fx-font-weight:bold;"+"-fx-border-color: black;" +
                                "-fx-border-width: 1px;" +
                                "-fx-border-radius: 20px;");
        cowProfile.setOnAction(event -> {
                System.out.println( "Lakshmi Profile");
                LakshmiDigitalHelthprofile  lm = new LakshmiDigitalHelthprofile();
                                StackPane SelectVeternerianpage = lm.getlakshmiHealthProfile();
                                content.getChildren().setAll(SelectVeternerianpage.getChildren());
                                //content.getChildren().clear();
                                //content.getChildren().add(SelectVeternerianpage);
        
        });

        cowDetails.getChildren().addAll(
                cowNameRow,
                cowType,
                cowId,
                cowProfile );

        lakshmiCard.getChildren().addAll(
                cowImage,
                cowDetails );



        // GAURI CARD
        VBox gauriCard = new VBox(0);
        gauriCard.setPrefWidth(355);
        gauriCard.setPrefHeight(333);
        gauriCard.setMinWidth(355);
        gauriCard.setMaxWidth(355);
        gauriCard.setStyle(
                "-fx-background-color:white;" +
                "-fx-background-radius:22px;" +
                "-fx-border-color:#E3CDAA;" +
                "-fx-border-radius:22px;"+"-fx-border-color: black;" +
                                "-fx-border-width: 2px;" +
                                "-fx-border-radius: 20px;");


        
        // GOAT IMAGE
        ImageView goatImage = new ImageView();
        Image goat = new Image( "assets\\images\\Goat.png");
        goatImage.setImage(goat);
        goatImage.setFitWidth(355);
        goatImage.setFitHeight(165);
        goatImage.setPreserveRatio(false);


        // GAURI DETAILS
        VBox goatDetails = new VBox(5);
        goatDetails.setPadding(  new Insets(12, 18, 15, 18) );


        // Name + health
        HBox goatNameRow = new HBox();
        goatNameRow.setAlignment(Pos.CENTER_LEFT);


        Label gauri = new Label( "Gauri");
        gauri.setStyle(
                "-fx-text-fill:#432A1E;" +
                "-fx-font-size:16px;" +
                "-fx-font-weight:bold;");


        Region goatNameSpacer = new Region();
        HBox.setHgrow(  goatNameSpacer, javafx.scene.layout.Priority.ALWAYS );

        Label goatHealth = new Label( "●  Vaccination Due");
        goatHealth.setStyle(
                "-fx-text-fill:#C78A14;" +
                "-fx-background-color:#F9EBCB;" +
                "-fx-font-size:11px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:14px;" +
                "-fx-padding:5px 9px;");

        goatNameRow.getChildren().addAll(
                gauri,
                goatNameSpacer,
                goatHealth    );


        // Goat type
        Label goatType = new Label("Osmanabadi Goat");
        goatType.setStyle(
                "-fx-text-fill:#806557;" +
                "-fx-font-size:13px;");


        // Goat ID
        Label goatId = new Label("PP-GOT-2071");
        goatId.setStyle(
                "-fx-text-fill:#86674F;" +
                "-fx-background-color:#F1E8D7;" +
                "-fx-background-radius:12px;" +
                "-fx-font-size:10px;" +
                "-fx-padding:5px 9px;");

        // Profile button
        Button goatProfile = new Button( "View Profile");
        goatProfile.setMaxWidth( Double.MAX_VALUE);
        goatProfile.setPrefHeight(35);
        goatProfile.setStyle(
                "-fx-background-color:white;" +
                "-fx-border-color:#DDC9A9;" +
                "-fx-border-radius:20px;" +
                "-fx-background-radius:20px;" +
                "-fx-text-fill:#432A1E;" +
                "-fx-font-size:12px;" +
                "-fx-font-weight:bold;"+"-fx-border-color: black;" +
                                "-fx-border-width: 1px;" +
                                "-fx-border-radius: 20px;");
        goatProfile.setOnAction(event -> {
                System.out.println(  "Gauri Profile");
                GoatDigitalHelthProf digitalHelthProf = new GoatDigitalHelthProf();
                StackPane goatprofile = digitalHelthProf.getgoatHealthProfile();
                content.getChildren().setAll(goatprofile.getChildren());
                                //content.getChildren().clear();
                                //content.getChildren().add(goatprofile);
        


        });

        goatDetails.getChildren().addAll(
                goatNameRow,
                goatType,
                goatId,
                goatProfile);

        gauriCard.getChildren().addAll(
                goatImage,
                goatDetails );


        // BRUNO CARD
        VBox brunoCard = new VBox(0);
        brunoCard.setPrefWidth(355);
        brunoCard.setPrefHeight(350);
        brunoCard.setMinWidth(355);
        brunoCard.setMaxWidth(355);
        brunoCard.setStyle(
                "-fx-background-color:white;" +
                "-fx-background-radius:22px;" +
                "-fx-border-color:#E3CDAA;" +
                "-fx-border-radius:22px;"+"-fx-border-color: black;" +
                                "-fx-border-width: 2px;" +
                                "-fx-border-radius: 20px;");


        
        // DOG IMAGE
        ImageView dogImage = new ImageView();
        Image dog = new Image( "assets\\images\\dog.png");
        dogImage.setImage(dog);
        dogImage.setFitWidth(350);
        dogImage.setFitHeight(165);
        dogImage.setPreserveRatio(false);


        // BRUNO DETAILS
        VBox dogDetails = new VBox(5);
        dogDetails.setPadding( new Insets(12, 18, 15, 18));


        // Name + health
        HBox dogNameRow = new HBox();
        dogNameRow.setAlignment( Pos.CENTER_LEFT);


        Label bruno = new Label( "Bruno");
        bruno.setStyle(
                "-fx-text-fill:#432A1E;" +
                "-fx-font-size:16px;" +
                "-fx-font-weight:bold;");

        Region dogNameSpacer = new Region();
        HBox.setHgrow( dogNameSpacer, javafx.scene.layout.Priority.ALWAYS);


        Label dogHealth = new Label(   "●  Healthy");
        dogHealth.setStyle(
                "-fx-text-fill:#67921C;" +
                "-fx-background-color:#EAF2D7;" +
                "-fx-font-size:11px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:14px;" +
                "-fx-padding:5px 9px;");

        dogNameRow.getChildren().addAll(
                bruno,
                dogNameSpacer,
                dogHealth);

        // Dog type
        Label dogType = new Label( "Labrador Dog");
        dogType.setStyle(
                "-fx-text-fill:#806557;" +
                "-fx-font-size:13px;");


        // Dog ID
        Label dogId = new Label("PP-DOG-3312");
        dogId.setStyle(
                "-fx-text-fill:#86674F;" +
                "-fx-background-color:#F1E8D7;" +
                "-fx-background-radius:12px;" +
                "-fx-font-size:10px;" +
                "-fx-padding:5px 9px;");


        //Profile button
        Button dogProfile = new Button( "View Profile");
        dogProfile.setMaxWidth(Double.MAX_VALUE);
        dogProfile.setPrefHeight(35);
        dogProfile.setStyle(
                "-fx-background-color:white;" +
                "-fx-border-color:#DDC9A9;" +
                "-fx-border-radius:20px;" +
                "-fx-background-radius:20px;" +
                "-fx-text-fill:#432A1E;" +
                "-fx-font-size:12px;" +
                "-fx-font-weight:bold;"+"-fx-border-color: black;" +
                                "-fx-border-width: 1px;" +
                                "-fx-border-radius: 20px;"
        );

        dogProfile.setOnAction(event -> {
                System.out.println("Bruno Profile");
                BrunoDigitalHelthProf brunoprofile = new BrunoDigitalHelthProf();
                StackPane dogprofile = brunoprofile.getBrunoHealthProfile();
                content.getChildren().setAll(dogprofile.getChildren());
                //content.getChildren().clear();
                //content.getChildren().add(dogprofile);
           
        });

        dogDetails.getChildren().addAll(
                dogNameRow,
                dogType,
                dogId,
                dogProfile);


        brunoCard.getChildren().addAll(
                dogImage,
                dogDetails);


        // ADD CARDS
        cards.getChildren().addAll(
                lakshmiCard,
                gauriCard,
                brunoCard);

        // SCROLL PANE
        ScrollPane cardScrollPane =  new ScrollPane();
        cardScrollPane.setContent(cards);
        cardScrollPane.setFitToHeight(true);
        cardScrollPane.setFitToWidth(false);
        cardScrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        cardScrollPane.setVbarPolicy( ScrollPane.ScrollBarPolicy.NEVER);
        cardScrollPane.setPrefHeight(350);
        cardScrollPane.setStyle(
                "-fx-background-color:transparent;" +
                "-fx-background:transparent;" +
                "-fx-border-color:transparent;");


        // ADD EVERYTHING TO CENTER
        content.getChildren().addAll(
                titleRow,
                cardScrollPane);

        // RETURN CENTER CONTENT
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