package com.hardify.View;

import com.hardify.Model.SignUpModel;
import com.hardify.controller.Database;
import com.hardify.controller.UserAuthentication;
import javafx.animation.*;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;

public class SignUpPage {

    // Professional Black, Gray, Red Color Palette
    private static final String PRIMARY_BLACK = "#0D0D0D";
    private static final String SECONDARY_BLACK = "#1A1A1A";
    private static final String DARK_GRAY = "#2D2D2D";
    private static final String MEDIUM_GRAY = "#404040";
    private static final String LIGHT_GRAY = "#6B6B6B";
    private static final String ACCENT_RED = "#DC2626";
    private static final String BRIGHT_RED = "#EF4444";
    private static final String DARK_RED = "#B91C1C";
    private static final String TEXT_WHITE = "#FFFFFF";
    private static final String TEXT_LIGHT_GRAY = "#D1D5DB";
    private static final String TEXT_MEDIUM_GRAY = "#9CA3AF";
    private static final String BORDER_GRAY = "#374151";
    private static final String CARD_BACKGROUND = "#1F1F1F";
    private static final String INPUT_BACKGROUND = "#2A2A2A";

    SignUpModel sp = new SignUpModel();
    Scene signScene, loginScene;
    Stage signStage;
    HBox mainHb = new HBox(20);
    HBox dynamicBox = new HBox(); // will hold user or vendor form
    Text errText = new Text();

    public Scene getSignScene() {
        return signScene;
    }

    public void setSignScene(Scene signScene) {
        this.signScene = signScene;
    }

    public Stage getSignStage() {
        return signStage;
    }

    public void setSignStage(Stage signStage) {
        this.signStage = signStage;
    }

