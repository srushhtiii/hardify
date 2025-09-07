package com.hardify.View.UserSide;

import javafx.animation.*;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;

public class FeedBackPage {

    // Professional Black, Gray, Red Color Palette (matching previous pages)
    private static final String PRIMARY_BLACK = "#0D0D0D";
    private static final String SECONDARY_BLACK = "#1A1A1A";
    private static final String MEDIUM_GRAY = "#404040";
    private static final String ACCENT_RED = "#DC2626";
    private static final String BRIGHT_RED = "#EF4444";
    private static final String DARK_RED = "#B91C1C";
    private static final String TEXT_WHITE = "#FFFFFF";
    private static final String TEXT_LIGHT_GRAY = "#D1D5DB";
    private static final String TEXT_MEDIUM_GRAY = "#9CA3AF";
    private static final String BORDER_GRAY = "#374151";
    private static final String CARD_BACKGROUND = "#1F1F1F";
    private static final String INPUT_BACKGROUND = "#2A2A2A";

    Stage fbStage;
    Scene fbScene;

    public Stage getFbStage() {
        return fbStage;
    }

    public void setFbStage(Stage fbStage) {
        this.fbStage = fbStage;
    }

    public Scene getFbScene() {
        return fbScene;
    }

    public void setFbScene(Scene fbScene) {
        this.fbScene = fbScene;
    }

    public VBox createFeedBackPage(Runnable rn) {
        VBox root = new VBox();
        root.setStyle(
            "-fx-background-color: linear-gradient(to bottom, " + PRIMARY_BLACK + " 0%, " + 
            SECONDARY_BLACK + " 50%, " + PRIMARY_BLACK + " 100%);"
        );

        // Enhanced Header Section with dark theme
        VBox headerSection = createEnhancedHeader(rn);
        
        // Enhanced Feedback Form Section with dark theme
        VBox feedbackFormSection = createEnhancedFeedbackForm();

        root.getChildren().addAll(headerSection, feedbackFormSection);

        // Simple page fade-in animation
        FadeTransition fadeIn = new FadeTransition(Duration.millis(800), root);
        fadeIn.setFromValue(0.0);
        fadeIn.setToValue(1.0);
        fadeIn.play();

        return root;
    }

    private VBox createEnhancedHeader(Runnable rn) {
        VBox headerSection = new VBox(25);
        headerSection.setPadding(new Insets(40, 50, 30, 50));
        headerSection.setAlignment(Pos.TOP_CENTER);

        // Enhanced Back Button Row with dark theme
        HBox backRow = new HBox();
        backRow.setAlignment(Pos.CENTER_LEFT);

        Button back = createEnhancedButton("← BACK", ACCENT_RED);
        back.setOnAction(e -> rn.run());

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        // Enhanced Feedback Status Badge with green theme
        Label statusBadge = new Label("💬 Share Your Voice");
        statusBadge.setStyle(
            "-fx-background-color: #10B981;" +
            "-fx-text-fill: " + TEXT_WHITE + ";" +
            "-fx-padding: 8 16 8 16;" +
            "-fx-background-radius: 15;" +
            "-fx-font-size: 12px;" +
            "-fx-font-weight: bold;" +
            "-fx-font-family: 'Segoe UI', 'Arial';" +
            "-fx-effect: dropshadow(gaussian, rgba(16,185,129,0.3), 5, 0, 0, 2);"
        );

        backRow.getChildren().addAll(back, spacer, statusBadge);

        // Enhanced Title Section with dark theme
        VBox titleSection = new VBox(15);
        titleSection.setAlignment(Pos.CENTER);

        // Enhanced Feedback Icon with red glow
        Text feedbackIcon = new Text("📝");
        feedbackIcon.setStyle(
            "-fx-font-size: 48px;" +
            "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 8, 0.3, 0, 0);"
        );

        // Simple icon hover animation (removed pulse)
        ScaleTransition iconScale = new ScaleTransition(Duration.millis(200), feedbackIcon);
        feedbackIcon.setOnMouseEntered(e -> {
            iconScale.setToX(1.1);
            iconScale.setToY(1.1);
            iconScale.play();
        });
        feedbackIcon.setOnMouseExited(e -> {
            iconScale.setToX(1.0);
            iconScale.setToY(1.0);
            iconScale.play();
        });

        // Enhanced Title with white text
        Text feedback = new Text("Send Feedback");
        feedback.setStyle(
            "-fx-font-family: 'Segoe UI', 'Arial';" +
            "-fx-font-weight: bold;" +
            "-fx-font-size: 42px;" +
            "-fx-fill: " + TEXT_WHITE + ";" +
            "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 8, 0.5, 3, 3);"
        );

        // Enhanced Description with light gray text
        Text feedDesc = new Text("Your experience matters — report any issues or drop your suggestions here.");
        feedDesc.setStyle(
            "-fx-font-family: 'Segoe UI', 'Arial';" +
            "-fx-font-size: 18px;" +
            "-fx-fill: " + TEXT_LIGHT_GRAY + ";" +
            "-fx-text-alignment: center;"
        );
        feedDesc.setWrappingWidth(600);

        // Enhanced underline with red gradient
        Region underline = new Region();
        underline.setPrefHeight(4);
        underline.setPrefWidth(200);
        underline.setStyle(
            "-fx-background-color: linear-gradient(to right, " + ACCENT_RED + ", " + BRIGHT_RED + ");" +
            "-fx-background-radius: 2;"
        );

        // Simple underline animation
        ScaleTransition underlineScale = new ScaleTransition(Duration.millis(800), underline);
        underlineScale.setFromX(0.0);
        underlineScale.setToX(1.0);
        underlineScale.setDelay(Duration.millis(300));
        underlineScale.play();

        titleSection.getChildren().addAll(feedbackIcon, feedback, underline, feedDesc);
        headerSection.getChildren().addAll(backRow, titleSection);

        return headerSection;
    }

