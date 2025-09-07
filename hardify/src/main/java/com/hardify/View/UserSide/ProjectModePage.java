package com.hardify.View.UserSide;

import javafx.animation.*;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;
import org.json.JSONArray;
import org.json.JSONObject;
import java.awt.Desktop;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URLEncoder;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ProjectModePage {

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

    Stage pmStage;
    Scene pmScene, pfScene, aScene, nsScene, pdScene, cScene;
    VBox productsBox = new VBox();

    // Add these as class fields to maintain references
    private Label estimateTitle;
    private Label totalCost;

    // Your Gemini API Key
    private static final String GEMINI_API_KEY = "AIzaSyC6eO8x_MK-MyD5hBcbg1-QA43r4_MRWzA";

    public Stage getPmStage() {
        return pmStage;
    }

    public void setPmStage(Stage pmStage) {
        this.pmStage = pmStage;
    }

    public Scene getPmScene() {
        return pmScene;
    }

    public void setPmScene(Scene pmScene) {
        this.pmScene = pmScene;
    }

    public VBox createProjectModePage(Runnable rn) {
        // Enhanced Top Navigation Bar with dark theme
        HBox topBar = createEnhancedTopBar();

        // Enhanced Main Content Area with dark theme
        HBox centerArea = createEnhancedCenterArea();

        // Enhanced Prompt Area with dark theme
        HBox promptArea = createEnhancedPromptArea();

        // Enhanced Main Layout with professional background
        VBox mainLayout = new VBox(0);
        mainLayout.setAlignment(Pos.TOP_CENTER);
        mainLayout.setStyle(
                "-fx-background-color: linear-gradient(to bottom, " + PRIMARY_BLACK + " 0%, " +
                        SECONDARY_BLACK + " 50%, " + PRIMARY_BLACK + " 100%);");
        mainLayout.getChildren().addAll(topBar, centerArea, promptArea);

        // Simple page fade-in animation
        FadeTransition fadeIn = new FadeTransition(Duration.millis(800), mainLayout);
        fadeIn.setFromValue(0.0);
        fadeIn.setToValue(1.0);
        fadeIn.play();

        return mainLayout;
    }

    private HBox createEnhancedTopBar() {
        HBox topBar = new HBox(25);
        topBar.setPadding(new Insets(20, 40, 20, 40));
        topBar.setStyle(
                "-fx-background-color: linear-gradient(135deg, " + DARK_GRAY + " 0%, " + SECONDARY_BLACK + " 50%, "
                        + MEDIUM_GRAY + " 100%);" +
                        "-fx-border-color: " + BORDER_GRAY + ";" +
                        "-fx-border-width: 0 0 2 0;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.8), 10, 0, 0, 5);");
        topBar.setAlignment(Pos.CENTER_LEFT);

        // Enhanced Logo with red glow
        ImageView logoimgV = new ImageView(new Image("Assets\\Images\\Logo.jpg"));
        logoimgV.setFitHeight(40);
        logoimgV.setFitWidth(40);
        logoimgV.setStyle("-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 15, 0.7, 0, 0);");

        // Simple logo hover animation (no rotation)
        ScaleTransition logoScale = new ScaleTransition(Duration.millis(200), logoimgV);
        logoimgV.setOnMouseEntered(e -> {
            logoScale.setToX(1.1);
            logoScale.setToY(1.1);
            logoScale.play();
        });
        logoimgV.setOnMouseExited(e -> {
            logoScale.setToX(1.0);
            logoScale.setToY(1.0);
            logoScale.play();
        });

        // Enhanced Navigation Labels with dark theme
        Label dashBoard = createEnhancedNavLabel("DASHBOARD", false, () -> {
            initializeDashBoard();
            pmStage.setScene(pdScene);
        });
        Label profile = createEnhancedNavLabel("PROFILE", false, () -> {
            initializeProfile();
            pmStage.setScene(pfScene);
        });
        Label projectMode = createEnhancedNavLabel("PROJECT MODE", true, null);
        Label assistantTool = createEnhancedNavLabel("ASSISTANT TOOL", false, () -> {
            initializeAssistantMode();
            pmStage.setScene(aScene);
        });

        // Enhanced Search Field matching theme
        TextField searchField = createEnhancedSearchField();
        searchField.setPromptText("🔍  Search projects...");
        searchField.setPrefWidth(250);

        Button searchbt = createEnhancedButton("SEARCH", ACCENT_RED);
        searchbt.setOnAction(e -> {
            initializeNameOfShopPage();
            pmStage.setScene(nsScene);
        });

        // Enhanced Cart Button
        Button goToCart = createEnhancedButton("🛒 CART", BRIGHT_RED);
        goToCart.setOnAction(e -> {
            initializeCart();
            pmStage.setScene(cScene);
        });

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        topBar.getChildren().addAll(logoimgV, dashBoard, profile, projectMode, assistantTool,
                spacer, searchField, searchbt, goToCart);

        return topBar;
    }

    private HBox createEnhancedCenterArea() {
        HBox centerArea = new HBox(30);
        centerArea.setPadding(new Insets(40, 40, 30, 40));
        centerArea.setAlignment(Pos.CENTER);

        // Enhanced Products Container with dark theme
        VBox productsContainer = new VBox(20);
        productsContainer.setAlignment(Pos.TOP_CENTER);

        // Products Header with white text
        VBox productsHeader = new VBox(10);
        productsHeader.setAlignment(Pos.CENTER);
        productsHeader.setPadding(new Insets(20, 20, 0, 20));

        Text headerTitle = new Text("Project Tools & Materials");
        headerTitle.setStyle(
                "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-size: 20px;" +
                        "-fx-fill: " + TEXT_WHITE + ";" +
                        "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 3, 0.3, 1, 1);");

        Region headerUnderline = new Region();
        headerUnderline.setPrefHeight(2);
        headerUnderline.setPrefWidth(150);
        headerUnderline.setStyle(
                "-fx-background-color: linear-gradient(to right, " + ACCENT_RED + ", " + BRIGHT_RED + ");" +
                        "-fx-background-radius: 1;");

        productsHeader.getChildren().addAll(headerTitle, headerUnderline);

        // Enhanced Products Box with dark theme
        productsBox = new VBox(15);
        productsBox.setStyle(
                "-fx-background-color: " + CARD_BACKGROUND + ";" +
                        "-fx-border-color: " + BORDER_GRAY + ";" +
                        "-fx-border-width: 1;" +
                        "-fx-background-radius: 20;" +
                        "-fx-border-radius: 20;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.6), 20, 0, 0, 8);" +
                        "-fx-padding: 25;");
        productsBox.setPrefSize(500, 400);
        productsBox.setAlignment(Pos.TOP_LEFT);

        Label productLabel = new Label("🔧 Waiting for project details...");
        productLabel.setStyle(
                "-fx-text-fill: " + TEXT_MEDIUM_GRAY + ";" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-size: 16px;" +
                        "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-padding: 20;");
        productsBox.getChildren().add(productLabel);

        ScrollPane scrollPane = new ScrollPane(productsBox);
        scrollPane.setFitToWidth(true);
        scrollPane.setPrefSize(500, 400);
        scrollPane.setStyle(
                "-fx-background-color: transparent;" +
                        "-fx-background: transparent;" +
                        "-fx-background-radius: 20;");
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);

        productsContainer.getChildren().addAll(productsHeader, scrollPane);

        // Enhanced Estimate Container with dark theme
        VBox estimateContainer = new VBox(20);
        estimateContainer.setAlignment(Pos.TOP_CENTER);

        // Estimate Header with white text
        VBox estimateHeader = new VBox(10);
        estimateHeader.setAlignment(Pos.CENTER);
        estimateHeader.setPadding(new Insets(20, 20, 0, 20));

        Text estimateHeaderTitle = new Text("Cost Estimation");
        estimateHeaderTitle.setStyle(
                "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-size: 20px;" +
                        "-fx-fill: " + TEXT_WHITE + ";" +
                        "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 3, 0.3, 1, 1);");

        Region estimateUnderline = new Region();
        estimateUnderline.setPrefHeight(2);
        estimateUnderline.setPrefWidth(120);
        estimateUnderline.setStyle(
                "-fx-background-color: linear-gradient(to right, " + ACCENT_RED + ", " + BRIGHT_RED + ");" +
                        "-fx-background-radius: 1;");

        estimateHeader.getChildren().addAll(estimateHeaderTitle, estimateUnderline);

        VBox estimateBox = new VBox(20);
        estimateBox.setStyle(
                "-fx-background-color: " + CARD_BACKGROUND + ";" +
                        "-fx-border-color: " + BORDER_GRAY + ";" +
                        "-fx-border-width: 1;" +
                        "-fx-background-radius: 20;" +
                        "-fx-border-radius: 20;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.6), 20, 0, 0, 8);" +
                        "-fx-padding: 25;");
        estimateBox.setPrefSize(350, 400);
        estimateBox.setAlignment(Pos.TOP_CENTER);

        // Initialize the class fields with dark theme
        estimateTitle = new Label("💰 Estimated Cost: ₹000/-");
        estimateTitle.setStyle(
                "-fx-background-color: " + ACCENT_RED + ";" +
                        "-fx-text-fill: " + TEXT_WHITE + ";" +
                        "-fx-padding: 15 20 15 20;" +
                        "-fx-background-radius: 15;" +
                        "-fx-font-size: 16px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-effect: dropshadow(gaussian, " + DARK_RED + ", 8, 0.3, 0, 3);");

        // Enhanced Subtotal Section with dark theme
        VBox subtotalSection = new VBox(10);
        subtotalSection.setStyle(
                "-fx-background-color: " + MEDIUM_GRAY + ";" +
                        "-fx-background-radius: 10;" +
                        "-fx-padding: 15;");

        Label subtotalLabel = new Label("📊 Cost Breakdown");
        subtotalLabel.setStyle(
                "-fx-text-fill: " + TEXT_WHITE + ";" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-size: 14px;" +
                        "-fx-font-family: 'Segoe UI', 'Arial';");

        Label materialsLabel = new Label("• Materials & Tools");
        materialsLabel.setStyle(
                "-fx-text-fill: " + TEXT_LIGHT_GRAY + ";" +
                        "-fx-font-size: 12px;" +
                        "-fx-font-family: 'Segoe UI', 'Arial';");

        Label laborLabel = new Label("• Estimated Labor");
        laborLabel.setStyle(
                "-fx-text-fill: " + TEXT_LIGHT_GRAY + ";" +
                        "-fx-font-size: 12px;" +
                        "-fx-font-family: 'Segoe UI', 'Arial';");

        subtotalSection.getChildren().addAll(subtotalLabel, materialsLabel, laborLabel);

        // Initialize the class field with red theme
        totalCost = new Label("🎯 Total Cost: ₹000/-");
        totalCost.setStyle(
                "-fx-background-color: " + BRIGHT_RED + ";" +
                        "-fx-text-fill: " + TEXT_WHITE + ";" +
                        "-fx-padding: 12 18 12 18;" +
                        "-fx-background-radius: 12;" +
                        "-fx-font-size: 16px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-effect: dropshadow(gaussian, " + DARK_RED + ", 8, 0.3, 0, 3);");

        // Buy Now Button with enhanced styling
        Button buyNowBtn = createEnhancedButton("Proceed", ACCENT_RED);
        buyNowBtn.setOnAction(e -> {
            initializeNameOfShopPage();
            pmStage.setScene(nsScene);
        });

        // Action Buttons with dark theme
        HBox actionButtons = new HBox(10);
        actionButtons.setAlignment(Pos.CENTER);

        // Button saveProject = createEnhancedButton("💾 Save Project", MEDIUM_GRAY);
        Button shareProject = createEnhancedButton("📤 Share", LIGHT_GRAY);

        shareProject.setOnAction(e -> {
            try {
                // Example 1: Open WhatsApp Web with pre-filled message
                String message = "Check out this project from Hardify!";
                String url = "https://wa.me/?text=" + URLEncoder.encode(message, "UTF-8");

                // Example 2: Open email client
                // String url = "mailto:?subject=Project%20Share&body=" +
                // URLEncoder.encode(message, "UTF-8");

                // Open in browser
                Desktop.getDesktop().browse(new URI(url));

            } catch (Exception ex) {
                System.out.println("Error opening external app: " + ex.getMessage());
            }
        });

        actionButtons.getChildren().addAll(shareProject);

        estimateBox.getChildren().addAll(estimateTitle, subtotalSection, totalCost, buyNowBtn, actionButtons);
        estimateContainer.getChildren().addAll(estimateHeader, estimateBox);

        centerArea.getChildren().addAll(productsContainer, estimateContainer);
        return centerArea;
    }

    private HBox createEnhancedPromptArea() {
        HBox promptArea = new HBox(20);
        promptArea.setPadding(new Insets(30, 40, 40, 40));
        promptArea.setStyle(
                "-fx-background-color: linear-gradient(135deg, " + DARK_GRAY + " 0%, " + CARD_BACKGROUND + " 50%, "
                        + MEDIUM_GRAY + " 100%);" +
                        "-fx-background-radius: 25 25 0 0;" +
                        "-fx-border-color: " + BORDER_GRAY + ";" +
                        "-fx-border-width: 1 1 0 1;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.6), 15, 0, 0, -5);");
        promptArea.setAlignment(Pos.CENTER);

        // Enhanced Prompt Icon and Label with white text
        VBox promptLabelSection = new VBox(5);
        promptLabelSection.setAlignment(Pos.CENTER);

        Text promptIcon = new Text("🚀");
        promptIcon.setStyle("-fx-font-size: 24px;");

        Label promptLabel = new Label("Describe Your Project:");
        promptLabel.setStyle(
                "-fx-text-fill: " + TEXT_WHITE + ";" +
                        "-fx-font-size: 16px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 3, 0.3, 1, 1);");

        promptLabelSection.getChildren().addAll(promptIcon, promptLabel);

        // Enhanced Prompt Field with dark theme
        TextField promptField = new TextField();
        promptField.setPromptText("e.g., 'Build a wooden bookshelf', 'Install kitchen cabinets'...");
        promptField.setPrefWidth(400);
        promptField.setStyle(
                "-fx-background-color: " + INPUT_BACKGROUND + ";" +
                        "-fx-border-color: " + BORDER_GRAY + ";" +
                        "-fx-border-width: 2;" +
                        "-fx-background-radius: 25;" +
                        "-fx-border-radius: 25;" +
                        "-fx-padding: 15 25 15 25;" +
                        "-fx-font-size: 14px;" +
                        "-fx-text-fill: " + TEXT_WHITE + ";" +
                        "-fx-prompt-text-fill: " + TEXT_MEDIUM_GRAY + ";" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 8, 0, 0, 3);");

        ScaleTransition fieldScale = new ScaleTransition(Duration.millis(150), promptField);

        promptField.setOnMouseEntered(e -> {
            if (!promptField.isFocused()) {
                promptField.setStyle(
                        "-fx-background-color: " + MEDIUM_GRAY + ";" +
                                "-fx-border-color: " + ACCENT_RED + ";" +
                                "-fx-border-width: 2;" +
                                "-fx-background-radius: 25;" +
                                "-fx-border-radius: 25;" +
                                "-fx-padding: 15 25 15 25;" +
                                "-fx-font-size: 14px;" +
                                "-fx-text-fill: " + TEXT_WHITE + ";" +
                                "-fx-prompt-text-fill: " + TEXT_LIGHT_GRAY + ";" +
                                "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 12, 0.3, 0, 3);");
                fieldScale.setToX(1.02);
                fieldScale.setToY(1.02);
                fieldScale.play();
            }
        });

        promptField.setOnMouseExited(e -> {
            if (!promptField.isFocused()) {
                promptField.setStyle(
                        "-fx-background-color: " + INPUT_BACKGROUND + ";" +
                                "-fx-border-color: " + BORDER_GRAY + ";" +
                                "-fx-border-width: 2;" +
                                "-fx-background-radius: 25;" +
                                "-fx-border-radius: 25;" +
                                "-fx-padding: 15 25 15 25;" +
                                "-fx-font-size: 14px;" +
                                "-fx-text-fill: " + TEXT_WHITE + ";" +
                                "-fx-prompt-text-fill: " + TEXT_MEDIUM_GRAY + ";" +
                                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 8, 0, 0, 3);");
                fieldScale.setToX(1.0);
                fieldScale.setToY(1.0);
                fieldScale.play();
            }
        });

        promptField.focusedProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal) {
                promptField.setStyle(
                        "-fx-background-color: " + MEDIUM_GRAY + ";" +
                                "-fx-border-color: " + BRIGHT_RED + ";" +
                                "-fx-border-width: 2;" +
                                "-fx-background-radius: 25;" +
                                "-fx-border-radius: 25;" +
                                "-fx-padding: 15 25 15 25;" +
                                "-fx-font-size: 14px;" +
                                "-fx-text-fill: " + TEXT_WHITE + ";" +
                                "-fx-prompt-text-fill: " + TEXT_LIGHT_GRAY + ";" +
                                "-fx-effect: dropshadow(gaussian, " + BRIGHT_RED + ", 15, 0.4, 0, 3);");
            }
        });

        // Enhanced Add Prompt Button
        Button addPrompt = createEnhancedButton("✨ Generate Plan", ACCENT_RED);

        // Fixed: Now using the class field references
        addPrompt.setOnAction(e -> {
            String prompt = promptField.getText().trim();
            if (!prompt.isEmpty()) {
                callGeminiAPI(prompt, productsBox, estimateTitle, totalCost);
            }
        });

        promptArea.getChildren().addAll(promptLabelSection, promptField, addPrompt);
        return promptArea;
    }

    // Original Gemini API Call - Preserved exactly with enhanced UI updates
    private void callGeminiAPI(String projectPrompt, VBox productsBox, Label estimateTitle, Label totalCost) {
        try {
            Platform.runLater(() -> {
                productsBox.getChildren().clear();

                // Enhanced loading state with dark theme
                VBox loadingBox = new VBox(15);
                loadingBox.setAlignment(Pos.CENTER);
                loadingBox.setPadding(new Insets(40));

                Text loadingIcon = new Text("⚡");
                loadingIcon.setStyle("-fx-font-size: 32px;");

                // Simple loading animation (no infinite rotation)
                ScaleTransition loadingPulse = new ScaleTransition(Duration.millis(1000), loadingIcon);
                loadingPulse.setFromX(1.0);
                loadingPulse.setFromY(1.0);
                loadingPulse.setToX(1.2);
                loadingPulse.setToY(1.2);
                loadingPulse.setCycleCount(3);
                loadingPulse.setAutoReverse(true);
                loadingPulse.play();

                Label loadingLabel = new Label("Generating project plan...");
                loadingLabel.setStyle(
                        "-fx-text-fill: " + ACCENT_RED + ";" +
                                "-fx-font-size: 16px;" +
                                "-fx-font-weight: bold;" +
                                "-fx-font-family: 'Segoe UI', 'Arial';");

                loadingBox.getChildren().addAll(loadingIcon, loadingLabel);
                productsBox.getChildren().add(loadingBox);
            });

            HttpClient client = HttpClient.newHttpClient();
            JSONObject textPart = new JSONObject();
            textPart.put("text", "My project is: " + projectPrompt +
                    ". Suggest a realistic list of 5 tools or materials needed and an approximate total cost in INR.\n"
                    +
                    "Format it like this:\n\n" +
                    "Tools:\n" +
                    "- Power Drill\n" +
                    "- Modular kitchen cabinets\n" +
                    "- ...\n" +
                    "Estimated Cost: ₹50000/-");

            JSONArray parts = new JSONArray();
            parts.put(textPart);

            JSONObject contentItem = new JSONObject();
            contentItem.put("parts", parts);

            JSONArray contents = new JSONArray();
            contents.put(contentItem);

            JSONObject body = new JSONObject();
            body.put("contents", contents);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(new URI(
                            "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.0-flash:generateContent?key="
                                    + GEMINI_API_KEY))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(body.toString()))
                    .build();

            client.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                    .thenApply(HttpResponse::body)
                    .thenAccept(responseBody -> {
                        try {
                            JSONObject json = new JSONObject(responseBody);
                            JSONArray candidates = json.getJSONArray("candidates");
                            System.out.println(candidates);
                            JSONObject firstCandidate = candidates.getJSONObject(0);
                            JSONObject content = firstCandidate.getJSONObject("content");
                            JSONArray contentParts = content.getJSONArray("parts");
                            String resultText = contentParts.getJSONObject(0).getString("text");

                            // Parse response
                            String[] lines = resultText.split("\n");
                            StringBuilder toolsList = new StringBuilder();
                            String[] cost = { "₹000/-" };

                            for (String line : lines) {
                                if (line.toLowerCase().contains("estimated cost:")) {
                                    int index = line.indexOf("₹");
                                    if (index != -1) {
                                        cost[0] = line.substring(index).trim();
                                    } else {
                                        String numbers = line.replaceAll("[^0-9]", "");
                                        if (!numbers.isEmpty()) {
                                            cost[0] = "₹" + numbers;
                                        }
                                    }
                                } else if (line.trim().startsWith("-")) {
                                    toolsList.append(line.trim()).append("\n");
                                }
                            }

                            String[] tools = toolsList.toString().split("\n");

                            Platform.runLater(() -> {
                                productsBox.getChildren().clear();

                                // Enhanced results display with dark theme
                                Label productLabel = new Label("🔧 Required Tools & Materials:");
                                productLabel.setStyle(
                                        "-fx-text-fill: " + TEXT_WHITE + ";" +
                                                "-fx-font-weight: bold;" +
                                                "-fx-font-size: 16px;" +
                                                "-fx-font-family: 'Segoe UI', 'Arial';" +
                                                "-fx-padding: 0 0 15 0;");
                                productsBox.getChildren().add(productLabel);

                                int toolIndex = 0;
                                for (String tool : tools) {
                                    if (!tool.isBlank()) {
                                        HBox toolItem = new HBox(10);
                                        toolItem.setAlignment(Pos.CENTER_LEFT);
                                        toolItem.setPadding(new Insets(8, 0, 8, 0));
                                        toolItem.setStyle(
                                                "-fx-background-color: " + MEDIUM_GRAY + ";" +
                                                        "-fx-background-radius: 8;" +
                                                        "-fx-padding: 12 15 12 15;");

                                        Text bulletPoint = new Text("•");
                                        bulletPoint.setStyle(
                                                "-fx-fill: " + ACCENT_RED + ";" +
                                                        "-fx-font-size: 16px;" +
                                                        "-fx-font-weight: bold;");

                                        Label toolLabel = new Label(tool.replaceFirst("^-\\s*", ""));
                                        toolLabel.setStyle(
                                                "-fx-text-fill: " + TEXT_WHITE + ";" +
                                                        "-fx-font-size: 14px;" +
                                                        "-fx-font-family: 'Segoe UI', 'Arial';");

                                        toolItem.getChildren().addAll(bulletPoint, toolLabel);

                                        // Simple staggered animation for each tool
                                        toolItem.setOpacity(0.0);
                                        toolItem.setTranslateX(-20);

                                        FadeTransition toolFade = new FadeTransition(Duration.millis(400), toolItem);
                                        toolFade.setFromValue(0.0);
                                        toolFade.setToValue(1.0);
                                        toolFade.setDelay(Duration.millis(100 * toolIndex));

                                        TranslateTransition toolSlide = new TranslateTransition(Duration.millis(400),
                                                toolItem);
                                        toolSlide.setFromX(-20);
                                        toolSlide.setToX(0);
                                        toolSlide.setDelay(Duration.millis(100 * toolIndex));

                                        ParallelTransition toolAnimation = new ParallelTransition(toolFade, toolSlide);
                                        toolAnimation.play();

                                        productsBox.getChildren().add(toolItem);
                                        toolIndex++;
                                    }
                                }

                                estimateTitle.setText("💰 Estimated Cost: " + cost[0]);
                                totalCost.setText("🎯 Total Cost: " + cost[0]);
                            });

                        } catch (Exception ex) {
                            ex.printStackTrace();
                            Platform.runLater(() -> {
                                productsBox.getChildren().clear();
                                Label errorLabel = new Label("❌ Error generating project plan. Please try again.");
                                errorLabel.setStyle(
                                        "-fx-text-fill: " + BRIGHT_RED + ";" +
                                                "-fx-font-size: 14px;" +
                                                "-fx-font-family: 'Segoe UI', 'Arial';" +
                                                "-fx-padding: 20;");
                                productsBox.getChildren().add(errorLabel);
                            });
                        }
                    })
                    .exceptionally(ex -> {
                        ex.printStackTrace();
                        Platform.runLater(() -> {
                            productsBox.getChildren().clear();
                            Label errorLabel = new Label("❌ Network error. Please check your connection.");
                            errorLabel.setStyle(
                                    "-fx-text-fill: " + BRIGHT_RED + ";" +
                                            "-fx-font-size: 14px;" +
                                            "-fx-font-family: 'Segoe UI', 'Arial';" +
                                            "-fx-padding: 20;");
                            productsBox.getChildren().add(errorLabel);
                        });
                        return null;
                    });

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private Label createEnhancedNavLabel(String text, boolean isActive, Runnable action) {
        Label label = new Label(text);
        label.setStyle(
                "-fx-text-fill: " + (isActive ? ACCENT_RED : TEXT_WHITE) + ";" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-size: 14px;" +
                        "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-padding: 10 15 10 15;" +
                        "-fx-background-radius: 8;" +
                        "-fx-cursor: hand;" +
                        (isActive ? "-fx-background-color: " + CARD_BACKGROUND + ";" : "") +
                        (isActive ? "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 8, 0.3, 0, 2);" : ""));

        if (action != null) {
            label.setOnMouseClicked(e -> action.run());
        }

        ScaleTransition scaleTransition = new ScaleTransition(Duration.millis(150), label);

        label.setOnMouseEntered(e -> {
            label.setStyle(
                    "-fx-text-fill: " + BRIGHT_RED + ";" +
                            "-fx-font-weight: bold;" +
                            "-fx-font-size: 14px;" +
                            "-fx-font-family: 'Segoe UI', 'Arial';" +
                            "-fx-padding: 10 15 10 15;" +
                            "-fx-background-color: " + CARD_BACKGROUND + ";" +
                            "-fx-background-radius: 8;" +
                            "-fx-cursor: hand;" +
                            "-fx-effect: dropshadow(gaussian, " + BRIGHT_RED + ", 10, 0.5, 0, 2);");
            scaleTransition.setToX(1.05);
            scaleTransition.setToY(1.05);
            scaleTransition.play();
        });

        label.setOnMouseExited(e -> {
            if (!isActive) {
                label.setStyle(
                        "-fx-text-fill: " + TEXT_WHITE + ";" +
                                "-fx-font-weight: bold;" +
                                "-fx-font-size: 14px;" +
                                "-fx-font-family: 'Segoe UI', 'Arial';" +
                                "-fx-padding: 10 15 10 15;" +
                                "-fx-background-radius: 8;" +
                                "-fx-cursor: hand;");
            } else {
                label.setStyle(
                        "-fx-text-fill: " + ACCENT_RED + ";" +
                                "-fx-font-weight: bold;" +
                                "-fx-font-size: 14px;" +
                                "-fx-font-family: 'Segoe UI', 'Arial';" +
                                "-fx-padding: 10 15 10 15;" +
                                "-fx-background-color: " + CARD_BACKGROUND + ";" +
                                "-fx-background-radius: 8;" +
                                "-fx-cursor: hand;" +
                                "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 8, 0.3, 0, 2);");
            }
            scaleTransition.setToX(1.0);
            scaleTransition.setToY(1.0);
            scaleTransition.play();
        });

        return label;
    }

    private TextField createEnhancedSearchField() {
        TextField searchField = new TextField();
        searchField.setStyle(
                "-fx-background-color: " + INPUT_BACKGROUND + ";" +
                        "-fx-border-color: " + BORDER_GRAY + ";" +
                        "-fx-border-width: 2;" +
                        "-fx-background-radius: 25;" +
                        "-fx-border-radius: 25;" +
                        "-fx-padding: 10 20 10 20;" +
                        "-fx-font-size: 14px;" +
                        "-fx-text-fill: " + TEXT_WHITE + ";" +
                        "-fx-prompt-text-fill: " + TEXT_MEDIUM_GRAY + ";" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 5, 0, 0, 2);");

        ScaleTransition fieldScale = new ScaleTransition(Duration.millis(150), searchField);

        searchField.setOnMouseEntered(e -> {
            if (!searchField.isFocused()) {
                searchField.setStyle(
                        "-fx-background-color: " + MEDIUM_GRAY + ";" +
                                "-fx-border-color: " + ACCENT_RED + ";" +
                                "-fx-border-width: 2;" +
                                "-fx-background-radius: 25;" +
                                "-fx-border-radius: 25;" +
                                "-fx-padding: 10 20 10 20;" +
                                "-fx-font-size: 14px;" +
                                "-fx-text-fill: " + TEXT_WHITE + ";" +
                                "-fx-prompt-text-fill: " + TEXT_LIGHT_GRAY + ";" +
                                "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 8, 0.3, 0, 2);");
                fieldScale.setToX(1.02);
                fieldScale.setToY(1.02);
                fieldScale.play();
            }
        });

        searchField.setOnMouseExited(e -> {
            if (!searchField.isFocused()) {
                searchField.setStyle(
                        "-fx-background-color: " + INPUT_BACKGROUND + ";" +
                                "-fx-border-color: " + BORDER_GRAY + ";" +
                                "-fx-border-width: 2;" +
                                "-fx-background-radius: 25;" +
                                "-fx-border-radius: 25;" +
                                "-fx-padding: 10 20 10 20;" +
                                "-fx-font-size: 14px;" +
                                "-fx-text-fill: " + TEXT_WHITE + ";" +
                                "-fx-prompt-text-fill: " + TEXT_MEDIUM_GRAY + ";" +
                                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 5, 0, 0, 2);");
                fieldScale.setToX(1.0);
                fieldScale.setToY(1.0);
                fieldScale.play();
            }
        });

        return searchField;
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
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.5), 8, 0, 0, 3);");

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
                            "-fx-effect: dropshadow(gaussian, " + DARK_RED + ", 12, 0.4, 0, 4);");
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
                            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.5), 8, 0, 0, 3);");
            buttonScale.setToX(1.0);
            buttonScale.setToY(1.0);
            buttonFloat.setToY(0);
            buttonScale.play();
            buttonFloat.play();
        });

        return button;
    }

    // New method to initialize Customer Billing Page
    void initializeCustomerBilling() {
        CustomerBillingPage cb = new CustomerBillingPage();
        cb.setCbStage(pmStage);

        // Create empty product list for project mode
        List<Map<String, Object>> projectProducts = new ArrayList<>();

        Scene cbScene = new Scene(cb.createCustomerBillingPage(this::backbt, projectProducts), 1500, 800);
        cb.setCbScene(cbScene);
        pmStage.setScene(cbScene);
    }

    // Original Navigation Methods - Preserved exactly
    void initializeProfile() {
        ProfilPage pf = new ProfilPage();
        pf.setPfStage(pmStage);
        pfScene = new Scene(pf.createProfilePage(this::backbt), 1500, 800);
        pf.setPfScene(pfScene);
    }

    void initializeAssistantMode() {
        AssistantModePage as = new AssistantModePage();
        as.setAsStage(pmStage);
        aScene = new Scene(as.createAssistantModePage(this::backbt), 1500, 800);
        as.setAsScene(aScene);
    }

    void initializeNameOfShopPage() {
        NameOfShopPage ns = new NameOfShopPage();
        ns.setNsStage(pmStage);
        nsScene = new Scene(ns.createNameOfShopPage(), 1500, 800);
        ns.setnScene(nsScene);
    }

    void initializeDashBoard() {
        ProductDashboard pd = new ProductDashboard();
        pd.setPdStage(pmStage);
        pdScene = new Scene(pd.createHomePage(), 1500, 800);
        pd.setPdScene(pdScene);
    }

    void initializeCart() {
        ShoppingCartPage pg = new ShoppingCartPage();
        pg.setSpStage(pmStage);
        cScene = new Scene(pg.createShoppingCart(), 1500, 800);
        pg.setSpScene(cScene);
    }

    void backbt() {
        pmStage.setScene(pmScene);
    }
}