    public HBox createSignUp() {
        VBox topBox = new VBox(10);
        topBox.setAlignment(Pos.CENTER);

        // Enhanced Role Selection with black/gray/red theme
        ComboBox<String> roleBox = createEnhancedComboBox();
        roleBox.setButtonCell(new ListCell<>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                } else {
                    setText(item);
                    setTextFill(Color.WHITE); // 👈 Set default selected text to white
                }
            }
        });

        roleBox.getItems().addAll("User", "Vendor");
        roleBox.setValue("User");
        roleBox.setMaxWidth(200);

        HBox roleContainer = new HBox(roleBox);
        roleContainer.setAlignment(Pos.TOP_RIGHT);
        roleContainer.setPadding(new Insets(20, 30, 0, 0));

        // Initial load with enhanced animation
        dynamicBox.getChildren().setAll(displayUser());

        // Add comprehensive entrance animation
        FadeTransition initialFade = new FadeTransition(Duration.millis(1000), dynamicBox);
        initialFade.setFromValue(0.0);
        initialFade.setToValue(1.0);

        ScaleTransition initialScale = new ScaleTransition(Duration.millis(1000), dynamicBox);
        initialScale.setFromX(0.9);
        initialScale.setFromY(0.9);
        initialScale.setToX(1.0);
        initialScale.setToY(1.0);

        ParallelTransition initialAnimation = new ParallelTransition(initialFade, initialScale);
        initialAnimation.play();

        roleBox.setOnAction(e -> {
            String selected = roleBox.getValue();

            // Enhanced fade out with scale
            FadeTransition fadeOut = new FadeTransition(Duration.millis(250), dynamicBox);
            fadeOut.setFromValue(1.0);
            fadeOut.setToValue(0.0);

            ScaleTransition scaleOut = new ScaleTransition(Duration.millis(250), dynamicBox);
            scaleOut.setFromX(1.0);
            scaleOut.setFromY(1.0);
            scaleOut.setToX(0.95);
            scaleOut.setToY(0.95);

            ParallelTransition exitAnimation = new ParallelTransition(fadeOut, scaleOut);

            exitAnimation.setOnFinished(event -> {
                // Switch content
                if (selected.equals("User")) {
                    dynamicBox.getChildren().setAll(displayUser());
                } else {
                    dynamicBox.getChildren().setAll(displayVendor());
                }

                // Enhanced fade in with scale and slide
                FadeTransition fadeIn = new FadeTransition(Duration.millis(400), dynamicBox);
                fadeIn.setFromValue(0.0);
                fadeIn.setToValue(1.0);

                ScaleTransition scaleIn = new ScaleTransition(Duration.millis(400), dynamicBox);
                scaleIn.setFromX(0.95);
                scaleIn.setFromY(0.95);
                scaleIn.setToX(1.0);
                scaleIn.setToY(1.0);

                TranslateTransition slideIn = new TranslateTransition(Duration.millis(400), dynamicBox);
                slideIn.setFromX(30);
                slideIn.setToX(0);

                ParallelTransition enterAnimation = new ParallelTransition(fadeIn, scaleIn, slideIn);
                enterAnimation.play();
            });
            exitAnimation.play();
        });

        VBox vb = new VBox(20, roleContainer, dynamicBox);
        vb.setAlignment(Pos.CENTER);

        mainHb.getChildren().setAll(vb);
        mainHb.setStyle(
                "-fx-background-color: linear-gradient(to bottom, " + PRIMARY_BLACK + " 0%, " +
                        SECONDARY_BLACK + " 50%, " + PRIMARY_BLACK + " 100%);");
        mainHb.setAlignment(Pos.CENTER);

        // Add ScrollPane for overflow handling
        ScrollPane scrollPane = new ScrollPane(mainHb);
        scrollPane.setFitToWidth(true);
        scrollPane.setFitToHeight(true);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scrollPane.setStyle(
                "-fx-background: " + PRIMARY_BLACK + ";" +
                        "-fx-background-color: " + PRIMARY_BLACK + ";");

        return mainHb;
    }

    private ComboBox<String> createEnhancedComboBox() {
        ComboBox<String> comboBox = new ComboBox<>();
        comboBox.setStyle(
                "-fx-background-color: " + CARD_BACKGROUND + ";" +
                        "-fx-border-color: " + BORDER_GRAY + ";" +
                        "-fx-border-width: 2;" +
                        "-fx-border-radius: 8;" +
                        "-fx-background-radius: 8;" +
                        "-fx-padding: 12 20 12 20;" +
                        "-fx-font-size: 14px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: " + TEXT_WHITE + ";" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 8, 0, 0, 3);");

        // Enhanced hover animations
        ScaleTransition comboScale = new ScaleTransition(Duration.millis(150), comboBox);

        comboBox.setOnMouseEntered(e -> {
            comboBox.setStyle(
                    "-fx-background-color: " + MEDIUM_GRAY + ";" +
                            "-fx-border-color: " + ACCENT_RED + ";" +
                            "-fx-border-width: 2;" +
                            "-fx-border-radius: 8;" +
                            "-fx-background-radius: 8;" +
                            "-fx-padding: 12 20 12 20;" +
                            "-fx-font-size: 14px;" +
                            "-fx-font-weight: bold;" +
                            "-fx-text-fill: " + TEXT_WHITE + ";" +
                            "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 12, 0.3, 0, 3);");
            comboScale.setToX(1.02);
            comboScale.setToY(1.02);
            comboScale.play();
        });

        comboBox.setOnMouseExited(e -> {
            comboBox.setStyle(
                    "-fx-background-color: " + CARD_BACKGROUND + ";" +
                            "-fx-border-color: " + BORDER_GRAY + ";" +
                            "-fx-border-width: 2;" +
                            "-fx-border-radius: 8;" +
                            "-fx-background-radius: 8;" +
                            "-fx-padding: 12 20 12 20;" +
                            "-fx-font-size: 14px;" +
                            "-fx-font-weight: bold;" +
                            "-fx-text-fill: " + TEXT_WHITE + ";" +
                            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 8, 0, 0, 3);");
            comboScale.setToX(1.0);
            comboScale.setToY(1.0);
            comboScale.play();
        });

        return comboBox;
    }

    private HBox displayUser() {
        // Enhanced Left Pane with black/gray/red theme
        VBox leftPane = createEnhancedLeftPane("Join Hardify",
                "Create your account to start shopping for hardware tools and materials");

        // Enhanced Right Pane
        VBox rightPane = new VBox(25);
        rightPane.setAlignment(Pos.CENTER);
        rightPane.setPadding(new Insets(50, 40, 50, 40));
        rightPane.setStyle(
                "-fx-background-color: " + CARD_BACKGROUND + ";" +
                        "-fx-background-radius: 0 20 20 0;" +
                        "-fx-border-color: " + BORDER_GRAY + ";" +
                        "-fx-border-width: 1;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.6), 20, 0, -5, 0);");
        rightPane.setMaxHeight(600);
        rightPane.setPrefWidth(450);

        // Enhanced Title with animation
        Text user = new Text("SIGN UP - USER");
        user.setStyle(
                "-fx-fill: " + TEXT_WHITE + ";" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-size: 28px;" +
                        "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 4, 0.3, 1, 1);");

        // Add title entrance animation
        FadeTransition titleFade = new FadeTransition(Duration.millis(800), user);
        titleFade.setFromValue(0.0);
        titleFade.setToValue(1.0);
        titleFade.setDelay(Duration.millis(200));
        titleFade.play();

        // Enhanced Form Fields
        TextField usernameField = createEnhancedTextField("Enter Username", "👤");
        TextField emailField = createEnhancedTextField("Enter Email", "📧");
        PasswordField passwordField = createEnhancedPasswordField("Password", "🔒");

        // Add staggered field animations
        animateFieldEntrance(usernameField, 400);
        animateFieldEntrance(emailField, 600);
        animateFieldEntrance(passwordField, 800);

        // Enhanced Error Text
        errText.setStyle(
                "-fx-fill: " + BRIGHT_RED + ";" +
                        "-fx-font-size: 14px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-effect: dropshadow(gaussian, " + DARK_RED + ", 3, 0.5, 1, 1);");

        // Enhanced Sign Up Button
        Button signupBtn = createEnhancedButton("SIGN UP", ACCENT_RED);
        signupBtn.setPrefWidth(200);

        // Add button entrance animation
        animateButtonEntrance(signupBtn, 1000);

        // Original functionality preserved with enhanced error animations
        signupBtn.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent arg0) {
                sp.setUsername(usernameField.getText());
                sp.setEmail(emailField.getText());
                sp.setPassword(passwordField.getText());

                if (sp.getUsername().isEmpty() || sp.getEmail().isEmpty() || sp.getPassword().isEmpty()) {
                    errText.setFill(Color.web(BRIGHT_RED));
                    errText.setText("Username, Email or Password is Empty");

                    // Enhanced shake animation for error
                    createErrorAnimation(errText);
                    return;
                }

                boolean success = UserAuthentication.signUpWithUsernamePassword(sp.getEmail(), sp.getPassword());
                if (success) {
                    Database.addUser(sp.getUsername(), sp.getEmail());

                    // Success animation before transition
                    createSuccessAnimation(signupBtn, () -> {
                        initializeLogIn();
                        signStage.setScene(loginScene);
                    });
                } else {
                    errText.setFill(Color.web(BRIGHT_RED));
                    errText.setText("Password must contain atleast 6 characters");

                    // Enhanced shake animation for error
                    createErrorAnimation(errText);
                }
            }
        });

        // Already have account section
        HBox loginPrompt = createLoginPrompt();
        animateFieldEntrance(loginPrompt, 1200);

        rightPane.getChildren().addAll(user, usernameField, emailField, passwordField, errText, signupBtn, loginPrompt);

        HBox root = new HBox(0, leftPane, rightPane);
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: transparent;");

        return root;
    }

    private HBox displayVendor() {
        // Enhanced Left Pane
        VBox leftPane = createEnhancedLeftPane("Become a Vendor",
                "Join our marketplace and start selling your hardware products");

        // Enhanced Right Pane
        VBox rightPane = new VBox(20);
        rightPane.setAlignment(Pos.CENTER);
        rightPane.setPadding(new Insets(40, 40, 40, 40));
        rightPane.setStyle(
                "-fx-background-color: " + CARD_BACKGROUND + ";" +
                        "-fx-background-radius: 0 20 20 0;" +
                        "-fx-border-color: " + BORDER_GRAY + ";" +
                        "-fx-border-width: 1;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.6), 20, 0, -5, 0);");
        rightPane.setMaxHeight(650);
        rightPane.setPrefWidth(450);

        // Enhanced Title
        Text vendor = new Text("SIGN UP - VENDOR");
        vendor.setStyle(
                "-fx-fill: " + TEXT_WHITE + ";" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-size: 28px;" +
                        "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 4, 0.3, 1, 1);");

        // Add title entrance animation
        FadeTransition titleFade = new FadeTransition(Duration.millis(800), vendor);
        titleFade.setFromValue(0.0);
        titleFade.setToValue(1.0);
        titleFade.setDelay(Duration.millis(200));
        titleFade.play();

        // Enhanced Form Fields
        TextField usernameField = createEnhancedTextField("Enter Username", "👤");
        TextField emailField = createEnhancedTextField("Enter Email", "📧");
        TextField companyField = createEnhancedTextField("Company Name", "🏢");
        PasswordField passwordField = createEnhancedPasswordField("Password", "🔒");

        // Add staggered field animations
        animateFieldEntrance(usernameField, 400);
        animateFieldEntrance(emailField, 600);
        animateFieldEntrance(companyField, 800);
        animateFieldEntrance(passwordField, 1000);

        // Enhanced Sign Up Button
        Button signupBtn = createEnhancedButton("SIGN UP", ACCENT_RED);
        signupBtn.setPrefWidth(200);

        // Add button entrance animation
        animateButtonEntrance(signupBtn, 1200);

        // Original functionality preserved with enhanced animations
        signupBtn.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent arg0) {
                sp.setUsername(usernameField.getText());
                sp.setEmail(emailField.getText());
                sp.setPassword(passwordField.getText());
                sp.setCompanyName(companyField.getText());

                if (sp.getUsername().isEmpty() || sp.getEmail().isEmpty() || sp.getPassword().isEmpty()
                        || sp.getCompanyName().isEmpty()) {
                    errText.setFill(Color.web(BRIGHT_RED));
                    errText.setText("Username, Email or Password is Empty");

                    // Enhanced shake animation for error
                    createErrorAnimation(errText);
                    return;
                }

                boolean success = UserAuthentication.signUpWithUsernamePassword(sp.getEmail(), sp.getPassword());
                if (success) {
                    Database.addVendor(sp.getUsername(), sp.getEmail(), sp.getCompanyName());

                    // Success animation before transition
                    createSuccessAnimation(signupBtn, () -> {
                        initializeLogIn();
                        signStage.setScene(loginScene);
                    });
                } else {
                    errText.setFill(Color.web(BRIGHT_RED));
                    errText.setText("Password must contain atleast 6 characters");

                    // Enhanced shake animation for error
                    createErrorAnimation(errText);
                }
            }
        });

        // Already have account section
        HBox loginPrompt = createLoginPrompt();
        animateFieldEntrance(loginPrompt, 1400);

        rightPane.getChildren().addAll(vendor, usernameField, emailField, companyField, passwordField, errText,
                signupBtn, loginPrompt);

        HBox root = new HBox(0, leftPane, rightPane);
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: transparent;");

        return root;
    }

    private VBox createEnhancedLeftPane(String title, String subtitle) {
        VBox leftPane = new VBox(30);
        leftPane.setStyle(
                "-fx-background-color: linear-gradient(135deg, " + DARK_GRAY + " 0%, " + SECONDARY_BLACK + " 50%, "
                        + MEDIUM_GRAY + " 100%);" +
                        "-fx-background-radius: 20 0 0 20;" +
                        "-fx-border-color: " + BORDER_GRAY + ";" +
                        "-fx-border-width: 1;");
        leftPane.setAlignment(Pos.CENTER);
        leftPane.setPrefWidth(450);
        leftPane.setPadding(new Insets(50));

        // Enhanced Logo
        ImageView logoImg = new ImageView("Assets\\Images\\Logo.jpg");
        logoImg.setFitHeight(120);
        logoImg.setFitWidth(120);
        logoImg.setPreserveRatio(true);
        logoImg.setStyle(
                "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 20, 0.7, 0, 0);");

        // Enhanced logo animation
        /*
         * RotateTransition logoRotate = new RotateTransition(Duration.millis(15000),
         * logoImg);
         * logoRotate.setByAngle(360);
         * logoRotate.setCycleCount(Timeline.INDEFINITE);
         */

        ScaleTransition logoScale = new ScaleTransition(Duration.millis(3000), logoImg);
        logoScale.setFromX(1.0);
        logoScale.setFromY(1.0);
        logoScale.setToX(1.1);
        logoScale.setToY(1.1);
        logoScale.setCycleCount(Timeline.INDEFINITE);
        logoScale.setAutoReverse(true);

        ParallelTransition logoAnimation = new ParallelTransition(logoScale);
        logoAnimation.play();

        // Enhanced Title
        Text titleText = new Text(title);
        titleText.setStyle(
                "-fx-fill: " + TEXT_WHITE + ";" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-size: 32px;" +
                        "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 5, 0.5, 2, 2);");

        // Enhanced Subtitle
        Text subtitleText = new Text(subtitle);
        subtitleText.setStyle(
                "-fx-fill: " + TEXT_LIGHT_GRAY + ";" +
                        "-fx-font-size: 16px;" +
                        "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-text-alignment: center;");
        subtitleText.setWrappingWidth(350);

        // Decorative elements with red accent
        Region decorativeLine = new Region();
        decorativeLine.setPrefHeight(3);
        decorativeLine.setPrefWidth(100);
        decorativeLine.setStyle(
                "-fx-background-color: linear-gradient(to right, " + ACCENT_RED + ", " + BRIGHT_RED + ");" +
                        "-fx-background-radius: 2;");

        // Animate decorative line
        ScaleTransition lineScale = new ScaleTransition(Duration.millis(1500), decorativeLine);
        lineScale.setFromX(0.0);
        lineScale.setToX(1.0);
        lineScale.setDelay(Duration.millis(500));
        lineScale.play();

        leftPane.getChildren().addAll(logoImg, titleText, decorativeLine, subtitleText);
        return leftPane;
    }

    private TextField createEnhancedTextField(String placeholder, String icon) {
        TextField textField = new TextField();
        textField.setPromptText(icon + "  " + placeholder);
        textField.setMaxWidth(300);
        textField.setStyle(
                "-fx-background-color: " + INPUT_BACKGROUND + ";" +
                        "-fx-border-color: " + BORDER_GRAY + ";" +
                        "-fx-border-width: 2;" +
                        "-fx-border-radius: 10;" +
                        "-fx-background-radius: 10;" +
                        "-fx-padding: 15 20 15 20;" +
                        "-fx-font-size: 14px;" +
                        "-fx-text-fill: " + TEXT_WHITE + ";" +
                        "-fx-prompt-text-fill: " + TEXT_MEDIUM_GRAY + ";" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 5, 0, 0, 2);");

        // Enhanced hover and focus animations
        ScaleTransition fieldScale = new ScaleTransition(Duration.millis(150), textField);

        textField.setOnMouseEntered(e -> {
            if (!textField.isFocused()) {
                textField.setStyle(
                        "-fx-background-color: " + MEDIUM_GRAY + ";" +
                                "-fx-border-color: " + ACCENT_RED + ";" +
                                "-fx-border-width: 2;" +
                                "-fx-border-radius: 10;" +
                                "-fx-background-radius: 10;" +
                                "-fx-padding: 15 20 15 20;" +
                                "-fx-font-size: 14px;" +
                                "-fx-text-fill: " + TEXT_WHITE + ";" +
                                "-fx-prompt-text-fill: " + TEXT_LIGHT_GRAY + ";" +
                                "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 8, 0.3, 0, 3);");
                fieldScale.setToX(1.02);
                fieldScale.setToY(1.02);
                fieldScale.play();
            }
        });

        textField.setOnMouseExited(e -> {
            if (!textField.isFocused()) {
                textField.setStyle(
                        "-fx-background-color: " + INPUT_BACKGROUND + ";" +
                                "-fx-border-color: " + BORDER_GRAY + ";" +
                                "-fx-border-width: 2;" +
                                "-fx-border-radius: 10;" +
                                "-fx-background-radius: 10;" +
                                "-fx-padding: 15 20 15 20;" +
                                "-fx-font-size: 14px;" +
                                "-fx-text-fill: " + TEXT_WHITE + ";" +
                                "-fx-prompt-text-fill: " + TEXT_MEDIUM_GRAY + ";" +
                                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 5, 0, 0, 2);");
                fieldScale.setToX(1.0);
                fieldScale.setToY(1.0);
                fieldScale.play();
            }
        });

        textField.focusedProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal) {
                textField.setStyle(
                        "-fx-background-color: " + MEDIUM_GRAY + ";" +
                                "-fx-border-color: " + BRIGHT_RED + ";" +
                                "-fx-border-width: 2;" +
                                "-fx-border-radius: 10;" +
                                "-fx-background-radius: 10;" +
                                "-fx-padding: 15 20 15 20;" +
                                "-fx-font-size: 14px;" +
                                "-fx-text-fill: " + TEXT_WHITE + ";" +
                                "-fx-prompt-text-fill: " + TEXT_LIGHT_GRAY + ";" +
                                "-fx-effect: dropshadow(gaussian, " + BRIGHT_RED + ", 10, 0.4, 0, 3);");
            } else {
                textField.setStyle(
                        "-fx-background-color: " + INPUT_BACKGROUND + ";" +
                                "-fx-border-color: " + BORDER_GRAY + ";" +
                                "-fx-border-width: 2;" +
                                "-fx-border-radius: 10;" +
                                "-fx-background-radius: 10;" +
                                "-fx-padding: 15 20 15 20;" +
                                "-fx-font-size: 14px;" +
                                "-fx-text-fill: " + TEXT_WHITE + ";" +
                                "-fx-prompt-text-fill: " + TEXT_MEDIUM_GRAY + ";" +
                                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 5, 0, 0, 2);");
            }
        });

        return textField;
    }

    private PasswordField createEnhancedPasswordField(String placeholder, String icon) {
        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText(icon + "  " + placeholder);
        passwordField.setMaxWidth(300);
        passwordField.setStyle(
                "-fx-background-color: " + INPUT_BACKGROUND + ";" +
                        "-fx-border-color: " + BORDER_GRAY + ";" +
                        "-fx-border-width: 2;" +
                        "-fx-border-radius: 10;" +
                        "-fx-background-radius: 10;" +
                        "-fx-padding: 15 20 15 20;" +
                        "-fx-font-size: 14px;" +
                        "-fx-text-fill: " + TEXT_WHITE + ";" +
                        "-fx-prompt-text-fill: " + TEXT_MEDIUM_GRAY + ";" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 5, 0, 0, 2);");

        // Enhanced hover and focus animations
        ScaleTransition fieldScale = new ScaleTransition(Duration.millis(150), passwordField);

        passwordField.setOnMouseEntered(e -> {
            if (!passwordField.isFocused()) {
                passwordField.setStyle(
                        "-fx-background-color: " + MEDIUM_GRAY + ";" +
                                "-fx-border-color: " + ACCENT_RED + ";" +
                                "-fx-border-width: 2;" +
                                "-fx-border-radius: 10;" +
                                "-fx-background-radius: 10;" +
                                "-fx-padding: 15 20 15 20;" +
                                "-fx-font-size: 14px;" +
                                "-fx-text-fill: " + TEXT_WHITE + ";" +
                                "-fx-prompt-text-fill: " + TEXT_LIGHT_GRAY + ";" +
                                "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 8, 0.3, 0, 3);");
                fieldScale.setToX(1.02);
                fieldScale.setToY(1.02);
                fieldScale.play();
            }
        });

        passwordField.setOnMouseExited(e -> {
            if (!passwordField.isFocused()) {
                passwordField.setStyle(
                        "-fx-background-color: " + INPUT_BACKGROUND + ";" +
                                "-fx-border-color: " + BORDER_GRAY + ";" +
                                "-fx-border-width: 2;" +
                                "-fx-border-radius: 10;" +
                                "-fx-background-radius: 10;" +
                                "-fx-padding: 15 20 15 20;" +
                                "-fx-font-size: 14px;" +
                                "-fx-text-fill: " + TEXT_WHITE + ";" +
                                "-fx-prompt-text-fill: " + TEXT_MEDIUM_GRAY + ";" +
                                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 5, 0, 0, 2);");
                fieldScale.setToX(1.0);
                fieldScale.setToY(1.0);
                fieldScale.play();
            }
        });

        passwordField.focusedProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal) {
                passwordField.setStyle(
                        "-fx-background-color: " + MEDIUM_GRAY + ";" +
                                "-fx-border-color: " + BRIGHT_RED + ";" +
                                "-fx-border-width: 2;" +
                                "-fx-border-radius: 10;" +
                                "-fx-background-radius: 10;" +
                                "-fx-padding: 15 20 15 20;" +
                                "-fx-font-size: 14px;" +
                                "-fx-text-fill: " + TEXT_WHITE + ";" +
                                "-fx-prompt-text-fill: " + TEXT_LIGHT_GRAY + ";" +
                                "-fx-effect: dropshadow(gaussian, " + BRIGHT_RED + ", 10, 0.4, 0, 3);");
            } else {
                passwordField.setStyle(
                        "-fx-background-color: " + INPUT_BACKGROUND + ";" +
                                "-fx-border-color: " + BORDER_GRAY + ";" +
                                "-fx-border-width: 2;" +
                                "-fx-border-radius: 10;" +
                                "-fx-background-radius: 10;" +
                                "-fx-padding: 15 20 15 20;" +
                                "-fx-font-size: 14px;" +
                                "-fx-text-fill: " + TEXT_WHITE + ";" +
                                "-fx-prompt-text-fill: " + TEXT_MEDIUM_GRAY + ";" +
                                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 5, 0, 0, 2);");
            }
        });

        return passwordField;
    }

    private Button createEnhancedButton(String text, String color) {
        Button button = new Button(text);
        button.setStyle(
                "-fx-background-color: " + color + ";" +
                        "-fx-text-fill: " + TEXT_WHITE + ";" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-size: 16px;" +
                        "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-padding: 15 30 15 30;" +
                        "-fx-background-radius: 8;" +
                        "-fx-border-radius: 8;" +
                        "-fx-cursor: hand;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.5), 10, 0, 0, 4);");

        // Enhanced button animations
        ScaleTransition buttonScale = new ScaleTransition(Duration.millis(150), button);
        TranslateTransition buttonFloat = new TranslateTransition(Duration.millis(150), button);

        button.setOnMouseEntered(e -> {
            button.setStyle(
                    "-fx-background-color: " + BRIGHT_RED + ";" +
                            "-fx-text-fill: " + TEXT_WHITE + ";" +
                            "-fx-font-weight: bold;" +
                            "-fx-font-size: 16px;" +
                            "-fx-font-family: 'Segoe UI', 'Arial';" +
                            "-fx-padding: 15 30 15 30;" +
                            "-fx-background-radius: 8;" +
                            "-fx-border-radius: 8;" +
                            "-fx-cursor: hand;" +
                            "-fx-effect: dropshadow(gaussian, " + DARK_RED + ", 15, 0.4, 0, 6);");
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
                            "-fx-font-size: 16px;" +
                            "-fx-font-family: 'Segoe UI', 'Arial';" +
                            "-fx-padding: 15 30 15 30;" +
                            "-fx-background-radius: 8;" +
                            "-fx-border-radius: 8;" +
                            "-fx-cursor: hand;" +
                            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.5), 10, 0, 0, 4);");
            buttonScale.setToX(1.0);
            buttonScale.setToY(1.0);
            buttonFloat.setToY(0);
            buttonScale.play();
            buttonFloat.play();
        });

        return button;
    }

    private HBox createLoginPrompt() {
        HBox loginPrompt = new HBox(5);
        loginPrompt.setAlignment(Pos.CENTER);

        Text promptText = new Text("Already have an account? ");
        promptText.setStyle(
                "-fx-fill: " + TEXT_MEDIUM_GRAY + ";" +
                        "-fx-font-size: 14px;" +
                        "-fx-font-family: 'Segoe UI', 'Arial';");

        Text loginLink = new Text("Login here");
        loginLink.setStyle(
                "-fx-fill: " + ACCENT_RED + ";" +
                        "-fx-font-size: 14px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-cursor: hand;");

        // Enhanced link animations
        ScaleTransition linkScale = new ScaleTransition(Duration.millis(150), loginLink);

        loginLink.setOnMouseEntered(e -> {
            loginLink.setStyle(
                    "-fx-fill: " + BRIGHT_RED + ";" +
                            "-fx-font-size: 14px;" +
                            "-fx-font-weight: bold;" +
                            "-fx-font-family: 'Segoe UI', 'Arial';" +
                            "-fx-cursor: hand;" +
                            "-fx-underline: true;" +
                            "-fx-effect: dropshadow(gaussian, " + BRIGHT_RED + ", 5, 0.3, 0, 1);");
            linkScale.setToX(1.1);
            linkScale.setToY(1.1);
            linkScale.play();
        });

        loginLink.setOnMouseExited(e -> {
            loginLink.setStyle(
                    "-fx-fill: " + ACCENT_RED + ";" +
                            "-fx-font-size: 14px;" +
                            "-fx-font-weight: bold;" +
                            "-fx-font-family: 'Segoe UI', 'Arial';" +
                            "-fx-cursor: hand;");
            linkScale.setToX(1.0);
            linkScale.setToY(1.0);
            linkScale.play();
        });

        loginLink.setOnMouseClicked(e -> {
            // Click animation before transition
            ScaleTransition clickScale = new ScaleTransition(Duration.millis(100), loginLink);
            clickScale.setToX(0.9);
            clickScale.setToY(0.9);
            clickScale.setOnFinished(ev -> {
                ScaleTransition returnScale = new ScaleTransition(Duration.millis(100), loginLink);
                returnScale.setToX(1.0);
                returnScale.setToY(1.0);
                returnScale.setOnFinished(event -> {
                    initializeLogIn();
                    signStage.setScene(loginScene);
                });
                returnScale.play();
            });
            clickScale.play();
        });

        loginPrompt.getChildren().addAll(promptText, loginLink);
        return loginPrompt;
    }

    // Animation helper methods
    private void animateFieldEntrance(javafx.scene.Node field, int delay) {
        field.setOpacity(0.0);
        field.setTranslateY(20);

        FadeTransition fade = new FadeTransition(Duration.millis(600), field);
        fade.setFromValue(0.0);
        fade.setToValue(1.0);
        fade.setDelay(Duration.millis(delay));

        TranslateTransition slide = new TranslateTransition(Duration.millis(600), field);
        slide.setFromY(20);
        slide.setToY(0);
        slide.setDelay(Duration.millis(delay));

        ParallelTransition entrance = new ParallelTransition(fade, slide);
        entrance.play();
    }

    private void animateButtonEntrance(Button button, int delay) {
        button.setOpacity(0.0);
        button.setScaleX(0.8);
        button.setScaleY(0.8);

        FadeTransition fade = new FadeTransition(Duration.millis(800), button);
        fade.setFromValue(0.0);
        fade.setToValue(1.0);
        fade.setDelay(Duration.millis(delay));

        ScaleTransition scale = new ScaleTransition(Duration.millis(800), button);
        scale.setFromX(0.8);
        scale.setFromY(0.8);
        scale.setToX(1.0);
        scale.setToY(1.0);
        scale.setDelay(Duration.millis(delay));

        ParallelTransition entrance = new ParallelTransition(fade, scale);
        entrance.play();
    }

    private void createErrorAnimation(Text errorText) {
        // Enhanced shake animation
        TranslateTransition shake = new TranslateTransition(Duration.millis(50), errorText);
        shake.setFromX(0);
        shake.setToX(10);
        shake.setCycleCount(8);
        shake.setAutoReverse(true);

        // Pulse effect
        ScaleTransition pulse = new ScaleTransition(Duration.millis(200), errorText);
        pulse.setFromX(1.0);
        pulse.setFromY(1.0);
        pulse.setToX(1.1);
        pulse.setToY(1.1);
        pulse.setCycleCount(2);
        pulse.setAutoReverse(true);

        ParallelTransition errorAnimation = new ParallelTransition(shake, pulse);
        errorAnimation.play();
    }

    private void createSuccessAnimation(Button button, Runnable onComplete) {
        // Success pulse animation
        ScaleTransition successPulse = new ScaleTransition(Duration.millis(200), button);
        successPulse.setFromX(1.0);
        successPulse.setFromY(1.0);
        successPulse.setToX(1.1);
        successPulse.setToY(1.1);
        successPulse.setCycleCount(2);
        successPulse.setAutoReverse(true);

        successPulse.setOnFinished(e -> {
            // Fade out before transition
            FadeTransition fadeOut = new FadeTransition(Duration.millis(300), button.getParent());
            fadeOut.setFromValue(1.0);
            fadeOut.setToValue(0.0);
            fadeOut.setOnFinished(ev -> onComplete.run());
            fadeOut.play();
        });

        successPulse.play();
    }

    // Original method preserved
    void initializeLogIn() {
        LoginPage lg = new LoginPage();
        lg.setLoginStage(signStage);
        loginScene = new Scene(lg.createLoginPage(), 1500, 800);
        lg.setLoginScene(loginScene);
    }
}

