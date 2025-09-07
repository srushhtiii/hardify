package com.hardify.View;

import com.hardify.Model.LoginModelUser;
import com.hardify.Model.LoginModelVendor;
import com.hardify.Model.LoginSession;
import com.hardify.View.UserSide.ProductDashboard;
import com.hardify.View.Vendor.VendorDashboard;
import com.hardify.controller.Database;
import com.hardify.controller.UserAuthentication;
import javafx.animation.*;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.stage.Stage;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.util.Duration;

public class LoginPage {

    // Professional Black, Gray, Red Color Palette (matching SignUpPage)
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

    Stage loginStage;
    Scene loginScene, signupScene, pdScene, vdScene;
    String username;
    Text errorTx = new Text();

    public Stage getLoginStage() {
        return loginStage;
    }

    public void setLoginStage(Stage loginStage) {
        this.loginStage = loginStage;
    }

    public Scene getLoginScene() {
        return loginScene;
    }

    public void setLoginScene(Scene loginScene) {
        this.loginScene = loginScene;
    }

    public HBox createLoginPage() {
        // Enhanced Left Pane
        VBox leftPane = createEnhancedLeftPane();

        // Enhanced Right Pane
        VBox rightPane = createEnhancedRightPane();

        // Main Container
        HBox root = new HBox(0, leftPane, rightPane);
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: transparent;");

        // Main container with background
        HBox mainHb = new HBox(root);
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

        // Simple page fade-in animation
        FadeTransition fadeIn = new FadeTransition(Duration.millis(800), root);
        fadeIn.setFromValue(0.0);
        fadeIn.setToValue(1.0);
        fadeIn.play();

        return mainHb;
    }

    private VBox createEnhancedLeftPane() {
        VBox leftPane = new VBox(30);
        leftPane.setStyle(
                "-fx-background-color: linear-gradient(135deg, " + DARK_GRAY + " 0%, " + SECONDARY_BLACK + " 50%, "
                        + MEDIUM_GRAY + " 100%);" +
                        "-fx-background-radius: 20 0 0 20;" +
                        "-fx-border-color: " + BORDER_GRAY + ";" +
                        "-fx-border-width: 1;");
        leftPane.setAlignment(Pos.CENTER);
        leftPane.setPrefWidth(450);
        leftPane.setMaxHeight(650);

        leftPane.setPadding(new Insets(50));

        // Enhanced Logo (no rotation animation, only scale)
        ImageView logoImg = new ImageView("Assets\\Images\\Logo.jpg");
        logoImg.setFitHeight(120);
        logoImg.setFitWidth(120);
        logoImg.setPreserveRatio(true);
        logoImg.setStyle(
                "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 20, 0.7, 0, 0);");

        // Enhanced logo animation (only scale, no rotation)
        ScaleTransition logoScale = new ScaleTransition(Duration.millis(3000), logoImg);
        logoScale.setFromX(1.0);
        logoScale.setFromY(1.0);
        logoScale.setToX(1.1);
        logoScale.setToY(1.1);
        logoScale.setCycleCount(Timeline.INDEFINITE);
        logoScale.setAutoReverse(true);

        ParallelTransition logoAnimation = new ParallelTransition(logoScale);
        logoAnimation.play();

        // Enhanced Welcome Text
        Text welcomeText = new Text("Welcome Back");
        welcomeText.setStyle(
                "-fx-fill: " + TEXT_WHITE + ";" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-size: 32px;" +
                        "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 5, 0.5, 2, 2);");

        // Enhanced Subtitle
        Text subtitleText = new Text("Sign in to your account");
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

        leftPane.getChildren().addAll(logoImg, welcomeText, decorativeLine, subtitleText);
        return leftPane;
    }