    private VBox createEnhancedFeedbackForm() {
        VBox feedbackFormSection = new VBox(30);
        feedbackFormSection.setPadding(new Insets(20, 50, 50, 50));
        feedbackFormSection.setAlignment(Pos.CENTER);

        // Enhanced Feedback Form Container with dark theme
        VBox formContainer = new VBox(25);
        formContainer.setStyle(
            "-fx-background-color: " + CARD_BACKGROUND + ";" +
            "-fx-border-color: " + BORDER_GRAY + ";" +
            "-fx-border-width: 1;" +
            "-fx-background-radius: 25;" +
            "-fx-border-radius: 25;" +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.6), 25, 0, 0, 10);"
        );
        formContainer.setPadding(new Insets(40));
        formContainer.setAlignment(Pos.CENTER);
        formContainer.setMaxWidth(600);

        // Enhanced Form Header with white text
        VBox formHeader = new VBox(10);
        formHeader.setAlignment(Pos.CENTER);

        Text formTitle = new Text("We Value Your Feedback");
        formTitle.setStyle(
            "-fx-font-family: 'Segoe UI', 'Arial';" +
            "-fx-font-weight: bold;" +
            "-fx-font-size: 24px;" +
            "-fx-fill: " + TEXT_WHITE + ";"
        );

        Text formSubtitle = new Text("Help us improve your experience");
        formSubtitle.setStyle(
            "-fx-font-family: 'Segoe UI', 'Arial';" +
            "-fx-font-size: 14px;" +
            "-fx-fill: " + TEXT_LIGHT_GRAY + ";"
        );

        formHeader.getChildren().addAll(formTitle, formSubtitle);

        // Enhanced Feedback Categories with red theme
        HBox categorySection = new HBox(15);
        categorySection.setAlignment(Pos.CENTER);

        Button bugReport = createCategoryButton("🐛 Bug Report", ACCENT_RED);
        Button suggestion = createCategoryButton("💡 Suggestion", BRIGHT_RED);
        Button compliment = createCategoryButton("👍 Compliment", "#10B981");

        categorySection.getChildren().addAll(bugReport, suggestion, compliment);

        // Enhanced Feedback Input Section with dark theme
        VBox inputSection = new VBox(15);
        inputSection.setAlignment(Pos.CENTER);

        // Enhanced TextField with dark theme (preserving original functionality)
        TextField ftf = createEnhancedTextField();
        ftf.setPromptText("💭 Enter your feedback here...");
        ftf.setPrefWidth(500);

        // Enhanced TextArea with dark theme
        TextArea feedbackArea = createEnhancedTextArea();
        feedbackArea.setPromptText("Share more details about your experience...");
        feedbackArea.setPrefRowCount(4);
        feedbackArea.setPrefWidth(500);

        inputSection.getChildren().addAll(ftf, feedbackArea);

        // Enhanced Send Button Section with red theme (preserving original functionality)
        HBox buttonSection = new HBox(15);
        buttonSection.setAlignment(Pos.CENTER);

        Button bt = createEnhancedSendButton("🚀 SEND FEEDBACK");
        // Preserving original button functionality - no action handler added

        Button draftBtn = createEnhancedButton("💾 Save Draft", MEDIUM_GRAY);

        buttonSection.getChildren().addAll(draftBtn, bt);

        // Enhanced Rating Section with dark theme
        VBox ratingSection = createRatingSection();

        formContainer.getChildren().addAll(
            formHeader,
            categorySection,
            inputSection,
            ratingSection,
            buttonSection
        );

        // Simple form animation
        ScaleTransition formScale = new ScaleTransition(Duration.millis(600), formContainer);
        formScale.setFromX(0.95);
        formScale.setFromY(0.95);
        formScale.setToX(1.0);
        formScale.setToY(1.0);
        formScale.setDelay(Duration.millis(400));
        formScale.play();

        feedbackFormSection.getChildren().add(formContainer);
        return feedbackFormSection;
    }

    private VBox createRatingSection() {
        VBox ratingSection = new VBox(10);
        ratingSection.setAlignment(Pos.CENTER);

        Text ratingLabel = new Text("Rate Your Experience");
        ratingLabel.setStyle(
            "-fx-font-family: 'Segoe UI', 'Arial';" +
            "-fx-font-size: 16px;" +
            "-fx-fill: " + TEXT_WHITE + ";" +
            "-fx-font-weight: bold;"
        );

        HBox starsBox = new HBox(8);
        starsBox.setAlignment(Pos.CENTER);

        for (int i = 1; i <= 5; i++) {
            Button star = new Button("⭐");
            star.setStyle(
                "-fx-background-color: transparent;" +
                "-fx-border-color: transparent;" +
                "-fx-font-size: 24px;" +
                "-fx-cursor: hand;"
            );


            ScaleTransition starScale = new ScaleTransition(Duration.millis(150), star);

            star.setOnMouseEntered(e -> {
                star.setStyle(
                    "-fx-background-color: " + ACCENT_RED + ";" +
                    "-fx-border-color: transparent;" +
                    "-fx-background-radius: 20;" +
                    "-fx-font-size: 28px;" +
                    "-fx-cursor: hand;" +
                    "-fx-effect: dropshadow(gaussian, " + DARK_RED + ", 8, 0.3, 0, 2);"
                );
                starScale.setToX(1.1);
                starScale.setToY(1.1);
                starScale.play();
            });

            star.setOnMouseExited(e -> {
                star.setStyle(
                    "-fx-background-color: transparent;" +
                    "-fx-border-color: transparent;" +
                    "-fx-font-size: 24px;" +
                    "-fx-cursor: hand;"
                );
                starScale.setToX(1.0);
                starScale.setToY(1.0);
                starScale.play();
            });

            starsBox.getChildren().add(star);
        }

        ratingSection.getChildren().addAll(ratingLabel, starsBox);
        return ratingSection;
    }

    private TextField createEnhancedTextField() {
        TextField textField = new TextField();
        textField.setStyle(
            "-fx-background-color: " + INPUT_BACKGROUND + ";" +
            "-fx-border-color: " + BORDER_GRAY + ";" +
            "-fx-border-width: 2;" +
            "-fx-border-radius: 15;" +
            "-fx-background-radius: 15;" +
            "-fx-padding: 15 20 15 20;" +
            "-fx-font-size: 16px;" +
            "-fx-text-fill: " + TEXT_WHITE + ";" +
            "-fx-prompt-text-fill: " + TEXT_MEDIUM_GRAY + ";" +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 8, 0, 0, 3);"
        );

        ScaleTransition fieldScale = new ScaleTransition(Duration.millis(150), textField);

        textField.setOnMouseEntered(e -> {
            textField.setStyle(
                "-fx-background-color: " + MEDIUM_GRAY + ";" +
                "-fx-border-color: " + ACCENT_RED + ";" +
                "-fx-border-width: 2;" +
                "-fx-border-radius: 15;" +
                "-fx-background-radius: 15;" +
                "-fx-padding: 15 20 15 20;" +
                "-fx-font-size: 16px;" +
                "-fx-text-fill: " + TEXT_WHITE + ";" +
                "-fx-prompt-text-fill: " + TEXT_LIGHT_GRAY + ";" +
                "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 12, 0.3, 0, 3);"
            );
            fieldScale.setToX(1.02);
            fieldScale.setToY(1.02);
            fieldScale.play();
        });

        textField.setOnMouseExited(e -> {
            if (!textField.isFocused()) {
                textField.setStyle(
                    "-fx-background-color: " + INPUT_BACKGROUND + ";" +
                    "-fx-border-color: " + BORDER_GRAY + ";" +
                    "-fx-border-width: 2;" +
                    "-fx-border-radius: 15;" +
                    "-fx-background-radius: 15;" +
                    "-fx-padding: 15 20 15 20;" +
                    "-fx-font-size: 16px;" +
                    "-fx-text-fill: " + TEXT_WHITE + ";" +
                    "-fx-prompt-text-fill: " + TEXT_MEDIUM_GRAY + ";" +
                    "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 8, 0, 0, 3);"
                );
                fieldScale.setToX(1.0);
                fieldScale.setToY(1.0);
                fieldScale.play();
            }
        });

        return textField;
    }

    private TextArea createEnhancedTextArea() {
        TextArea feedbackArea = new TextArea();
        feedbackArea.setStyle(
            "-fx-background-color: " + INPUT_BACKGROUND + ";" +
            "-fx-border-color: " + BORDER_GRAY + ";" +
            "-fx-border-width: 2;" +
            "-fx-border-radius: 15;" +
            "-fx-background-radius: 15;" +
            "-fx-padding: 15;" +
            "-fx-font-size: 14px;" +
            "-fx-text-fill: " + TEXT_WHITE + ";" +
            "-fx-prompt-text-fill: " + TEXT_MEDIUM_GRAY + ";" +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 8, 0, 0, 3);"
        );

        ScaleTransition areaScale = new ScaleTransition(Duration.millis(150), feedbackArea);

        feedbackArea.setOnMouseEntered(e -> {
            feedbackArea.setStyle(
                "-fx-background-color: " + MEDIUM_GRAY + ";" +
                "-fx-border-color: " + ACCENT_RED + ";" +
                "-fx-border-width: 2;" +
                "-fx-border-radius: 15;" +
                "-fx-background-radius: 15;" +
                "-fx-padding: 15;" +
                "-fx-font-size: 14px;" +
                "-fx-text-fill: " + TEXT_WHITE + ";" +
                "-fx-prompt-text-fill: " + TEXT_LIGHT_GRAY + ";" +
                "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 12, 0.3, 0, 3);"
            );
            areaScale.setToX(1.01);
            areaScale.setToY(1.01);
            areaScale.play();
        });

        feedbackArea.setOnMouseExited(e -> {
            if (!feedbackArea.isFocused()) {
                feedbackArea.setStyle(
                    "-fx-background-color: " + INPUT_BACKGROUND + ";" +
                    "-fx-border-color: " + BORDER_GRAY + ";" +
                    "-fx-border-width: 2;" +
                    "-fx-border-radius: 15;" +
                    "-fx-background-radius: 15;" +
                    "-fx-padding: 15;" +
                    "-fx-font-size: 14px;" +
                    "-fx-text-fill: " + TEXT_WHITE + ";" +
                    "-fx-prompt-text-fill: " + TEXT_MEDIUM_GRAY + ";" +
                    "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 8, 0, 0, 3);"
                );
                areaScale.setToX(1.0);
                areaScale.setToY(1.0);
                areaScale.play();
            }
        });

        return feedbackArea;
    }

    private Button createCategoryButton(String text, String color) {
        Button button = new Button(text);
        button.setStyle(
            "-fx-background-color: " + color + ";" +
            "-fx-text-fill: " + TEXT_WHITE + ";" +
            "-fx-font-weight: bold;" +
            "-fx-font-size: 12px;" +
            "-fx-font-family: 'Segoe UI', 'Arial';" +
            "-fx-padding: 10 16 10 16;" +
            "-fx-background-radius: 20;" +
            "-fx-border-radius: 20;" +
            "-fx-cursor: hand;" +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 6, 0, 0, 2);"
        );

        ScaleTransition buttonScale = new ScaleTransition(Duration.millis(150), button);

        button.setOnMouseEntered(e -> {
            button.setStyle(
                "-fx-background-color: " + BRIGHT_RED + ";" +
                "-fx-text-fill: " + TEXT_WHITE + ";" +
                "-fx-font-weight: bold;" +
                "-fx-font-size: 12px;" +
                "-fx-font-family: 'Segoe UI', 'Arial';" +
                "-fx-padding: 10 16 10 16;" +
                "-fx-background-radius: 20;" +
                "-fx-border-radius: 20;" +
                "-fx-cursor: hand;" +
                "-fx-effect: dropshadow(gaussian, " + DARK_RED + ", 10, 0.4, 0, 4);"
            );
            buttonScale.setToX(1.05);
            buttonScale.setToY(1.05);
            buttonScale.play();
        });

        button.setOnMouseExited(e -> {
            button.setStyle(
                "-fx-background-color: " + color + ";" +
                "-fx-text-fill: " + TEXT_WHITE + ";" +
                "-fx-font-weight: bold;" +
                "-fx-font-size: 12px;" +
                "-fx-font-family: 'Segoe UI', 'Arial';" +
                "-fx-padding: 10 16 10 16;" +
                "-fx-background-radius: 20;" +
                "-fx-border-radius: 20;" +
                "-fx-cursor: hand;" +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 6, 0, 0, 2);"
            );
            buttonScale.setToX(1.0);
            buttonScale.setToY(1.0);
            buttonScale.play();
        });

        return button;
    }

    private Button createEnhancedSendButton(String text) {
        Button button = new Button(text);
        button.setStyle(
            "-fx-background-color: linear-gradient(to right, " + ACCENT_RED + ", " + BRIGHT_RED + ");" +
            "-fx-text-fill: " + TEXT_WHITE + ";" +
            "-fx-font-weight: bold;" +
            "-fx-font-size: 16px;" +
            "-fx-font-family: 'Segoe UI', 'Arial';" +
            "-fx-padding: 15 35 15 35;" +
            "-fx-background-radius: 25;" +
            "-fx-border-radius: 25;" +
            "-fx-cursor: hand;" +
            "-fx-effect: dropshadow(gaussian, " + DARK_RED + ", 15, 0.4, 0, 6);"
        );

        ScaleTransition buttonScale = new ScaleTransition(Duration.millis(150), button);
        TranslateTransition buttonFloat = new TranslateTransition(Duration.millis(150), button);

        button.setOnMouseEntered(e -> {
            button.setStyle(
                "-fx-background-color: linear-gradient(to right, " + BRIGHT_RED + ", " + ACCENT_RED + ");" +
                "-fx-text-fill: " + TEXT_WHITE + ";" +
                "-fx-font-weight: bold;" +
                "-fx-font-size: 16px;" +
                "-fx-font-family: 'Segoe UI', 'Arial';" +
                "-fx-padding: 15 35 15 35;" +
                "-fx-background-radius: 25;" +
                "-fx-border-radius: 25;" +
                "-fx-cursor: hand;" +
                "-fx-effect: dropshadow(gaussian, " + DARK_RED + ", 20, 0.6, 0, 8);"
            );
            buttonScale.setToX(1.05);
            buttonScale.setToY(1.05);
            buttonFloat.setToY(-2);
            buttonScale.play();
            buttonFloat.play();
        });

        button.setOnMouseExited(e -> {
            button.setStyle(
                "-fx-background-color: linear-gradient(to right, " + ACCENT_RED + ", " + BRIGHT_RED + ");" +
                "-fx-text-fill: " + TEXT_WHITE + ";" +
                "-fx-font-weight: bold;" +
                "-fx-font-size: 16px;" +
                "-fx-font-family: 'Segoe UI', 'Arial';" +
                "-fx-padding: 15 35 15 35;" +
                "-fx-background-radius: 25;" +
                "-fx-border-radius: 25;" +
                "-fx-cursor: hand;" +
                "-fx-effect: dropshadow(gaussian, " + DARK_RED + ", 15, 0.4, 0, 6);"
            );
            buttonScale.setToX(1.0);
            buttonScale.setToY(1.0);
            buttonFloat.setToY(0);
            buttonScale.play();
            buttonFloat.play();
        });

        return button;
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

        ScaleTransition buttonScale = new ScaleTransition(Duration.millis(150), button);
        TranslateTransition buttonFloat = new TranslateTransition(Duration.millis(150), button);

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
            buttonScale.setToX(1.05);
            buttonScale.setToY(1.05);
            buttonFloat.setToY(-2);
            buttonScale.play();
            buttonFloat.play();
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
            buttonScale.setToX(1.0);
            buttonScale.setToY(1.0);
            buttonFloat.setToY(0);
            buttonScale.play();
            buttonFloat.play();
        });

        return button;
    }
}