// package com.hardify.View;

// import com.hardify.Model.SignUpModel;
// import com.hardify.controller.Database;
// import com.hardify.controller.UserAuthentication;
// import javafx.animation.*;
// import javafx.event.ActionEvent;
// import javafx.event.EventHandler;
// import javafx.geometry.Insets;
// import javafx.geometry.Pos;
// import javafx.scene.Scene;
// import javafx.scene.control.*;
// import javafx.scene.image.ImageView;
// import javafx.scene.layout.*;
// import javafx.scene.paint.Color;
// import javafx.scene.text.Font;
// import javafx.scene.text.FontWeight;
// import javafx.scene.text.Text;
// import javafx.stage.Stage;
// import javafx.util.Duration;

// public class SignUpPage {
// SignUpModel sp = new SignUpModel();
// Scene signScene, loginScene;
// Stage signStage;
// HBox mainHb = new HBox(20);
// HBox dynamicBox = new HBox(); // will hold user or vendor form
// Text errText = new Text();

// public Scene getSignScene() {
// return signScene;
// }

// public void setSignScene(Scene signScene) {
// this.signScene = signScene;
// }

// public Stage getSignStage() {
// return signStage;
// }

// public void setSignStage(Stage signStage) {
// this.signStage = signStage;
// }

// public HBox createSignUp() {
// VBox topBox = new VBox(10);
// topBox.setAlignment(Pos.CENTER);