    private VBox createEnhancedRightPane() {
        VBox rightPane = new VBox(25);
        rightPane.setAlignment(Pos.CENTER);
        rightPane.setPadding(new Insets(50, 40, 50, 40));
        rightPane.setStyle(
                "-fx-background-color: " + CARD_BACKGROUND + ";" +
                        "-fx-background-radius: 0 20 20 0;" +
                        "-fx-border-color: " + BORDER_GRAY + ";" +
                        "-fx-border-width: 1;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.6), 20, 0, -5, 0);");
        rightPane.setMaxHeight(650);
        rightPane.setPrefWidth(450);

        // Enhanced Login Title
        Text loginText = new Text("LOG IN");
        loginText.setStyle(
                "-fx-fill: " + TEXT_WHITE + ";" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-size: 28px;" +
                        "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 4, 0.3, 1, 1);");

        // Add title entrance animation
        FadeTransition titleFade = new FadeTransition(Duration.millis(800), loginText);
        titleFade.setFromValue(0.0);
        titleFade.setToValue(1.0);
        titleFade.setDelay(Duration.millis(200));
        titleFade.play();

        // Enhanced Role Selection
        ComboBox<String> roleBox = createEnhancedComboBox();
        roleBox.getItems().addAll("User", "Vendor");
        roleBox.setValue("User");
        roleBox.setMaxWidth(300);

        // Enhanced Form Fields
        TextField usernameField = createEnhancedTextField("Enter username", "👤");
        TextField emailField = createEnhancedTextField("Enter email", "📧");
        PasswordField passwordField = createEnhancedPasswordField("Password", "🔒");

        // Add staggered field animations
        animateFieldEntrance(roleBox, 400);
        animateFieldEntrance(usernameField, 600);
        animateFieldEntrance(emailField, 800);
        animateFieldEntrance(passwordField, 1000);

        // Enhanced Error Text
        errorTx.setStyle(
                "-fx-fill: " + BRIGHT_RED + ";" +
                        "-fx-font-size: 14px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-effect: dropshadow(gaussian, " + DARK_RED + ", 3, 0.5, 1, 1);");

        // Enhanced Forgot Password Link
        Label forgotPassword = new Label("Forgot Password?");
        forgotPassword.setStyle(
                "-fx-text-fill: " + ACCENT_RED + ";" +
                        "-fx-font-size: 14px;" +
                        "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-cursor: hand;");

        // Enhanced hover animation for forgot password
        ScaleTransition forgotScale = new ScaleTransition(Duration.millis(150), forgotPassword);

        forgotPassword.setOnMouseEntered(e -> {
            forgotPassword.setStyle(
                    "-fx-text-fill: " + BRIGHT_RED + ";" +
                            "-fx-font-size: 14px;" +
                            "-fx-font-family: 'Segoe UI', 'Arial';" +
                            "-fx-cursor: hand;" +
                            "-fx-underline: true;" +
                            "-fx-effect: dropshadow(gaussian, " + BRIGHT_RED + ", 5, 0.3, 0, 1);");
            forgotScale.setToX(1.05);
            forgotScale.setToY(1.05);
            forgotScale.play();
        });

        forgotPassword.setOnMouseExited(e -> {
            forgotPassword.setStyle(
                    "-fx-text-fill: " + ACCENT_RED + ";" +
                            "-fx-font-size: 14px;" +
                            "-fx-font-family: 'Segoe UI', 'Arial';" +
                            "-fx-cursor: hand;");
            forgotScale.setToX(1.0);
            forgotScale.setToY(1.0);
            forgotScale.play();
        });

        // Enhanced Login Button
        Button loginBtn = createEnhancedButton("LOG IN", ACCENT_RED);
        loginBtn.setPrefWidth(200);

        // Add button entrance animation
        animateButtonEntrance(loginBtn, 1200);

        // Original functionality preserved exactly
        loginBtn.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent arg0) {
                String selected = roleBox.getValue();
                LoginModelUser.setSession(usernameField.getText(), emailField.getText());
                String password = passwordField.getText().trim();

                if (selected.equals("User")) {
                    if (LoginModelUser.getUsername().isEmpty() || LoginModelUser.getEmail().isEmpty()
                            || password.isEmpty()) {
                        errorTx.setFill(Color.web(BRIGHT_RED));
                        errorTx.setText("Username, Email or Password cannot be empty");

                        // Enhanced shake animation for error
                        createErrorAnimation(errorTx);
                        return;
                    }

                    boolean success = UserAuthentication.signInWithUsernamePassword(
                            LoginModelUser.getEmail(), password);
                    if (success) {
                        // Success animation before transition
                        createSuccessAnimation(loginBtn, () -> {
                            initializeDB();
                            loginStage.setScene(pdScene);
                        });
                    } else {
                        errorTx.setFill(Color.web(BRIGHT_RED));
                        errorTx.setText("Invalid Credentials");

                        // Enhanced shake animation for error
                        createErrorAnimation(errorTx);
                    }
                } else {
                    String username = usernameField.getText().trim();
                    System.out.println(username);
                    String email = emailField.getText().trim();
                    System.out.println(email);

                    if (username.isEmpty() || email.isEmpty() || password.isEmpty()) {
                        errorTx.setFill(Color.web(BRIGHT_RED));
                        errorTx.setText("Username, Email or Password cannot be empty");

                        // Enhanced shake animation for error
                        createErrorAnimation(errorTx);
                        return;
                    }

                    // Authenticate first
                    boolean success = UserAuthentication.signInWithUsernamePassword(email, password);
                    if (success) {
                        try {
                            // Fetch company name using email from Firestore
                            String companyName = Database.getCompanyNameByEmail(email);
                            if (companyName == null || companyName.isEmpty()) {
                                errorTx.setFill(Color.web(BRIGHT_RED));
                                errorTx.setText("Company name not found for this vendor.");

                                // Enhanced shake animation for error
                                createErrorAnimation(errorTx);
                                return;
                            }

                            // Set session
                            LoginModelVendor.setSession(username, email, companyName);
                            // 🔥 Set login session for global access
                            LoginSession.setLoggedInEmail(email);
                            LoginSession.setLoggedInUsername(username);
                            LoginSession.setLoggedInVendorCompanyName(companyName); // You must set this!
                            LoginSession.setLoggedInRole("Vendor");

                            // Success animation before transition
                            createSuccessAnimation(loginBtn, () -> {
                                initializeVendorDashBoard();
                                loginStage.setScene(vdScene);
                            });
                        } catch (Exception ex) {
                            ex.printStackTrace();
                            errorTx.setFill(Color.web(BRIGHT_RED));
                            errorTx.setText("Failed to fetch company name.");

                            // Enhanced shake animation for error
                            createErrorAnimation(errorTx);
                        }
                    } else {
                        errorTx.setFill(Color.web(BRIGHT_RED));
                        errorTx.setText("Invalid Credentials");

                        // Enhanced shake animation for error
                        createErrorAnimation(errorTx);
                    }
                }
            }
        });

        // Already have account section
        HBox signupPrompt = createSignupPrompt();
        animateFieldEntrance(signupPrompt, 1400);

        rightPane.getChildren().addAll(
                loginText, roleBox, usernameField,
                emailField, passwordField, errorTx,
                forgotPassword, loginBtn, signupPrompt);

        return rightPane;
    }

    private ComboBox<String> createEnhancedComboBox() {

        ComboBox<String> comboBox = new ComboBox<>();
        comboBox.setButtonCell(new ListCell<>() {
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

    private HBox createSignupPrompt() {
        HBox signupPrompt = new HBox(5);
        signupPrompt.setAlignment(Pos.CENTER);

        Text promptText = new Text("Don't have an Account? ");
        promptText.setStyle(
                "-fx-fill: " + TEXT_MEDIUM_GRAY + ";" +
                        "-fx-font-size: 14px;" +
                        "-fx-font-family: 'Segoe UI', 'Arial';");

        Text signupLink = new Text("Sign-up");
        signupLink.setStyle(
                "-fx-fill: " + ACCENT_RED + ";" +
                        "-fx-font-size: 14px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-cursor: hand;");

        // Enhanced link animations
        ScaleTransition linkScale = new ScaleTransition(Duration.millis(150), signupLink);

        signupLink.setOnMouseEntered(e -> {
            signupLink.setStyle(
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

        signupPrompt.setOnMouseExited(e -> {
            signupLink.setStyle(
                    "-fx-fill: " + ACCENT_RED + ";" +
                            "-fx-font-size: 14px;" +
                            "-fx-font-weight: bold;" +
                            "-fx-font-family: 'Segoe UI', 'Arial';" +
                            "-fx-cursor: hand;");
            linkScale.setToX(1.0);
            linkScale.setToY(1.0);
            linkScale.play();
        });

        // Original functionality preserved with click animation
        signupLink.setOnMousePressed(event -> {
            ScaleTransition clickScale = new ScaleTransition(Duration.millis(100), signupLink);
            clickScale.setToX(0.9);
            clickScale.setToY(0.9);
            clickScale.setOnFinished(e -> {
                ScaleTransition returnScale = new ScaleTransition(Duration.millis(100), signupLink);
                returnScale.setToX(1.0);
                returnScale.setToY(1.0);
                returnScale.setOnFinished(ev -> {
                    initializeSignUp();
                    loginStage.setScene(signupScene);
                });
                returnScale.play();
            });
            clickScale.play();
        });

        signupPrompt.getChildren().addAll(promptText, signupLink);
        return signupPrompt;
    }

    // Animation helper methods (matching SignUpPage)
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

    // Original methods preserved exactly
    void initializeSignUp() {
        SignUpPage sp = new SignUpPage();
        sp.setSignStage(loginStage);
        signupScene = new Scene(sp.createSignUp(), 1500, 800);
        sp.setSignScene(signupScene);
    }

    void initializeDB() {
        ProductDashboard pd = new ProductDashboard();
        pd.setPdStage(loginStage);
        pdScene = new Scene(pd.createHomePage(), 1500, 800);
        pd.setPdScene(pdScene);
    }

    void initializeVendorDashBoard() {
        VendorDashboard vd = new VendorDashboard();
        vd.setVdStage(loginStage);
        vdScene = new Scene(vd.createVendorPage(), 1500, 800);
        vd.setVdScene(vdScene);
    }
}

// package com.hardify.View;

// import com.hardify.Model.LoginModelUser;
// import com.hardify.Model.LoginModelVendor;
// import com.hardify.Model.LoginSession;
// import com.hardify.View.UserSide.ProductDashboard;
// import com.hardify.View.Vendor.VendorDashboard;
// import com.hardify.controller.Database;
// import com.hardify.controller.UserAuthentication;
// import javafx.animation.*;
// import javafx.event.ActionEvent;
// import javafx.event.EventHandler;
// import javafx.stage.Stage;
// import javafx.geometry.Insets;
// import javafx.geometry.Pos;
// import javafx.scene.Scene;
// import javafx.scene.control.*;
// import javafx.scene.image.ImageView;
// import javafx.scene.layout.*;
// import javafx.scene.paint.Color;
// import javafx.scene.shape.Circle;
// import javafx.scene.text.Font;
// import javafx.scene.text.FontWeight;
// import javafx.scene.text.Text;
// import javafx.util.Duration;

// public class LoginPage {
// Stage loginStage;
// Scene loginScene, signupScene, pdScene, vdScene;
// String username;
// Text errorTx = new Text();

// public Stage getLoginStage() {
// return loginStage;
// }

// public void setLoginStage(Stage loginStage) {
// this.loginStage = loginStage;
// }

// public Scene getLoginScene() {
// return loginScene;
// }

// public void setLoginScene(Scene loginScene) {
// this.loginScene = loginScene;
// }

// public HBox createLoginPage() {
// // Enhanced Left Pane
// VBox leftPane = createEnhancedLeftPane();

// // Enhanced Right Pane
// VBox rightPane = createEnhancedRightPane();

// // Main Container
// HBox root = new HBox(0, leftPane, rightPane);
// root.setAlignment(Pos.CENTER);
// root.setStyle(
// "-fx-background-color: linear-gradient(to bottom, #0f0f0f 0%, #1a1a1a 50%,
// #0f0f0f 100%);");

// // Add page fade-in animation
// FadeTransition fadeIn = new FadeTransition(Duration.millis(1000), root);
// fadeIn.setFromValue(0.0);
// fadeIn.setToValue(1.0);
// fadeIn.play();

// return root;
// }

// private VBox createEnhancedLeftPane() {
// VBox leftPane = new VBox(30);
// leftPane.setStyle(
// "-fx-background-color: linear-gradient(135deg, #667eea 0%, #764ba2 100%);" +
// "-fx-background-radius: 0 20 20 0;");
// leftPane.setAlignment(Pos.CENTER);
// leftPane.setPrefWidth(450);
// leftPane.setPadding(new Insets(50));

// // Enhanced Logo
// ImageView logoImg = new ImageView("Assets\\Images\\Logo.jpg");
// logoImg.setFitHeight(150);
// logoImg.setFitWidth(150);
// logoImg.setPreserveRatio(true);
// logoImg.setStyle(
// "-fx-effect: dropshadow(gaussian, rgba(255,255,255,0.3), 20, 0.7, 0, 0);");

// // Add subtle rotation animation to logo
// // RotateTransition logoRotate = new RotateTransition(Duration.millis(10000),
// logoImg);
// // logoRotate.setByAngle(360);
// // logoRotate.setCycleCount(Timeline.INDEFINITE);
// // logoRotate.play();

// // Enhanced Welcome Text
// Text welcomeText = new Text("Welcome Back");
// welcomeText.setStyle(
// "-fx-fill: white;" +
// "-fx-font-weight: bold;" +
// "-fx-font-size: 36px;" +
// "-fx-font-family: 'Arial Black';" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 5, 0, 2, 2);");

// // Enhanced Subtitle
// Text subtitleText = new Text("Sign in to your account");
// subtitleText.setStyle(
// "-fx-fill: #f1f2f6;" +
// "-fx-font-size: 18px;" +
// "-fx-font-family: 'Arial';" +
// "-fx-text-alignment: center;");

// // Decorative elements
// Region decorativeLine = new Region();
// decorativeLine.setPrefHeight(3);
// decorativeLine.setPrefWidth(120);
// decorativeLine.setStyle(
// "-fx-background-color: rgba(255,255,255,0.5);" +
// "-fx-background-radius: 2;");

// // Animate decorative line
// ScaleTransition lineScale = new ScaleTransition(Duration.millis(1500),
// decorativeLine);
// lineScale.setFromX(0.0);
// lineScale.setToX(1.0);
// lineScale.setDelay(Duration.millis(800));
// lineScale.play();

// leftPane.getChildren().addAll(logoImg, welcomeText, decorativeLine,
// subtitleText);
// return leftPane;
// }

// private VBox createEnhancedRightPane() {
// VBox rightPane = new VBox(25);
// rightPane.setAlignment(Pos.CENTER);
// rightPane.setPadding(new Insets(50, 40, 50, 40));
// rightPane.setStyle(
// "-fx-background-color: white;" +
// "-fx-background-radius: 20 0 0 20;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 20, 0, -5, 0);");
// rightPane.setMaxHeight(650);
// rightPane.setPrefWidth(450);

// // Enhanced Login Title
// Text loginText = new Text("LOG IN");
// loginText.setStyle(
// "-fx-fill: #2c3e50;" +
// "-fx-font-weight: bold;" +
// "-fx-font-size: 32px;" +
// "-fx-font-family: 'Arial Black';");

// // Enhanced Role Selection
// ComboBox<String> roleBox = createEnhancedComboBox();
// roleBox.getItems().addAll("User", "Vendor");
// roleBox.setValue("User");
// roleBox.setMaxWidth(300);

// // Enhanced Form Fields
// TextField usernameField = createEnhancedTextField("Enter username", "👤");
// TextField emailField = createEnhancedTextField("Enter email", "📧");
// PasswordField passwordField = createEnhancedPasswordField("Password", "🔒");

// // Enhanced Error Text
// errorTx.setStyle(
// "-fx-fill: #e74c3c;" +
// "-fx-font-size: 14px;" +
// "-fx-font-weight: bold;");

// // Enhanced Forgot Password Link
// Label forgotPassword = new Label("Forgot Password?");
// forgotPassword.setStyle(
// "-fx-text-fill: #667eea;" +
// "-fx-font-size: 14px;" +
// "-fx-cursor: hand;");

// forgotPassword.setOnMouseEntered(e -> {
// forgotPassword.setStyle(
// "-fx-text-fill: #5a67d8;" +
// "-fx-font-size: 14px;" +
// "-fx-cursor: hand;" +
// "-fx-underline: true;");
// });

// forgotPassword.setOnMouseExited(e -> {
// forgotPassword.setStyle(
// "-fx-text-fill: #667eea;" +
// "-fx-font-size: 14px;" +
// "-fx-cursor: hand;");
// });

// // Enhanced Login Button
// Button loginBtn = createEnhancedButton("LOG IN", "#e74c3c");
// loginBtn.setPrefWidth(200);

// // Original functionality preserved exactly
// loginBtn.setOnAction(new EventHandler<ActionEvent>() {
// @Override
// public void handle(ActionEvent arg0) {
// String selected = roleBox.getValue();
// LoginModelUser.setSession(usernameField.getText(), emailField.getText());
// String password = passwordField.getText().trim();

// if (selected.equals("User")) {
// if (LoginModelUser.getUsername().isEmpty() ||
// LoginModelUser.getEmail().isEmpty()
// || password.isEmpty()) {
// errorTx.setFill(Color.RED);
// errorTx.setText("Username, Email or Password cannot be empty");

// // Add shake animation for error
// TranslateTransition shake = new TranslateTransition(Duration.millis(50),
// errorTx);
// shake.setFromX(0);
// shake.setToX(10);
// shake.setCycleCount(6);
// shake.setAutoReverse(true);
// shake.play();
// return;
// }

// boolean success = UserAuthentication.signInWithUsernamePassword(
// LoginModelUser.getEmail(), password);
// if (success) {
// initializeDB();
// loginStage.setScene(pdScene);
// } else {
// errorTx.setFill(Color.RED);
// errorTx.setText("Invalid Credentials");

// // Add shake animation for error
// TranslateTransition shake = new TranslateTransition(Duration.millis(50),
// errorTx);
// shake.setFromX(0);
// shake.setToX(10);
// shake.setCycleCount(6);
// shake.setAutoReverse(true);
// shake.play();
// }
// } else {
// String username = usernameField.getText().trim();
// System.out.println(username);
// String email = emailField.getText().trim();
// System.out.println(email);

// if (username.isEmpty() || email.isEmpty() || password.isEmpty()) {
// errorTx.setFill(Color.RED);
// errorTx.setText("Username, Email or Password cannot be empty");

// // Add shake animation for error
// TranslateTransition shake = new TranslateTransition(Duration.millis(50),
// errorTx);
// shake.setFromX(0);
// shake.setToX(10);
// shake.setCycleCount(6);
// shake.setAutoReverse(true);
// shake.play();
// return;
// }

// // Authenticate first
// boolean success = UserAuthentication.signInWithUsernamePassword(email,
// password);
// if (success) {
// try {
// // Fetch company name using email from Firestore
// String companyName = Database.getCompanyNameByEmail(email);

// if (companyName == null || companyName.isEmpty()) {
// errorTx.setFill(Color.RED);
// errorTx.setText("Company name not found for this vendor.");

// // Add shake animation for error
// TranslateTransition shake = new TranslateTransition(Duration.millis(50),
// errorTx);
// shake.setFromX(0);
// shake.setToX(10);
// shake.setCycleCount(6);
// shake.setAutoReverse(true);
// shake.play();
// return;
// }

// // Set session
// LoginModelVendor.setSession(username, email, companyName);

// // 🔥 Set login session for global access
// LoginSession.setLoggedInEmail(email);
// LoginSession.setLoggedInUsername(username);
// LoginSession.setLoggedInVendorCompanyName(companyName); // You must set this!
// LoginSession.setLoggedInRole("Vendor");

// initializeVendorDashBoard();
// loginStage.setScene(vdScene);
// } catch (Exception ex) {
// ex.printStackTrace();
// errorTx.setFill(Color.RED);
// errorTx.setText("Failed to fetch company name.");

// // Add shake animation for error
// TranslateTransition shake = new TranslateTransition(Duration.millis(50),
// errorTx);
// shake.setFromX(0);
// shake.setToX(10);
// shake.setCycleCount(6);
// shake.setAutoReverse(true);
// shake.play();
// }
// } else {
// errorTx.setFill(Color.RED);
// errorTx.setText("Invalid Credentials");

// // Add shake animation for error
// TranslateTransition shake = new TranslateTransition(Duration.millis(50),
// errorTx);
// shake.setFromX(0);
// shake.setToX(10);
// shake.setCycleCount(6);
// shake.setAutoReverse(true);
// shake.play();
// }
// }
// }
// });

// // Enhanced Separator
// Separator separator = new Separator();
// separator.setPrefWidth(300);
// separator.setStyle("-fx-background-color: #e9ecef;");

// // Enhanced Signup Prompt
// HBox signupPrompt = createSignupPrompt();

// // Enhanced Social Media Dots
// HBox socialDots = createEnhancedSocialDots();

// rightPane.getChildren().addAll(
// loginText, roleBox, usernameField,
// emailField, passwordField, errorTx,
// forgotPassword, loginBtn,
// separator, signupPrompt, socialDots);

// // Add staggered animations for form elements
// Timeline formAnimation = new Timeline(
// new KeyFrame(Duration.millis(0), new KeyValue(loginText.opacityProperty(),
// 0)),
// new KeyFrame(Duration.millis(600), new KeyValue(loginText.opacityProperty(),
// 1)),
// new KeyFrame(Duration.millis(100), new KeyValue(roleBox.opacityProperty(),
// 0)),
// new KeyFrame(Duration.millis(800), new KeyValue(roleBox.opacityProperty(),
// 1)),
// new KeyFrame(Duration.millis(200), new
// KeyValue(usernameField.opacityProperty(), 0)),
// new KeyFrame(Duration.millis(1000), new
// KeyValue(usernameField.opacityProperty(), 1)),
// new KeyFrame(Duration.millis(300), new KeyValue(emailField.opacityProperty(),
// 0)),
// new KeyFrame(Duration.millis(1200), new
// KeyValue(emailField.opacityProperty(), 1)),
// new KeyFrame(Duration.millis(400), new
// KeyValue(passwordField.opacityProperty(), 0)),
// new KeyFrame(Duration.millis(1400), new
// KeyValue(passwordField.opacityProperty(), 1)),
// new KeyFrame(Duration.millis(500), new KeyValue(loginBtn.opacityProperty(),
// 0)),
// new KeyFrame(Duration.millis(1600), new KeyValue(loginBtn.opacityProperty(),
// 1)));
// formAnimation.play();

// return rightPane;
// }

// private ComboBox<String> createEnhancedComboBox() {
// ComboBox<String> comboBox = new ComboBox<>();
// comboBox.setStyle(
// "-fx-background-color: #f8f9fa;" +
// "-fx-border-color: #e9ecef;" +
// "-fx-border-width: 2;" +
// "-fx-border-radius: 10;" +
// "-fx-background-radius: 10;" +
// "-fx-padding: 15 20 15 20;" +
// "-fx-font-size: 14px;" +
// "-fx-font-weight: bold;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.05), 5, 0, 0, 2);");

// comboBox.setOnMouseEntered(e -> {
// comboBox.setStyle(
// "-fx-background-color: white;" +
// "-fx-border-color: #667eea;" +
// "-fx-border-width: 2;" +
// "-fx-border-radius: 10;" +
// "-fx-background-radius: 10;" +
// "-fx-padding: 15 20 15 20;" +
// "-fx-font-size: 14px;" +
// "-fx-font-weight: bold;" +
// "-fx-effect: dropshadow(gaussian, rgba(102,126,234,0.2), 8, 0, 0, 3);");
// });

// comboBox.setOnMouseExited(e -> {
// comboBox.setStyle(
// "-fx-background-color: #f8f9fa;" +
// "-fx-border-color: #e9ecef;" +
// "-fx-border-width: 2;" +
// "-fx-border-radius: 10;" +
// "-fx-background-radius: 10;" +
// "-fx-padding: 15 20 15 20;" +
// "-fx-font-size: 14px;" +
// "-fx-font-weight: bold;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.05), 5, 0, 0, 2);");
// });

// return comboBox;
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
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.05), 5, 0, 0, 2);");

// textField.setOnMouseEntered(e -> {
// textField.setStyle(
// "-fx-background-color: white;" +
// "-fx-border-color: #667eea;" +
// "-fx-border-width: 2;" +
// "-fx-border-radius: 10;" +
// "-fx-background-radius: 10;" +
// "-fx-padding: 15 20 15 20;" +
// "-fx-font-size: 14px;" +
// "-fx-effect: dropshadow(gaussian, rgba(102,126,234,0.2), 8, 0, 0, 3);");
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
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.05), 5, 0, 0, 2);");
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
// "-fx-effect: dropshadow(gaussian, rgba(102,126,234,0.2), 8, 0, 0, 3);");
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
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.05), 5, 0, 0, 2);");

