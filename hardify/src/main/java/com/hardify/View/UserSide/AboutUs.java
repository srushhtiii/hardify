package com.hardify.View.UserSide;

import javafx.animation.FadeTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Separator;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;

public class AboutUs {

    // Professional Black, Gray, Red Color Palette (matching previous pages)
    private static final String PRIMARY_BLACK = "#0D0D0D";
    private static final String SECONDARY_BLACK = "#1A1A1A";
    private static final String ACCENT_RED = "#DC2626";
    private static final String BRIGHT_RED = "#EF4444";
    private static final String DARK_RED = "#B91C1C";
    private static final String TEXT_WHITE = "#FFFFFF";
    private static final String TEXT_LIGHT_GRAY = "#D1D5DB";
    private static final String BORDER_GRAY = "#374151";
    private static final String CARD_BACKGROUND = "#1F1F1F";
    

    Stage aboutUsStage;
    Scene aboutUsScene, loginPageScene;

    public void setAboutUsStage(Stage aboutUsStage) {
        this.aboutUsStage = aboutUsStage;
    }

    public void setAboutUsScene(Scene aboutUsScene) {
        this.aboutUsScene = aboutUsScene;
    }

    public BorderPane createAboutUsPage(Runnable rn) {
        BorderPane root = new BorderPane();
        root.setStyle(
            "-fx-background-color: linear-gradient(to bottom, " + PRIMARY_BLACK + " 0%, " + 
            SECONDARY_BLACK + " 50%, " + PRIMARY_BLACK + " 100%);"
        );

        VBox content = new VBox(30);
        content.setAlignment(Pos.TOP_CENTER);
        content.setPadding(new Insets(50, 30, 50, 30));
        content.setStyle("-fx-background-color: transparent;");

        // Enhanced Back Button with red theme
        Button backBtn = createEnhancedButton("← BACK", ACCENT_RED);
        backBtn.setOnAction(e -> {
            rn.run();
        });

        HBox backBtnBox = new HBox(backBtn);
        backBtnBox.setAlignment(Pos.TOP_LEFT);

        // Enhanced Page Header with dark theme
        VBox headerSection = createEnhancedHeader();

        // Enhanced Project Description Section with dark theme
        VBox projectSection = createEnhancedProjectSection();

        // Enhanced Institute Section with dark theme
        VBox instituteSection = createEnhancedInstituteSection();

        // Enhanced Mentor Section with dark theme
        VBox mentorSection = createEnhancedMentorSection();

        // Enhanced Team Section with dark theme
        VBox teamSection = createEnhancedTeamSection();

        content.getChildren().addAll(
            backBtnBox,
            headerSection,
            projectSection,
            instituteSection,
            mentorSection,
            teamSection
        );

        ScrollPane scrollPane = new ScrollPane(content);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle(
            "-fx-background-color: transparent;" +
            "-fx-background: transparent;"
        );
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);

        root.setCenter(scrollPane);

        // Simple page fade-in animation
        FadeTransition fadeIn = new FadeTransition(Duration.millis(800), root);
        fadeIn.setFromValue(0.0);
        fadeIn.setToValue(1.0);
        fadeIn.play();

