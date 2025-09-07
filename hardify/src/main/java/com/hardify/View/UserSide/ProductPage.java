package com.hardify.View.UserSide;

import java.util.List;
import java.util.Map;
import com.hardify.Model.CartManager;
import com.hardify.Model.LoginModelUser;
import com.hardify.controller.Database;
import javafx.animation.*;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;

public class ProductPage {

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

    Stage pStage;
    Scene pScene, nsScene, aScene, pmScene, pfScene, cScene, pdScene, cbScene;

    public Stage getpStage() {
        return pStage;
    }

    public void setpStage(Stage pStage) {
        this.pStage = pStage;
    }

    public Scene getpScene() {
        return pScene;
    }

    public void setpScene(Scene pScene) {
        this.pScene = pScene;
    }

    List<Map<String, Object>> products;

    public VBox createProductPage(String vendorName) {
        products = Database.getProductsByVendor(vendorName);

        // Enhanced Top Bar with dark theme
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        HBox topBar = new HBox(25);
        topBar.setStyle(
                "-fx-background-color: linear-gradient(135deg, " + DARK_GRAY + " 0%, " + SECONDARY_BLACK + " 50%, "
                        + MEDIUM_GRAY + " 100%);" +
                        "-fx-padding: 20 40 20 40;" +
                        "-fx-border-color: " + BORDER_GRAY + ";" +
                        "-fx-border-width: 0 0 2 0;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.8), 10, 0, 0, 5);");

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
        Label dashBoard = createEnhancedNavLabel("DASHBOARD", false);
        dashBoard.setOnMouseClicked(e -> {
            initializeDashBoard();
            pStage.setScene(pdScene);
        });

        Label profile = createEnhancedNavLabel("PROFILE", false);
        profile.setOnMouseClicked(e -> {
            initializeProfile();
            pStage.setScene(pfScene);
        });

        Label projectmode = createEnhancedNavLabel("PROJECT MODE", false);
        projectmode.setOnMouseClicked(e -> {
            initializeProjectMode();
            pStage.setScene(pmScene);
        });

        Label tool = createEnhancedNavLabel("ASSISTANT TOOL", false);
        tool.setOnMouseClicked(e -> {
            initializeAssistantMode();
            pStage.setScene(aScene);
        });

        // Enhanced Search Field with dark theme
        TextField search = createEnhancedSearchField();
        search.setPromptText("🔍 Search products...");
        search.setPrefWidth(250);

        // Enhanced Search Button
        Button searchbt = createEnhancedButton("SEARCH", ACCENT_RED);
        searchbt.setOnAction(e -> {
            initializeNameOfShopPage();
            pStage.setScene(nsScene);
        });

        // Enhanced Cart Button
        Button goToCart = createEnhancedButton("🛒 CART", BRIGHT_RED);
        goToCart.setOnMouseClicked(e -> {
            initializeCart();
            pStage.setScene(cScene);
        });

        topBar.getChildren().addAll(logoimgV, dashBoard, profile, projectmode, tool, spacer, search, searchbt,
                goToCart);
        topBar.setAlignment(Pos.CENTER_LEFT);

        // Enhanced Header Labels with white text
        Label nameC = new Label("🏢 " + vendorName);
        nameC.setStyle(
                "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-size: 28px;" +
                        "-fx-text-fill: " + TEXT_WHITE + ";" +
                        "-fx-padding: 20 10 10 10;" +
                        "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 5, 0.5, 2, 2);");

        Label welcome = new Label("👋 Welcome, " + LoginModelUser.getUsername());
        welcome.setStyle(
                "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-font-weight: 600;" +
                        "-fx-font-size: 18px;" +
                        "-fx-text-fill: " + TEXT_LIGHT_GRAY + ";" +
                        "-fx-padding: 0 10 20 10;");

        // Enhanced Product Cards Container with dark theme
        HBox productCards = new HBox(20);
        productCards.setPadding(new Insets(30));
        productCards.setStyle(
                "-fx-background-color: " + PRIMARY_BLACK + ";");

        for (Map<String, Object> product : products) {
            String name = product.get("Name") != null ? product.get("Name").toString() : "Unnamed";
            String price = product.get("Price") != null ? product.get("Price").toString() : "0";
            String imgUrl = product.getOrDefault("ImageUrl", "").toString();

            // Enhanced Product Card with dark theme
            VBox card = new VBox(15);
            card.setStyle(
                    "-fx-background-color: " + CARD_BACKGROUND + ";" +
                            "-fx-border-color: " + BORDER_GRAY + ";" +
                            "-fx-border-width: 1;" +
                            "-fx-padding: 25;" +
                            "-fx-background-radius: 20;" +
                            "-fx-border-radius: 20;" +
                            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.6), 15, 0, 0, 5);");
            card.setAlignment(Pos.CENTER);
            card.setPrefWidth(280);
            card.setMaxWidth(280);

            // Enhanced hover effect with red border
            ScaleTransition cardScale = new ScaleTransition(Duration.millis(150), card);

            card.setOnMouseEntered(e -> {
                card.setStyle(
                        "-fx-background-color: " + MEDIUM_GRAY + ";" +
                                "-fx-border-color: " + ACCENT_RED + ";" +
                                "-fx-border-width: 2;" +
                                "-fx-padding: 25;" +
                                "-fx-background-radius: 20;" +
                                "-fx-border-radius: 20;" +
                                "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 20, 0.3, 0, 8);");
                cardScale.setToX(1.03);
                cardScale.setToY(1.03);
                cardScale.play();
            });

            card.setOnMouseExited(e -> {
                card.setStyle(
                        "-fx-background-color: " + CARD_BACKGROUND + ";" +
                                "-fx-border-color: " + BORDER_GRAY + ";" +
                                "-fx-border-width: 1;" +
                                "-fx-padding: 25;" +
                                "-fx-background-radius: 20;" +
                                "-fx-border-radius: 20;" +
                                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.6), 15, 0, 0, 5);");
                cardScale.setToX(1.0);
                cardScale.setToY(1.0);
                cardScale.play();
            });

