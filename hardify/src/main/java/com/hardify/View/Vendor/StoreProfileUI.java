package com.hardify.View.Vendor;

import javafx.animation.*;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import com.hardify.Model.LoginModelVendor;
import com.hardify.View.LoginPage;
import com.hardify.controller.Database;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.util.Duration;

public class StoreProfileUI {

    // Professional Black, Gray, Red Color Palette (matching previous pages)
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

    Scene spScene, vdScene, rtScene, loginScene;
    Stage spStage;
    String imgUrl;
    private Map<String, TextField> storeFieldMap = new HashMap<>();
    StackPane profileBox = new StackPane();

    public Scene getSpScene() {
        return spScene;
    }

    public void setSpScene(Scene spScene) {
        this.spScene = spScene;
    }

    public Stage getSpStage() {
        return spStage;
    }

    public void setSpStage(Stage spStage) {
        this.spStage = spStage;
    }

    public BorderPane createStoreProfileUI(Runnable rn) {
        BorderPane root = new BorderPane();

        // Enhanced Professional gradient background with dark theme
        root.setStyle(
                "-fx-background-color: linear-gradient(to bottom, " + PRIMARY_BLACK + " 0%, " +
                        SECONDARY_BLACK + " 50%, " + PRIMARY_BLACK + " 100%);");

        // Enhanced Main Content with dark theme
        VBox content = createEnhancedMainContent(rn);

        // Enhanced ScrollPane with dark theme
        ScrollPane scrollPane = new ScrollPane(content);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle(
                "-fx-background-color: transparent;" +
                        "-fx-background: transparent;");
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);

        root.setCenter(scrollPane);

        // Add this:
        loadVendorProfileData();

        // Simple page fade-in animation
        FadeTransition fadeIn = new FadeTransition(Duration.millis(800), root);
        fadeIn.setFromValue(0.0);
        fadeIn.setToValue(1.0);
        fadeIn.play();