        return root;
    }

    private VBox createEnhancedHeader() {
        VBox headerSection = new VBox(15);
        headerSection.setAlignment(Pos.CENTER);

        // Enhanced Title with white text and red glow
        Text title = new Text("About Our Project");
        title.setStyle(
            "-fx-font-family: 'Segoe UI', 'Arial';" +
            "-fx-font-weight: bold;" +
            "-fx-font-size: 42px;" +
            "-fx-fill: " + TEXT_WHITE + ";" +
            "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 5, 0.5, 2, 2);"
        );

        // Enhanced underline with red gradient
        Region underline = new Region();
        underline.setPrefHeight(3);
        underline.setPrefWidth(300);
        underline.setStyle(
            "-fx-background-color: linear-gradient(to right, " + ACCENT_RED + ", " + BRIGHT_RED + ");" +
            "-fx-background-radius: 2;"
        );

        headerSection.getChildren().addAll(title, underline);
        return headerSection;
    }

    private VBox createEnhancedProjectSection() {
        VBox projectSection = new VBox(20);
        projectSection.setAlignment(Pos.CENTER);
        projectSection.setPadding(new Insets(20, 0, 30, 0));

        // Enhanced Project Description with light gray text
        Text projectDesc = new Text(
            "We, the Core2Web students, have developed a 'Hardify App' using JavaFX and FireBase.\n" +
            "Hardify is a JavaFX-based e-commerce platform for construction tools and hardware, " +
            "connecting customers with vendors for seamless ordering, inventory, and order management."
        );
        projectDesc.setStyle(
            "-fx-font-family: 'Segoe UI', 'Arial';" +
            "-fx-font-size: 17px;" +
            "-fx-fill: " + TEXT_LIGHT_GRAY + ";" +
            "-fx-text-alignment: center;"
        );
        projectDesc.setWrappingWidth(900);

        // Enhanced Card Container with dark theme
        VBox projectCard = new VBox(20, projectDesc);
        projectCard.setAlignment(Pos.CENTER);
        projectCard.setStyle(
            "-fx-background-color: " + CARD_BACKGROUND + ";" +
            "-fx-border-color: " + BORDER_GRAY + ";" +
            "-fx-border-width: 1;" +
            "-fx-background-radius: 15;" +
            "-fx-border-radius: 15;" +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.6), 15, 0, 0, 5);" +
            "-fx-padding: 25;"
        );

        projectSection.getChildren().add(projectCard);
        return projectSection;
    }

    private VBox createEnhancedInstituteSection() {
        VBox instituteSection = new VBox(20);
        instituteSection.setAlignment(Pos.CENTER);
        instituteSection.setPadding(new Insets(0, 0, 30, 0));

        // Enhanced Section Title with white text and red glow
        Text instituteTitle = new Text("Our Institute - Core2Web");
        instituteTitle.setStyle(
            "-fx-font-family: 'Segoe UI', 'Arial';" +
            "-fx-font-weight: bold;" +
            "-fx-font-size: 28px;" +
            "-fx-fill: " + TEXT_WHITE + ";" +
            "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 3, 0.3, 1, 1);"
        );

        // Enhanced Logo with dark theme
        ImageView logo = new ImageView(new Image("Assets//Images//ClassLogo.jpg"));
        logo.setFitWidth(190);
        logo.setFitHeight(190);
        logo.setPreserveRatio(true);
        logo.setStyle("-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 15, 0.3, 0, 6);");

        // Enhanced Institute Description with light gray text
        Text instituteDesc = new Text(
            "Core2Web is renowned for its real-world coding sessions, dedicated mentors,\n" +
            "and hands-on project building, shaping students into job-ready professionals."
        );
        instituteDesc.setStyle(
            "-fx-font-family: 'Segoe UI', 'Arial';" +
            "-fx-font-size: 17px;" +
            "-fx-fill: " + TEXT_LIGHT_GRAY + ";" +
            "-fx-text-alignment: center;"
        );
        instituteDesc.setWrappingWidth(500);

        // Enhanced Institute Box with dark theme
        HBox instituteBox = new HBox(30, logo, instituteDesc);
        instituteBox.setAlignment(Pos.CENTER);
        instituteBox.setPadding(new Insets(20));

        // Enhanced Card Container with dark theme
        VBox instituteCard = new VBox(20, instituteTitle, new Separator(), instituteBox);
        instituteCard.setStyle(
            "-fx-background-color: " + CARD_BACKGROUND + ";" +
            "-fx-border-color: " + BORDER_GRAY + ";" +
            "-fx-border-width: 1;" +
            "-fx-background-radius: 15;" +
            "-fx-border-radius: 15;" +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.6), 15, 0, 0, 5);" +
            "-fx-padding: 25;"
        );

        // Enhanced Separator with dark theme
        Separator separator = (Separator) instituteCard.getChildren().get(1);
        separator.setStyle(
            "-fx-background-color: " + BORDER_GRAY + ";" +
            "-fx-max-width: 300;"
        );

        instituteSection.getChildren().add(instituteCard);
        return instituteSection;
    }

    private VBox createEnhancedMentorSection() {
        VBox mentorSection = new VBox(20);
        mentorSection.setAlignment(Pos.CENTER);
        mentorSection.setPadding(new Insets(0, 0, 30, 0));

        // Enhanced Section Title with white text and red glow
        Text mentorTitle = new Text("Special Thanks to Shashi Sir");
        mentorTitle.setStyle(
            "-fx-font-family: 'Segoe UI', 'Arial';" +
            "-fx-font-weight: bold;" +
            "-fx-font-size: 28px;" +
            "-fx-fill: " + TEXT_WHITE + ";" +
            "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 3, 0.3, 1, 1);"
        );

        // Enhanced Mentor Image with dark theme
        ImageView sirImage = new ImageView(new Image("Assets//Images//Sir.jpg"));
        sirImage.setFitWidth(250);
        sirImage.setFitHeight(250);
        sirImage.setPreserveRatio(true);
        sirImage.setStyle("-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 15, 0.3, 0, 6);");

        // Enhanced Mentor Description with light gray text
        Text sirDesc = new Text(
            "I extend my heartfelt gratitude to Shashi Sir for his exceptional teaching approach, " +
            "which has made learning both easier and enjoyable. The knowledge and skills I have gained under his guidance " +
            "are truly invaluable. The practical sessions and project activities conducted by the entire Core2Web team " +
            "have significantly boosted my confidence in coding.\n\n" +
            "Thank you, Shashi Sir, and the entire Core2Web family for your unwavering support and dedication."
        );
        sirDesc.setStyle(
            "-fx-font-family: 'Segoe UI', 'Arial';" +
            "-fx-font-size: 17px;" +
            "-fx-fill: " + TEXT_LIGHT_GRAY + ";" +
            "-fx-text-alignment: center;"
        );
        sirDesc.setWrappingWidth(500);

        // Enhanced Mentor Box with dark theme
        HBox sirBox = new HBox(30, sirImage, sirDesc);
        sirBox.setAlignment(Pos.CENTER);
        sirBox.setPadding(new Insets(20));

        // Enhanced Project Mentors Section with dark theme
        Text projectMentorsTitle = new Text("Project Mentors");
        projectMentorsTitle.setStyle(
            "-fx-font-family: 'Segoe UI', 'Arial';" +
            "-fx-font-weight: bold;" +
            "-fx-font-size: 26px;" +
            "-fx-fill: " + TEXT_WHITE + ";" +
            "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 3, 0.3, 1, 1);"
        );

        Text mentorNames = new Text("Sachin Sir, Pramod Sir, Shiv Sir, Subodh Sir, Akshay Sir");
        mentorNames.setStyle(
            "-fx-font-family: 'Segoe UI', 'Arial';" +
            "-fx-font-weight: bold;" +
            "-fx-font-size: 18px;" +
            "-fx-fill: " + BRIGHT_RED + ";" +
            "-fx-text-alignment: center;"
        );

        Text mentorDesc = new Text(
            "Guided us throughout the project with a clear path and strong technical support. " +
            "His invaluable mentorship made the Smart Exam Portal technically strong and user-friendly."
        );
        mentorDesc.setStyle(
            "-fx-font-family: 'Segoe UI', 'Arial';" +
            "-fx-font-size: 17px;" +
            "-fx-fill: " + TEXT_LIGHT_GRAY + ";" +
            "-fx-text-alignment: center;"
        );
        mentorDesc.setWrappingWidth(800);

        VBox projectMentorsBox = new VBox(15, projectMentorsTitle, mentorNames, mentorDesc);
        projectMentorsBox.setAlignment(Pos.CENTER);
        projectMentorsBox.setPadding(new Insets(20, 20, 0, 20));

        // Enhanced Card Container with dark theme
        VBox mentorCard = new VBox(20, mentorTitle, new Separator(), sirBox, new Separator(), projectMentorsBox);
        mentorCard.setStyle(
            "-fx-background-color: " + CARD_BACKGROUND + ";" +
            "-fx-border-color: " + BORDER_GRAY + ";" +
            "-fx-border-width: 1;" +
            "-fx-background-radius: 15;" +
            "-fx-border-radius: 15;" +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.6), 15, 0, 0, 5);" +
            "-fx-padding: 25;"
        );

        // Enhanced Separators with dark theme
        for (int i = 1; i < mentorCard.getChildren().size(); i += 2) {
            if (mentorCard.getChildren().get(i) instanceof Separator) {
                Separator separator = (Separator) mentorCard.getChildren().get(i);
                separator.setStyle(
                    "-fx-background-color: " + BORDER_GRAY + ";" +
                    "-fx-max-width: 300;"
                );
            }
        }

        mentorSection.getChildren().add(mentorCard);
        return mentorSection;
    }

    private VBox createEnhancedTeamSection() {
        VBox teamSection = new VBox(20);
        teamSection.setAlignment(Pos.CENTER);

        // Enhanced Team Leader Section with dark theme
        Text teamLeaderTitle = new Text("Team Leader");
        teamLeaderTitle.setStyle(
            "-fx-font-family: 'Segoe UI', 'Arial';" +
            "-fx-font-weight: bold;" +
            "-fx-font-size: 26px;" +
            "-fx-fill: " + TEXT_WHITE + ";" +
            "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 3, 0.3, 1, 1);"
        );

        Text teamLeaderName = new Text("Gandharv Adsare");
        teamLeaderName.setStyle(
            "-fx-font-family: 'Segoe UI', 'Arial';" +
            "-fx-font-weight: bold;" +
            "-fx-font-size: 20px;" +
            "-fx-fill: " + BRIGHT_RED + ";" +
            "-fx-text-alignment: center;"
        );

        Text teamLeaderDesc = new Text(
            "Our dedicated team leader, guided us throughout the development of the Hardify Project.\n" +
            "His leadership, clarity in vision, and technical expertise ensured our project stayed on track and reached completion successfully."
        );
        teamLeaderDesc.setStyle(
            "-fx-font-family: 'Segoe UI', 'Arial';" +
            "-fx-font-size: 17px;" +
            "-fx-fill: " + TEXT_LIGHT_GRAY + ";" +
            "-fx-text-alignment: center;"
        );
        teamLeaderDesc.setWrappingWidth(800);

        VBox teamLeaderBox = new VBox(15, teamLeaderTitle, teamLeaderName, teamLeaderDesc);
        teamLeaderBox.setAlignment(Pos.CENTER);
        teamLeaderBox.setPadding(new Insets(20));

        // Enhanced Team Members Section with dark theme
        Text teamTitle = new Text("Our Dedicated Team");
        teamTitle.setStyle(
            "-fx-font-family: 'Segoe UI', 'Arial';" +
            "-fx-font-weight: bold;" +
            "-fx-font-size: 26px;" +
            "-fx-fill: " + TEXT_WHITE + ";" +
            "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 3, 0.3, 1, 1);"
        );

        Text teamName = new Text("STATIC SQUAD");
        teamName.setStyle(
            "-fx-font-family: 'Segoe UI', 'Arial';" +
            "-fx-font-weight: bold;" +
            "-fx-font-size: 30px;" +
            "-fx-fill: " + BRIGHT_RED + ";" +
            "-fx-text-alignment: center;"
        );

        // Enhanced Team Members Names with red theme
        HBox memberNames = new HBox(70);
        memberNames.setAlignment(Pos.CENTER);
        memberNames.setPadding(new Insets(20, 0, 0, 0));

        Text ishwar = createTeamMemberText("Ishwar Jadhav");
        Text aditi = createTeamMemberText("Aditi Rasker");
        Text srushti = createTeamMemberText("Srushti Pawar");
        Text avdoot = createTeamMemberText("Avdoot Tekawade");

        memberNames.getChildren().addAll(ishwar, aditi, srushti, avdoot);

        VBox teamMembersBox = new VBox(15, teamTitle, teamName, memberNames);
        teamMembersBox.setAlignment(Pos.CENTER);
        teamMembersBox.setPadding(new Insets(20, 20, 20, 20));

        // Enhanced Card Container with dark theme
        VBox teamCard = new VBox(20, teamLeaderBox, new Separator(), teamMembersBox);
        teamCard.setStyle(
            "-fx-background-color: " + CARD_BACKGROUND + ";" +
            "-fx-border-color: " + BORDER_GRAY + ";" +
            "-fx-border-width: 1;" +
            "-fx-background-radius: 15;" +
            "-fx-border-radius: 15;" +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.6), 15, 0, 0, 5);" +
            "-fx-padding: 25;"
        );

        // Enhanced Separator with dark theme
        Separator separator = (Separator) teamCard.getChildren().get(1);
        separator.setStyle(
            "-fx-background-color: " + BORDER_GRAY + ";" +
            "-fx-max-width: 300;"
        );

        teamSection.getChildren().add(teamCard);
        return teamSection;
    }

    private Text createTeamMemberText(String name) {
        Text text = new Text(name);
        text.setStyle(
            "-fx-font-family: 'Segoe UI', 'Arial';" +
            "-fx-font-weight: bold;" +
            "-fx-font-size: 18px;" +
            "-fx-fill: " + TEXT_WHITE + ";"
        );
        return text;
    }

    private Button createEnhancedButton(String text, String color) {
        Button button = new Button(text);
        button.setStyle(
            "-fx-background-color: " + color + ";" +
            "-fx-text-fill: " + TEXT_WHITE + ";" +
            "-fx-font-weight: bold;" +
            "-fx-font-size: 14px;" +
            "-fx-font-family: 'Segoe UI', 'Arial';" +
            "-fx-padding: 12 25 12 25;" +
            "-fx-background-radius: 8;" +
            "-fx-border-radius: 8;" +
            "-fx-cursor: hand;" +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.5), 8, 0, 0, 3);"
        );

        button.setOnMouseEntered(e -> {
            button.setStyle(
                "-fx-background-color: " + BRIGHT_RED + ";" +
                "-fx-text-fill: " + TEXT_WHITE + ";" +
                "-fx-font-weight: bold;" +
                "-fx-font-size: 14px;" +
                "-fx-font-family: 'Segoe UI', 'Arial';" +
                "-fx-padding: 12 25 12 25;" +
                "-fx-background-radius: 8;" +
                "-fx-border-radius: 8;" +
                "-fx-cursor: hand;" +
                "-fx-effect: dropshadow(gaussian, " + DARK_RED + ", 12, 0.4, 0, 4);"
            );
        });

        button.setOnMouseExited(e -> {
            button.setStyle(
                "-fx-background-color: " + color + ";" +
                "-fx-text-fill: " + TEXT_WHITE + ";" +
                "-fx-font-weight: bold;" +
                "-fx-font-size: 14px;" +
                "-fx-font-family: 'Segoe UI', 'Arial';" +
                "-fx-padding: 12 25 12 25;" +
                "-fx-background-radius: 8;" +
                "-fx-border-radius: 8;" +
                "-fx-cursor: hand;" +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.5), 8, 0, 0, 3);"
            );
        });

        return button;
    }
}