// // Enhanced Role Selection
// ComboBox<String> roleBox = createEnhancedComboBox();
// roleBox.getItems().addAll("User", "Vendor");
// roleBox.setValue("User");
// roleBox.setMaxWidth(200);

// HBox roleContainer = new HBox(roleBox);
// roleContainer.setAlignment(Pos.TOP_RIGHT);
// roleContainer.setPadding(new Insets(20, 30, 0, 0));

// // Initial load with animation
// dynamicBox.getChildren().setAll(displayUser());

// // Add fade-in animation for initial content
// FadeTransition initialFade = new FadeTransition(Duration.millis(800),
// dynamicBox);
// initialFade.setFromValue(0.0);
// initialFade.setToValue(1.0);
// initialFade.play();

// roleBox.setOnAction(e -> {
// String selected = roleBox.getValue();

// // Fade out current content
// FadeTransition fadeOut = new FadeTransition(Duration.millis(200),
// dynamicBox);
// fadeOut.setFromValue(1.0);
// fadeOut.setToValue(0.0);
// fadeOut.setOnFinished(event -> {
// // Switch content
// if (selected.equals("User")) {
// dynamicBox.getChildren().setAll(displayUser());
// } else {
// dynamicBox.getChildren().setAll(displayVendor());
// }

// // Fade in new content
// FadeTransition fadeIn = new FadeTransition(Duration.millis(300), dynamicBox);
// fadeIn.setFromValue(0.0);
// fadeIn.setToValue(1.0);
// fadeIn.play();
// });
// fadeOut.play();
// });