// package com.hardify.View.UserSide;

// import javafx.animation.*;
// import javafx.geometry.Insets;
// import javafx.geometry.Pos;
// import javafx.scene.Scene;
// import javafx.scene.control.Button;
// import javafx.scene.control.Label;
// import javafx.scene.control.TextArea;
// import javafx.scene.control.TextField;
// import javafx.scene.layout.HBox;
// import javafx.scene.layout.Priority;
// import javafx.scene.layout.Region;
// import javafx.scene.layout.VBox;
// import javafx.scene.text.Text;
// import javafx.stage.Stage;
// import javafx.util.Duration;

// public class FeedBackPage {
//     Stage fbStage;
//     Scene fbScene;
        
//     public Stage getFbStage() {
//         return fbStage;
//     }

//     public void setFbStage(Stage fbStage) {
//         this.fbStage = fbStage;
//     }

//     public Scene getFbScene() {
//         return fbScene;
//     }

//     public void setFbScene(Scene fbScene) {
//         this.fbScene = fbScene;
//     }

//     public VBox createFeedBackPage(Runnable rn) {
//         VBox root = new VBox();
//         root.setStyle(
//             "-fx-background-color: linear-gradient(to bottom, #0f0f0f 0%, #1a1a1a 50%, #0f0f0f 100%);"
//         );