        return root;
    }

    private VBox createEnhancedMainContent(Runnable rn) {
        VBox content = new VBox(30);
        content.setPadding(new Insets(40));
        content.setStyle("-fx-background-color: transparent;");

        // Enhanced Header Section with dark theme
        VBox headerSection = createEnhancedHeaderSection(rn);

        // Enhanced Form Layout with dark theme
        HBox formLayout = createEnhancedFormLayout();

        content.getChildren().addAll(headerSection, formLayout);

        return content;
    }

    private VBox createEnhancedHeaderSection(Runnable rn) {
        VBox headerSection = new VBox(20);
        headerSection.setPadding(new Insets(0, 0, 30, 0));

        // Enhanced Top Bar with dark theme
        HBox topBar = new HBox(25);
        topBar.setAlignment(Pos.CENTER_LEFT);
        topBar.setStyle(
                "-fx-background-color: " + CARD_BACKGROUND + ";" +
                        "-fx-background-radius: 12;" +
                        "-fx-border-radius: 12;" +
                        "-fx-border-color: " + BORDER_GRAY + ";" +
                        "-fx-border-width: 1;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.6), 10, 0, 0, 2);" +
                        "-fx-padding: 25 30;");

        // Enhanced Back Button with red theme
        Button backButton = new Button("← Back");
        backButton.setStyle(
                "-fx-background-color: linear-gradient(to bottom, " + MEDIUM_GRAY + ", " + DARK_GRAY + ");" +
                        "-fx-text-fill: " + TEXT_WHITE + ";" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-size: 14px;" +
                        "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-background-radius: 8;" +
                        "-fx-border-radius: 8;" +
                        "-fx-padding: 10 20;" +
                        "-fx-cursor: hand;");
        addEnhancedButtonAnimation(backButton);
        backButton.setOnAction(e -> rn.run());

        // Enhanced Title with white text and red glow
        Label title = new Label("Store Profile");
        title.setStyle(
                "-fx-text-fill: " + TEXT_WHITE + ";" +
                        "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-size: 28px;" +
                        "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 4, 0.4, 2, 2);");

        topBar.getChildren().addAll(backButton, title);

        // Enhanced Subtitle with light gray text
        Label subtitle = new Label(
                "Manage your store's information, contact details, operating hours, and branding assets.");
        subtitle.setStyle(
                "-fx-text-fill: " + TEXT_LIGHT_GRAY + ";" +
                        "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-font-weight: normal;" +
                        "-fx-font-size: 16px;" +
                        "-fx-wrap-text: true;");

        headerSection.getChildren().addAll(topBar, subtitle);
        return headerSection;
    }

    private HBox createEnhancedFormLayout() {
        HBox formLayout = new HBox(30);
        formLayout.setAlignment(Pos.TOP_LEFT);

        // Enhanced Branding Section (Left Panel) with dark theme
        VBox brandingBox = createEnhancedBrandingSection();

        // Enhanced Right Panels with dark theme
        VBox rightPanels = createEnhancedRightPanels();

        formLayout.getChildren().addAll(brandingBox, rightPanels);
        return formLayout;
    }

    private VBox createEnhancedBrandingSection() {
        VBox brandingBox = new VBox(25);
        brandingBox.setPrefWidth(300);
        brandingBox.setStyle(
                "-fx-background-color: " + CARD_BACKGROUND + ";" +
                        "-fx-background-radius: 15;" +
                        "-fx-border-radius: 15;" +
                        "-fx-border-color: " + BORDER_GRAY + ";" +
                        "-fx-border-width: 1;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.6), 12, 0, 0, 3);" +
                        "-fx-padding: 30;");

        // Enhanced Section Title with white text and red glow
        Label brandingTitle = new Label("🎨 Store Branding");
        brandingTitle.setStyle(
                "-fx-text-fill: " + TEXT_WHITE + ";" +
                        "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-size: 20px;" +
                        "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 3, 0.3, 1, 1);");

        // Enhanced Store Logo Section with dark theme
        VBox logoSection = createEnhancedLogoSection();

        // Enhanced Logout Button with red theme
        Button logOut = new Button("🚪 LOG OUT");
        logOut.setStyle(
                "-fx-background-color: linear-gradient(to bottom, " + ACCENT_RED + ", " + DARK_RED + ");" +
                        "-fx-text-fill: " + TEXT_WHITE + ";" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-size: 14px;" +
                        "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-background-radius: 8;" +
                        "-fx-border-radius: 8;" +
                        "-fx-padding: 12 25;" +
                        "-fx-cursor: hand;" +
                        "-fx-pref-width: 200;");
        addEnhancedButtonAnimation(logOut);
        logOut.setOnAction(e -> {
            createTransition(() -> {
                initializeLogIn();
                spStage.setScene(loginScene);
            });
        });

        brandingBox.getChildren().addAll(brandingTitle, logoSection, logOut);
        return brandingBox;
    }

    private VBox createEnhancedLogoSection() {
        VBox logoSection = new VBox(15);
        logoSection.setAlignment(Pos.CENTER);

        // Enhanced Store Logo Label with light gray text
        Label logoLabel = new Label("Store Logo");
        logoLabel.setStyle(
                "-fx-text-fill: " + TEXT_LIGHT_GRAY + ";" +
                        "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-size: 16px;");

        // Enhanced Profile Box with dark theme
        profileBox.setPrefSize(120, 120);
        profileBox.setStyle(
                "-fx-background-color: " + INPUT_BACKGROUND + ";" +
                        "-fx-background-radius: 15;" +
                        "-fx-border-radius: 15;" +
                        "-fx-border-color: " + BORDER_GRAY + ";" +
                        "-fx-border-width: 2;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 8, 0, 0, 2);");

        // Enhanced placeholder for empty profile box
        if (profileBox.getChildren().isEmpty()) {
            Label placeholderLabel = new Label("📷");
            placeholderLabel.setStyle(
                    "-fx-text-fill: " + TEXT_MEDIUM_GRAY + ";" +
                            "-fx-font-size: 40px;");
            profileBox.getChildren().add(placeholderLabel);
        }

        // Enhanced Upload Logo Button with red theme
        Button uploadLogo = new Button("📤 Upload Logo");
        uploadLogo.setStyle(
                "-fx-background-color: linear-gradient(to bottom, " + MEDIUM_GRAY + ", " + DARK_GRAY + ");" +
                        "-fx-text-fill: " + TEXT_WHITE + ";" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-size: 13px;" +
                        "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-background-radius: 8;" +
                        "-fx-border-radius: 8;" +
                        "-fx-padding: 10 20;" +
                        "-fx-cursor: hand;" +
                        "-fx-pref-width: 150;");
        addEnhancedButtonAnimation(uploadLogo);

        uploadLogo.setOnAction(e -> {
            FileChooser fp = new FileChooser();
            fp.setTitle("Select Profile Image");
            fp.getExtensionFilters().addAll(
                    new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg", "*.gif"));
            File file = fp.showOpenDialog(spStage);
            if (file != null) {
                try {
                    Image image = new Image(file.toURI().toString());
                    if (image.isError()) {
                        System.out.println("Image loading failed: " + image.getException().getMessage());
                    } else {
                        Circle profilePic = new Circle(50);
                        profilePic.setFill(new ImagePattern(image));
                        profilePic.setStroke(Color.valueOf(ACCENT_RED));
                        profilePic.setStrokeWidth(3);
                        imgUrl = file.toURI().toString();
                        profileBox.getChildren().clear();
                        profileBox.getChildren().add(profilePic);
                        LoginModelVendor lg = new LoginModelVendor();
                        Database.addVendorProfileImg(lg.getCompany(), imgUrl);
                    }
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            } else {
                System.out.println("No file selected.");
            }
        });

        logoSection.getChildren().addAll(logoLabel, profileBox, uploadLogo);
        return logoSection;
    }

    private VBox createEnhancedRightPanels() {
        VBox rightPanels = new VBox(25);
        rightPanels.setPrefWidth(600);

        // Enhanced Form Sections with dark theme
        VBox storeInfoSection = createEnhancedFormSection("🏪 Store Information", new String[][] {
                { "Store Name", "" },
                { "Category", "" },
                { "Description", "" }
        }, "info");

        VBox contactSection = createEnhancedFormSection("📞 Contact Information", new String[][] {
                { "Email", "" },
                { "Phone", "" },
                { "Website", "" },
                { "Social Links", "" }
        }, "contact");

        VBox hoursSection = createEnhancedFormSection("🕒 Operating Hours", new String[][] {
                { "Weekdays", "" },
                { "Saturday", "" },
                { "Sunday", "" },
                { "Holidays", "" }
        }, "hours");

        // Enhanced Action Buttons with dark theme
        HBox buttonBox = createEnhancedActionButtons();

        rightPanels.getChildren().addAll(storeInfoSection, contactSection, hoursSection, buttonBox);
        return rightPanels;
    }

    private VBox createEnhancedFormSection(String title, String[][] fields, String keyPrefix) {
        VBox section = new VBox(20);
        section.setStyle(
                "-fx-background-color: " + CARD_BACKGROUND + ";" +
                        "-fx-background-radius: 15;" +
                        "-fx-border-radius: 15;" +
                        "-fx-border-color: " + BORDER_GRAY + ";" +
                        "-fx-border-width: 1;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.6), 10, 0, 0, 2);" +
                        "-fx-padding: 25;");

        // Enhanced Section Title with white text and red glow
        Label sectionTitle = new Label(title);
        sectionTitle.setStyle(
                "-fx-text-fill: " + TEXT_WHITE + ";" +
                        "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-size: 18px;" +
                        "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 3, 0.3, 1, 1);");

        VBox formFields = new VBox(15);
        for (String[] pair : fields) {
            VBox fieldContainer = new VBox(8);

            // Enhanced Field Label with light gray text
            Label label = new Label(pair[0]);
            label.setStyle(
                    "-fx-text-fill: " + TEXT_LIGHT_GRAY + ";" +
                            "-fx-font-family: 'Segoe UI', 'Arial';" +
                            "-fx-font-weight: bold;" +
                            "-fx-font-size: 14px;");

            // Enhanced Text Field with dark theme
            TextField textField = new TextField(pair[1]);
            textField.setPrefWidth(500);
            textField.setStyle(
                    "-fx-background-color: " + INPUT_BACKGROUND + ";" +
                            "-fx-text-fill: " + TEXT_WHITE + ";" +
                            "-fx-font-family: 'Segoe UI', 'Arial';" +
                            "-fx-font-size: 14px;" +
                            "-fx-background-radius: 8;" +
                            "-fx-border-radius: 8;" +
                            "-fx-border-color: " + BORDER_GRAY + ";" +
                            "-fx-border-width: 1;" +
                            "-fx-padding: 12 15;" +
                            "-fx-prompt-text-fill: " + TEXT_MEDIUM_GRAY + ";");
            addEnhancedTextFieldAnimation(textField);

            storeFieldMap.put(keyPrefix + ":" + pair[0], textField);
            fieldContainer.getChildren().addAll(label, textField);
            formFields.getChildren().add(fieldContainer);
        }

        section.getChildren().addAll(sectionTitle, formFields);
        return section;
    }

    private HBox createEnhancedActionButtons() {
        HBox buttonBox = new HBox(15);
        buttonBox.setAlignment(Pos.CENTER_RIGHT);
        buttonBox.setPadding(new Insets(20, 0, 0, 0));

        // Enhanced Cancel Button with gray theme
        Button cancelBtn = new Button("✖ Cancel");
        cancelBtn.setStyle(
                "-fx-background-color: linear-gradient(to bottom, " + MEDIUM_GRAY + ", " + DARK_GRAY + ");" +
                        "-fx-text-fill: " + TEXT_WHITE + ";" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-size: 14px;" +
                        "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-background-radius: 8;" +
                        "-fx-border-radius: 8;" +
                        "-fx-padding: 12 25;" +
                        "-fx-cursor: hand;");
        addEnhancedButtonAnimation(cancelBtn);

        // Enhanced Save Button with red theme
        Button saveBtn = new Button("💾 Save Changes");
        saveBtn.setStyle(
                "-fx-background-color: linear-gradient(to bottom, " + ACCENT_RED + ", " + DARK_RED + ");" +
                        "-fx-text-fill: " + TEXT_WHITE + ";" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-size: 14px;" +
                        "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-background-radius: 8;" +
                        "-fx-border-radius: 8;" +
                        "-fx-padding: 12 25;" +
                        "-fx-cursor: hand;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.5), 8, 0, 0, 3);");
        addEnhancedButtonAnimation(saveBtn);

        saveBtn.setOnAction(e -> {
            Map<String, String> storeData = new HashMap<>();
            storeFieldMap.forEach((key, field) -> storeData.put(key, field.getText().trim()));
            Database.saveStoreProfile(storeData);

            // Enhanced success feedback
            saveBtn.setText("✅ Saved!");
            Timeline resetText = new Timeline(
                    new KeyFrame(Duration.millis(2000), event -> saveBtn.setText("💾 Save Changes")));
            resetText.play();
        });

        buttonBox.getChildren().addAll(cancelBtn, saveBtn);
        return buttonBox;
    }

    // Enhanced Animation Methods with subtle effects
    private void addEnhancedButtonAnimation(Button button) {
        ScaleTransition buttonScale = new ScaleTransition(Duration.millis(150), button);

        button.setOnMouseEntered(e -> {
            if (button.getStyle().contains(ACCENT_RED)) {
                button.setStyle(button.getStyle()
                        .replace("linear-gradient(to bottom, " + ACCENT_RED + ", " + DARK_RED + ")",
                                "linear-gradient(to bottom, " + BRIGHT_RED + ", " + ACCENT_RED + ")"));
            } else {
                button.setStyle(button.getStyle()
                        .replace("linear-gradient(to bottom, " + MEDIUM_GRAY + ", " + DARK_GRAY + ")",
                                "linear-gradient(to bottom, " + LIGHT_GRAY + ", " + MEDIUM_GRAY + ")"));
            }
            buttonScale.setToX(1.05);
            buttonScale.setToY(1.05);
            buttonScale.play();
        });

        button.setOnMouseExited(e -> {
            if (button.getText().contains("Save") || button.getText().contains("LOG OUT")) {
                button.setStyle(button.getStyle()
                        .replace("linear-gradient(to bottom, " + BRIGHT_RED + ", " + ACCENT_RED + ")",
                                "linear-gradient(to bottom, " + ACCENT_RED + ", " + DARK_RED + ")"));
            } else {
                button.setStyle(button.getStyle()
                        .replace("linear-gradient(to bottom, " + LIGHT_GRAY + ", " + MEDIUM_GRAY + ")",
                                "linear-gradient(to bottom, " + MEDIUM_GRAY + ", " + DARK_GRAY + ")"));
            }
            buttonScale.setToX(1.0);
            buttonScale.setToY(1.0);
            buttonScale.play();
        });
    }

    private void addEnhancedTextFieldAnimation(TextField textField) {
        textField.setOnMouseEntered(e -> {
            textField.setStyle(textField.getStyle()
                    .replace("-fx-border-color: " + BORDER_GRAY + ";", "-fx-border-color: " + ACCENT_RED + ";"));
        });

        textField.setOnMouseExited(e -> {
            if (!textField.isFocused()) {
                textField.setStyle(textField.getStyle()
                        .replace("-fx-border-color: " + ACCENT_RED + ";", "-fx-border-color: " + BORDER_GRAY + ";"));
            }
        });

        textField.focusedProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal) {
                textField.setStyle(textField.getStyle()
                        .replace("-fx-border-color: " + BORDER_GRAY + ";", "-fx-border-color: " + ACCENT_RED + ";")
                        .replace("-fx-border-width: 1;", "-fx-border-width: 2;"));
            } else {
                textField.setStyle(textField.getStyle()
                        .replace("-fx-border-color: " + ACCENT_RED + ";", "-fx-border-color: " + BORDER_GRAY + ";")
                        .replace("-fx-border-width: 2;", "-fx-border-width: 1;"));
            }
        });
    }

    private void createTransition(Runnable action) {
        Timeline transition = new Timeline(
                new KeyFrame(Duration.millis(200), e -> action.run()));
        transition.play();
    }

    public void loadVendorProfileData() {
        LoginModelVendor lg = new LoginModelVendor();
        String company = lg.getCompany(); // Make sure this returns the vendor's company name

        Map<String, Object> vendorData = Database.getVendorProfile(company);

        for (Map.Entry<String, Object> entry : vendorData.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue().toString();

            if (storeFieldMap.containsKey(key)) {
                storeFieldMap.get(key).setText(value);
            }
        }

        // Load vendor profile image
        if (vendorData.containsKey("vendorImage")) {
            String imgUrl = vendorData.get("vendorImage").toString();
            try {
                Image image = new Image(imgUrl);
                Circle profilePic = new Circle(50);
                profilePic.setFill(new ImagePattern(image));
                profilePic.setStroke(Color.valueOf(ACCENT_RED));
                profilePic.setStrokeWidth(3);
                profileBox.getChildren().clear();
                profileBox.getChildren().add(profilePic);
            } catch (Exception e) {
                System.out.println("Failed to load profile image: " + e.getMessage());
            }
        }
    }

    // Navigation methods (preserved from original)
    void initializeDashbord() {
        VendorDashboard vd = new VendorDashboard();
        vd.setVdStage(spStage);
        vdScene = new Scene(vd.createVendorPage(), 1500, 800);
        vd.setVdScene(spScene);
    }

    void initializeRatings() {
        Ratings rt = new Ratings();
        rt.setRtStage(spStage);
        rtScene = new Scene(rt.createRatingPage(), 1500, 800);
        rt.setRtScene(rtScene);
    }

    void initializeLogIn() {
        LoginPage lg = new LoginPage();
        lg.setLoginStage(spStage);
        loginScene = new Scene(lg.createLoginPage(), 1500, 800);
        lg.setLoginScene(loginScene);
    }
}

