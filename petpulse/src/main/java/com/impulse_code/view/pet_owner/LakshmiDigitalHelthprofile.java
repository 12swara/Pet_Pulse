package com.impulse_code.view.pet_owner;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Rectangle;

public class LakshmiDigitalHelthprofile {

     public  StackPane getlakshmiHealthProfile() {

       ImageView imageView = new ImageView(new Image("assets/images/backimage.jpeg"));


        // MAIN CONTENT
        VBox content = new VBox(20);
        content.setPadding(new Insets(10,20,30,30));
        content.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        content.setStyle("-fx-background-size: cover;" +  "-fx-background-position: center center;" + "-fx-background-repeat: no-repeat;");


        // TITLE
                Label title = new Label("Digital Animal Health Profile");
                title.setStyle("-fx-font-size:28px;" +"-fx-font-weight:bold;" +
                                                "-fx-text-fill:white;");

                Label subtitle = new Label("Verified. Portable. Lifelong.");
                subtitle.setStyle( "-fx-font-size:18px;" +"-fx-text-fill:white;");

                VBox heading = new VBox(5);
                heading.getChildren().addAll(
                                title,
                                subtitle);



        // PROFILE CARD
        VBox profileCard = new VBox(20);
        profileCard.setMaxWidth(Double.MAX_VALUE);
        profileCard.setMaxHeight(100);
        profileCard.setStyle(
                "-fx-background-color:white;" +
                "-fx-background-radius:25px;" +
                "-fx-border-color:#E3CDAA;" +
                "-fx-border-radius:25px;"+"-fx-border-color: black;" +
                                                        "-fx-border-width: 2px;" +
                                                        "-fx-border-radius: 20px;");


        ImageView cowImage = new ImageView(
            new Image("assets/images/cow.png")
    );

    cowImage.setFitWidth(300);
    cowImage.setFitHeight(210);
    cowImage.setPreserveRatio(false);

    Rectangle imageClip = new Rectangle(260, 205);
    imageClip.setArcWidth(35);
    imageClip.setArcHeight(35);

    cowImage.setClip(imageClip);



        // DETAILS
        VBox details = new VBox(10);
        details.setAlignment(  Pos.CENTER_LEFT);
        Label id = new Label("PP-GOT-2071");
        id.setStyle(
                "-fx-background-color:#F1E8D7;" +
                "-fx-background-radius:18px;" +
                "-fx-text-fill:#432A1E;" +
                "-fx-font-size:11px;" +
                "-fx-font-weight:bold;" +
                "-fx-padding:8px 13px;" +"-fx-border-color: black;" +
                                                        "-fx-border-width: 1px;" +
                                                        "-fx-border-radius: 20px;");


        Label verified = new Label("✿  Verified Digital Health Identity");
        verified.setStyle(
                "-fx-text-fill:#67921C;" +
                "-fx-font-size:12px;" +
                "-fx-font-weight:bold;");


        // GENDER / AGE / WEIGHT
        HBox information = new HBox(10);

        information.getChildren().addAll(
                createInfo("GENDER", "Female"),
                createInfo("AGE", "2 Years"),
                createInfo("WEIGHT", "34 kg") );

        details.getChildren().addAll(
                id,
                verified,
                information   );


        // SUMMARY ROW
        HBox summary = new HBox(15);
        summary.setPadding(new Insets(18));
        summary.setStyle(  "-fx-border-color:#E3CDAA;" +    "-fx-border-width:1 0 0 0;");
        summary.getChildren().addAll(
                createSummary(
                        "💉",
                        "NEXT VACCINATION",
                        "10 August"),

                createSummary(
                        "♧",
                        "LAST VET VISIT",
                        "20 July"),

                createSummary(
                        "💊",
                        "CURRENT MEDICINE",
                        "None"),

                createSummary(
                        "▣",
                        "NEXT APPOINTMENT",
                        "2 August" )
        );

         // TOP PROFILE
        HBox top = new HBox(28,cowImage,details);
        top.setPadding(new Insets(28, 28, 25, 28));
        top.setAlignment(Pos.CENTER_LEFT);
        top.setMaxHeight(100);
        top.setSpacing(50);
        top.setStyle("-fx-border-color: black;" +
                                                        "-fx-border-width: 2px;" +
                                                        "-fx-border-radius: 20px;");

        profileCard.getChildren().addAll(
                top,
                summary);



        // ACTION BUTTONS
        HBox buttons = new HBox(10);
        buttons.setAlignment(  Pos.CENTER_LEFT);


        Button vetButton = new Button( "♧ Book Veterinarian");
        vetButton.setStyle(
                "-fx-background-color:#67921C;" +
                "-fx-text-fill:white;" +
                "-fx-font-size:13px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:22px;" +
                "-fx-padding:10px 18px;"+"-fx-border-color: black;" +
                                                        "-fx-border-width: 1px;" +
                                                        "-fx-border-radius: 20px;");
         vetButton.setOnAction(e -> {
                        System.out.println("go to apointment page ");
                        Apointment sv = new Apointment();
                        StackPane SelectVeternerianpage = sv.getapointment();
                        content.getChildren().clear();
                        content.getChildren().add(SelectVeternerianpage);
                });


        Button report = new Button( "⇩  Download Health Report");
        report.setStyle(
                "-fx-background-color:#67921C;" +
                "-fx-text-fill:white;" +
                "-fx-font-size:13px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:22px;" +
                "-fx-padding:10px 18px;"+"-fx-border-color: black;" +
                                                        "-fx-border-width: 1px;" +
                                                        "-fx-border-radius: 20px;");

        report.setOnAction(e->{
                System.out.println(  "go to Helthreportpage");
                HelthReportPage helthReportPage = new HelthReportPage();
                VBox nextpage = helthReportPage.getHealthReportsCenter();
                content.getChildren().setAll(nextpage.getChildren());
                // content.getChildren().clear();
                // content.getChildren().add(nextpage);
     
        });

        
        buttons.getChildren().addAll(
                vetButton,
                report);


        // TABS
        HBox tabs = new HBox(35);
        tabs.setPadding( new Insets(15, 15, 0, 15));
        tabs.setStyle(
                "-fx-border-color:#DFCBA9;" +
                "-fx-border-width:0 0 1 0;");


        Label overview = new Label("Overview");
        overview.setStyle( "-fx-font-size:28px;" +
                                                "-fx-font-weight:bold;" +
                                                "-fx-text-fill: #ffffff;");
        tabs.getChildren().addAll(
                overview);


        
        // OVERVIE
        VBox overviewCard = new VBox(18);
        overviewCard.setPadding(new Insets(25));
        overviewCard.setStyle(
                "-fx-background-color:white;" +
                "-fx-background-radius:22px;" +
                "-fx-border-color:#E3CDAA;" +
                "-fx-border-radius:22px;"+"-fx-border-color: black;" +
                                                        "-fx-border-width: 2px;" +
                                                        "-fx-border-radius: 20px;");



        Label overviewTitle = new Label( "Overview");
        overviewTitle.setStyle(
                "-fx-text-fill: white;" +
                "-fx-font-size:18px;" +
                "-fx-font-weight:bold;");

        overviewCard.getChildren().addAll(
                overviewTitle,

                timeline(
                        "20 July 2026",
                        "Routine Veterinary Examination",
                        "Dr. Anjali Patil",
                        "Healthy – no abnormalities detected. Milk yield stable."),

                timeline(
                        "10 May 2026",
                        "FMD Vaccination",
                        "Dr. Anjali Patil",
                        "Completed. Next dose scheduled for 10 August 2026."
                ),

                timeline(
                        "02 March 2026",
                        "Mild Fever Treatment",
                        "Dr. Suresh Kale",
                        "Antibiotic course for 5 days. Fully recovered."));



        // SCROLL CONTENT
        VBox scrollContent = new VBox(18);
        scrollContent.setPadding( new Insets(25, 25, 30, 20));
        scrollContent.setMaxWidth(Double.MAX_VALUE);

        scrollContent.getChildren().addAll(
                profileCard,
                buttons,
                tabs,
                overviewCard);


        // SCROLL PANE
        ScrollPane scrollPane = new ScrollPane();
        scrollPane.setContent( scrollContent);
        scrollPane.setFitToWidth(true);
        scrollPane.setFitToHeight(false);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setVbarPolicy(  ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scrollPane.setStyle("-fx-background-color:transparent;" +"-fx-background:transparent;" + "-fx-border-color:transparent;");

        // RETURN
        content.getChildren().addAll(
                heading,
                scrollPane);

        StackPane centerPane = new StackPane();
                centerPane.getChildren().addAll(content);
                // centerPane.getChildren().add(pageContent);
                imageView.fitWidthProperty().bind(centerPane.widthProperty());
                imageView.fitHeightProperty().bind(centerPane.heightProperty());
                //content.prefWidthProperty().bind(centerPane.widthProperty());
                // content.prefHeightProperty().bind(centerPane.heightProperty());
                // content.getChildren().add(centerPane);

                // SCROLL CONTENT


                return centerPane;
    }


    // INFO BOX
    private VBox createInfo(
            String title,
            String value
    ) {

        VBox box = new VBox(3);
        box.setPadding(   new Insets(8, 14, 8, 14));
        box.setStyle(
                "-fx-background-color:white;" +
                "-fx-border-color:#E3CDAA;" +
                "-fx-border-radius:18px;" +
                "-fx-background-radius:18px;"+"-fx-border-color: black;" +
                                                        "-fx-border-width: 1px;" +
                                                        "-fx-border-radius: 20px;");


        Label t = new Label(title);
        t.setStyle(
                "-fx-text-fill:#806557;" +
                "-fx-font-size:9px;");


        Label v = new Label(value);
        v.setStyle(
                "-fx-text-fill:#432A1E;" +
                "-fx-font-size:12px;" +
                "-fx-font-weight:bold;");

        box.getChildren().addAll(
                t,
                v);

        return box;
    }

    // SUMMARY BOX
    private HBox createSummary(
            String icon,
            String title,
            String value
    ) {

        HBox box = new HBox(10);
        box.setPrefWidth(245);
        box.setPrefHeight(58);
        box.setAlignment(Pos.CENTER_LEFT);
        box.setPadding( new Insets(8, 12, 8, 12));
        box.setStyle(
                "-fx-background-color:white;" +
                "-fx-border-color:#E3CDAA;" +
                "-fx-border-radius:18px;" +
                "-fx-background-radius:18px;"+"-fx-border-color: black;" +
                                                        "-fx-border-width: 1px;" +
                                                        "-fx-border-radius: 20px;");


        Label iconLabel = new Label(icon);
        iconLabel.setStyle(
                "-fx-background-color:#EEF5DF;" +
                "-fx-background-radius:20px;" +
                "-fx-padding:9px;" );


        VBox text = new VBox(2);
        Label t = new Label(title);
        t.setStyle(
                "-fx-text-fill:#806557;" +
                "-fx-font-size:9px;");

        Label v = new Label(value);
        v.setStyle(
                "-fx-text-fill:#432A1E;" +
                "-fx-font-size:12px;" +
                "-fx-font-weight:bold;");


        text.getChildren().addAll(
                t,
                v);

        box.getChildren().addAll(
                iconLabel,
                text);

        return box;
    }

    // BUTTON STYLE

    private void styleButton(Button button) {
        button.setStyle(
                "-fx-background-color:white;" +
                "-fx-border-color:#DDC9A9;" +
                "-fx-border-radius:22px;" +
                "-fx-background-radius:22px;" +
                "-fx-text-fill:#432A1E;" +
                "-fx-font-size:12px;" +
                "-fx-font-weight:bold;" +
                "-fx-padding:10px 16px;");
    }



    // TAB STYLE
    private void styleTab(
            Label label,
            boolean active
    ) {

        if (active) {

            label.setStyle(
                    "-fx-text-fill:#432A1E;" +
                    "-fx-font-size:12px;" +
                    "-fx-font-weight:bold;" +
                    "-fx-padding:0 0 12px 0;" +
                    "-fx-border-color:#67921C;" +
                    "-fx-border-width:0 0 2 0;"
            );

        } else {

            label.setStyle(
                    "-fx-text-fill:#806557;" +
                    "-fx-font-size:12px;" +
                    "-fx-padding:0 0 12px 0;");
        }
    }

    // TIMELINE
    private VBox timeline(
            String date,
            String title,
            String doctor,
            String description
    ) {

        VBox box = new VBox(4);

        box.setPadding(
                new Insets(0, 0, 0, 10)
        );


        Label dateLabel = new Label(
                "●   " + date
        );

        dateLabel.setStyle(
                "-fx-text-fill:#67921C;" +
                "-fx-font-size:12px;" +
                "-fx-font-weight:bold;"
        );


        Label titleLabel = new Label(
                title
        );

        titleLabel.setStyle(
                "-fx-text-fill:#432A1E;" +
                "-fx-font-size:14px;" +
                "-fx-font-weight:bold;" +
                "-fx-padding:0 0 0 28px;"
        );


        Label doctorLabel = new Label(
                doctor
        );

        doctorLabel.setStyle(
                "-fx-text-fill:#806557;" +
                "-fx-font-size:12px;" +
                "-fx-padding:0 0 0 28px;"
        );


        Label descriptionLabel = new Label(
                description
        );

        descriptionLabel.setWrapText(true);

        descriptionLabel.setStyle(
                "-fx-text-fill:#806557;" +
                "-fx-font-size:12px;" +
                "-fx-padding:0 0 0 28px;"
        );


        box.getChildren().addAll(
                dateLabel,
                titleLabel,
                doctorLabel,
                descriptionLabel
        );

        return box;
    }
}
    


    