// VBox vb = new VBox(20, roleContainer, dynamicBox);
// vb.setAlignment(Pos.CENTER);

// mainHb.getChildren().setAll(vb);
// mainHb.setStyle(
// "-fx-background-color: linear-gradient(to bottom, #0f0f0f 0%, #1a1a1a 50%,
// #0f0f0f 100%);"
// );
// mainHb.setAlignment(Pos.CENTER);

// return mainHb;
// }

// private ComboBox<String> createEnhancedComboBox() {
// ComboBox<String> comboBox = new ComboBox<>();
// comboBox.setStyle(
// "-fx-background-color: white;" +
// "-fx-border-color: #ddd;" +
// "-fx-border-width: 2;" +
// "-fx-border-radius: 25;" +
// "-fx-background-radius: 25;" +
// "-fx-padding: 10 20 10 20;" +
// "-fx-font-size: 14px;" +
// "-fx-font-weight: bold;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 8, 0, 0, 3);"
// );

// comboBox.setOnMouseEntered(e -> {
// comboBox.setStyle(
// "-fx-background-color: white;" +
// "-fx-border-color: #ff4757;" +
// "-fx-border-width: 2;" +
// "-fx-border-radius: 25;" +
// "-fx-background-radius: 25;" +
// "-fx-padding: 10 20 10 20;" +
// "-fx-font-size: 14px;" +
// "-fx-font-weight: bold;" +
// "-fx-effect: dropshadow(gaussian, rgba(255,71,87,0.3), 12, 0, 0, 3);"
// );
// });