// package com.hardify.View.Vendor;

// import javafx.stage.FileChooser;
// import javafx.stage.Stage;

// import java.io.File;
// import java.util.HashMap;
// import java.util.Map;

// import com.hardify.Model.LoginModelVendor;
// import com.hardify.View.LoginPage;
// import com.hardify.controller.Database;

// import javafx.geometry.*;
// import javafx.scene.Scene;
// import javafx.scene.control.*;
// import javafx.scene.image.*;
// import javafx.scene.layout.*;
// import javafx.scene.paint.Color;
// import javafx.scene.paint.ImagePattern;
// import javafx.scene.shape.Circle;
// import javafx.scene.text.Font;

// public class StoreProfileUI {
// Scene spScene, vdScene, rtScene, loginScene;
// Stage spStage;
// String imgUrl;
// private Map<String, TextField> storeFieldMap = new HashMap<>();
// StackPane profileBox = new StackPane();

// public Scene getSpScene() {
// return spScene;
// }

// public void setSpScene(Scene spScene) {
// this.spScene = spScene;
// }

// public Stage getSpStage() {
// return spStage;
// }

// public void setSpStage(Stage spStage) {
// this.spStage = spStage;
// }

// public BorderPane createStoreProfileUI(Runnable rn) {
// BorderPane root = new BorderPane();
// root.setStyle("-fx-background-color: #0F0F0F;");