// package com.hardify.View.UserSide;

// import javafx.animation.*;
// import javafx.application.Platform;
// import javafx.geometry.Insets;
// import javafx.geometry.Pos;
// import javafx.scene.Scene;
// import javafx.scene.control.*;
// import javafx.scene.image.Image;
// import javafx.scene.image.ImageView;
// import javafx.scene.layout.*;
// import javafx.scene.text.Text;
// import javafx.stage.Stage;
// import javafx.util.Duration;
// import org.json.JSONArray;
// import org.json.JSONObject;

// import java.net.URI;
// import java.net.http.HttpClient;
// import java.net.http.HttpRequest;
// import java.net.http.HttpResponse;
// import java.util.ArrayList;
// import java.util.List;
// import java.util.Map;

// public class ProjectModePage {
// Stage pmStage;
// Scene pmScene, pfScene, aScene, nsScene, pdScene, cScene;
// VBox productsBox = new VBox();

// // ✅ Add these as class fields to maintain references
// private Label estimateTitle;
// private Label totalCost;

// // ✅ Your Gemini API Key
// private static final String GEMINI_API_KEY =
// "AIzaSyAWpLYcObzUSN8xGo0mcpsp4bbIawGD7Zk";

// public Stage getPmStage() {
// return pmStage;
// }