//         // Enhanced Header Section
//         VBox headerSection = createEnhancedHeader(rn);
        
//         // Enhanced Feedback Form Section
//         VBox feedbackFormSection = createEnhancedFeedbackForm();

//         root.getChildren().addAll(headerSection, feedbackFormSection);
        
//         // Add page fade-in animation
//         FadeTransition fadeIn = new FadeTransition(Duration.millis(1000), root);
//         fadeIn.setFromValue(0.0);
//         fadeIn.setToValue(1.0);
//         fadeIn.play();

//         return root;
//     }

//     private VBox createEnhancedHeader(Runnable rn) {
//         VBox headerSection = new VBox(25);
//         headerSection.setPadding(new Insets(40, 50, 30, 50));
//         headerSection.setAlignment(Pos.TOP_CENTER);

//         // Enhanced Back Button Row
//         HBox backRow = new HBox();
//         backRow.setAlignment(Pos.CENTER_LEFT);

//         Button back = createEnhancedButton("← BACK", "#667eea");
//         back.setOnAction(e -> rn.run());

//         Region spacer = new Region();
//         HBox.setHgrow(spacer, Priority.ALWAYS);

//         // Feedback Status Badge
//         Label statusBadge = new Label("💬 Share Your Voice");
//         statusBadge.setStyle(
//             "-fx-background-color: #2ed573;" +
//             "-fx-text-fill: white;" +
//             "-fx-padding: 8 16 8 16;" +
//             "-fx-background-radius: 15;" +
//             "-fx-font-size: 12px;" +
//             "-fx-font-weight: bold;"
//         );