// // Left sidebar
// VBox sidebar = new VBox(15);
// sidebar.setPadding(new Insets(20));
// sidebar.setPrefWidth(200);
// sidebar.setStyle("-fx-background-color: #1C1C1C;");

// // Center content
// VBox content = new VBox(20);
// content.setPadding(new Insets(20));
// content.setStyle("-fx-background-color: #0F0F0F;");

// HBox topBar = new HBox(20);
// topBar.setPadding(new Insets(20, 20, 10, 20));
// topBar.setAlignment(Pos.CENTER_LEFT);
// topBar.setStyle("-fx-background-color : black");

// Button backButton = new Button("Back");
// backButton.setStyle("-fx-background-color: black, -fx-text-fill: orange,
// -fx-font-size: 14");
// backButton.setOnAction(e -> {
// /*
// * initializeDashbord();
// * spStage.setScene(vdScene);
// */
// rn.run();
// });
// Label title = new Label("Store Profile");
// title.setTextFill(Color.WHITE);
// title.setFont(Font.font("Arial", 30));

// topBar.getChildren().addAll(backButton, title);

// Label subtitle = new Label(
// "Manage your store's information, contact details, operating hours, and
// branding assets.");
// subtitle.setTextFill(Color.GRAY);
// subtitle.setFont(Font.font("Arial", 20));