// public void setPmStage(Stage pmStage) {
// this.pmStage = pmStage;
// }

// public Scene getPmScene() {
// return pmScene;
// }

// public void setPmScene(Scene pmScene) {
// this.pmScene = pmScene;
// }

// public VBox createProjectModePage(Runnable rn) {
// // Enhanced Top Navigation Bar
// HBox topBar = createEnhancedTopBar();

// // Enhanced Main Content Area
// HBox centerArea = createEnhancedCenterArea();

// // Enhanced Prompt Area
// HBox promptArea = createEnhancedPromptArea();

// // Enhanced Main Layout
// VBox mainLayout = new VBox(0);
// mainLayout.setAlignment(Pos.TOP_CENTER);
// mainLayout.setStyle(
// "-fx-background-color: linear-gradient(to bottom, #0f0f0f 0%, #1a1a1a 50%,
// #0f0f0f 100%);");
// mainLayout.getChildren().addAll(topBar, centerArea, promptArea);

// // Add page fade-in animation
// FadeTransition fadeIn = new FadeTransition(Duration.millis(1000),
// mainLayout);
// fadeIn.setFromValue(0.0);
// fadeIn.setToValue(1.0);
// fadeIn.play();

// return mainLayout;
// }

// private HBox createEnhancedTopBar() {
// HBox topBar = new HBox(25);
// topBar.setPadding(new Insets(20, 40, 20, 40));
// topBar.setStyle(
// "-fx-background-color: linear-gradient(to right, #000000, #1a1a1a, #000000);"
// +
// "-fx-border-color: #333333;" +
// "-fx-border-width: 0 0 2 0;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.8), 10, 0, 0, 5);");
// topBar.setAlignment(Pos.CENTER_LEFT);

