package com.impulse_code.view.pet_owner;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class DateTime {

         private int currentStep = 3;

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
                        "-fx-font-weight:bold;"
                );
                }
        }
}

        public StackPane getAppointmentDateTimeCenter() {

                step1 = new Label("1");
                step2 = new Label("2");
                step3 = new Label("3");
                step4 = new Label("4");

                ImageView imageView = new ImageView(new Image("assets/images/backimage.jpeg"));

                VBox content = new VBox(25);
                content.setPadding(new Insets(30));
                content.setStyle( "-fx-background-size: cover;" +
                                                "-fx-background-position: center center;" +
                                                "-fx-background-repeat: no-repeat;");

                // TITLE
                Label title = new Label("Appointments");
                title.setStyle("-fx-text-fill:white;" + "-fx-font-size:40px;" + "-fx-font-weight:bold;");

                Label subtitle = new Label("Book a verified veterinarian in a few steps.");
                subtitle.setStyle( "-fx-text-fill:white;" + "-fx-font-size:18px;");

                VBox heading = new VBox(5);
                heading.getChildren().addAll(title, subtitle);

                // STEP BAR
                HBox steps = new HBox(15);
                steps.setAlignment(Pos.CENTER_LEFT);

                step1 = new Label("1");
                step1.setPrefSize(35, 35);
                step1.setAlignment(Pos.CENTER);

                Label step1Text = new Label("Select Animal");
                step1Text.setStyle(  "-fx-text-fill:white;" +  "-fx-font-weight:bold;");

                Separator s1 = new Separator();
                s1.setPrefWidth(180);

                // STEP 2
                step2 = new Label("2");
                step2.setPrefSize(35, 35);
                step2.setAlignment(Pos.CENTER);

                Label step2Text = new Label("Select Veterinarian");
                step2Text.setStyle( "-fx-text-fill:white;" +  "-fx-font-weight:bold;");

                Separator s2 = new Separator();
                s2.setPrefWidth(180);


                // STEP 3
                step3 = new Label("3");
                step3.setPrefSize(35, 35);
                step3.setAlignment(Pos.CENTER);

                Label step3Text = new Label("Date & Time");
                step3Text.setStyle("-fx-text-fill:white;" + "-fx-font-weight:bold;");

                Separator s3 = new Separator();
                s3.setPrefWidth(180);


                // STEP 4
                step4 = new Label("4");
                step4.setPrefSize(35, 35);
                step4.setAlignment(Pos.CENTER);

                Label step4Text = new Label("Confirm");
                step4Text.setStyle( "-fx-text-fill:white;" +"-fx-font-weight:bold;" );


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

                /*Label step1 = new Label("1");
                step1.setPrefSize(32, 32);
                step1.setAlignment(Pos.CENTER);
                step1.setStyle(
                                "-fx-background-color:#7AA121;" +
                                                "-fx-text-fill:white;" +
                                                "-fx-font-weight:bold;" +
                                                "-fx-background-radius:50;");

                Label step1Text = new Label("Select Animal");
                step1Text.setStyle(
                                "-fx-text-fill:white;" +
                                                "-fx-font-weight:bold;");

                Separator line1 = new Separator();
                line1.setPrefWidth(180);

                Label step2 = new Label("2");
                step2.setPrefSize(32, 32);
                step2.setAlignment(Pos.CENTER);
                step2.setStyle(
                                "-fx-background-color:#7AA121;" +
                                                "-fx-text-fill:white;" +
                                                "-fx-font-weight:bold;" +
                                                "-fx-background-radius:50;");

                Label step2Text = new Label("Select Veterinarian");
                step2Text.setStyle(
                                "-fx-text-fill:white;" +
                                                "-fx-font-weight:bold;");

                Separator line2 = new Separator();
                line2.setPrefWidth(180);

                Label step3 = new Label("3");
                step3.setPrefSize(32, 32);
                step3.setAlignment(Pos.CENTER);
                step3.setStyle(
                                "-fx-background-color:#7AA121;" +
                                                "-fx-text-fill:white;" +
                                                "-fx-font-weight:bold;" +
                                                "-fx-background-radius:50;");

                Label step3Text = new Label("Date & Time");
                step3Text.setStyle(
                                "-fx-text-fill:white;" +
                                                "-fx-font-weight:bold;");

                Separator line3 = new Separator();
                line3.setPrefWidth(180);

                Label step4 = new Label("4");
                step4.setPrefSize(32, 32);
                step4.setAlignment(Pos.CENTER);
                step4.setStyle(
                                "-fx-background-color:#F1E4CF;" +
                                                "-fx-text-fill:#BCA48D;" +
                                                "-fx-font-weight:bold;" +
                                                "-fx-background-radius:50;");

                Label step4Text = new Label("Confirm");
                step4Text.setStyle(
                                "-fx-text-fill:white;" +
                                                "-fx-font-weight:bold;");

                steps.getChildren().addAll(
                                step1,
                                step1Text,
                                line1,
                                step2,
                                step2Text,
                                line2,
                                step3,
                                step3Text,
                                line3,
                                step4,
                                step4Text);*/

                // MAIN CONTAINER
                VBox mainBox = new VBox(30);
                mainBox.setPadding(new Insets(25));
                mainBox.setStyle(
                                "-fx-background-color:white;" +
                                                "-fx-border-color:#D8C5AA;" +
                                                "-fx-border-radius:30;" +
                                                "-fx-background-radius:30;" + "-fx-border-color: black;" +
                                                "-fx-border-width: 1;" +
                                                "-fx-border-radius: 20px;");

                // TOP INPUTS
                VBox dateBox = new VBox(10);
                Label dateLabel = new Label("Appointment Date");
                dateLabel.setStyle("-fx-font-weight:bold;");

                TextField dateField = new TextField("02-08-2026");
                dateField.setPrefSize(520, 42);
                dateField.setStyle(
                                "-fx-background-radius:20;" +
                                                "-fx-border-radius:20;" +
                                                "-fx-border-color:#D8C5AA;" +
                                                "-fx-background-color:white;" + "-fx-border-color: black;" +
                                                "-fx-border-width: 1;" +
                                                "-fx-border-radius: 20px;");

                dateBox.getChildren().addAll(
                                dateLabel,
                                dateField);

                VBox reasonBox = new VBox(10);
                Label reasonLabel = new Label("Reason for Visit");
                reasonLabel.setStyle("-fx-font-weight:bold;");

                TextField reasonField = new TextField("Fever and weakness since 2 days");
                reasonField.setPrefSize(520, 42);
                reasonField.setStyle(
                                "-fx-background-radius:20;" +
                                                "-fx-border-radius:20;" +
                                                "-fx-border-color:#D8C5AA;" +
                                                "-fx-background-color:white;" + "-fx-border-color: black;" +
                                                "-fx-border-width: 1;" +
                                                "-fx-border-radius: 20px;");

                reasonBox.getChildren().addAll(
                                reasonLabel,
                                reasonField);

                HBox inputBox = new HBox(25);
                inputBox.getChildren().addAll(
                                dateBox,
                                reasonBox);

                // SLOT SECTION
                Label slotTitle = new Label("Available Slots");
                slotTitle.setStyle("-fx-font-weight:bold;");

                Button time1 = new Button("09:00 AM");
Button time2 = new Button("10:30 AM");
Button time3 = new Button("12:00 PM");
Button time4 = new Button("03:30 PM");
Button time5 = new Button("05:00 PM");
Button time6 = new Button("06:30 PM");

Button[] timeButtons = {
        time1, time2, time3,
        time4, time5, time6
};

for (Button button : timeButtons) {

    button.setOnAction(e -> {

        // Sagale buttons normal karayche
        for (Button b : timeButtons) {
            b.setStyle(
                "-fx-background-color: white;" +
                "-fx-border-color: #d0d0d0;" +
                "-fx-border-radius: 20;" +
                "-fx-background-radius: 20;"
            );
        }

        // Click केलेला button green
        button.setStyle(
            "-fx-background-color: #e4efd5;" +
            "-fx-border-color: #789c3d;" +
            "-fx-border-radius: 20;" +
            "-fx-background-radius: 20;" +
            "-fx-text-fill: #526b25;"
        );

    });
}


                HBox slotSection = new HBox(15);
                slotSection.getChildren().addAll(
                                slotTitle,
                                time1,
                                time2,
                                time3,
                                time4,
                                time5,
                                time6
                        );

                Separator separator = new Separator();

                // BUTTONS
                Button back = new Button("Back");
                back.setPrefSize(80, 40);
                back.setStyle(
                                "-fx-background-color: #b83c0b ;" +
                                                "-fx-text-fill:white;" +
                                                "-fx-border-color:#D8C5AA;" +
                                                "-fx-background-radius:20;" +
                                                "-fx-border-radius:20;");

                SelectVeternerian sv = new SelectVeternerian();
                back.setOnAction(e -> {
                        System.out.println("got Selectveternerian page");
                        Runnable callBack = new Runnable() {

                                public void run() {
                                        Apointment apointment = new Apointment();
                                        OwnerDashboard.root.setCenter(apointment.getapointment());
                                }
                        };
                        StackPane SelectVeternerianpage = sv.getApointmentselectveternerian(callBack);
                        content.getChildren().clear();
                        content.getChildren().add(SelectVeternerianpage);

                });

                Region region = new Region();
                HBox.setHgrow(region, Priority.ALWAYS);

                Button confirm = new Button("Confirm Appointment");
                confirm.setPrefSize(180, 45);
                confirm.setStyle(
                                "-fx-background-color: #b83c0b;" +
                                                "-fx-text-fill:white;" +
                                                "-fx-font-size:16px;" +
                                                "-fx-font-weight:bold;" +
                                                "-fx-background-radius:20;");
                confirm.setOnAction(e -> {
                         currentStep = 4;
                        updateSteps();

                        System.out.println("got Apointment confirm page");
                        ConfirmApointment ca = new ConfirmApointment();
                        StackPane SelectVeternerianpage = ca.getAppointmentConfirmpage();
                        content.getChildren().clear();
                        content.getChildren().add(SelectVeternerianpage);
                });

                HBox buttonBox = new HBox(back, region, confirm);

                mainBox.getChildren().addAll(
                                inputBox,
                                slotSection,
                                separator,
                                buttonBox);

                content.getChildren().addAll(
                                heading,
                                steps,
                                mainBox);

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