// // Branding Section (Left Panel)
// VBox brandingBox = new VBox(20);
// brandingBox.setStyle("-fx-background-color: #1C1C1C; -fx-padding: 20;
// -fx-background-radius: 10;");
// brandingBox.setPrefWidth(250);

// // Store Logo
// // ImageView logoView = new ImageView(new
// // Image("https://via.placeholder.com/80"));
// // logoView.setFitWidth(80);
// // logoView.setFitHeight(80);
// // logoView.setPreserveRatio(true);

// Button uploadLogo = new Button("Upload Logo");
// uploadLogo.setOnAction(e -> {
// FileChooser fp = new FileChooser();
// fp.setTitle("Select Profile Image");
// File file = fp.showOpenDialog(spStage);

// if (file != null) {
// try {
// Image image = new Image(file.toURI().toString());
// if (image.isError()) {
// System.out.println("Image loading failed : " +
// image.getException().getMessage());
// } else {
// Circle profilePic = new Circle();
// profilePic.setFill(new ImagePattern(image));
// imgUrl = file.toURI().toString();
// profileBox.getChildren().add(profilePic);
// LoginModelVendor lg = new LoginModelVendor();
// Database.addVendorProfileImg(lg.getCompany(), imgUrl);
// }
// } catch (Exception ex) {
// ex.printStackTrace();
// }
// } else {
// System.out.println("No file selected.");
// }
// });