// // Enhanced Logo
// ImageView logoimgV = new ImageView(new Image("Assets\\Images\\Logo.jpg"));
// logoimgV.setFitHeight(40);
// logoimgV.setFitWidth(40);
// logoimgV.setStyle("-fx-effect: dropshadow(gaussian, #ff6b6b, 15, 0.7, 0,
// 0);");

// // Logo rotation animation on hover
// RotateTransition logoRotate = new RotateTransition(Duration.millis(500),
// logoimgV);
// logoRotate.setByAngle(360);
// logoimgV.setOnMouseEntered(e -> logoRotate.play());

// // Enhanced Navigation Labels
// Label dashBoard = createEnhancedNavLabel("DASHBOARD", false, () -> {
// initializeDashBoard();
// pmStage.setScene(pdScene);
// });

// Label profile = createEnhancedNavLabel("PROFILE", false, () -> {
// initializeProfile();
// pmStage.setScene(pfScene);
// });

// Label projectMode = createEnhancedNavLabel("PROJECT MODE", true, null);

// Label assistantTool = createEnhancedNavLabel("ASSISTANT TOOL", false, () -> {
// initializeAssistantMode();
// pmStage.setScene(aScene);
// });

// // Enhanced Search Field
// TextField searchField = createEnhancedSearchField();
// searchField.setPromptText("Search projects...");
// searchField.setPrefWidth(250);

