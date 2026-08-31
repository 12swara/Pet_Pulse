package com.impulse_code.view.pet_owner;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.scene.layout.RowConstraints;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class NearbyCarePage {


       public StackPane getNearbyCare() {

        StackPane centerPane = new StackPane();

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
        Label title = new Label( "Nearby Care");
        title.setStyle(
                "-fx-text-fill: white;" +
                "-fx-font-size:28px;" +
                "-fx-font-weight:bold;");


        // SUBTITLE
        Label subtitle = new Label("Help is always close by.");
        subtitle.setStyle( "-fx-text-fill: white;" +"-fx-font-size:14px;");


        // HEADING
        VBox heading = new VBox(
                title,
                subtitle);
        heading.setSpacing(6);



        // CARE TYPE BUTTONS
        Button hospitals = new Button("Veterinary Hospitals");
        hospitals.setPrefWidth(153);
        hospitals.setPrefHeight(38);
        /*hospitals.setStyle(
                "-fx-background-color:#EEF5DF;" +
                "-fx-text-fill:#67921C;" +
                "-fx-font-size:12px;" +
                "-fx-font-weight:bold;" +
                "-fx-border-color:#6B941D;" +
                "-fx-border-radius:20px;" +
                "-fx-background-radius:20px;"+"-fx-border-color: black;" +
                                "-fx-border-width: 2px;" +
                                "-fx-border-radius: 20px;");*/

        Button pharmacies = new Button("Veterinary Pharmacies");
        pharmacies.setPrefWidth(165);
        pharmacies.setPrefHeight(38);
        /*pharmacies.setStyle(
                "-fx-background-color:white;" +
                "-fx-text-fill:#765C4E;" +
                "-fx-font-size:12px;" +
                "-fx-border-color:#DFCBA9;" +
                "-fx-border-radius:20px;" +
                "-fx-background-radius:20px;"+"-fx-border-color: black;" +
                                "-fx-border-width: 2px;" +
                                "-fx-border-radius: 20px;");*/

                hospitals.setOnAction(event -> {

    hospitals.setStyle(
            "-fx-background-color:#EEF5DF;" +
            "-fx-text-fill:#67921C;" +
            "-fx-font-size:12px;" +
            "-fx-font-weight:bold;" +
            "-fx-border-color:#6B941D;" +
            "-fx-border-radius:20px;" +
            "-fx-background-radius:20px;" +
            "-fx-border-width:2px;"
    );

    pharmacies.setStyle(
            "-fx-background-color:white;" +
            "-fx-text-fill:#765C4E;" +
            "-fx-font-size:12px;" +
            "-fx-border-color:#DFCBA9;" +
            "-fx-border-radius:20px;" +
            "-fx-background-radius:20px;" +
            "-fx-border-width:2px;"
    );
});

pharmacies.setOnAction(event -> {

    pharmacies.setStyle(
            "-fx-background-color:#EEF5DF;" +
            "-fx-text-fill:#67921C;" +
            "-fx-font-size:12px;" +
            "-fx-font-weight:bold;" +
            "-fx-border-color:#6B941D;" +
            "-fx-border-radius:20px;" +
            "-fx-background-radius:20px;" +
            "-fx-border-width:2px;"
    );

    hospitals.setStyle(
            "-fx-background-color:white;" +
            "-fx-text-fill:#765C4E;" +
            "-fx-font-size:12px;" +
            "-fx-border-color:#DFCBA9;" +
            "-fx-border-radius:20px;" +
            "-fx-background-radius:20px;" +
            "-fx-border-width:2px;"
    );
});

        // TAB BOX
        HBox tabBox = new HBox(8);
        tabBox.setAlignment( Pos.CENTER_LEFT);
        tabBox.getChildren().addAll(
                hospitals,
                pharmacies);


        // MAIN AREA
        HBox mainArea = new HBox(22);
        mainArea.setPrefWidth(1050);
        mainArea.setPrefHeight(510);
        mainArea.setAlignment(Pos.TOP_LEFT);


        // LEFT SIDE - HOSPITAL LIST
        VBox hospitalList = new VBox(15);
        hospitalList.setPrefWidth(356);
        hospitalList.setPrefHeight(510);


        // HOSPITAL 1
        VBox hospital1 = new VBox(8);
        hospital1.setPrefWidth(356);
        hospital1.setPrefHeight(160);
        hospital1.setPadding(new Insets(20));
        hospital1.setStyle(
                "-fx-background-color:white;" +
                "-fx-background-radius:22px;" +
                "-fx-border-color:#E3CDAA;" +
                "-fx-border-radius:22px;"+"-fx-border-color: black;" +
                                "-fx-border-width: 2px;" +
                                "-fx-border-radius: 20px;");


        Label hospitalName1 = new Label("GreenPaws Veterinary Hospital");
        hospitalName1.setStyle(
                "-fx-text-fill:#432A1E;" +
                "-fx-font-size:14px;" +
                "-fx-font-weight:bold;");

        Label hospitalInfo1 = new Label("1.8 km   •   ● Open");
        hospitalInfo1.setStyle("-fx-text-fill:#67921C;" + "-fx-font-size:12px;");

        Label hospitalService1 = new Label("Emergency Care Available");
        hospitalService1.setStyle( "-fx-text-fill:#806557;" +   "-fx-font-size:12px;");


        // Buttons
        HBox hospitalButtons1 = new HBox(7);
        hospitalButtons1.setAlignment( Pos.CENTER_LEFT);


        Button call1 = new Button(  "♧  Call");
        call1.setPrefWidth(73);
        call1.setPrefHeight(35);
        call1.setStyle(
                "-fx-background-color:white;" +
                "-fx-text-fill:#432A1E;" +
                "-fx-font-size:12px;" +
                "-fx-border-color:#DDC9A9;" +
                "-fx-border-radius:20px;" +
                "-fx-background-radius:20px;"+"-fx-border-color: black;" +
                                "-fx-border-width: 1px;" +
                                "-fx-border-radius: 20px;");

        Button directions1 = new Button( "➤  Directions");
        directions1.setPrefWidth(110);
        directions1.setPrefHeight(35);
        directions1.setStyle(
                "-fx-background-color:#6B941D;" +
                "-fx-text-fill:white;" +
                "-fx-font-size:12px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:20px;"+"-fx-border-color: black;" +
                                "-fx-border-width: 1px;" +
                                "-fx-border-radius: 20px;");

        call1.setOnAction(event -> {
                System.out.println(     "Calling GreenPaws");

        });


        directions1.setOnAction(event -> {
                System.out.println(  "Directions GreenPaws");

        });

        hospitalButtons1.getChildren().addAll(
                call1,
                directions1 );


        hospital1.getChildren().addAll(
                hospitalName1,
                hospitalInfo1,
                hospitalService1,
                hospitalButtons1);


        // HOSPITAL 2
        VBox hospital2 = new VBox(8);
        hospital2.setPrefWidth(356);
        hospital2.setPrefHeight(160);
        hospital2.setPadding(  new Insets(20));
        hospital2.setStyle(
                "-fx-background-color:white;" +
                "-fx-background-radius:22px;" +
                "-fx-border-color:#E3CDAA;" +
                "-fx-border-radius:22px;"+"-fx-border-color: black;" +
                                "-fx-border-width: 2px;" +
                                "-fx-border-radius: 20px;");

        Label hospitalName2 = new Label("Shree Animal Care Centre");
        hospitalName2.setStyle(
                "-fx-text-fill:#432A1E;" +
                "-fx-font-size:14px;" +
                "-fx-font-weight:bold;");

        Label hospitalInfo2 = new Label( "3.2 km   •   ● Open");
        hospitalInfo2.setStyle( "-fx-text-fill:#67921C;" +  "-fx-font-size:12px;");

        Label hospitalService2 = new Label("Large animal specialists");
        hospitalService2.setStyle( "-fx-text-fill:#806557;" + "-fx-font-size:12px;");


        HBox hospitalButtons2 = new HBox(7);
        hospitalButtons2.setAlignment(  Pos.CENTER_LEFT);

        Button call2 = new Button("♧  Call");
        call2.setPrefWidth(73);
        call2.setPrefHeight(35);
        call2.setStyle(
                "-fx-background-color:white;" +
                "-fx-text-fill:#432A1E;" +
                "-fx-font-size:12px;" +
                "-fx-border-color:#DDC9A9;" +
                "-fx-border-radius:20px;" +
                "-fx-background-radius:20px;"+"-fx-border-color: black;" +
                                "-fx-border-width: 1px;" +
                                "-fx-border-radius: 20px;");


        Button directions2 = new Button( "➤  Directions");
        directions2.setPrefWidth(110);
        directions2.setPrefHeight(35);
        directions2.setStyle(
                "-fx-background-color:#6B941D;" +
                "-fx-text-fill:white;" +
                "-fx-font-size:12px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:20px;"+"-fx-border-color: black;" +
                                "-fx-border-width: 1px;" +
                                "-fx-border-radius: 20px;");


        call2.setOnAction(event -> {
                System.out.println(   "Calling Shree Animal Care Centre");

        });

        directions2.setOnAction(event -> {
                System.out.println(    "Directions Shree Animal Care Centre");

        });


        hospitalButtons2.getChildren().addAll(
                call2,
                directions2);


        hospital2.getChildren().addAll(
                hospitalName2,
                hospitalInfo2,
                hospitalService2,
                hospitalButtons2);


        // HOSPITAL 3
        VBox hospital3 = new VBox(8);
        hospital3.setPrefWidth(356);
        hospital3.setPrefHeight(160);
        hospital3.setPadding(new Insets(20));
        hospital3.setStyle(
                "-fx-background-color:white;" +
                "-fx-background-radius:22px;" +
                "-fx-border-color:#E3CDAA;" +
                "-fx-border-radius:22px;"+"-fx-border-color: black;" +
                                "-fx-border-width: 2px;" +
                                "-fx-border-radius: 20px;");

        Label hospitalName3 = new Label("Pune District Veterinary Hospital");
        hospitalName3.setStyle(
                "-fx-text-fill:#432A1E;" +
                "-fx-font-size:14px;" +
                "-fx-font-weight:bold;");

        Label hospitalInfo3 = new Label("5.6 km   •   ● Closed");
        hospitalInfo3.setStyle( "-fx-text-fill:#8B6A59;" +  "-fx-font-size:12px;");

        Label hospitalService3 = new Label("Opens at 9:00 AM");
        hospitalService3.setStyle("-fx-text-fill:#806557;" +"-fx-font-size:12px;");


        HBox hospitalButtons3 = new HBox(7);
        hospitalButtons3.setAlignment( Pos.CENTER_LEFT);

        Button call3 = new Button("♧  Call");
        call3.setPrefWidth(73);
        call3.setPrefHeight(35);
        call3.setStyle(
                "-fx-background-color:white;" +
                "-fx-text-fill:#432A1E;" +
                "-fx-font-size:12px;" +
                "-fx-border-color:#DDC9A9;" +
                "-fx-border-radius:20px;" +
                "-fx-background-radius:20px;"+"-fx-border-color: black;" +
                                "-fx-border-width: 1px;" +
                                "-fx-border-radius: 20px;");

        Button directions3 = new Button( "➤  Directions");
        directions3.setPrefWidth(110);
        directions3.setPrefHeight(35);
        directions3.setStyle(
                "-fx-background-color:#6B941D;" +
                "-fx-text-fill:white;" +
                "-fx-font-size:12px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:20px;"+"-fx-border-color: black;" +
                                "-fx-border-width: 1px;" +
                                "-fx-border-radius: 20px;");

        call3.setOnAction(event -> {
                System.out.println(    "Calling Pune District Veterinary Hospital");

        });


        directions3.setOnAction(event -> {
                System.out.println(  "Directions Pune District Veterinary Hospital");

        });

        hospitalButtons3.getChildren().addAll(
                call3,
                directions3);


        hospital3.getChildren().addAll(
                hospitalName3,
                hospitalInfo3,
                hospitalService3,
                hospitalButtons3);


        // ADD HOSPITAL CARDS
        hospitalList.getChildren().addAll(
                hospital1,
                hospital2,
                hospital3);


        // RIGHT SIDE - MAP
        VBox map = new VBox();
        map.setPrefWidth(728);
        map.setPrefHeight(510);
        map.setAlignment(  Pos.CENTER);
        map.setStyle(
                "-fx-background-color:#F7F1E2;" +
                "-fx-background-radius:22px;" +
                "-fx-border-color:#E3CDAA;" +
                "-fx-border-radius:22px;"+"-fx-border-color: black;" +
                                "-fx-border-width: 2px;" +
                                "-fx-border-radius: 20px;");


        // MAP GRID
        GridPane mapGrid = new GridPane();
        mapGrid.setPrefWidth(728);
        mapGrid.setPrefHeight(510);

        for (int i = 0; i < 7; i++) {
                ColumnConstraints column =   new ColumnConstraints();
                column.setPrefWidth(104);
                mapGrid.getColumnConstraints().add(column);
        }

        for (int i = 0; i < 5; i++) {
                RowConstraints row = new RowConstraints();
                row.setPrefHeight(102);
                mapGrid.getRowConstraints() .add(row);
        }


        // MAP LINES
        Region line1 = new Region();
        line1.setPrefWidth(400);
        line1.setPrefHeight(5);
        line1.setStyle( "-fx-background-color:#B9C9A9;");

        Region line2 = new Region();
        line2.setPrefWidth(5);
        line2.setPrefHeight(270);
        line2.setStyle("-fx-background-color:#B9C9A9;");

        Region line3 = new Region();
        line3.setPrefWidth(300);
        line3.setPrefHeight(5);
        line3.setStyle( "-fx-background-color:#B9C9A9;");


        // MAP MARKERS
        Label marker1 = new Label(  "⌾");
        marker1.setPrefWidth(40);
        marker1.setPrefHeight(40);
        marker1.setAlignment(  Pos.CENTER);
        marker1.setStyle(
                "-fx-background-color:#6B941D;" +
                "-fx-text-fill:white;" +
                "-fx-font-size:20px;" +
                "-fx-background-radius:25px;");

        Label marker2 = new Label(  "⌾");
        marker2.setPrefWidth(40);
        marker2.setPrefHeight(40);
        marker2.setAlignment(Pos.CENTER);
        marker2.setStyle(
                "-fx-background-color:#6B941D;" +
                "-fx-text-fill:white;" +
                "-fx-font-size:20px;" +
                "-fx-background-radius:25px;");

        Label marker3 = new Label("⌾");
        marker3.setPrefWidth(40);
        marker3.setPrefHeight(40);
        marker3.setAlignment(   Pos.CENTER);
        marker3.setStyle(
                "-fx-background-color:#6B941D;" +
                "-fx-text-fill:white;" +
                "-fx-font-size:20px;" +
                "-fx-background-radius:25px;");


        // MAP OVERLAY
        StackPane mapPane = new StackPane();
        mapPane.setPrefWidth(728);
        mapPane.setPrefHeight(510);
        mapPane.setStyle(  "-fx-background-color:#F7F1E2;" + "-fx-background-radius:22px;");


        // Fake map roads
        HBox road1 = new HBox();
        road1.setPrefWidth(420);
        road1.setPrefHeight(5);
        road1.setStyle( "-fx-background-color:#B9C9A9;");

        VBox road2 = new VBox();
        road2.setPrefWidth(5);
        road2.setPrefHeight(270);
        road2.setStyle("-fx-background-color:#B9C9A9;");


        // MAP MARKER POSITIONS
        road2.setLayoutX(-155);
        road2.setLayoutY(-140);
        road2.setLayoutY(80);
        road2.setLayoutY(-20);
        road2.setLayoutX(-95);
        road2.setLayoutY(75);;


        // Road positions
        road2.setLayoutX(-120);
        road2.setLayoutY(-45);
        road2.setLayoutX(0);
        road2.setLayoutY(0);


        // MAP TEXT
        Label mapResult = new Label("3 veterinary centres within 6 km" );
        mapResult.setStyle(
                "-fx-background-color:white;" +
                "-fx-text-fill:#95694C;" +
                "-fx-font-size:11px;" +
                "-fx-padding:8px 15px;" +
                "-fx-background-radius:18px;" +
                "-fx-border-color:#DDC9A9;" +
                "-fx-border-radius:18px;");


        road2.setLayoutY(105);

        // ADD TO MAP
        mapPane.getChildren().addAll(
                road1,
                road2,
                marker1,
                marker2,
                marker3,
                mapResult);

        map.getChildren().add(
                mapPane );


        // ADD LEFT + RIGHT
        mainArea.getChildren().addAll(
                hospitalList,
                map);


        // ADD EVERYTHING
        content.getChildren().addAll(
                heading,
                tabBox,
                mainArea);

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