            // Enhanced Product Image
            ImageView imgV = new ImageView();
            try {
                imgV.setImage(new Image(imgUrl, 200, 150, true, true));
            } catch (Exception e) {
                imgV.setImage(new Image("Assets/Images/Logo.jpg"));
            }
            imgV.setFitWidth(200);
            imgV.setFitHeight(150);
            imgV.setStyle(
                    "-fx-background-radius: 15;" +
                            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 8, 0, 0, 3);");

            System.out.println("Name: " + name + " | Price: " + price);

            // Enhanced Product Name with white text
            Label nameLabel = new Label(name);
            nameLabel.setStyle(
                    "-fx-font-family: 'Segoe UI', 'Arial';" +
                            "-fx-font-weight: bold;" +
                            "-fx-text-fill: " + TEXT_WHITE + ";" +
                            "-fx-font-size: 16px;" +
                            "-fx-text-alignment: center;");
            nameLabel.setWrapText(true);
            nameLabel.setMaxWidth(240);

            // Enhanced Price Label with red theme
            Label priceLabel = new Label("₹" + price);
            priceLabel.setStyle(
                    "-fx-text-fill: " + BRIGHT_RED + ";" +
                            "-fx-font-family: 'Segoe UI', 'Arial';" +
                            "-fx-font-weight: bold;" +
                            "-fx-font-size: 20px;" +
                            "-fx-padding: 5;" +
                            "-fx-effect: dropshadow(gaussian, " + DARK_RED + ", 3, 0.3, 1, 1);");

            // Enhanced Buttons with red theme
            Button buyNow = createEnhancedProductButton("🛍 Buy", ACCENT_RED);
            buyNow.setOnAction(e -> {
                product.put("Vendor", vendorName);
                initializeBillingPage(product);
                pStage.setScene(cbScene);
            });

            Button addToCart = createEnhancedProductButton("🛒 Add", BRIGHT_RED);
            addToCart.setOnAction(e -> {
                product.put("Vendor", vendorName);
                CartManager.addToCart(product);
                System.out.println("Added to cart: " + product.get("Name"));

                // Simple animation feedback
                ScaleTransition st = new ScaleTransition(Duration.millis(100), addToCart);
                st.setToX(0.95);
                st.setToY(0.95);
                st.setAutoReverse(true);
                st.setCycleCount(2);
                st.play();
            });

            // Get username
            String username = LoginModelUser.getUsername();
            String productName = name;

            // Initial favorite check (true/false)
            boolean isFavorite = Database.isFavorite(username, productName);

            // Create heart button with proper icon based on favorite state
            Button heart = new Button(isFavorite ? "💖" : "🤍");
            heart.setStyle(
                    "-fx-background-color: transparent;" +
                            "-fx-text-fill: " + BRIGHT_RED + ";" +
                            "-fx-font-size: 22px;" +
                            "-fx-cursor: hand;" +
                            "-fx-effect: dropshadow(gaussian, " + DARK_RED + ", 5, 0.3, 0, 2);");

            // Toggle favorite on click
            heart.setOnAction(e -> {
                if (heart.getText().equals("🤍")) {
                    Database.addToFavorites(username, product);
                    heart.setText("💖");
                } else {
                    Database.removeFromFavorites(username, productName);
                    heart.setText("🤍");
                }
            });