// package com.hardify.View.UserSide;

// // package com.bizzsutra.View;


    

// import javafx.application.Application;
// import javafx.geometry.Insets;
// import javafx.geometry.Pos;
// import javafx.scene.Scene;
// import javafx.scene.control.Button;
// import javafx.scene.control.Label;
// import javafx.scene.control.ScrollPane;
// import javafx.scene.image.Image;
// import javafx.scene.image.ImageView;
// import javafx.scene.layout.*;
// import javafx.scene.paint.Color;
// import javafx.scene.shape.Circle;
// import javafx.scene.text.Font;
// import javafx.scene.text.FontWeight;
// import javafx.scene.text.Text;
// import javafx.scene.text.TextAlignment;
// import javafx.stage.Stage;

// public class AboutUs {

//     Stage aboutUsStage;
//     Scene aboutUsScene, loginPageScene;

//     public void setAboutUsStage(Stage aboutUsStage) {
//         this.aboutUsStage = aboutUsStage;
//     }

//     public void setAboutUsScene(Scene aboutUsScene) {
//         this.aboutUsScene = aboutUsScene;
//     }


//     public BorderPane createAboutUsPage(Runnable rn) {
//         BorderPane root = new BorderPane();
//         root.setStyle("-fx-background-color: BLACK;");