// passwordField.setOnMouseEntered(e -> {
// passwordField.setStyle(
// "-fx-background-color: white;" +
// "-fx-border-color: #667eea;" +
// "-fx-border-width: 2;" +
// "-fx-border-radius: 10;" +
// "-fx-background-radius: 10;" +
// "-fx-padding: 15 20 15 20;" +
// "-fx-font-size: 14px;" +
// "-fx-effect: dropshadow(gaussian, rgba(102,126,234,0.2), 8, 0, 0, 3);");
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
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.05), 5, 0, 0, 2);");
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
// "-fx-effect: dropshadow(gaussian, rgba(102,126,234,0.2), 8, 0, 0, 3);");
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
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 10, 0, 0, 4);");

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
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 15, 0, 0, 6);");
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
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 10, 0, 0, 4);");
// buttonScale.setToX(1.0);
// buttonScale.setToY(1.0);
// buttonScale.play();
// });

// return button;
// }

// private HBox createSignupPrompt() {
// HBox signupPrompt = new HBox(5);
// signupPrompt.setAlignment(Pos.CENTER);

// Text promptText = new Text("Don't have an Account? ");
// promptText.setStyle(
// "-fx-fill: #7f8c8d;" +
// "-fx-font-size: 14px;");

// Text signupLink = new Text("Sign-up");
// signupLink.setStyle(
// "-fx-fill: #667eea;" +
// "-fx-font-size: 14px;" +
// "-fx-font-weight: bold;" +
// "-fx-cursor: hand;");