            // Simple heart button hover animation
            ScaleTransition heartScale = new ScaleTransition(Duration.millis(150), heart);
            heart.setOnMouseEntered(e -> {
                heart.setStyle(
                        "-fx-background-color: " + BRIGHT_RED + ";" +
                                "-fx-text-fill: " + TEXT_WHITE + ";" +
                                "-fx-background-radius: 25;" +
                                "-fx-font-size: 16px;" +
                                "-fx-padding: 8 12 8 12;" +
                                "-fx-effect: dropshadow(gaussian, " + DARK_RED + ", 8, 0.4, 0, 3);" +
                                "-fx-cursor: hand;");
                heartScale.setToX(1.1);
                heartScale.setToY(1.1);
                heartScale.play();
            });

            heart.setOnMouseExited(e -> {
                heart.setStyle(
                        "-fx-background-color: " + ACCENT_RED + ";" +
                                "-fx-text-fill: " + TEXT_WHITE + ";" +
                                "-fx-background-radius: 25;" +
                                "-fx-font-size: 16px;" +
                                "-fx-padding: 8 12 8 12;" +
                                "-fx-effect: dropshadow(gaussian, " + DARK_RED + ", 5, 0.3, 0, 2);" +
                                "-fx-cursor: hand;");
                heartScale.setToX(1.0);
                heartScale.setToY(1.0);
                heartScale.play();
            });

            // Button Container
            HBox buttonContainer = new HBox(10);
            buttonContainer.setAlignment(Pos.CENTER);
            buttonContainer.getChildren().addAll(buyNow, addToCart);