//         VBox content = new VBox(30);
//         content.setAlignment(Pos.TOP_CENTER);
//         content.setPadding(new Insets(50, 30, 50, 30));
//         content.setStyle("-fx-background-color: BLACK;"); // Full background fix


//         Button backBtn = new Button("Back");
//         backBtn.setMinWidth(200);
//         backBtn.setMinHeight(50);
//         backBtn.setStyle("-fx-background-radius : 35; -fx-font-size : 25px; -fx-font-weight : bold;-fx-text-fill: #0a1f44 ;-fx-background-color: #ff0000 ; -fx-effect: dropshadow(one-pass-box, #bdbdbdff, 10, 0, 5, 5)");
//         backBtn.setOnAction(e->{

//             rn.run();
            

//         });

//         HBox backBtnBox = new HBox(backBtn);
//         backBtnBox.setAlignment(Pos.TOP_LEFT);


//         Label title = createTitle("About Our Project", 42);
//         Label projectDesc = createParagraph(
//                 "We, the Core2Web students, have developed a 'Hardify App' using JavaFX and FireBase.\n " +
//                         "Hardify is a JavaFX-based e-commerce platform for construction tools and hardware, connecting customers with vendors for seamless ordering, inventory, and order managemen" 
//                         //"multi-language support, question navigation, and comprehensive result analysis features."
//         );