// profileBox.setPrefSize(80, 80);
// profileBox.setStyle("-fx-background-color : Grey ; -fx-border-radius : 10");

// Button logOut = new Button("LOG OUT");
// logOut.setOnAction(e -> {
// initializeLogIn();
// spStage.setScene(loginScene);
// });

// VBox logoSection = new VBox(10, new Label("Store Logo"), profileBox,
// uploadLogo, logOut);
// logoSection.setStyle("-fx-text-fill: white;");
// logoSection.setAlignment(Pos.CENTER_LEFT);

// // Store Banner
// // Label ratings = new Label("Ratings and Review");
// // ratings.setStyle("-fx-font-size: 20; -fx-border-color: gray;
// // -fx-border-width: 2px; -fx-padding : 7px;");
// // ratings.setOnMouseClicked(e->{
// // initializeRatings();
// // spStage.setScene(rtScene);
// // });

// // VBox bannerSection = new VBox(20, ratings);
// // bannerSection.setAlignment(Pos.CENTER_LEFT);

// brandingBox.getChildren().addAll(logoSection);

// // Right Panels
// VBox rightPanels = new VBox(20);
// rightPanels.setPrefWidth(600);

// rightPanels.getChildren().addAll(
// createFormSection("Store Information", new String[][] {
// { "Store Name", "" },
// { "Category", "" },
// { "Description", "" }
// }, "info"),

// createFormSection("Contact", new String[][] {
// { "Email", "" },
// { "Phone", "" },
// { "Website", "" },
// { "Social Links", "" }
// }, "contact"),

// createFormSection("Hours", new String[][] {
// { "Weekdays", "" },
// { "Saturday", "" },
// { "Sunday", "" },
// { "Holidays", "" }
// }, "hours"));