            card.getChildren().addAll(imgV, nameLabel, priceLabel, buttonContainer, heart);
            productCards.getChildren().add(card);
        }

        // Enhanced ScrollPane with dark theme
        ScrollPane scrollPane = new ScrollPane(productCards);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle(
                "-fx-background: " + PRIMARY_BLACK + ";" +
                        "-fx-background-color: transparent;");
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);

        // Enhanced Root Layout with dark theme
        VBox root = new VBox();
        root.setStyle(
                "-fx-background-color: linear-gradient(to bottom, " + PRIMARY_BLACK + " 0%, " +
                        SECONDARY_BLACK + " 50%, " + PRIMARY_BLACK + " 100%);");
        root.setAlignment(Pos.TOP_CENTER);

        // Header Container with dark theme
        VBox headerContainer = new VBox();
        headerContainer.setStyle("-fx-background-color: transparent;");
        headerContainer.getChildren().addAll(nameC, welcome);
        headerContainer.setAlignment(Pos.CENTER);

        root.getChildren().addAll(topBar, headerContainer, scrollPane);

        // Simple page fade-in animation
        FadeTransition fadeIn = new FadeTransition(Duration.millis(800), root);
        fadeIn.setFromValue(0.0);
        fadeIn.setToValue(1.0);
        fadeIn.play();

        return root;
    }

    // Enhanced navigation label method with dark theme
    private Label createEnhancedNavLabel(String text, boolean isActive) {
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
                        "-fx-padding: 12 20 12 20;" +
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
                                "-fx-padding: 12 20 12 20;" +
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
                                "-fx-padding: 12 20 12 20;" +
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
                        "-fx-padding: 10 20 10 20;" +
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
                            "-fx-padding: 10 20 10 20;" +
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
                            "-fx-padding: 10 20 10 20;" +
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

    private Button createEnhancedProductButton(String text, String color) {
        Button button = new Button(text);
        button.setStyle(
                "-fx-background-color: " + color + ";" +
                        "-fx-text-fill: " + TEXT_WHITE + ";" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-size: 13px;" +
                        "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-padding: 12 20 12 20;" +
                        "-fx-background-radius: 20;" +
                        "-fx-border-radius: 20;" +
                        "-fx-cursor: hand;" +
                        "-fx-pref-width: 110;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 5, 0, 0, 2);");

        ScaleTransition buttonScale = new ScaleTransition(Duration.millis(150), button);

        button.setOnMouseEntered(e -> {
            button.setStyle(
                    "-fx-background-color: " + BRIGHT_RED + ";" +
                            "-fx-text-fill: " + TEXT_WHITE + ";" +
                            "-fx-font-weight: bold;" +
                            "-fx-font-size: 13px;" +
                            "-fx-font-family: 'Segoe UI', 'Arial';" +
                            "-fx-padding: 12 20 12 20;" +
                            "-fx-background-radius: 20;" +
                            "-fx-border-radius: 20;" +
                            "-fx-cursor: hand;" +
                            "-fx-pref-width: 110;" +
                            "-fx-effect: dropshadow(gaussian, " + DARK_RED + ", 8, 0.4, 0, 3);");
            buttonScale.setToX(1.05);
            buttonScale.setToY(1.05);
            buttonScale.play();
        });

        button.setOnMouseExited(e -> {
            button.setStyle(
                    "-fx-background-color: " + color + ";" +
                            "-fx-text-fill: " + TEXT_WHITE + ";" +
                            "-fx-font-weight: bold;" +
                            "-fx-font-size: 13px;" +
                            "-fx-font-family: 'Segoe UI', 'Arial';" +
                            "-fx-padding: 12 20 12 20;" +
                            "-fx-background-radius: 20;" +
                            "-fx-border-radius: 20;" +
                            "-fx-cursor: hand;" +
                            "-fx-pref-width: 110;" +
                            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 5, 0, 0, 2);");
            buttonScale.setToX(1.0);
            buttonScale.setToY(1.0);
            buttonScale.play();
        });

        return button;
    }

    // Helper method to create navigation labels (preserved for compatibility)
    private Label createNavLabel(String text) {
        Label label = new Label(text);
        label.setStyle(
                "-fx-text-fill: white;" +
                        "-fx-font-weight: bold;" +
                        "-fx-padding: 10 15;" +
                        "-fx-background-radius: 20;" +
                        "-fx-cursor: hand;" +
                        "-fx-font-size: 13;");

        label.setOnMouseEntered(e -> {
            label.setStyle(
                    "-fx-text-fill: white;" +
                            "-fx-font-weight: bold;" +
                            "-fx-padding: 10 15;" +
                            "-fx-background-color: rgba(255,255,255,0.2);" +
                            "-fx-background-radius: 20;" +
                            "-fx-cursor: hand;" +
                            "-fx-font-size: 13;");

            ScaleTransition st = new ScaleTransition(Duration.millis(150), label);
            st.setToX(1.1);
            st.setToY(1.1);
            st.play();
        });

        label.setOnMouseExited(e -> {
            label.setStyle(
                    "-fx-text-fill: white;" +
                            "-fx-font-weight: bold;" +
                            "-fx-padding: 10 15;" +
                            "-fx-background-radius: 20;" +
                            "-fx-cursor: hand;" +
                            "-fx-font-size: 13;");

            ScaleTransition st = new ScaleTransition(Duration.millis(150), label);
            st.setToX(1.0);
            st.setToY(1.0);
            st.play();
        });

        return label;
    }

    // Helper method to create styled buttons (preserved for compatibility)
    private Button createStyledButton(String text, String color1, String color2) {
        Button button = new Button(text);
        button.setStyle(String.format(
                "-fx-background-color: linear-gradient(to right, %s, %s);" +
                        "-fx-text-fill: white;" +
                        "-fx-background-radius: 25;" +
                        "-fx-padding: 10 20;" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-size: 12;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 5, 0, 0, 2);" +
                        "-fx-cursor: hand;",
                color1, color2));

        button.setOnMouseEntered(e -> {
            ScaleTransition st = new ScaleTransition(Duration.millis(150), button);
            st.setToX(1.05);
            st.setToY(1.05);
            st.play();
        });

        button.setOnMouseExited(e -> {
            ScaleTransition st = new ScaleTransition(Duration.millis(150), button);
            st.setToX(1.0);
            st.setToY(1.0);
            st.play();
        });

        return button;
    }

    // Helper method to create product buttons (preserved for compatibility)
    private Button createProductButton(String text, String color1, String color2) {
        Button button = new Button(text);
        button.setStyle(String.format(
                "-fx-background-color: linear-gradient(to right, %s, %s);" +
                        "-fx-text-fill: white;" +
                        "-fx-background-radius: 20;" +
                        "-fx-padding: 12 20;" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-size: 13;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 5, 0, 0, 2);" +
                        "-fx-cursor: hand;" +
                        "-fx-pref-width: 110;",
                color1, color2));

        button.setOnMouseEntered(e -> {
            button.setStyle(String.format(
                    "-fx-background-color: linear-gradient(to right, %s, %s);" +
                            "-fx-text-fill: white;" +
                            "-fx-background-radius: 20;" +
                            "-fx-padding: 12 20;" +
                            "-fx-font-weight: bold;" +
                            "-fx-font-size: 13;" +
                            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 8, 0, 0, 3);" +
                            "-fx-cursor: hand;" +
                            "-fx-pref-width: 110;",
                    color1, color2));
        });

        button.setOnMouseExited(e -> {
            button.setStyle(String.format(
                    "-fx-background-color: linear-gradient(to right, %s, %s);" +
                            "-fx-text-fill: white;" +
                            "-fx-background-radius: 20;" +
                            "-fx-padding: 12 20;" +
                            "-fx-font-weight: bold;" +
                            "-fx-font-size: 13;" +
                            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 5, 0, 0, 2);" +
                            "-fx-cursor: hand;" +
                            "-fx-pref-width: 110;",
                    color1, color2));
        });

        return button;
    }

    // Original methods preserved exactly for functionality
    void initializeDashBoard() {
        ProductDashboard pd = new ProductDashboard();
        pd.setPdStage(pStage);
        pdScene = new Scene(pd.createHomePage(), 1500, 800);
        pd.setPdScene(pdScene);
    }

    void initializeNameOfShopPage() {
        NameOfShopPage ns = new NameOfShopPage();
        ns.setNsStage(pStage);
        nsScene = new Scene(ns.createNameOfShopPage(), 1500, 800);
        ns.setnScene(nsScene);
    }

    void initializeAssistantMode() {
        AssistantModePage as = new AssistantModePage();
        as.setAsStage(pStage);
        aScene = new Scene(as.createAssistantModePage(this::backbt), 1500, 800);
        as.setAsScene(aScene);
    }

    void initializeProjectMode() {
        ProjectModePage pg = new ProjectModePage();
        pg.setPmStage(pStage);
        pmScene = new Scene(pg.createProjectModePage(this::backbt), 1500, 800);
        pg.setPmScene(pScene);
    }

    void initializeProfile() {
        ProfilPage pf = new ProfilPage();
        pf.setPfStage(pStage);
        pfScene = new Scene(pf.createProfilePage(this::backbt), 1500, 800);
        pf.setPfScene(pfScene);
    }

    void initializeCart() {
        ShoppingCartPage pg = new ShoppingCartPage();
        pg.setSpStage(pStage);
        cScene = new Scene(pg.createShoppingCart(), 1500, 800);
        pg.setSpScene(cScene);
    }

    void initializeBillingPage(Map<String, Object> selectedProduct) {
        CustomerBillingPage cb = new CustomerBillingPage();
        cb.setCbStage(pStage);
        List<Map<String, Object>> singleProductList = List.of(selectedProduct);
        cbScene = new Scene(cb.createCustomerBillingPage(this::backbt, singleProductList), 1500, 800);
        cb.setCbScene(cbScene);
    }

    void backbt() {
        pStage.setScene(pScene);
    }
}

