package com.impulse_code.view.pet_owner;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class HelthReportPage {

    

    public VBox getHealthReportsCenter() {

        // CENTER CONTENT    
        VBox content = new VBox(25);
        content.setPadding(new Insets(30));
        content.setStyle(
                "-fx-background-image: url('assets/images/backimage.jpeg');" +
                "-fx-background-size: cover;" +
                "-fx-background-position: center center;" +
                "-fx-background-repeat: no-repeat;");

        // TITLE
        Label title =new Label( "Health Reports" );
        title.setStyle( "-fx-text-fill:white;" + "-fx-font-size:40px;" + "-fx-font-weight:bold;");


        // SUBTITLE
        Label subtitle = new Label("Complete records, ready to share." );
        subtitle.setStyle( "-fx-text-fill: white;" + "-fx-font-size:18px;");

        // HEADING
        VBox heading = new VBox(  title, subtitle );
        heading.setSpacing(8);

        
        // REPORT CARDS
        HBox cards =new HBox(25);

        // LAKSHMI CARD
        VBox lakshmiCard = new VBox(20);
        lakshmiCard.setPrefWidth(350);
        lakshmiCard.setPadding(new Insets(25));
        lakshmiCard.setStyle(
                "-fx-background-color: white;"
                        + "-fx-background-radius:30px;"
                        + "-fx-border-color:#243252;"
                        + "-fx-border-radius:30px;"+
                        "-fx-border-color: black;" +
                                                        "-fx-border-width: 1;" +
                                                        "-fx-border-radius: 20px;");

        HBox lakshmiTop =new HBox(15);
        Label lakshmiIcon =  new Label("📄");
        lakshmiIcon.setPrefSize(55,55);
        lakshmiIcon.setAlignment( Pos.CENTER);
        lakshmiIcon.setStyle(  "-fx-background-color:#163122;" + "-fx-background-radius:30px;" + "-fx-font-size:22px;");

        VBox lakshmiInfo = new VBox(5);

        Label lakshmiName =  new Label("Lakshmi");
        lakshmiName.setStyle(  "-fx-text-fill:white;" + "-fx-font-size:18px;"  + "-fx-font-weight:bold;");

        Label lakshmiId =  new Label( "PP-COW-1024");
        lakshmiId.setStyle("-fx-text-fill:#8AA0D0;" + "-fx-font-size:16px;");

        lakshmiInfo.getChildren().addAll(
                lakshmiName,
                lakshmiId);

        lakshmiTop.getChildren().addAll(
                lakshmiIcon,
                lakshmiInfo);

        Label lakshmiDescription = new Label(   "Full medical history, vaccinations, treatments and prescriptions.");
        lakshmiDescription.setWrapText(true);
        lakshmiDescription.setStyle( "-fx-text-fill:#8AA0D0;" + "-fx-font-size:16px;");

        Button lakshmiButton = new Button(  "↓  Download PDF");
        lakshmiButton.setPrefWidth(  420);
        lakshmiButton.setPrefHeight(45);
        lakshmiButton.setStyle(
                "-fx-background-color:transparent;"
                        + "-fx-border-color:#3B4668;"
                        + "-fx-border-radius:25px;"
                        + "-fx-background-radius:25px;"
                        + "-fx-text-fill: black;"
                        + "-fx-font-size:18px;"
                        + "-fx-font-weight:bold;"+"-fx-border-color: black;" +
                                                        "-fx-border-width: 1;" +
                                                        "-fx-border-radius: 20px;");

        lakshmiCard.getChildren().addAll(
                lakshmiTop,
                lakshmiDescription,
                lakshmiButton);


        // GAURI CARD
        VBox gauriCard = new VBox(20);
        gauriCard.setPrefWidth( 350 );
        gauriCard.setPadding( new Insets(25));
        gauriCard.setStyle(
                "-fx-background-color: white;"
                        + "-fx-background-radius:30px;"
                        + "-fx-border-color:#243252;"
                        + "-fx-border-radius:30px;"+"-fx-border-color: black;" +
                                                        "-fx-border-width: 1;" +
                                                        "-fx-border-radius: 20px;");

        HBox gauriTop = new HBox(15);
        Label gauriIcon = new Label("📄");
        gauriIcon.setPrefSize(55,55);
        gauriIcon.setAlignment( Pos.CENTER);
        gauriIcon.setStyle("-fx-background-color:#163122;"+ "-fx-background-radius:30px;"  + "-fx-font-size:22px;");

        VBox gauriInfo = new VBox(5);

        Label gauriName = new Label( "Gauri");
        gauriName.setStyle( "-fx-text-fill:white;" + "-fx-font-size:18px;" + "-fx-font-weight:bold;");

        Label gauriId = new Label( "PP-GOT-2071");
        gauriId.setStyle(   "-fx-text-fill:#8AA0D0;" + "-fx-font-size:16px;");

        gauriInfo.getChildren().addAll(
                gauriName,
                gauriId);

        gauriTop.getChildren().addAll(
                gauriIcon,
                gauriInfo);

        Label gauriDescription =new Label(  "Full medical history, vaccinations, treatments and prescriptions.");
        gauriDescription.setWrapText(true);
        gauriDescription.setStyle("-fx-text-fill:#8AA0D0;" + "-fx-font-size:16px;");

        Button gauriButton =new Button(   "↓  Download PDF");
        gauriButton.setPrefWidth( 420);
        gauriButton.setPrefHeight(45);
        gauriButton.setStyle(
                "-fx-background-color:transparent;"
                        + "-fx-border-color:#3B4668;"
                        + "-fx-border-radius:25px;"
                        + "-fx-background-radius:25px;"
                        + "-fx-text-fill:black;"
                        + "-fx-font-size:18px;"
                        + "-fx-font-weight:bold;"+"-fx-border-color: black;" +
                                                        "-fx-border-width: 1;" +
                                                        "-fx-border-radius: 20px;");

        gauriCard.getChildren().addAll(
                gauriTop,
                gauriDescription,
                gauriButton);



        // BRUNO CARD
        VBox brunoCard = new VBox(20);
        brunoCard.setPrefWidth( 350);
        brunoCard.setPadding( new Insets(25));
        brunoCard.setStyle(
                "-fx-background-color: white;"
                        + "-fx-background-radius:30px;"
                        + "-fx-border-color:#243252;"
                        + "-fx-border-radius:30px;"+"-fx-border-color: black;" +
                                                        "-fx-border-width: 1;" +
                                                        "-fx-border-radius: 20px;");

        HBox brunoTop = new HBox(15);

        Label brunoIcon =  new Label("📄");
        brunoIcon.setPrefSize( 55,55);
        brunoIcon.setAlignment( Pos.CENTER);
        brunoIcon.setStyle("-fx-background-color:#163122;"+ "-fx-background-radius:30px;"  + "-fx-font-size:22px;");

        VBox brunoInfo = new VBox(5);

        Label brunoName = new Label( "Bruno" );
        brunoName.setStyle( "-fx-text-fill:white;" + "-fx-font-size:18px;"  + "-fx-font-weight:bold;");
        

        Label brunoId =  new Label( "PP-DOG-3312");
        brunoId.setStyle(  "-fx-text-fill:#8AA0D0;" + "-fx-font-size:16px;");

        brunoInfo.getChildren().addAll(
                brunoName,
                brunoId);

        brunoTop.getChildren().addAll(
                brunoIcon,
                brunoInfo);

        Label brunoDescription =new Label(  "Full medical history, vaccinations, treatments and prescriptions.");
        brunoDescription.setWrapText(true);
        brunoDescription.setStyle( "-fx-text-fill:#8AA0D0;"  + "-fx-font-size:16px;");

        Button brunoButton =new Button("↓  Download PDF");
        brunoButton.setPrefWidth(420);
        brunoButton.setPrefHeight(45);
        brunoButton.setStyle(
                "-fx-background-color:transparent;"
                        + "-fx-border-color:#3B4668;"
                        + "-fx-border-radius:25px;"
                        + "-fx-background-radius:25px;"
                        + "-fx-text-fill:black;"
                        + "-fx-font-size:18px;"
                        + "-fx-font-weight:bold;"+"-fx-border-color: black;" +
                                                        "-fx-border-width: 1;" +
                                                        "-fx-border-radius: 20px;");

        brunoCard.getChildren().addAll(
                brunoTop,
                brunoDescription,
                brunoButton);

        
        // ADD CARDS
        cards.getChildren().addAll(
                lakshmiCard,
                gauriCard,
                brunoCard);

                
        // SCROLL PANE
        ScrollPane cardScrollPane = new ScrollPane();
        cardScrollPane.setContent( cards);
        cardScrollPane.setFitToHeight( true);
        cardScrollPane.setVbarPolicy(  ScrollPane.ScrollBarPolicy.NEVER);
        cardScrollPane.setHbarPolicy(  ScrollPane.ScrollBarPolicy.AS_NEEDED);
        cardScrollPane.setStyle("-fx-background:white;" + "-fx-border-color:transparent;"   );

        
        // ADD EVERYTHING
        content.getChildren().addAll(
                heading,
                cardScrollPane
                );

        return content;
        }
        
}