//         backRow.getChildren().addAll(back, spacer, statusBadge);

//         // Enhanced Title Section
//         VBox titleSection = new VBox(15);
//         titleSection.setAlignment(Pos.CENTER);

//         // Feedback Icon
//         Text feedbackIcon = new Text("📝");
//         feedbackIcon.setStyle("-fx-font-size: 48px;");

//         // Add pulse animation to icon
//         ScaleTransition iconPulse = new ScaleTransition(Duration.millis(2000), feedbackIcon);
//         iconPulse.setFromX(1.0);
//         iconPulse.setFromY(1.0);
//         iconPulse.setToX(1.1);
//         iconPulse.setToY(1.1);
//         iconPulse.setAutoReverse(true);
//         iconPulse.setCycleCount(Timeline.INDEFINITE);
//         iconPulse.play();

//         // Enhanced Title
//         Text feedback = new Text("Send Feedback");
//         feedback.setStyle(
//             "-fx-font-family: 'Arial Black';" +
//             "-fx-font-size: 42px;" +
//             "-fx-fill: white;" +
//             "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.8), 8, 0, 3, 3);"
//         );

//         // Enhanced Description
//         Text feedDesc = new Text("Your experience matters — report any issues or drop your suggestions here.");
//         feedDesc.setStyle(
//             "-fx-font-family: 'Arial';" +
//             "-fx-font-size: 18px;" +
//             "-fx-fill: #bdc3c7;" +
//             "-fx-text-alignment: center;"
//         );
//         feedDesc.setWrappingWidth(600);