// Button searchbt = createEnhancedButton("SEARCH", "#4CAF50");
// searchbt.setOnAction(e -> {
// initializeNameOfShopPage();
// pmStage.setScene(nsScene);
// });

// // Enhanced Cart Button
// Button goToCart = createEnhancedButton("🛒 Go to Cart", "#ff4757");
// goToCart.setOnAction(e -> {
// initializeCart();
// pmStage.setScene(cScene);
// });

// Region spacer = new Region();
// HBox.setHgrow(spacer, Priority.ALWAYS);

// topBar.getChildren().addAll(logoimgV, dashBoard, profile, projectMode,
// assistantTool,
// spacer, searchField, searchbt, goToCart);

// return topBar;
// }

// private HBox createEnhancedCenterArea() {
// HBox centerArea = new HBox(30);
// centerArea.setPadding(new Insets(40, 40, 30, 40));
// centerArea.setAlignment(Pos.CENTER);

// // Enhanced Products Box
// VBox productsContainer = new VBox(20);
// productsContainer.setAlignment(Pos.TOP_CENTER);

// // Products Header
// VBox productsHeader = new VBox(10);
// productsHeader.setAlignment(Pos.CENTER);
// productsHeader.setPadding(new Insets(20, 20, 0, 20));

// Text headerTitle = new Text("Project Tools & Materials");
// headerTitle.setStyle(
// "-fx-font-family: 'Arial Black';" +
// "-fx-font-size: 20px;" +
// "-fx-fill: white;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.8), 3, 0, 1, 1);");

// Region headerUnderline = new Region();
// headerUnderline.setPrefHeight(2);
// headerUnderline.setPrefWidth(150);
// headerUnderline.setStyle(
// "-fx-background-color: linear-gradient(to right, #667eea, #764ba2);" +
// "-fx-background-radius: 1;");

// productsHeader.getChildren().addAll(headerTitle, headerUnderline);

// // Enhanced Products Box
// productsBox = new VBox(15);
// productsBox.setStyle(
// "-fx-background-color: white;" +
// "-fx-background-radius: 20;" +
// "-fx-border-radius: 20;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 20, 0, 0, 8);" +
// "-fx-padding: 25;");
// productsBox.setPrefSize(500, 400);
// productsBox.setAlignment(Pos.TOP_LEFT);

