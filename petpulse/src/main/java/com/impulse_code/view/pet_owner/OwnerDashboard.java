package com.impulse_code.view.pet_owner;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.geometry.Rectangle2D;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Screen;
import javafx.stage.Stage;

public class OwnerDashboard extends Application {

        Rectangle2D screenSize = Screen.getPrimary().getVisualBounds();
        private BorderPane borderPane;
        public static BorderPane root;

        public static Stage primaryStage;
        public void start(Stage stage) {

                primaryStage = stage;

                // BORDERPANE
                borderPane = new BorderPane();
                borderPane.setStyle("-fx-border-color:  #9f2e12;");

                root = new BorderPane();

                // SIDEBAR
                VBox sidebar = new VBox();
                sidebar.setPrefWidth(250);
                sidebar.setStyle("-fx-background-color:  #9f2e12;");

                // PETPULSE LOGO
                Label logo = new Label("🐾  PetPulse");
                logo.setStyle("-fx-text-fill: white;" + "-fx-font-size:22px;" + "-fx-font-weight:bold;");

                Label logoText = new Label("  Smarter Care. Healthier\n" + "   Animals.");
                logoText.setStyle("-fx-text-fill: white;" + "-fx-font-size:14px;");

                VBox logoBox = new VBox(logo, logoText);
                logoBox.setSpacing(2);
                logoBox.setStyle("-fx-padding:25px 15px 15px 20px;");

                // LISTVIEW
                ListView<String> listView = new ListView<>();
                listView.setPrefWidth(250);
                listView.setPrefHeight(500);
                listView.setStyle("-fx-background-color:  #9f2e12;");

                // LISTVIEW ITEMS
                listView.getItems().addAll(
                                "Dashboard",
                                "My Animals",
                                "AI Health Assistant",
                                "Appointments",
                                "Vaccinations",
                                "Reminders",
                                "Nearby Care",
                                "Health Reports",
                                "Profile");

                // LISTVIEW CELL
                listView.setCellFactory(param -> {

                        ListCell<String> cell = new ListCell<>();
                        cell.textProperty().bind(cell.itemProperty());
                        cell.setPrefHeight(55);
                        cell.setStyle("-fx-background-color: #9f2e12;" +
                                        "-fx-text-fill: white;" +
                                        "-fx-font-size:18px;" +
                                        "-fx-font-weight:bold;" +
                                        "-fx-padding:10px 15px;");

                        cell.selectedProperty().addListener(
                                        (obs, oldValue, newValue) -> {

                                                if (newValue) {

                                                        cell.setStyle("-fx-background-color: #b83c0b;" +
                                                                        "-fx-text-fill: white;" +
                                                                        "-fx-font-size:18px;" +
                                                                        "-fx-font-weight:bold;" +
                                                                        "-fx-padding:10px 15px;" +
                                                                        "-fx-background-radius:30px;");

                                                } else {

                                                        cell.setStyle("-fx-background-color: #9f2e12;" +
                                                                        "-fx-text-fill:white;" +
                                                                        "-fx-font-size:18px;" +
                                                                        "-fx-padding:10px 15px;");
                                                }
                                        });

                        return cell;
                });

                // SET ON MOUSE CLICKED

                listView.setOnMouseClicked(event -> {
                        String selectedItem = listView.getSelectionModel().getSelectedItem();

                        System.out.println(selectedItem + "Clicked");

                        if (selectedItem == null) {
                                return;
                        }

                        if (selectedItem.equals("Dashboard")) {
                                root.setCenter(getDashboard());
                                System.out.println("Dashboard");

                        } else if (selectedItem.equals("My Animals")) {
                                MyAnimals myanimal = new MyAnimals();
                                root.setCenter(myanimal.getMyAnimalscenter());
                                System.out.println("My Animals");

                        } else if (selectedItem.equals("AI Health Assistant")) {
                                AIHelthAssistance Assistant = new AIHelthAssistance();
                                root.setCenter(Assistant.getAIhelthAssistance());
                                System.out.println("AI Health Assistant");

                        } else if (selectedItem.equals("Appointments")) {
                                Apointment apointment = new Apointment();
                                root.setCenter(apointment.getapointment());
                                System.out.println("Appointments");

                        } else if (selectedItem.equals("Vaccinations")) {
                                VaccinationPage vaccinationPage = new VaccinationPage();
                                root.setCenter(vaccinationPage.getVaccinationCenter());
                                System.out.println("Vaccinations");

                        } else if (selectedItem.equals("Reminders")) {
                                ReminderPage reminderPage = new ReminderPage();
                                root.setCenter(reminderPage.getReminderCenter());
                                System.out.println("Reminders");

                        } else if (selectedItem.equals("Nearby Care")) {
                                NearbyCarePage nearbyCarePage = new NearbyCarePage();
                                root.setCenter(nearbyCarePage.getNearbyCare());
                                System.out.println("Nearby Care");

                        } else if (selectedItem.equals("Health Reports")) {
                                HelthReportPage helthReportPage = new HelthReportPage();
                                root.setCenter(helthReportPage.getHealthReportsCenter());
                                System.out.println("Health Reports");

                        } else if (selectedItem.equals("Profile")) {
                                ProfilePage profilePage = new ProfilePage();
                                root.setCenter(profilePage.getProfileCenter());
                                System.out.println("Profile");

                        }

                });

                // LOGOUT
                Button logout = new Button(" ↪️ Logout");
                logout.setPrefWidth(210);
                logout.setPrefHeight(42);
                logout.setStyle("-fx-background-color:  #9f2e12;" +
                                "-fx-text-fill:white;" +
                                "-fx-font-size:20px;" +
                                "-fx-alignment:center-left;" +
                                "-fx-padding:8px 15px;" +
                                "-fx-background-radius:30px;");

                logout.setOnAction(event -> {
                        System.out.println("Logout clicked");

                });

                Region space = new Region();
                space.setPrefHeight(50);

                // ADD SIDEBAR COMPONENTS
                sidebar.getChildren().add(logoBox);
                sidebar.getChildren().add(listView);
                sidebar.getChildren().add(space);
                sidebar.getChildren().add(logout);

                // PUT SIDEBAR ON LEFT
                borderPane.setLeft(sidebar);

                // TOP BAR
                TextField search = new TextField("⌕ Search animals, health ID, doctors...");
                search.setStyle("-fx-background-color: white;" +
                                "-fx-text-fill: black;" +
                                "-fx-font-size:14px;" +
                                "-fx-padding:12px 25px;" +
                                "-fx-background-radius:25px;"+"-fx-border-color: black;" +
                                                "-fx-border-width: 1;" +
                                                "-fx-border-radius: 20px;");
                search.setOnAction(e -> {
                        System.out.println("search bar");
                });

                search.setPrefWidth(390);
                Button notification = new Button("🔔");
                notification.setStyle("-fx-background-color: #ffffff;" +
                // "-fx-text-fill:yellow;" +
                                "-fx-font-size:18px;" +
                                "-fx-background-radius:25px;" +
                                "-fx-padding:10px 15px;");
                notification.setAlignment(Pos.CENTER_RIGHT);

                Button topProfile = new Button("RP");
                topProfile.setStyle("-fx-background-color: #c56614;" +
                                "-fx-text-fill: black;" +
                                "-fx-font-weight:bold;" +
                                "-fx-background-radius:30px;" +
                                "-fx-padding:12px;");

                HBox top = new HBox(
                                search,
                                notification,
                                topProfile);
                top.setSpacing(20);
                top.setAlignment(Pos.CENTER_RIGHT);
                top.setStyle("-fx-background-image: url('assets/images/topbarimage.jpeg');" +
                        "-fx-background-color:#FFFDF9;" +
                        "-fx-background-repeat:no-repeat;" +
                        "-fx-background-position:center;" +
                        "-fx-background-size:cover;" +
                        "-fx-padding:15px 30px;" +
                        "-fx-border-color:#E2C6AC;" +
                        "-fx-border-width:0 0 1px 0;");
                
                
                               
                root.setTop(top);
                root.setCenter(getDashboard());

                // WELCOME
                borderPane.setCenter(root);

                // SCENE
                Scene scene = new Scene(borderPane, screenSize.getWidth(), screenSize.getHeight());
                stage.setTitle("PetPulse Digital Care");
                stage.setScene(scene);
                stage.show();

        }