//         // Animated underline
//         Region underline = new Region();
//         underline.setPrefHeight(4);
//         underline.setPrefWidth(200);
//         underline.setStyle(
//             "-fx-background-color: linear-gradient(to right, #667eea, #764ba2);" +
//             "-fx-background-radius: 2;"
//         );

//         // Animate underline
//         ScaleTransition underlineScale = new ScaleTransition(Duration.millis(1200), underline);
//         underlineScale.setFromX(0.0);
//         underlineScale.setToX(1.0);
//         underlineScale.setDelay(Duration.millis(500));
//         underlineScale.play();

//         titleSection.getChildren().addAll(feedbackIcon, feedback, underline, feedDesc);

//         headerSection.getChildren().addAll(backRow, titleSection);
//         return headerSection;
//     }

//     private VBox createEnhancedFeedbackForm() {
//         VBox feedbackFormSection = new VBox(30);
//         feedbackFormSection.setPadding(new Insets(20, 50, 50, 50));
//         feedbackFormSection.setAlignment(Pos.CENTER);

//         // Enhanced Feedback Form Container
//         VBox formContainer = new VBox(25);
//         formContainer.setStyle(
//             "-fx-background-color: white;" +
//             "-fx-background-radius: 25;" +
//             "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 25, 0, 0, 10);"
//         );
//         formContainer.setPadding(new Insets(40));
//         formContainer.setAlignment(Pos.CENTER);
//         formContainer.setMaxWidth(600);

//         // Form Header
//         VBox formHeader = new VBox(10);
//         formHeader.setAlignment(Pos.CENTER);

//         Text formTitle = new Text("We Value Your Feedback");
//         formTitle.setStyle(
//             "-fx-font-family: 'Arial Black';" +
//             "-fx-font-size: 24px;" +
//             "-fx-fill: #2c3e50;"
//         );

//         Text formSubtitle = new Text("Help us improve your experience");
//         formSubtitle.setStyle(
//             "-fx-font-family: 'Arial';" +
//             "-fx-font-size: 14px;" +
//             "-fx-fill: #7f8c8d;"
//         );

//         formHeader.getChildren().addAll(formTitle, formSubtitle);

//         // Enhanced Feedback Categories
//         HBox categorySection = new HBox(15);
//         categorySection.setAlignment(Pos.CENTER);

//         Button bugReport = createCategoryButton("🐛 Bug Report", "#e74c3c");
//         Button suggestion = createCategoryButton("💡 Suggestion", "#f39c12");
//         Button compliment = createCategoryButton("👍 Compliment", "#2ed573");

//         categorySection.getChildren().addAll(bugReport, suggestion, compliment);

//         // Enhanced Feedback Input Section
//         VBox inputSection = new VBox(15);
//         inputSection.setAlignment(Pos.CENTER);

//         // Enhanced TextField (preserving original functionality)
//         TextField ftf = createEnhancedTextField();
//         ftf.setPromptText("💭 Enter your feedback here...");
//         ftf.setPrefWidth(500); // Enhanced from original 200px

//         // Additional feedback area for longer messages
//         TextArea feedbackArea = new TextArea();
//         feedbackArea.setPromptText("Share more details about your experience...");
//         feedbackArea.setPrefRowCount(4);
//         feedbackArea.setPrefWidth(500);
//         feedbackArea.setStyle(
//             "-fx-background-color: #f8f9fa;" +
//             "-fx-border-color: #e9ecef;" +
//             "-fx-border-width: 2;" +
//             "-fx-border-radius: 15;" +
//             "-fx-background-radius: 15;" +
//             "-fx-padding: 15;" +
//             "-fx-font-size: 14px;" +
//             "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.05), 8, 0, 0, 3);"
//         );

//         feedbackArea.setOnMouseEntered(e -> {
//             feedbackArea.setStyle(
//                 "-fx-background-color: white;" +
//                 "-fx-border-color: #667eea;" +
//                 "-fx-border-width: 2;" +
//                 "-fx-border-radius: 15;" +
//                 "-fx-background-radius: 15;" +
//                 "-fx-padding: 15;" +
//                 "-fx-font-size: 14px;" +
//                 "-fx-effect: dropshadow(gaussian, rgba(102,126,234,0.2), 12, 0, 0, 3);"
//             );
//         });

//         feedbackArea.setOnMouseExited(e -> {
//             if (!feedbackArea.isFocused()) {
//                 feedbackArea.setStyle(
//                     "-fx-background-color: #f8f9fa;" +
//                     "-fx-border-color: #e9ecef;" +
//                     "-fx-border-width: 2;" +
//                     "-fx-border-radius: 15;" +
//                     "-fx-background-radius: 15;" +
//                     "-fx-padding: 15;" +
//                     "-fx-font-size: 14px;" +
//                     "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.05), 8, 0, 0, 3);"
//                 );
//             }
//         });

//         inputSection.getChildren().addAll(ftf, feedbackArea);

//         // Enhanced Send Button Section (preserving original functionality)
//         HBox buttonSection = new HBox(15);
//         buttonSection.setAlignment(Pos.CENTER);