// package com.hardify.View.UserSide;

// import java.util.List;
// import java.util.Map;
// import com.hardify.Model.CartManager;
// import com.hardify.Model.LoginModelUser;
// import com.hardify.controller.Database;
// import javafx.animation.*;
// import javafx.geometry.Insets;
// import javafx.geometry.Pos;
// import javafx.scene.Scene;
// import javafx.scene.control.Button;
// import javafx.scene.control.Label;
// import javafx.scene.control.ScrollPane;
// import javafx.scene.control.TextField;
// import javafx.scene.effect.DropShadow;
// import javafx.scene.effect.GaussianBlur;
// import javafx.scene.image.Image;
// import javafx.scene.image.ImageView;
// import javafx.scene.layout.HBox;
// import javafx.scene.layout.Priority;
// import javafx.scene.layout.Region;
// import javafx.scene.layout.VBox;
// import javafx.scene.paint.Color;
// import javafx.scene.paint.LinearGradient;
// import javafx.scene.paint.Stop;
// import javafx.scene.paint.CycleMethod;
// import javafx.stage.Stage;
// import javafx.util.Duration;

// public class ProductPage {
// Stage pStage;
// Scene pScene, nsScene, aScene, pmScene, pfScene, cScene, pdScene, cbScene;

// public Stage getpStage() {
// return pStage;
// }

// public void setpStage(Stage pStage) {
// this.pStage = pStage;
// }

// public Scene getpScene() {
// return pScene;
// }

// public void setpScene(Scene pScene) {
// this.pScene = pScene;
// }

// List<Map<String, Object>> products;

// public VBox createProductPage(String vendorName) {
// products = Database.getProductsByVendor(vendorName);

// // ----- ENHANCED TOP BAR -----
// Region spacer = new Region();
// HBox.setHgrow(spacer, Priority.ALWAYS);
// HBox topBar = new HBox(25);
// topBar.setStyle("""
// -fx-background-color: linear-gradient(to right, #667eea 0%, #764ba2 100%);
// -fx-padding: 20;
// -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 10, 0, 0, 3);
// """);

// // Enhanced Logo
// ImageView logoimgV = new ImageView(new Image("Assets\\Images\\Logo.jpg"));
// logoimgV.setFitHeight(40);
// logoimgV.setFitWidth(40);
// logoimgV.setStyle("-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.5), 5, 0, 0,
// 2);");