// comboBox.setOnMouseExited(e -> {
// comboBox.setStyle(
// "-fx-background-color: white;" +
// "-fx-border-color: #ddd;" +
// "-fx-border-width: 2;" +
// "-fx-border-radius: 25;" +
// "-fx-background-radius: 25;" +
// "-fx-padding: 10 20 10 20;" +
// "-fx-font-size: 14px;" +
// "-fx-font-weight: bold;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 8, 0, 0, 3);"
// );
// });

// return comboBox;
// }

// private HBox displayUser() {
// // Enhanced Left Pane
// VBox leftPane = createEnhancedLeftPane("Join Hardify", "Create your account
// to start shopping for hardware tools and materials");

// // Enhanced Right Pane
// VBox rightPane = new VBox(25);
// rightPane.setAlignment(Pos.CENTER);
// rightPane.setPadding(new Insets(50, 40, 50, 40));
// rightPane.setStyle(
// "-fx-background-color: white;" +
// "-fx-background-radius: 20 0 0 20;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 20, 0, -5, 0);"
// );
// rightPane.setMaxHeight(600);
// rightPane.setPrefWidth(450);

// // Enhanced Title
// Text user = new Text("SIGN UP - USER");
// user.setStyle(
// "-fx-fill: #2c3e50;" +
// "-fx-font-weight: bold;" +
// "-fx-font-size: 28px;" +
// "-fx-font-family: 'Arial Black';"
// );

// // Enhanced Form Fields
// TextField usernameField = createEnhancedTextField("Enter Username", "👤");
// TextField emailField = createEnhancedTextField("Enter Email", "📧");
// PasswordField passwordField = createEnhancedPasswordField("Password", "🔒");

// // Enhanced Error Text
// errText.setStyle(
// "-fx-fill: #e74c3c;" +
// "-fx-font-size: 14px;" +
// "-fx-font-weight: bold;"
// );

// // Enhanced Sign Up Button
// Button signupBtn = createEnhancedButton("SIGN UP", "#e74c3c");
// signupBtn.setPrefWidth(200);

// // Original functionality preserved
// signupBtn.setOnAction(new EventHandler<ActionEvent>() {
// @Override
// public void handle(ActionEvent arg0) {
// sp.setUsername(usernameField.getText());
// sp.setEmail(emailField.getText());
// sp.setPassword(passwordField.getText());

// if (sp.getUsername().isEmpty() || sp.getEmail().isEmpty() ||
// sp.getPassword().isEmpty()) {
// errText.setFill(Color.RED);
// errText.setText("Username, Email or Password is Empty");

// // Add shake animation for error
// TranslateTransition shake = new TranslateTransition(Duration.millis(50),
// errText);
// shake.setFromX(0);
// shake.setToX(10);
// shake.setCycleCount(6);
// shake.setAutoReverse(true);
// shake.play();
// return;
// }

// boolean success =
// UserAuthentication.signUpWithUsernamePassword(sp.getEmail(),
// sp.getPassword());
// if (success) {
// Database.addUser(sp.getUsername(), sp.getEmail());
// initializeLogIn();
// signStage.setScene(loginScene);
// } else {
// errText.setFill(Color.RED);
// errText.setText("Password must contain atleast 6 characters");