//         Label classLabel = createTitle("Our Institute - Core2Web", 28);

//         ImageView logo = new ImageView(new Image("Assets//Images//ClassLogo.jpg"));
//         logo.setFitWidth(190);
//         logo.setFitHeight(190);
//         logo.setPreserveRatio(true);
//         logo.setStyle("-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 15, 0.5, 0, 6);");

//         Label classDesc = createParagraph(
//                 "Core2Web is renowned for its real-world coding sessions, dedicated mentors,\n " +
//                         "and hands-on project building, shaping students into job-ready professionals."
//         );

//         HBox classBox = new HBox(20, logo, classDesc);
//         classBox.setAlignment(Pos.CENTER);

//         Label sirLabel = createTitle("Special Thanks to Shashi Sir", 28);

//         ImageView sirImage = new ImageView(new Image("Assets//Images//Sir.jpg"));
//         sirImage.setFitWidth(250);
//         sirImage.setFitHeight(250);
//         sirImage.setPreserveRatio(true);
//         sirImage.setStyle("-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 15, 0.5, 0, 6);");

//         Label sirDesc = createParagraph(
//                 "I extend my heartfelt gratitude to Shashi Sir for his exceptional teaching approach, " +
//                         "which has made learning both easier and enjoyable. The knowledge and skills I have gained under his guidance " +
//                         "are truly invaluable. The practical sessions and project activities conducted by the entire Core2Web team " +
//                         "have significantly boosted my confidence in coding.\n\n" +
//                         "Thank you, Shashi Sir,and the entire Core2Web family for your unwavering support and dedication."
//         );