// // Enhanced Navigation Labels
// Label dashBoard = createNavLabel("DASHBOARD");
// dashBoard.setOnMouseClicked(e -> {
// initializeDashBoard();
// pStage.setScene(pdScene);
// });

// Label profile = createNavLabel("PROFILE");
// profile.setOnMouseClicked(e -> {
// initializeProfile();
// pStage.setScene(pfScene);
// });

// Label projectmode = createNavLabel("PROJECT MODE");
// projectmode.setOnMouseClicked(e -> {
// initializeProjectMode();
// pStage.setScene(pmScene);
// });

// Label tool = createNavLabel("ASSISTANT TOOL");
// tool.setOnMouseClicked(e -> {
// initializeAssistantMode();
// pStage.setScene(aScene);
// });

// // Enhanced Search Field
// TextField search = new TextField();
// search.setPromptText("🔍 Search products...");
// search.setStyle("""
// -fx-background-color: rgba(255,255,255,0.9);
// -fx-background-radius: 25;
// -fx-padding: 12 20;
// -fx-font-size: 14;
// -fx-border-color: transparent;
// -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 5, 0, 0, 2);
// """);
// search.setPrefWidth(250);

// // Enhanced Search Button
// Button searchbt = createStyledButton("SEARCH", "#4facfe", "#00f2fe");
// searchbt.setOnAction(e -> {
// initializeNameOfShopPage();
// pStage.setScene(nsScene);
// });

// // Enhanced Cart Button
// Button goToCart = createStyledButton("🛒 CART", "#ff6b6b", "#ee5a52");
// goToCart.setOnMouseClicked(e -> {
// initializeCart();
// pStage.setScene(cScene);
// });

// topBar.getChildren().addAll(logoimgV, dashBoard, profile, projectmode, tool,
// spacer, search, searchbt, goToCart);
// topBar.setAlignment(Pos.CENTER_LEFT);

// // Enhanced Header Labels
// Label nameC = new Label("🏢 " + vendorName);
// nameC.setStyle("""
// -fx-font-weight: bold;
// -fx-font-size: 28;
// -fx-text-fill: linear-gradient(to right, #667eea, #764ba2);
// -fx-padding: 20 10;
// -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 3, 0, 0, 1);
// """);

// Label welcome = new Label("👋 Welcome, " + LoginModelUser.getUsername());
// welcome.setStyle("""
// -fx-font-weight: 600;
// -fx-font-size: 18;
// -fx-text-fill: #555;
// -fx-padding: 0 10 20 10;
// """);

// // Enhanced Product Cards Container
// HBox productCards = new HBox(20);
// productCards.setPadding(new Insets(30));
// productCards.setStyle("-fx-background-color: linear-gradient(to bottom,
// #f8f9fa, #e9ecef);");

// for (Map<String, Object> product : products) {
// String name = product.get("Name") != null ? product.get("Name").toString() :
// "Unnamed";
// String price = product.get("Price") != null ? product.get("Price").toString()
// : "0";
// String imgUrl = product.getOrDefault("ImageUrl", "").toString();

// // Enhanced Product Card
// VBox card = new VBox(15);
// card.setStyle("""
// -fx-background-color: white;
// -fx-padding: 25;
// -fx-background-radius: 20;
// -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 15, 0, 0, 5);
// -fx-border-color: rgba(102, 126, 234, 0.1);
// -fx-border-width: 1;
// -fx-border-radius: 20;
// """);
// card.setAlignment(Pos.CENTER);
// card.setPrefWidth(280);
// card.setMaxWidth(280);

// // Add hover effect
// card.setOnMouseEntered(e -> {
// ScaleTransition st = new ScaleTransition(Duration.millis(200), card);
// st.setToX(1.05);
// st.setToY(1.05);
// st.play();
// card.setStyle(card.getStyle() + "-fx-effect: dropshadow(gaussian, rgba(102,
// 126, 234, 0.3), 20, 0, 0, 8);");
// });

// card.setOnMouseExited(e -> {
// ScaleTransition st = new ScaleTransition(Duration.millis(200), card);
// st.setToX(1.0);
// st.setToY(1.0);
// st.play();
// card.setStyle("""
// -fx-background-color: white;
// -fx-padding: 25;
// -fx-background-radius: 20;
// -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 15, 0, 0, 5);
// -fx-border-color: rgba(102, 126, 234, 0.1);
// -fx-border-width: 1;
// -fx-border-radius: 20;
// """);
// });