// Label productLabel = new Label("🔧 Waiting for project details...");
// productLabel.setStyle(
// "-fx-text-fill: #7f8c8d;" +
// "-fx-font-weight: bold;" +
// "-fx-font-size: 16px;" +
// "-fx-padding: 20;");
// productsBox.getChildren().add(productLabel);

// ScrollPane scrollPane = new ScrollPane(productsBox);
// scrollPane.setFitToWidth(true);
// scrollPane.setPrefSize(500, 400);
// scrollPane.setStyle(
// "-fx-background-color: transparent;" +
// "-fx-background: transparent;" +
// "-fx-background-radius: 20;");
// scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
// scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);

// productsContainer.getChildren().addAll(productsHeader, scrollPane);

// // Enhanced Estimate Box
// VBox estimateContainer = new VBox(20);
// estimateContainer.setAlignment(Pos.TOP_CENTER);

// // Estimate Header
// VBox estimateHeader = new VBox(10);
// estimateHeader.setAlignment(Pos.CENTER);
// estimateHeader.setPadding(new Insets(20, 20, 0, 20));

// Text estimateHeaderTitle = new Text("Cost Estimation");
// estimateHeaderTitle.setStyle(
// "-fx-font-family: 'Arial Black';" +
// "-fx-font-size: 20px;" +
// "-fx-fill: white;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.8), 3, 0, 1, 1);");

// Region estimateUnderline = new Region();
// estimateUnderline.setPrefHeight(2);
// estimateUnderline.setPrefWidth(120);
// estimateUnderline.setStyle(
// "-fx-background-color: linear-gradient(to right, #ff6b6b, #4ecdc4);" +
// "-fx-background-radius: 1;");

// estimateHeader.getChildren().addAll(estimateHeaderTitle, estimateUnderline);

// VBox estimateBox = new VBox(20);
// estimateBox.setStyle(
// "-fx-background-color: white;" +
// "-fx-background-radius: 20;" +
// "-fx-border-radius: 20;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 20, 0, 0, 8);" +
// "-fx-padding: 25;");
// estimateBox.setPrefSize(350, 400);
// estimateBox.setAlignment(Pos.TOP_CENTER);

// // ✅ Initialize the class fields here
// estimateTitle = new Label("💰 Estimated Cost: ₹000/-");
// estimateTitle.setStyle(
// "-fx-background-color: linear-gradient(to right, #667eea, #764ba2);" +
// "-fx-text-fill: white;" +
// "-fx-padding: 15 20 15 20;" +
// "-fx-background-radius: 15;" +
// "-fx-font-size: 16px;" +
// "-fx-font-weight: bold;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 8, 0, 0, 3);");

// // Enhanced Subtotal Section
// VBox subtotalSection = new VBox(10);
// subtotalSection.setStyle(
// "-fx-background-color: #f8f9fa;" +
// "-fx-background-radius: 10;" +
// "-fx-padding: 15;");

// Label subtotalLabel = new Label("📊 Cost Breakdown");
// subtotalLabel.setStyle(
// "-fx-text-fill: #2c3e50;" +
// "-fx-font-weight: bold;" +
// "-fx-font-size: 14px;");

// Label materialsLabel = new Label("• Materials & Tools");
// materialsLabel.setStyle(
// "-fx-text-fill: #7f8c8d;" +
// "-fx-font-size: 12px;");

// Label laborLabel = new Label("• Estimated Labor");
// laborLabel.setStyle(
// "-fx-text-fill: #7f8c8d;" +
// "-fx-font-size: 12px;");

// subtotalSection.getChildren().addAll(subtotalLabel, materialsLabel,
// laborLabel);

// // ✅ Initialize the class field here
// totalCost = new Label("🎯 Total Cost: ₹000/-");
// totalCost.setStyle(
// "-fx-background-color: #e74c3c;" +
// "-fx-text-fill: white;" +
// "-fx-padding: 12 18 12 18;" +
// "-fx-background-radius: 12;" +
// "-fx-font-size: 16px;" +
// "-fx-font-weight: bold;" +
// "-fx-effect: dropshadow(gaussian, rgba(231,76,60,0.3), 8, 0, 0, 3);");

// // ✅ ADDED: Buy Now Button
// Button buyNowBtn = createEnhancedButton("🛒 Buy Now", "#28a745");
// buyNowBtn.setOnAction(e -> {
// initializeCustomerBilling();
// });

// // Action Buttons
// HBox actionButtons = new HBox(10);
// actionButtons.setAlignment(Pos.CENTER);

// // Button saveProject = createEnhancedButton("💾 Save Project", "#2ed573");
// //Button shareProject = createEnhancedButton("📤 Share", "#3498db");

// // actionButtons.getChildren().addAll(shareProject);

// // ✅ MODIFIED: Added Buy Now button to estimate box
// estimateBox.getChildren().addAll(estimateTitle, subtotalSection, totalCost,
// buyNowBtn, actionButtons);
// estimateContainer.getChildren().addAll(estimateHeader, estimateBox);

// centerArea.getChildren().addAll(productsContainer, estimateContainer);

// return centerArea;
// }

// private HBox createEnhancedPromptArea() {
// HBox promptArea = new HBox(20);
// promptArea.setPadding(new Insets(30, 40, 40, 40));
// promptArea.setStyle(
// "-fx-background-color: linear-gradient(to right, #667eea, #764ba2);" +
// "-fx-background-radius: 25 25 0 0;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 15, 0, 0, -5);");
// promptArea.setAlignment(Pos.CENTER);

// // Enhanced Prompt Icon and Label
// VBox promptLabelSection = new VBox(5);
// promptLabelSection.setAlignment(Pos.CENTER);

// Text promptIcon = new Text("🚀");
// promptIcon.setStyle("-fx-font-size: 24px;");

// Label promptLabel = new Label("Describe Your Project:");
// promptLabel.setStyle(
// "-fx-text-fill: white;" +
// "-fx-font-size: 16px;" +
// "-fx-font-weight: bold;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 3, 0, 1, 1);");

// promptLabelSection.getChildren().addAll(promptIcon, promptLabel);

// // Enhanced Prompt Field
// TextField promptField = new TextField();
// promptField.setPromptText("e.g., 'Build a wooden bookshelf', 'Install kitchen
// cabinets'...");
// promptField.setPrefWidth(400);
// promptField.setStyle(
// "-fx-background-color: white;" +
// "-fx-background-radius: 25;" +
// "-fx-border-radius: 25;" +
// "-fx-border-color: rgba(255,255,255,0.3);" +
// "-fx-border-width: 2;" +
// "-fx-padding: 15 25 15 25;" +
// "-fx-font-size: 14px;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 8, 0, 0, 3);");

// promptField.setOnMouseEntered(e -> {
// promptField.setStyle(
// "-fx-background-color: white;" +
// "-fx-background-radius: 25;" +
// "-fx-border-radius: 25;" +
// "-fx-border-color: #ff6b6b;" +
// "-fx-border-width: 2;" +
// "-fx-padding: 15 25 15 25;" +
// "-fx-font-size: 14px;" +
// "-fx-effect: dropshadow(gaussian, rgba(255,107,107,0.3), 12, 0, 0, 3);");
// });

// promptField.setOnMouseExited(e -> {
// if (!promptField.isFocused()) {
// promptField.setStyle(
// "-fx-background-color: white;" +
// "-fx-background-radius: 25;" +
// "-fx-border-radius: 25;" +
// "-fx-border-color: rgba(255,255,255,0.3);" +
// "-fx-border-width: 2;" +
// "-fx-padding: 15 25 15 25;" +
// "-fx-font-size: 14px;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 8, 0, 0, 3);");
// }
// });