//         HBox sirBox = new HBox(20, sirImage, sirDesc);
//         sirBox.setAlignment(Pos.CENTER);

//         Label mentorLabel = createTitle("Project Mentors", 26);
//         Label mentors = createBoldCenterText("Sachin Sir, Pramod Sir, Shiv Sir, Subodh Sir, Akshay Sir", 18);
//         Label mentorDesc = createParagraph(
//                 "Guided us throughout the project with a clear path and strong technical support. " +
//                         "His invaluable mentorship made the Smart Exam Portal technically strong and user-friendly."
//         );

//         Label teamLeadLabel = createTitle("Team Leader", 22);
//         Label teamLeaderDesc = createParagraph(
//                 "Gandharv Adsare our dedicated team leader, guided us throughout the development of the Hardify Project .\n" +
//                         "His leadership, clarity in vision, and technical expertise ensured our project stayed on track and reached completion successfully."
//         );

//         Label teamLabel = createTitle("Our Dedicated Team", 22);

//         HBox memberPhotos = new HBox(50);
//         memberPhotos.setAlignment(Pos.CENTER);
//         // ImageView shantanuImg = createCircularImageView("Assets/preschool.jpeg", 150);
//         // ImageView omImg = createCircularImageView("Assets/preschool.jpeg", 150);
//         // memberPhotos.getChildren().addAll(shantanuImg, omImg);