// // Add shake animation for error
// TranslateTransition shake = new TranslateTransition(Duration.millis(50),
// errText);
// shake.setFromX(0);
// shake.setToX(10);
// shake.setCycleCount(6);
// shake.setAutoReverse(true);
// shake.play();
// }
// }
// });

// // Already have account section
// HBox loginPrompt = createLoginPrompt();

// rightPane.getChildren().addAll(user, usernameField, emailField,
// passwordField, errText, signupBtn, loginPrompt);

// HBox root = new HBox(0, leftPane, rightPane);
// root.setAlignment(Pos.CENTER);
// root.setStyle("-fx-background-color: transparent;");

// return root;
// }

// private HBox displayVendor() {
// // Enhanced Left Pane
// VBox leftPane = createEnhancedLeftPane("Become a Vendor", "Join our
// marketplace and start selling your hardware products");

// // Enhanced Right Pane
// VBox rightPane = new VBox(20);
// rightPane.setAlignment(Pos.CENTER);
// rightPane.setPadding(new Insets(40, 40, 40, 40));
// rightPane.setStyle(
// "-fx-background-color: white;" +
// "-fx-background-radius: 20 0 0 20;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 20, 0, -5, 0);"
// );
// rightPane.setMaxHeight(650);
// rightPane.setPrefWidth(450);

// // Enhanced Title
// Text vendor = new Text("SIGN UP - VENDOR");
// vendor.setStyle(
// "-fx-fill: #2c3e50;" +
// "-fx-font-weight: bold;" +
// "-fx-font-size: 28px;" +
// "-fx-font-family: 'Arial Black';"
// );

// // Enhanced Form Fields
// TextField usernameField = createEnhancedTextField("Enter Username", "👤");
// TextField emailField = createEnhancedTextField("Enter Email", "📧");
// TextField companyField = createEnhancedTextField("Company Name", "🏢");
// PasswordField passwordField = createEnhancedPasswordField("Password", "🔒");

// // Enhanced Sign Up Button
// Button signupBtn = createEnhancedButton("SIGN UP", "#D32F2F");
// signupBtn.setPrefWidth(200);

// // Original functionality preserved
// signupBtn.setOnAction(new EventHandler<ActionEvent>() {
// @Override
// public void handle(ActionEvent arg0) {
// sp.setUsername(usernameField.getText());
// sp.setEmail(emailField.getText());
// sp.setPassword(passwordField.getText());
// sp.setCompanyName(companyField.getText());

// if (sp.getUsername().isEmpty() || sp.getEmail().isEmpty() ||
// sp.getPassword().isEmpty()
// || sp.getCompanyName().isEmpty()) {
// errText.setFill(Color.RED);
// errText.setText("Username, Email or Password is Empty");

// // Add shake animation for error
// TranslateTransition shake = new TranslateTransition(Duration.millis(50),
// errText);
// shake.setFromX(0);
// shake.setToX(10);
// shake.setCycleCount(6);
// shake.setAutoReverse(true);
// shake.play();
// return;
// }

// boolean success =
// UserAuthentication.signUpWithUsernamePassword(sp.getEmail(),
// sp.getPassword());
// if (success) {
// Database.addVendor(sp.getUsername(), sp.getEmail(), sp.getCompanyName());
// initializeLogIn();
// signStage.setScene(loginScene);
// } else {
// errText.setFill(Color.RED);
// errText.setText("Password must contain atleast 6 characters");

// // Add shake animation for error
// TranslateTransition shake = new TranslateTransition(Duration.millis(50),
// errText);
// shake.setFromX(0);
// shake.setToX(10);
// shake.setCycleCount(6);
// shake.setAutoReverse(true);
// shake.play();
// }
// }
// });

// // Already have account section
// HBox loginPrompt = createLoginPrompt();

// rightPane.getChildren().addAll(vendor, usernameField, emailField,
// companyField, passwordField, errText, signupBtn, loginPrompt);

// HBox root = new HBox(0, leftPane, rightPane);
// root.setAlignment(Pos.CENTER);
// root.setStyle("-fx-background-color: transparent;");

// return root;
// }

// private VBox createEnhancedLeftPane(String title, String subtitle) {
// VBox leftPane = new VBox(30);
// leftPane.setStyle(
// "-fx-background-color: linear-gradient(135deg, #667eea 0%, #764ba2 100%);" +
// "-fx-background-radius: 0 20 20 0;"
// );
// leftPane.setAlignment(Pos.CENTER);
// leftPane.setPrefWidth(450);
// leftPane.setPadding(new Insets(50));

// // Enhanced Logo
// ImageView logoImg = new ImageView("Assets\\Images\\Logo.jpg");
// logoImg.setFitHeight(120);
// logoImg.setFitWidth(120);
// logoImg.setPreserveRatio(true);
// logoImg.setStyle(
// "-fx-effect: dropshadow(gaussian, rgba(255,255,255,0.3), 20, 0.7, 0, 0);"
// );

// // Add subtle rotation animation to logo
// // RotateTransition logoRotate = new RotateTransition(Duration.millis(10000),
// logoImg);
// // logoRotate.setByAngle(360);
// // logoRotate.setCycleCount(Timeline.INDEFINITE);
// // logoRotate.play();

// // Enhanced Title
// Text titleText = new Text(title);
// titleText.setStyle(
// "-fx-fill: white;" +
// "-fx-font-weight: bold;" +
// "-fx-font-size: 32px;" +
// "-fx-font-family: 'Arial Black';" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 5, 0, 2, 2);"
// );

// // Enhanced Subtitle
// Text subtitleText = new Text(subtitle);
// subtitleText.setStyle(
// "-fx-fill: #f1f2f6;" +
// "-fx-font-size: 16px;" +
// "-fx-font-family: 'Arial';" +
// "-fx-text-alignment: center;"
// );
// subtitleText.setWrappingWidth(350);

// // Decorative elements
// Region decorativeLine = new Region();
// decorativeLine.setPrefHeight(3);
// decorativeLine.setPrefWidth(100);
// decorativeLine.setStyle(
// "-fx-background-color: rgba(255,255,255,0.5);" +
// "-fx-background-radius: 2;"
// );

// leftPane.getChildren().addAll(logoImg, titleText, decorativeLine,
// subtitleText);

// return leftPane;
// }

// private TextField createEnhancedTextField(String placeholder, String icon) {
// TextField textField = new TextField();
// textField.setPromptText(icon + " " + placeholder);
// textField.setMaxWidth(300);
// textField.setStyle(
// "-fx-background-color: #f8f9fa;" +
// "-fx-border-color: #e9ecef;" +
// "-fx-border-width: 2;" +
// "-fx-border-radius: 10;" +
// "-fx-background-radius: 10;" +
// "-fx-padding: 15 20 15 20;" +
// "-fx-font-size: 14px;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.05), 5, 0, 0, 2);"
// );