//         Button bt = createEnhancedSendButton("🚀 SEND FEEDBACK");
//         // Preserving original button functionality - no action handler added

//         Button draftBtn = createEnhancedButton("💾 Save Draft", "#95a5a6");

//         buttonSection.getChildren().addAll(draftBtn, bt);

//         // Rating Section
//         VBox ratingSection = createRatingSection();

//         formContainer.getChildren().addAll(
//             formHeader, 
//             categorySection, 
//             inputSection, 
//             ratingSection,
//             buttonSection
//         );

//         // Add form animation
//         ScaleTransition formScale = new ScaleTransition(Duration.millis(800), formContainer);
//         formScale.setFromX(0.9);
//         formScale.setFromY(0.9);
//         formScale.setToX(1.0);
//         formScale.setToY(1.0);
//         formScale.setDelay(Duration.millis(600));
//         formScale.play();

//         feedbackFormSection.getChildren().add(formContainer);
//         return feedbackFormSection;
//     }

//     private VBox createRatingSection() {
//         VBox ratingSection = new VBox(10);
//         ratingSection.setAlignment(Pos.CENTER);

//         Text ratingLabel = new Text("Rate Your Experience");
//         ratingLabel.setStyle(
//             "-fx-font-family: 'Arial';" +
//             "-fx-font-size: 16px;" +
//             "-fx-fill: #2c3e50;" +
//             "-fx-font-weight: bold;"
//         );

//         HBox starsBox = new HBox(8);
//         starsBox.setAlignment(Pos.CENTER);

//         for (int i = 1; i <= 5; i++) {
//             Button star = new Button("⭐");
//             star.setStyle(
//                 "-fx-background-color: transparent;" +
//                 "-fx-border-color: transparent;" +
//                 "-fx-font-size: 24px;" +
//                 "-fx-cursor: hand;"
//             );

//             final int rating = i;
//             star.setOnMouseEntered(e -> {
//                 star.setStyle(
//                     "-fx-background-color: rgba(255,193,7,0.2);" +
//                     "-fx-border-color: transparent;" +
//                     "-fx-background-radius: 20;" +
//                     "-fx-font-size: 28px;" +
//                     "-fx-cursor: hand;"
//                 );
//             });

//             star.setOnMouseExited(e -> {
//                 star.setStyle(
//                     "-fx-background-color: transparent;" +
//                     "-fx-border-color: transparent;" +
//                     "-fx-font-size: 24px;" +
//                     "-fx-cursor: hand;"
//                 );
//             });

//             starsBox.getChildren().add(star);
//         }

//         ratingSection.getChildren().addAll(ratingLabel, starsBox);
//         return ratingSection;
//     }

//     private TextField createEnhancedTextField() {
//         TextField textField = new TextField();
//         textField.setStyle(
//             "-fx-background-color: #f8f9fa;" +
//             "-fx-border-color: #e9ecef;" +
//             "-fx-border-width: 2;" +
//             "-fx-border-radius: 15;" +
//             "-fx-background-radius: 15;" +
//             "-fx-padding: 15 20 15 20;" +
//             "-fx-font-size: 16px;" +
//             "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.05), 8, 0, 0, 3);"
//         );

//         textField.setOnMouseEntered(e -> {
//             textField.setStyle(
//                 "-fx-background-color: white;" +
//                 "-fx-border-color: #667eea;" +
//                 "-fx-border-width: 2;" +
//                 "-fx-border-radius: 15;" +
//                 "-fx-background-radius: 15;" +
//                 "-fx-padding: 15 20 15 20;" +
//                 "-fx-font-size: 16px;" +
//                 "-fx-effect: dropshadow(gaussian, rgba(102,126,234,0.2), 12, 0, 0, 3);"
//             );
//         });

//         textField.setOnMouseExited(e -> {
//             if (!textField.isFocused()) {
//                 textField.setStyle(
//                     "-fx-background-color: #f8f9fa;" +
//                     "-fx-border-color: #e9ecef;" +
//                     "-fx-border-width: 2;" +
//                     "-fx-border-radius: 15;" +
//                     "-fx-background-radius: 15;" +
//                     "-fx-padding: 15 20 15 20;" +
//                     "-fx-font-size: 16px;" +
//                     "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.05), 8, 0, 0, 3);"
//                 );
//             }
//         });

//         return textField;
//     }

//     private Button createCategoryButton(String text, String color) {
//         Button button = new Button(text);
//         button.setStyle(
//             "-fx-background-color: " + color + ";" +
//             "-fx-text-fill: white;" +
//             "-fx-font-weight: bold;" +
//             "-fx-font-size: 12px;" +
//             "-fx-padding: 10 16 10 16;" +
//             "-fx-background-radius: 20;" +
//             "-fx-border-radius: 20;" +
//             "-fx-cursor: hand;" +
//             "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 6, 0, 0, 2);"
//         );

//         ScaleTransition buttonScale = new ScaleTransition(Duration.millis(100), button);
        