// // Enhanced Product Image
// ImageView imgV = new ImageView();
// try {
// imgV.setImage(new Image(imgUrl, 200, 150, true, true));
// } catch (Exception e) {
// imgV.setImage(new Image("Assets/Images/Logo.jpg"));
// }
// imgV.setFitWidth(200);
// imgV.setFitHeight(150);
// imgV.setStyle("""
// -fx-background-radius: 15;
// -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 8, 0, 0, 3);
// """);

// System.out.println("Name: " + name + " | Price: " + price);

// // Enhanced Product Name
// Label nameLabel = new Label(name);
// nameLabel.setStyle("""
// -fx-font-weight: bold;
// -fx-text-fill: #2c3e50;
// -fx-font-size: 16;
// -fx-text-alignment: center;
// """);
// nameLabel.setWrapText(true);
// nameLabel.setMaxWidth(240);

// // Enhanced Price Label
// Label priceLabel = new Label("₹" + price);
// priceLabel.setStyle("""
// -fx-text-fill: linear-gradient(to right, #667eea, #764ba2);
// -fx-font-weight: bold;
// -fx-font-size: 20;
// -fx-padding: 5;
// """);

// // Enhanced Buttons
// Button buyNow = createProductButton("🛍️ Buy Now", "#667eea", "#764ba2");
// buyNow.setOnAction(e -> {
// product.put("Vendor", vendorName);
// initializeBillingPage(product);
// pStage.setScene(cbScene);
// });

// Button addToCart = createProductButton("🛒 Add to Cart", "#4facfe",
// "#00f2fe");
// addToCart.setOnAction(e -> {
// product.put("Vendor", vendorName);
// CartManager.addToCart(product);
// System.out.println("Added to cart: " + product.get("Name"));

// // Add animation feedback
// ScaleTransition st = new ScaleTransition(Duration.millis(100), addToCart);
// st.setToX(0.95);
// st.setToY(0.95);
// st.setAutoReverse(true);
// st.setCycleCount(2);
// st.play();
// });

// Button heart = new Button("❤️");
// heart.setStyle("""
// -fx-background-color: linear-gradient(to right, #ff6b6b, #ee5a52);
// -fx-text-fill: white;
// -fx-background-radius: 25;
// -fx-font-size: 16;
// -fx-padding: 8 12;
// -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 5, 0, 0, 2);
// -fx-cursor: hand;
// """);

// // Button Container
// HBox buttonContainer = new HBox(10);
// buttonContainer.setAlignment(Pos.CENTER);
// buttonContainer.getChildren().addAll(buyNow, addToCart);

// card.getChildren().addAll(imgV, nameLabel, priceLabel, buttonContainer,
// heart);
// productCards.getChildren().add(card);
// }

// // Enhanced ScrollPane
// ScrollPane scrollPane = new ScrollPane(productCards);
// scrollPane.setFitToWidth(true);
// scrollPane.setStyle("""
// -fx-background: linear-gradient(to bottom, #f8f9fa, #e9ecef);
// -fx-background-color: transparent;
// """);
// scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
// scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);

// // Enhanced Root Layout
// VBox root = new VBox();
// root.setStyle("""
// -fx-background-color: linear-gradient(to bottom, #667eea 0%, #764ba2 50%,
// #f8f9fa 50%, #e9ecef 100%);
// """);
// root.setAlignment(Pos.TOP_CENTER);

// // Header Container
// VBox headerContainer = new VBox();
// headerContainer.setStyle("-fx-background-color: transparent;");
// headerContainer.getChildren().addAll(nameC, welcome);
// headerContainer.setAlignment(Pos.CENTER);

// root.getChildren().addAll(topBar, headerContainer, scrollPane);

// return root;
// }

// // Helper method to create navigation labels
// private Label createNavLabel(String text) {
// Label label = new Label(text);
// label.setStyle("""
// -fx-text-fill: white;
// -fx-font-weight: bold;
// -fx-padding: 10 15;
// -fx-background-radius: 20;
// -fx-cursor: hand;
// -fx-font-size: 13;
// """);

// label.setOnMouseEntered(e -> {
// label.setStyle("""
// -fx-text-fill: white;
// -fx-font-weight: bold;
// -fx-padding: 10 15;
// -fx-background-color: rgba(255,255,255,0.2);
// -fx-background-radius: 20;
// -fx-cursor: hand;
// -fx-font-size: 13;
// """);

// ScaleTransition st = new ScaleTransition(Duration.millis(150), label);
// st.setToX(1.1);
// st.setToY(1.1);
// st.play();
// });

// label.setOnMouseExited(e -> {
// label.setStyle("""
// -fx-text-fill: white;
// -fx-font-weight: bold;
// -fx-padding: 10 15;
// -fx-background-radius: 20;
// -fx-cursor: hand;
// -fx-font-size: 13;
// """);