// signupLink.setOnMouseEntered(e -> {
// signupLink.setStyle(
// "-fx-fill: #5a67d8;" +
// "-fx-font-size: 14px;" +
// "-fx-font-weight: bold;" +
// "-fx-cursor: hand;" +
// "-fx-underline: true;");
// });

// signupLink.setOnMouseExited(e -> {
// signupLink.setStyle(
// "-fx-fill: #667eea;" +
// "-fx-font-size: 14px;" +
// "-fx-font-weight: bold;" +
// "-fx-cursor: hand;");
// });

// // Original functionality preserved
// signupLink.setOnMousePressed(event -> {
// initializeSignUp();
// loginStage.setScene(signupScene);
// });

// signupPrompt.getChildren().addAll(promptText, signupLink);
// return signupPrompt;
// }

// private HBox createEnhancedSocialDots() {
// HBox dots = new HBox(15);
// dots.setAlignment(Pos.CENTER);

// String[] colors = { "#4267B2", "#1DA1F2", "#DB4437" }; // Facebook, Twitter,
// Google colors
// String[] icons = { "f", "t", "G" }; // Simple text representations

// for (int i = 0; i < 3; i++) {
// Circle dot = new Circle(20);
// dot.setStyle(
// "-fx-fill: " + colors[i] + ";" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 8, 0, 0, 3);" +
// "-fx-cursor: hand;");

// // Add hover animation
// ScaleTransition dotScale = new ScaleTransition(Duration.millis(200), dot);
// dot.setOnMouseEntered(e -> {
// dotScale.setToX(1.2);
// dotScale.setToY(1.2);
// dotScale.play();
// });

// dot.setOnMouseExited(e -> {
// dotScale.setToX(1.0);
// dotScale.setToY(1.0);
// dotScale.play();
// });

// dots.getChildren().add(dot);
// }

// return dots;
// }

// // Original methods preserved exactly
// void initializeSignUp() {
// SignUpPage sp = new SignUpPage();
// sp.setSignStage(loginStage);
// signupScene = new Scene(sp.createSignUp(), 1000, 800);
// sp.setSignScene(signupScene);
// }

// void initializeDB() {
// ProductDashboard pd = new ProductDashboard();
// pd.setPdStage(loginStage);
// pdScene = new Scene(pd.createHomePage(), 1000, 800);
// pd.setPdScene(pdScene);
// }

// void initializeVendorDashBoard() {
// VendorDashboard vd = new VendorDashboard();
// vd.setVdStage(loginStage);
// vdScene = new Scene(vd.createVendorPage(), 1000, 800);
// vd.setVdScene(vdScene);
// }
// }