//         button.setOnMouseEntered(e -> {
//             button.setStyle(
//                 "-fx-background-color: derive(" + color + ", 20%);" +
//                 "-fx-text-fill: white;" +
//                 "-fx-font-weight: bold;" +
//                 "-fx-font-size: 12px;" +
//                 "-fx-padding: 10 16 10 16;" +
//                 "-fx-background-radius: 20;" +
//                 "-fx-border-radius: 20;" +
//                 "-fx-cursor: hand;" +
//                 "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 10, 0, 0, 4);"
//             );
//             buttonScale.setToX(1.05);
//             buttonScale.setToY(1.05);
//             buttonScale.play();
//         });

//         button.setOnMouseExited(e -> {
//             button.setStyle(
//                 "-fx-background-color: " + color + ";" +
//                 "-fx-text-fill: white;" +
//                 "-fx-font-weight: bold;" +
//                 "-fx-font-size: 12px;" +
//                 "-fx-padding: 10 16 10 16;" +
//                 "-fx-background-radius: 20;" +
//                 "-fx-border-radius: 20;" +
//                 "-fx-cursor: hand;" +
//                 "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 6, 0, 0, 2);"
//             );
//             buttonScale.setToX(1.0);
//             buttonScale.setToY(1.0);
//             buttonScale.play();
//         });

//         return button;
//     }

//     private Button createEnhancedSendButton(String text) {
//         Button button = new Button(text);
//         button.setStyle(
//             "-fx-background-color: linear-gradient(to right, #667eea, #764ba2);" +
//             "-fx-text-fill: white;" +
//             "-fx-font-weight: bold;" +
//             "-fx-font-size: 16px;" +
//             "-fx-padding: 15 35 15 35;" +
//             "-fx-background-radius: 25;" +
//             "-fx-border-radius: 25;" +
//             "-fx-cursor: hand;" +
//             "-fx-effect: dropshadow(gaussian, rgba(102,126,234,0.4), 15, 0, 0, 6);"
//         );

//         ScaleTransition buttonScale = new ScaleTransition(Duration.millis(100), button);
        
//         button.setOnMouseEntered(e -> {
//             button.setStyle(
//                 "-fx-background-color: linear-gradient(to right, #5a67d8, #6b73c1);" +
//                 "-fx-text-fill: white;" +
//                 "-fx-font-weight: bold;" +
//                 "-fx-font-size: 16px;" +
//                 "-fx-padding: 15 35 15 35;" +
//                 "-fx-background-radius: 25;" +
//                 "-fx-border-radius: 25;" +
//                 "-fx-cursor: hand;" +
//                 "-fx-effect: dropshadow(gaussian, rgba(102,126,234,0.6), 20, 0, 0, 8);"
//             );
//             buttonScale.setToX(1.05);
//             buttonScale.setToY(1.05);
//             buttonScale.play();
//         });

//         button.setOnMouseExited(e -> {
//             button.setStyle(
//                 "-fx-background-color: linear-gradient(to right, #667eea, #764ba2);" +
//                 "-fx-text-fill: white;" +
//                 "-fx-font-weight: bold;" +
//                 "-fx-font-size: 16px;" +
//                 "-fx-padding: 15 35 15 35;" +
//                 "-fx-background-radius: 25;" +
//                 "-fx-border-radius: 25;" +
//                 "-fx-cursor: hand;" +
//                 "-fx-effect: dropshadow(gaussian, rgba(102,126,234,0.4), 15, 0, 0, 6);"
//             );
//             buttonScale.setToX(1.0);
//             buttonScale.setToY(1.0);
//             buttonScale.play();
//         });

//         return button;
//     }

//     private Button createEnhancedButton(String text, String color) {
//         Button button = new Button(text);
//         button.setStyle(
//             "-fx-background-color: " + color + ";" +
//             "-fx-text-fill: white;" +
//             "-fx-font-weight: bold;" +
//             "-fx-font-size: 14px;" +
//             "-fx-padding: 12 25 12 25;" +
//             "-fx-background-radius: 25;" +
//             "-fx-border-radius: 25;" +
//             "-fx-cursor: hand;" +
//             "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 8, 0, 0, 3);"
//         );

//         ScaleTransition buttonScale = new ScaleTransition(Duration.millis(100), button);
        
//         button.setOnMouseEntered(e -> {
//             button.setStyle(
//                 "-fx-background-color: derive(" + color + ", 20%);" +
//                 "-fx-text-fill: white;" +
//                 "-fx-font-weight: bold;" +
//                 "-fx-font-size: 14px;" +
//                 "-fx-padding: 12 25 12 25;" +
//                 "-fx-background-radius: 25;" +
//                 "-fx-border-radius: 25;" +
//                 "-fx-cursor: hand;" +
//                 "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 12, 0, 0, 4);"
//             );
//             buttonScale.setToX(1.05);
//             buttonScale.setToY(1.05);
//             buttonScale.play();
//         });

//         button.setOnMouseExited(e -> {
//             button.setStyle(
//                 "-fx-background-color: " + color + ";" +
//                 "-fx-text-fill: white;" +
//                 "-fx-font-weight: bold;" +
//                 "-fx-font-size: 14px;" +
//                 "-fx-padding: 12 25 12 25;" +
//                 "-fx-background-radius: 25;" +
//                 "-fx-border-radius: 25;" +
//                 "-fx-cursor: hand;" +
//                 "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 8, 0, 0, 3);"
//             );
//             buttonScale.setToX(1.0);
//             buttonScale.setToY(1.0);
//             buttonScale.play();
//         });

//         return button;
//     }
// }