// // Enhanced Add Prompt Button
// Button addPrompt = new Button("✨ Generate Plan");
// addPrompt.setStyle(
// "-fx-background-color: white;" +
// "-fx-text-fill: #667eea;" +
// "-fx-font-weight: bold;" +
// "-fx-font-size: 16px;" +
// "-fx-padding: 15 30 15 30;" +
// "-fx-background-radius: 25;" +
// "-fx-border-radius: 25;" +
// "-fx-cursor: hand;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 10, 0, 0, 4);");

// // Enhanced button animations
// ScaleTransition buttonScale = new ScaleTransition(Duration.millis(100),
// addPrompt);
// addPrompt.setOnMouseEntered(e -> {
// addPrompt.setStyle(
// "-fx-background-color: #f8f9fa;" +
// "-fx-text-fill: #667eea;" +
// "-fx-font-weight: bold;" +
// "-fx-font-size: 16px;" +
// "-fx-padding: 15 30 15 30;" +
// "-fx-background-radius: 25;" +
// "-fx-border-radius: 25;" +
// "-fx-cursor: hand;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 15, 0, 0, 6);");
// buttonScale.setToX(1.05);
// buttonScale.setToY(1.05);
// buttonScale.play();
// });

// addPrompt.setOnMouseExited(e -> {
// addPrompt.setStyle(
// "-fx-background-color: white;" +
// "-fx-text-fill: #667eea;" +
// "-fx-font-weight: bold;" +
// "-fx-font-size: 16px;" +
// "-fx-padding: 15 30 15 30;" +
// "-fx-background-radius: 25;" +
// "-fx-border-radius: 25;" +
// "-fx-cursor: hand;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 10, 0, 0, 4);");
// buttonScale.setToX(1.0);
// buttonScale.setToY(1.0);
// buttonScale.play();
// });

// // ✅ Fixed: Now using the class field references
// addPrompt.setOnAction(e -> {
// String prompt = promptField.getText().trim();
// if (!prompt.isEmpty()) {
// callGeminiAPI(prompt, productsBox, estimateTitle, totalCost);
// }
// });

// promptArea.getChildren().addAll(promptLabelSection, promptField, addPrompt);

// return promptArea;
// }

// // ✅ Original Gemini API Call - Preserved exactly
// private void callGeminiAPI(String projectPrompt, VBox productsBox, Label
// estimateTitle, Label totalCost) {
// try {
// Platform.runLater(() -> {
// productsBox.getChildren().clear();
// // Enhanced loading state
// VBox loadingBox = new VBox(15);
// loadingBox.setAlignment(Pos.CENTER);
// loadingBox.setPadding(new Insets(40));

// Text loadingIcon = new Text("⚡");
// loadingIcon.setStyle("-fx-font-size: 32px;");

// // Add rotation animation to loading icon
// RotateTransition loadingRotate = new RotateTransition(Duration.millis(1000),
// loadingIcon);
// loadingRotate.setByAngle(360);
// loadingRotate.setCycleCount(Timeline.INDEFINITE);
// loadingRotate.play();

// Label loadingLabel = new Label("Generating project plan...");
// loadingLabel.setStyle(
// "-fx-text-fill: #667eea;" +
// "-fx-font-size: 16px;" +
// "-fx-font-weight: bold;");

// loadingBox.getChildren().addAll(loadingIcon, loadingLabel);
// productsBox.getChildren().add(loadingBox);
// });

// HttpClient client = HttpClient.newHttpClient();

// JSONObject textPart = new JSONObject();
// textPart.put("text", "My project is: " + projectPrompt +
// ". Suggest a realistic list of 5 tools or materials needed and an approximate
// total cost in INR.\n"
// +
// "Format it like this:\n\n" +
// "Tools:\n" +
// "- Power Drill\n" +
// "- Modular kitchen cabinets\n" +
// "- ...\n" +
// "Estimated Cost: ₹50000/-");

// JSONArray parts = new JSONArray();
// parts.put(textPart);

// JSONObject contentItem = new JSONObject();
// contentItem.put("parts", parts);

// JSONArray contents = new JSONArray();
// contents.put(contentItem);

// JSONObject body = new JSONObject();
// body.put("contents", contents);

// HttpRequest request = HttpRequest.newBuilder()
// .uri(new URI(
// "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.0-flash:generateContent?key="
// + GEMINI_API_KEY))
// .header("Content-Type", "application/json")
// .POST(HttpRequest.BodyPublishers.ofString(body.toString()))
// .build();

// client.sendAsync(request, HttpResponse.BodyHandlers.ofString())
// .thenApply(HttpResponse::body)
// .thenAccept(responseBody -> {
// try {
// JSONObject json = new JSONObject(responseBody);
// JSONArray candidates = json.getJSONArray("candidates");
// System.out.println(candidates);
// JSONObject firstCandidate = candidates.getJSONObject(0);
// JSONObject content = firstCandidate.getJSONObject("content");
// JSONArray contentParts = content.getJSONArray("parts");
// String resultText = contentParts.getJSONObject(0).getString("text");

// // Parse response
// String[] lines = resultText.split("\n");
// StringBuilder toolsList = new StringBuilder();
// String[] cost = { "₹000/-" };

// for (String line : lines) {
// if (line.toLowerCase().contains("estimated cost:")) {
// int index = line.indexOf("₹");
// if (index != -1) {
// cost[0] = line.substring(index).trim();
// } else {
// String numbers = line.replaceAll("[^0-9]", "");
// if (!numbers.isEmpty()) {
// cost[0] = "₹" + numbers;
// }
// }
// } else if (line.trim().startsWith("-")) {
// toolsList.append(line.trim()).append("\n");
// }
// }

// String[] tools = toolsList.toString().split("\n");

// Platform.runLater(() -> {
// productsBox.getChildren().clear();

// // Enhanced results display
// Label productLabel = new Label("🔧 Required Tools & Materials:");
// productLabel.setStyle(
// "-fx-text-fill: #2c3e50;" +
// "-fx-font-weight: bold;" +
// "-fx-font-size: 16px;" +
// "-fx-padding: 0 0 15 0;");
// productsBox.getChildren().add(productLabel);

// int toolIndex = 0;
// for (String tool : tools) {
// if (!tool.isBlank()) {
// HBox toolItem = new HBox(10);
// toolItem.setAlignment(Pos.CENTER_LEFT);
// toolItem.setPadding(new Insets(8, 0, 8, 0));
// toolItem.setStyle(
// "-fx-background-color: #f8f9fa;" +
// "-fx-background-radius: 8;" +
// "-fx-padding: 12 15 12 15;");

// Text bulletPoint = new Text("•");
// bulletPoint.setStyle(
// "-fx-fill: #667eea;" +
// "-fx-font-size: 16px;" +
// "-fx-font-weight: bold;");

// Label toolLabel = new Label(tool.replaceFirst("^-\\s*", ""));
// toolLabel.setStyle(
// "-fx-text-fill: #2c3e50;" +
// "-fx-font-size: 14px;");

// toolItem.getChildren().addAll(bulletPoint, toolLabel);

// // Add staggered animation for each tool
// final int index = toolIndex;
// Timeline toolAnimation = new Timeline(
// new KeyFrame(Duration.millis(100 * index),
// new KeyValue(toolItem.translateXProperty(), -30),
// new KeyValue(toolItem.opacityProperty(), 0)),
// new KeyFrame(Duration.millis(100 * index + 300),
// new KeyValue(toolItem.translateXProperty(), 0),
// new KeyValue(toolItem.opacityProperty(), 1)));
// toolAnimation.play();

// productsBox.getChildren().add(toolItem);
// toolIndex++;
// }
// }

// estimateTitle.setText("💰 Estimated Cost: " + cost[0]);
// totalCost.setText("🎯 Total Cost: " + cost[0]);
// });