       public ScrollPane getDashboard() {
                Label welcome = new Label("Welcome back, Ramesh!");
                welcome.setStyle("-fx-text-fill: #f4f8f8;" + "-fx-font-size:30px;" + "-fx-font-weight:bold;");

                Label welcomeText = new Label("Here's how your animals are doing today.");
                welcomeText.setStyle("-fx-text-fill: #f4f8f8;" + "-fx-font-size:15px;");
                VBox welcomeBox = new VBox(
                                welcome,
                                welcomeText);
                welcomeBox.setSpacing(7);

                // ADD ANIMAL
                Button addAnimal = new Button("+  Add Animal");
                addAnimal.setStyle(
                                "-fx-background-color:  #9f2e12;" +
                                                "-fx-text-fill:white;" +
                                                "-fx-font-size:15px;" +
                                                "-fx-font-weight:bold;" +
                                                "-fx-padding:13px 22px;" +
                                                "-fx-background-radius:25px;" +
                                                "-fx-border-color: black;" +
                                                "-fx-border-width: 1;" +
                                                "-fx-border-radius: 20px;");

                addAnimal.setOnAction(event -> {
                        System.out.println("Add Animal clicked");
                        ViewProfile viewProfile = new ViewProfile();
                        StackPane animalview = viewProfile.getCreateAnimalHealthProfile();
                        root.setCenter(animalview);
                });

                HBox welcomeRow = new HBox(
                                welcomeBox,
                                addAnimal);
                welcomeRow.setSpacing(600);
                welcomeRow.setAlignment(Pos.CENTER_LEFT);

                // MY ANIMALS CARD
                Label animalTitle = new Label("MY ANIMALS");
                animalTitle.setStyle("-fx-text-fill:black;" + "-fx-font-size:13px;");

                Label animalNumber = new Label("8");
                animalNumber.setStyle("-fx-text-fill:black;" + "-fx-font-size:32px;" + "-fx-font-weight:bold;");

                Label animalText = new Label("3 species");
                animalText.setStyle("-fx-text-fill:black;" + "-fx-font-size:13px;");

                VBox animalCard = new VBox(
                                animalTitle,
                                animalNumber,
                                animalText);
                animalCard.setSpacing(8);
                animalCard.setPrefWidth(350);
                animalCard.setPrefHeight(200);
                animalCard.setStyle("-fx-background-color: white;" +
                                "-fx-background-radius:20px;" +
                                "-fx-padding:22px;" +
                                "-fx-border-color: black;" +
                                "-fx-border-width: 2px;" +
                                "-fx-border-radius: 20px;");

                // VACCINES CARD
                Label vaccineTitle = new Label("UPCOMING VACCINES");
                vaccineTitle.setStyle("-fx-text-fill: black;" + "-fx-font-size:13px;");

                Label vaccineNumber = new Label("2");
                vaccineNumber.setStyle("-fx-text-fill:black;" + "-fx-font-size:32px;" + "-fx-font-weight:bold;");

                Label vaccineText = new Label("Next in 9 days");
                vaccineText.setStyle("-fx-text-fill:black;" + "-fx-font-size:13px;");

                VBox vaccineCard = new VBox(
                                vaccineTitle,
                                vaccineNumber,
                                vaccineText);
                vaccineCard.setSpacing(8);
                vaccineCard.setPrefWidth(350);
                vaccineCard.setPrefHeight(200);
                vaccineCard.setStyle("-fx-background-color: white;" +
                                "-fx-background-radius:20px;" +
                                "-fx-padding:22px;" +
                                "-fx-border-color: black;" +
                                "-fx-border-width: 2px;" +
                                "-fx-border-radius: 20px;");

                // APPOINTMENTS CARD
                Label appointmentTitle = new Label("APPOINTMENTS");
                appointmentTitle.setStyle("-fx-text-fill:black;" + "-fx-font-size:13px;");

                Label appointmentNumber = new Label("2");
                appointmentNumber.setStyle("-fx-text-fill:black;" + "-fx-font-size:32px;" + "-fx-font-weight:bold;");

                Label appointmentText = new Label("1 tomorrow");
                appointmentText.setStyle("-fx-text-fill:black;" + "-fx-font-size:13px;");

                VBox appointmentCard = new VBox(
                                appointmentTitle,
                                appointmentNumber,
                                appointmentText);
                appointmentCard.setSpacing(8);
                appointmentCard.setPrefWidth(350);
                appointmentCard.setPrefHeight(200);
                appointmentCard.setStyle(
                                "-fx-background-color: white;" +
                                                "-fx-background-radius:20px;" +
                                                "-fx-padding:22px;" +
                                                "-fx-border-color: black;" +
                                                "-fx-border-width: 2px;" +
                                                "-fx-border-radius: 20px;");

                // THREE CARDS
                HBox cards = new HBox(
                                animalCard,
                                vaccineCard,
                                appointmentCard);
                cards.setSpacing(50);

                // AI HEALTH ASSISTANT
                Label aiTitle = new Label("✦  AI Health Assistant");
                aiTitle.setStyle("-fx-text-fill:black;" + "-fx-font-size:20px;" + "-fx-font-weight:bold;");

                Label aiText = new Label("Get preliminary health guidance for your animal.");
                aiText.setStyle("-fx-text-fill:black;" + "-fx-font-size:14px;");

                VBox aiTextBox = new VBox(
                                aiTitle,
                                aiText);

                Button healthButton = new Button("✦  Start Health Check");
                healthButton.setStyle(
                                "-fx-background-color:  #9f2e12;" +
                                                "-fx-text-fill: white;" +
                                                "-fx-font-size:14px;" +
                                                "-fx-font-weight:bold;" +
                                                "-fx-padding:12px 20px;" +
                                                "-fx-background-radius:25px;" +
                                                "-fx-border-color: black;" +
                                                "-fx-border-width: 1;" +
                                                "-fx-border-radius: 20px;");
                healthButton.setOnAction(event -> {
                        System.out.println("go to AIHelthAssistance page ");
                        AIHelthAssistance aiHelthAssistance = new AIHelthAssistance();
                        StackPane helthcheck = aiHelthAssistance.getAIhelthAssistance();
                        root.setCenter(helthcheck);

                });

                HBox aiBox = new HBox(aiTextBox, healthButton);
                aiBox.setSpacing(600);
                aiBox.setAlignment(Pos.CENTER_LEFT);
                aiBox.setStyle("-fx-background-color: #f7f7f7;" +
                                "-fx-background-radius:20px;" +
                                "-fx-padding:35px;" +
                                "-fx-border-color: black;" +
                                "-fx-border-width: 2px;" +
                                "-fx-border-radius: 20px;");

                Label title = new Label("Upcoming Care");
                title.setStyle("-fx-font-size: 25px;" + "-fx-font-weight: bold;" + "-fx-text-fill: white;");

                VBox careVBox = new VBox(title);
                careVBox.setSpacing(7);

                // MAIN CARD
                VBox careBox = new VBox();
                careBox.setStyle(
                                "-fx-background-color: white;" +
                                                "-fx-border-color: #E2D1B8;" +
                                                "-fx-border-width: 1;" +
                                                "-fx-border-radius: 22;" +
                                                "-fx-background-radius: 22;");

                // ROW 1
                HBox row1 = new HBox(15);
                row1.setAlignment(Pos.CENTER_LEFT);
                row1.setPadding(new Insets(15, 18, 15, 18));
                row1.setStyle("-fx-border-color: black;" +
                                "-fx-border-width: 1px;" +
                                "-fx-border-radius: 20px;");

                VBox date1 = new VBox(2);
                date1.setAlignment(Pos.CENTER);
                date1.setPrefWidth(52);
                date1.setPrefHeight(46);
                date1.setStyle("-fx-background-color: #EAF2D7;" + "-fx-background-radius: 20;");

                Label day1 = new Label("10");
                day1.setStyle("-fx-font-size: 11px;" + "-fx-font-weight: bold;" + "-fx-text-fill: #719128;");

                Label month1 = new Label("Aug");
                month1.setStyle("-fx-font-size: 11px;" + "-fx-font-weight: bold;" + "-fx-text-fill: #719128;");

                date1.getChildren().addAll(day1, month1);

                VBox info1 = new VBox(3);

                Label name1 = new Label("Lakshmi");
                name1.setStyle("-fx-font-size: 14px;" + "-fx-font-weight: bold;" + "-fx-text-fill: #3E2A1F;");

                Label detail1 = new Label("FMD Vaccination");
                detail1.setStyle("-fx-font-size: 13px;" + "-fx-text-fill: #8A5A44;");

                info1.getChildren().addAll(name1, detail1);

                Region space1 = new Region();
                HBox.setHgrow(space1, Priority.ALWAYS);

                Button details1 = new Button("Details");
                details1.setPrefWidth(70);
                details1.setPrefHeight(35);
                details1.setStyle(
                                "-fx-background-color:  #9f2e12;" +
                                                "-fx-border-color: black;" +
                                                "-fx-border-width: 1;" +
                                                "-fx-border-radius: 20;" +
                                                "-fx-background-radius: 20;" +
                                                "-fx-text-fill: white;" +
                                                "-fx-font-size: 12px;");
                details1.setOnAction(event -> {
                        System.out.println("go to Remide page ");
                        ReminderPage reminderPage = new ReminderPage();
                        StackPane  reminder = reminderPage.getReminderCenter();
                        root.setCenter(reminder);

                });

                row1.getChildren().addAll(date1, info1, space1, details1);

                // LINE
                Region line1 = new Region();
                line1.setPrefHeight(1);
                line1.setStyle("-fx-background-color: #E6D8C5;");

                // ROW 2
                HBox row2 = new HBox(15);
                row2.setAlignment(Pos.CENTER_LEFT);
                row2.setPadding(new Insets(15, 18, 15, 18));
                row2.setStyle("-fx-border-color: black;" +
                                "-fx-border-width: 1px;" +
                                "-fx-border-radius: 20px;");

                VBox date2 = new VBox(2);
                date2.setAlignment(Pos.CENTER);
                date2.setPrefWidth(52);
                date2.setPrefHeight(46);
                date2.setStyle("-fx-background-color: #F8E9C8;" + "-fx-background-radius: 20;");

                Label today = new Label("Today");
                today.setStyle("-fx-font-size: 10px;" + "-fx-font-weight: bold;" + "-fx-text-fill: #D89B16;");

                Label time = new Label("8 PM");
                time.setStyle("-fx-font-size: 11px;" + "-fx-font-weight: bold;" + "-fx-text-fill: #D89B16;");

                date2.getChildren().addAll(today, time);

                VBox info2 = new VBox(3);

                Label name2 = new Label("Bruno");
                name2.setStyle("-fx-font-size: 14px;" + "-fx-font-weight: bold;" + "-fx-text-fill: #3E2A1F;");

                Label detail2 = new Label("Medicine");
                detail2.setStyle("-fx-font-size: 13px;" + "-fx-text-fill: #8A5A44;");

                info2.getChildren().addAll(name2, detail2);

                Region space2 = new Region();
                HBox.setHgrow(space2, Priority.ALWAYS);

                Button details2 = new Button("Details");
                details2.setPrefWidth(70);
                details2.setPrefHeight(35);
                details2.setStyle(
                                "-fx-background-color:  #9f2e12;" +
                                                "-fx-border-color: black;" +
                                                "-fx-border-width: 1;" +
                                                "-fx-border-radius: 20;" +
                                                "-fx-background-radius: 20;" +
                                                "-fx-text-fill: white;" +
                                                "-fx-font-size: 12px;");
                details2.setOnAction(event -> {
                        System.out.println("go to Remide page ");
                        ReminderPage reminderPage = new ReminderPage();
                        StackPane  reminder = reminderPage.getReminderCenter();
                        root.setCenter(reminder);

                });

                row2.getChildren().addAll(date2, info2, space2, details2);

                // LINE
                Region line2 = new Region();
                line2.setPrefHeight(1);
                line2.setStyle("-fx-background-color: #E6D8C5;");

                // ROW 3
                HBox row3 = new HBox(15);
                row3.setAlignment(Pos.CENTER_LEFT);
                row3.setPadding(new Insets(15, 18, 15, 18));
                row3.setStyle("-fx-border-color: black;" +
                                "-fx-border-width: 1px;" +
                                "-fx-border-radius: 20px;");

                VBox date3 = new VBox(2);
                date3.setAlignment(Pos.CENTER);
                date3.setPrefWidth(52);
                date3.setPrefHeight(46);
                date3.setStyle("-fx-background-color: #F2E7D2;" + "-fx-background-radius: 20;");

                Label day3 = new Label("02");
                day3.setStyle("-fx-font-size: 11px;" + "-fx-font-weight: bold;" + "-fx-text-fill: #B47B3C;");

                Label month3 = new Label("Aug");
                month3.setStyle("-fx-font-size: 11px;" + "-fx-font-weight: bold;" + "-fx-text-fill: #B47B3C;");

                date3.getChildren().addAll(day3, month3);

                VBox info3 = new VBox(3);

                Label name3 = new Label("Lakshmi");
                name3.setStyle("-fx-font-size: 14px;" + "-fx-font-weight: bold;" + "-fx-text-fill: #3E2A1F;");

                Label detail3 = new Label("Dr. Anjali Patil — Checkup");
                detail3.setStyle("-fx-font-size: 13px;" + "-fx-text-fill: #8A5A44;");

                info3.getChildren().addAll(name3, detail3);

                Region space3 = new Region();
                HBox.setHgrow(space3, Priority.ALWAYS);

                Button details3 = new Button("Details");
                details3.setPrefWidth(70);
                details3.setPrefHeight(35);
                details3.setStyle(
                                "-fx-background-color:  #9f2e12;" +
                                                "-fx-border-color: black;" +
                                                "-fx-border-width: 1;" +
                                                "-fx-border-radius: 20;" +
                                                "-fx-background-radius: 20;" +
                                                "-fx-text-fill:white;" +
                                                "-fx-font-size: 12px;");
                details3.setOnAction(event -> {
                        System.out.println("go to Remide page ");
                        ReminderPage reminderPage = new ReminderPage();
                        StackPane  reminder = reminderPage.getReminderCenter();
                        root.setCenter(reminder);

                });

                row3.getChildren().addAll(date3, info3, space3, details3);

                // ADD ALL
                careBox.getChildren().addAll(
                                row1,
                                line1,
                                row2,
                                line2,
                                row3);

                Image img = new Image("assets\\images\\backimage.jpeg");
                ImageView imageView = new ImageView(img);
                imageView.setPreserveRatio(false);
                imageView.setSmooth(true);
                imageView.setCache(true);

                // CENTER
                VBox center = new VBox(
                                welcomeRow,
                                cards,
                                aiBox,
                                careVBox,
                                careBox);
                center.setSpacing(30);
                center.setStyle("-fx-background-color: transparent;" + "-fx-padding:35px;");

                StackPane stackPane = new StackPane();
                stackPane.getChildren().add(imageView);
                stackPane.getChildren().add(center);
                imageView.fitWidthProperty().bind(stackPane.widthProperty());
                imageView.fitHeightProperty().bind(stackPane.heightProperty());

                ScrollPane scrollPane = new ScrollPane();
                scrollPane.setContent(stackPane);
                scrollPane.setFitToWidth(true);
                scrollPane.setFitToHeight(false);
                scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
                scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
                scrollPane.setStyle("-fx-background-color: white;" + "-fx-border-color: transparent;");

                return scrollPane;

        }
}