// textField.setOnMouseEntered(e -> {
// textField.setStyle(
// "-fx-background-color: white;" +
// "-fx-border-color: #667eea;" +
// "-fx-border-width: 2;" +
// "-fx-border-radius: 10;" +
// "-fx-background-radius: 10;" +
// "-fx-padding: 15 20 15 20;" +
// "-fx-font-size: 14px;" +
// "-fx-effect: dropshadow(gaussian, rgba(102,126,234,0.2), 8, 0, 0, 3);"
// );
// });

// textField.setOnMouseExited(e -> {
// if (!textField.isFocused()) {
// textField.setStyle(
// "-fx-background-color: #f8f9fa;" +
// "-fx-border-color: #e9ecef;" +
// "-fx-border-width: 2;" +
// "-fx-border-radius: 10;" +
// "-fx-background-radius: 10;" +
// "-fx-padding: 15 20 15 20;" +
// "-fx-font-size: 14px;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.05), 5, 0, 0, 2);"
// );
// }
// });

// textField.setOnMouseClicked(e -> {
// textField.setStyle(
// "-fx-background-color: white;" +
// "-fx-border-color: #667eea;" +
// "-fx-border-width: 2;" +
// "-fx-border-radius: 10;" +
// "-fx-background-radius: 10;" +
// "-fx-padding: 15 20 15 20;" +
// "-fx-font-size: 14px;" +
// "-fx-effect: dropshadow(gaussian, rgba(102,126,234,0.2), 8, 0, 0, 3);"
// );
// });

// return textField;
// }

// private PasswordField createEnhancedPasswordField(String placeholder, String
// icon) {
// PasswordField passwordField = new PasswordField();
// passwordField.setPromptText(icon + " " + placeholder);
// passwordField.setMaxWidth(300);
// passwordField.setStyle(
// "-fx-background-color: #f8f9fa;" +
// "-fx-border-color: #e9ecef;" +
// "-fx-border-width: 2;" +
// "-fx-border-radius: 10;" +
// "-fx-background-radius: 10;" +
// "-fx-padding: 15 20 15 20;" +
// "-fx-font-size: 14px;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.05), 5, 0, 0, 2);"
// );

// passwordField.setOnMouseEntered(e -> {
// passwordField.setStyle(
// "-fx-background-color: white;" +
// "-fx-border-color: #667eea;" +
// "-fx-border-width: 2;" +
// "-fx-border-radius: 10;" +
// "-fx-background-radius: 10;" +
// "-fx-padding: 15 20 15 20;" +
// "-fx-font-size: 14px;" +
// "-fx-effect: dropshadow(gaussian, rgba(102,126,234,0.2), 8, 0, 0, 3);"
// );
// });

// passwordField.setOnMouseExited(e -> {
// if (!passwordField.isFocused()) {
// passwordField.setStyle(
// "-fx-background-color: #f8f9fa;" +
// "-fx-border-color: #e9ecef;" +
// "-fx-border-width: 2;" +
// "-fx-border-radius: 10;" +
// "-fx-background-radius: 10;" +
// "-fx-padding: 15 20 15 20;" +
// "-fx-font-size: 14px;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.05), 5, 0, 0, 2);"
// );
// }
// });

// passwordField.setOnMouseClicked(e -> {
// passwordField.setStyle(
// "-fx-background-color: white;" +
// "-fx-border-color: #667eea;" +
// "-fx-border-width: 2;" +
// "-fx-border-radius: 10;" +
// "-fx-background-radius: 10;" +
// "-fx-padding: 15 20 15 20;" +
// "-fx-font-size: 14px;" +
// "-fx-effect: dropshadow(gaussian, rgba(102,126,234,0.2), 8, 0, 0, 3);"
// );
// });

// return passwordField;
// }

// private Button createEnhancedButton(String text, String color) {
// Button button = new Button(text);
// button.setStyle(
// "-fx-background-color: " + color + ";" +
// "-fx-text-fill: white;" +
// "-fx-font-weight: bold;" +
// "-fx-font-size: 16px;" +
// "-fx-padding: 15 30 15 30;" +
// "-fx-background-radius: 25;" +
// "-fx-border-radius: 25;" +
// "-fx-cursor: hand;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 10, 0, 0, 4);"
// );

// ScaleTransition buttonScale = new ScaleTransition(Duration.millis(100),
// button);

// button.setOnMouseEntered(e -> {
// button.setStyle(
// "-fx-background-color: derive(" + color + ", 20%);" +
// "-fx-text-fill: white;" +
// "-fx-font-weight: bold;" +
// "-fx-font-size: 16px;" +
// "-fx-padding: 15 30 15 30;" +
// "-fx-background-radius: 25;" +
// "-fx-border-radius: 25;" +
// "-fx-cursor: hand;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 15, 0, 0, 6);"
// );
// buttonScale.setToX(1.05);
// buttonScale.setToY(1.05);
// buttonScale.play();
// });

// button.setOnMouseExited(e -> {
// button.setStyle(
// "-fx-background-color: " + color + ";" +
// "-fx-text-fill: white;" +
// "-fx-font-weight: bold;" +
// "-fx-font-size: 16px;" +
// "-fx-padding: 15 30 15 30;" +
// "-fx-background-radius: 25;" +
// "-fx-border-radius: 25;" +
// "-fx-cursor: hand;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 10, 0, 0, 4);"
// );
// buttonScale.setToX(1.0);
// buttonScale.setToY(1.0);
// buttonScale.play();
// });

// return button;
// }

// private HBox createLoginPrompt() {
// HBox loginPrompt = new HBox(5);
// loginPrompt.setAlignment(Pos.CENTER);

// Text promptText = new Text("Already have an account? ");
// promptText.setStyle(
// "-fx-fill: #7f8c8d;" +
// "-fx-font-size: 14px;"
// );

// Text loginLink = new Text("Login here");
// loginLink.setStyle(
// "-fx-fill: #667eea;" +
// "-fx-font-size: 14px;" +
// "-fx-font-weight: bold;" +
// "-fx-cursor: hand;"
// );

// loginLink.setOnMouseEntered(e -> {
// loginLink.setStyle(
// "-fx-fill: #5a67d8;" +
// "-fx-font-size: 14px;" +
// "-fx-font-weight: bold;" +
// "-fx-cursor: hand;" +
// "-fx-underline: true;"
// );
// });

// loginLink.setOnMouseExited(e -> {
// loginLink.setStyle(
// "-fx-fill: #667eea;" +
// "-fx-font-size: 14px;" +
// "-fx-font-weight: bold;" +
// "-fx-cursor: hand;"
// );
// });

// loginLink.setOnMouseClicked(e -> {
// initializeLogIn();
// signStage.setScene(loginScene);
// });

// loginPrompt.getChildren().addAll(promptText, loginLink);
// return loginPrompt;
// }

// // Original method preserved
// void initializeLogIn() {
// LoginPage lg = new LoginPage();
// lg.setLoginStage(signStage);
// loginScene = new Scene(lg.createLoginPage(), 1000, 800);
// lg.setLoginScene(loginScene);
// }
// }