// } catch (Exception ex) {
// ex.printStackTrace();
// Platform.runLater(() -> {
// productsBox.getChildren().clear();
// Label errorLabel = new Label("❌ Error generating project plan. Please try
// again.");
// errorLabel.setStyle(
// "-fx-text-fill: #e74c3c;" +
// "-fx-font-size: 14px;" +
// "-fx-padding: 20;");
// productsBox.getChildren().add(errorLabel);
// });
// }
// })
// .exceptionally(ex -> {
// ex.printStackTrace();
// Platform.runLater(() -> {
// productsBox.getChildren().clear();
// Label errorLabel = new Label("❌ Network error. Please check your
// connection.");
// errorLabel.setStyle(
// "-fx-text-fill: #e74c3c;" +
// "-fx-font-size: 14px;" +
// "-fx-padding: 20;");
// productsBox.getChildren().add(errorLabel);
// });
// return null;
// });

// } catch (Exception e) {
// e.printStackTrace();
// }
// }

// private Label createEnhancedNavLabel(String text, boolean isActive, Runnable
// action) {
// Label label = new Label(text);
// label.setStyle(
// "-fx-text-fill: " + (isActive ? "#ff6b6b" : "white") + ";" +
// "-fx-font-weight: bold;" +
// "-fx-font-size: 14px;" +
// "-fx-padding: 10 15 10 15;" +
// "-fx-background-radius: 20;" +
// "-fx-cursor: hand;" +
// (isActive ? "-fx-background-color: rgba(255, 107, 107, 0.2);" : ""));

// if (action != null) {
// label.setOnMouseClicked(e -> action.run());
// }

// ScaleTransition scaleUp = new ScaleTransition(Duration.millis(200), label);
// scaleUp.setToX(1.1);
// scaleUp.setToY(1.1);

// ScaleTransition scaleDown = new ScaleTransition(Duration.millis(200), label);
// scaleDown.setToX(1.0);
// scaleDown.setToY(1.0);

// label.setOnMouseEntered(e -> {
// label.setStyle(
// "-fx-text-fill: #ff6b6b;" +
// "-fx-font-weight: bold;" +
// "-fx-font-size: 14px;" +
// "-fx-padding: 10 15 10 15;" +
// "-fx-background-color: rgba(255, 107, 107, 0.2);" +
// "-fx-background-radius: 20;" +
// "-fx-cursor: hand;" +
// "-fx-effect: dropshadow(gaussian, #ff6b6b, 10, 0.5, 0, 0);");
// scaleUp.play();
// });

// label.setOnMouseExited(e -> {
// if (!isActive) {
// label.setStyle(
// "-fx-text-fill: white;" +
// "-fx-font-weight: bold;" +
// "-fx-font-size: 14px;" +
// "-fx-padding: 10 15 10 15;" +
// "-fx-background-radius: 20;" +
// "-fx-cursor: hand;");
// }
// scaleDown.play();
// });

// return label;
// }

// private TextField createEnhancedSearchField() {
// TextField searchField = new TextField();
// searchField.setStyle(
// "-fx-background-color: rgba(255, 255, 255, 0.9);" +
// "-fx-background-radius: 25;" +
// "-fx-border-radius: 25;" +
// "-fx-border-color: #ddd;" +
// "-fx-border-width: 2;" +
// "-fx-padding: 10 20 10 20;" +
// "-fx-font-size: 14px;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 5, 0, 0, 2);");

// searchField.setOnMouseEntered(e -> {
// searchField.setStyle(
// "-fx-background-color: white;" +
// "-fx-background-radius: 25;" +
// "-fx-border-radius: 25;" +
// "-fx-border-color: #ff6b6b;" +
// "-fx-border-width: 2;" +
// "-fx-padding: 10 20 10 20;" +
// "-fx-font-size: 14px;" +
// "-fx-effect: dropshadow(gaussian, rgba(255,107,107,0.3), 10, 0, 0, 2);");
// });

// searchField.setOnMouseExited(e -> {
// if (!searchField.isFocused()) {
// searchField.setStyle(
// "-fx-background-color: rgba(255, 255, 255, 0.9);" +
// "-fx-background-radius: 25;" +
// "-fx-border-radius: 25;" +
// "-fx-border-color: #ddd;" +
// "-fx-border-width: 2;" +
// "-fx-padding: 10 20 10 20;" +
// "-fx-font-size: 14px;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 5, 0, 0, 2);");
// }
// });

// return searchField;
// }

// private Button createEnhancedButton(String text, String color) {
// Button button = new Button(text);
// button.setStyle(
// "-fx-background-color: " + color + ";" +
// "-fx-text-fill: white;" +
// "-fx-font-weight: bold;" +
// "-fx-font-size: 14px;" +
// "-fx-padding: 12 25 12 25;" +
// "-fx-background-radius: 25;" +
// "-fx-border-radius: 25;" +
// "-fx-cursor: hand;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 8, 0, 0, 3);");

// ScaleTransition buttonScale = new ScaleTransition(Duration.millis(100),
// button);
// button.setOnMouseEntered(e -> {
// button.setStyle(
// "-fx-background-color: derive(" + color + ", 20%);" +
// "-fx-text-fill: white;" +
// "-fx-font-weight: bold;" +
// "-fx-font-size: 14px;" +
// "-fx-padding: 12 25 12 25;" +
// "-fx-background-radius: 25;" +
// "-fx-border-radius: 25;" +
// "-fx-cursor: hand;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 12, 0, 0, 4);");
// buttonScale.setToX(1.05);
// buttonScale.setToY(1.05);
// buttonScale.play();
// });

// button.setOnMouseExited(e -> {
// button.setStyle(
// "-fx-background-color: " + color + ";" +
// "-fx-text-fill: white;" +
// "-fx-font-weight: bold;" +
// "-fx-font-size: 14px;" +
// "-fx-padding: 12 25 12 25;" +
// "-fx-background-radius: 25;" +
// "-fx-border-radius: 25;" +
// "-fx-cursor: hand;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 8, 0, 0, 3);");
// buttonScale.setToX(1.0);
// buttonScale.setToY(1.0);
// buttonScale.play();
// });

// return button;
// }

// // ✅ ADDED: New method to initialize Customer Billing Page
// void initializeCustomerBilling() {
// CustomerBillingPage cb = new CustomerBillingPage();
// cb.setCbStage(pmStage);

// // Create empty product list for project mode
// List<Map<String, Object>> projectProducts = new ArrayList<>();

// Scene cbScene = new Scene(cb.createCustomerBillingPage(this::backbt,
// projectProducts), 1000, 800);
// cb.setCbScene(cbScene);
// pmStage.setScene(cbScene);
// }

// // ✅ Original Navigation Methods - Preserved exactly
// void initializeProfile() {
// ProfilPage pf = new ProfilPage();
// pf.setPfStage(pmStage);
// pfScene = new Scene(pf.createProfilePage(this::backbt), 1000, 800);
// pf.setPfScene(pfScene);
// }

// void initializeAssistantMode() {
// AssistantModePage as = new AssistantModePage();
// as.setAsStage(pmStage);
// aScene = new Scene(as.createAssistantModePage(this::backbt), 1000, 800);
// as.setAsScene(aScene);
// }

// void initializeNameOfShopPage() {
// NameOfShopPage ns = new NameOfShopPage();
// ns.setNsStage(pmStage);
// nsScene = new Scene(ns.createNameOfShopPage(), 1000, 800);
// ns.setnScene(nsScene);
// }

// void initializeDashBoard() {
// ProductDashboard pd = new ProductDashboard();
// pd.setPdStage(pmStage);
// pdScene = new Scene(pd.createHomePage(), 1000, 800);
// pd.setPdScene(pdScene);
// }

// void initializeCart() {
// ShoppingCartPage pg = new ShoppingCartPage();
// pg.setSpStage(pmStage);
// cScene = new Scene(pg.createShoppingCart(), 1000, 800);
// pg.setSpScene(cScene);
// }

// void backbt() {
// pmStage.setScene(pmScene);
// }
// }