//         Label teamName = new Label("STATIC SQUAD");
//         teamName.setStyle("-fx-Text-fill : WHITE ; -fx-font-size : 30px ; -fx-font-weight : BOLD");

//         HBox memberNames = new HBox(70);
//         memberNames.setAlignment(Pos.CENTER);
//         Text ishwar = new Text("Ishwar Jadhav");
//         Text aditi = new Text("Aditi Rasker");
//         ishwar.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));
//         aditi.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));
//         ishwar.setFill(Color.web("#EFBF04"));
//         aditi.setFill(Color.web("#EFBF04"));
//         Text srushti = new Text("Srushti Pawar");
//         srushti.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));
//         srushti.setFill(Color.web("#EFBF04"));


//         Text avdoot = new Text("Avdoot Tekawade");
//         avdoot.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));
//         avdoot.setFill(Color.web("#EFBF04"));

//         memberNames.getChildren().addAll(ishwar,aditi,srushti,avdoot);

//         content.getChildren().addAll(
//                 backBtnBox,
//                 title,
//                 projectDesc,
//                 classLabel, classBox,
//                 sirLabel, sirBox,
//                 mentorLabel, mentors, mentorDesc,
//                 teamLeadLabel, teamLeaderDesc,
//                 teamLabel,teamName, memberPhotos, memberNames
//         );

//         ScrollPane scrollPane = new ScrollPane(content);
//         scrollPane.setFitToWidth(true);
//         scrollPane.setStyle(
//             "-fx-background: BLACK; " +
//             "-fx-background-color: BLACK" // fixes outer & inner white bg
//         );
//         scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
//         scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);

//         root.setCenter(scrollPane);

//         // Scene scene = new Scene(root, 1100, 800);
//         // primaryStage.setTitle("About Us - BizzSutra");
//         // primaryStage.setScene(scene);
//         // primaryStage.show();

//         return root;
//     }

//     private Label createTitle(String text, int size) {
//         Label label = new Label(text);
//         label.setFont(Font.font("Segoe UI", FontWeight.BOLD, size));
//         label.setTextFill(Color.web("#EFBF04"));
//         label.setAlignment(Pos.CENTER);
//         label.setTextAlignment(TextAlignment.CENTER);
//         label.setMaxWidth(Double.MAX_VALUE);
//         return label;
//     }

//     private Label createParagraph(String text) {
//         Label label = new Label(text);
//         label.setFont(Font.font("Segoe UI", 17));
//         label.setWrapText(true);
//         label.setTextFill(Color.web("#EFBF04"));
//         label.setTextAlignment(TextAlignment.CENTER);
//         label.setMaxWidth(900);
//         return label;
//     }

//     private Label createBoldCenterText(String text, int size) {
//         Label label = new Label(text);
//         label.setFont(Font.font("Segoe UI", FontWeight.BOLD, size));
//         label.setTextFill(Color.web("#EFBF04"));
//         label.setTextAlignment(TextAlignment.CENTER);
//         label.setAlignment(Pos.CENTER);
//         label.setMaxWidth(Double.MAX_VALUE);
//         return label;
//     }

//     private ImageView createCircularImageView(String imagePath, double size) {
//         ImageView iv = new ImageView(new Image(imagePath));
//         iv.setFitWidth(size);
//         iv.setFitHeight(size);
//         Circle clip = new Circle(size / 2, size / 2, size / 2);
//         iv.setClip(clip);
//         iv.setStyle("-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 15, 0.4, 0, 4);");
//         return iv;
//     }
// }