// ScaleTransition st = new ScaleTransition(Duration.millis(150), label);
// st.setToX(1.0);
// st.setToY(1.0);
// st.play();
// });

// return label;
// }

// // Helper method to create styled buttons
// private Button createStyledButton(String text, String color1, String color2)
// {
// Button button = new Button(text);
// button.setStyle(String.format("""
// -fx-background-color: linear-gradient(to right, %s, %s);
// -fx-text-fill: white;
// -fx-background-radius: 25;
// -fx-padding: 10 20;
// -fx-font-weight: bold;
// -fx-font-size: 12;
// -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 5, 0, 0, 2);
// -fx-cursor: hand;
// """, color1, color2));

// button.setOnMouseEntered(e -> {
// ScaleTransition st = new ScaleTransition(Duration.millis(150), button);
// st.setToX(1.05);
// st.setToY(1.05);
// st.play();
// });

// button.setOnMouseExited(e -> {
// ScaleTransition st = new ScaleTransition(Duration.millis(150), button);
// st.setToX(1.0);
// st.setToY(1.0);
// st.play();
// });

// return button;
// }

// // Helper method to create product buttons
// private Button createProductButton(String text, String color1, String color2)
// {
// Button button = new Button(text);
// button.setStyle(String.format("""
// -fx-background-color: linear-gradient(to right, %s, %s);
// -fx-text-fill: white;
// -fx-background-radius: 20;
// -fx-padding: 12 20;
// -fx-font-weight: bold;
// -fx-font-size: 13;
// -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 5, 0, 0, 2);
// -fx-cursor: hand;
// -fx-pref-width: 110;
// """, color1, color2));

// button.setOnMouseEntered(e -> {
// button.setStyle(String.format("""
// -fx-background-color: linear-gradient(to right, %s, %s);
// -fx-text-fill: white;
// -fx-background-radius: 20;
// -fx-padding: 12 20;
// -fx-font-weight: bold;
// -fx-font-size: 13;
// -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 8, 0, 0, 3);
// -fx-cursor: hand;
// -fx-pref-width: 110;
// """, color1, color2));
// });

// button.setOnMouseExited(e -> {
// button.setStyle(String.format("""
// -fx-background-color: linear-gradient(to right, %s, %s);
// -fx-text-fill: white;
// -fx-background-radius: 20;
// -fx-padding: 12 20;
// -fx-font-weight: bold;
// -fx-font-size: 13;
// -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 5, 0, 0, 2);
// -fx-cursor: hand;
// -fx-pref-width: 110;
// """, color1, color2));
// });

// return button;
// }

// // Original methods preserved exactly for functionality
// void initializeDashBoard() {
// ProductDashboard pd = new ProductDashboard();
// pd.setPdStage(pStage);
// pdScene = new Scene(pd.createHomePage(), 1000, 800);
// pd.setPdScene(pdScene);
// }

// void initializeNameOfShopPage() {
// NameOfShopPage ns = new NameOfShopPage();
// ns.setNsStage(pStage);
// nsScene = new Scene(ns.createNameOfShopPage(), 1000, 800);
// ns.setnScene(nsScene);
// }

// void initializeAssistantMode() {
// AssistantModePage as = new AssistantModePage();
// as.setAsStage(pStage);
// aScene = new Scene(as.createAssistantModePage(this::backbt), 1000, 800);
// as.setAsScene(aScene);
// }

// void initializeProjectMode() {
// ProjectModePage pg = new ProjectModePage();
// pg.setPmStage(pStage);
// pmScene = new Scene(pg.createProjectModePage(this::backbt), 1000, 800);
// pg.setPmScene(pScene);
// }

// void initializeProfile() {
// ProfilPage pf = new ProfilPage();
// pf.setPfStage(pStage);
// pfScene = new Scene(pf.createProfilePage(this::backbt), 1000, 800);
// pf.setPfScene(pfScene);
// }

// void initializeCart() {
// ShoppingCartPage pg = new ShoppingCartPage();
// pg.setSpStage(pStage);
// cScene = new Scene(pg.createShoppingCart(), 1000, 800);
// pg.setSpScene(cScene);
// }

// void initializeBillingPage(Map<String, Object> selectedProduct) {
// CustomerBillingPage cb = new CustomerBillingPage();
// cb.setCbStage(pStage);
// List<Map<String, Object>> singleProductList = List.of(selectedProduct);
// cbScene = new Scene(cb.createCustomerBillingPage(this::backbt,
// singleProductList), 1000, 800);
// cb.setCbScene(cbScene);
// }

// void backbt() {
// pStage.setScene(pScene);
// }
// }