// // Buttons
// HBox buttonBox = new HBox(10);
// buttonBox.setAlignment(Pos.CENTER_RIGHT);
// Button cancelBtn = new Button("Cancel");
// Button saveBtn = new Button("Save Changes");
// saveBtn.setStyle("-fx-background-color: orange;");
// saveBtn.setOnAction(e -> {
// Map<String, String> storeData = new HashMap<>();
// storeFieldMap.forEach((key, field) -> storeData.put(key,
// field.getText().trim()));
// Database.saveStoreProfile(storeData);
// });
// buttonBox.getChildren().addAll(cancelBtn, saveBtn);

// rightPanels.getChildren().add(buttonBox);

// // Layout: branding on left, forms on right
// HBox formLayout = new HBox(20, brandingBox, rightPanels);

// content.getChildren().addAll(topBar, subtitle, formLayout);

// // Set layout
// // root.setLeft(sidebar);
// ScrollPane scrollPane = new ScrollPane(content);
// scrollPane.setFitToWidth(true);
// scrollPane.setStyle("-fx-background : black");
// root.setCenter(scrollPane);

// // loadVendorProfileData(); // To pre-fill the form

// return root;

// }

// /*
// * private Label createSidebarLabel(String text, int size, boolean highlight)
// {
// * Label label = new Label(text);
// * label.setFont(Font.font("Arial", size));
// * label.setTextFill(highlight ? Color.ORANGE : Color.LIGHTGRAY);
// * return label;
// * }
// *
// * private Label createSectionTitle(String title) {
// * Label label = new Label(title);
// * label.setTextFill(Color.WHITE);
// * label.setFont(Font.font("Arial", 16));
// * return label;
// * }
// */

// private VBox createFormSection(String title, String[][] fields, String
// keyPrefix) {
// VBox section = new VBox(10);
// section.setStyle("-fx-background-color: #1C1C1C; -fx-padding: 15;
// -fx-background-radius: 10;");

// Label sectionTitle = new Label(title);
// sectionTitle.setTextFill(Color.WHITE);
// sectionTitle.setFont(Font.font("Arial", 16));

// VBox formFields = new VBox(10);
// for (String[] pair : fields) {
// Label label = new Label(pair[0]);
// label.setTextFill(Color.LIGHTGRAY);
// TextField textField = new TextField(pair[1]);
// textField.setPrefWidth(400);
// storeFieldMap.put(keyPrefix + ":" + pair[0], textField);
// formFields.getChildren().addAll(label, textField);
// }

// section.getChildren().addAll(sectionTitle, formFields);
// return section;
// }

// // public void loadVendorProfileData() {
// // LoginModelVendor lg = new LoginModelVendor();
// // String company = lg.getCompany(); // Make sure this returns correct value

// // Map<String, Object> vendorData = Database.getVendorProfile(company);

// // for (Map.Entry<String, Object> entry : vendorData.entrySet()) {
// // String key = entry.getKey();
// // String value = entry.getValue().toString();

// // if (storeFieldMap.containsKey(key)) {
// // storeFieldMap.get(key).setText(value);
// // }
// // }

// // Load vendor profile image if available
// // if (vendorData.containsKey("vendorImage")) {
// // String imgUrl = vendorData.get("vendorImage").toString();
// // try {
// // Image image = new Image(imgUrl);
// // Circle profilePic = new Circle(40); // 40 radius
// // profilePic.setFill(new ImagePattern(image));
// // profilePic.setStroke(Color.GRAY);
// // profilePic.setStrokeWidth(1);
// // profileBox.getChildren().clear(); // Add this field at class level if not
// already
// // profileBox.getChildren().add(profilePic);
// // } catch (Exception e) {
// // System.out.println("Failed to load profile image: " + e.getMessage());
// // }
// // }
// // }

// void initializeDashbord() {
// VendorDashboard vd = new VendorDashboard();
// vd.setVdStage(spStage);
// vdScene = new Scene(vd.createVendorPage(), 1000, 800);
// vd.setVdScene(spScene);
// }

// void initializeRatings() {
// Ratings rt = new Ratings();
// rt.setRtStage(spStage);
// rtScene = new Scene(rt.createRatingPage(), 1000, 800);
// rt.setRtScene(rtScene);

// }

// void initializeLogIn() {
// LoginPage lg = new LoginPage();
// lg.setLoginStage(spStage);
// loginScene = new Scene(lg.createLoginPage(), 1000, 800);
// lg.setLoginScene(loginScene);
// }
// /*
// * void backbtn(){
// * spStage.setScene(spScene);
// * }
// */
// }
