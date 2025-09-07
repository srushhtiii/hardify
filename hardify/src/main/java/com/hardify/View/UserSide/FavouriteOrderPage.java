package com.hardify.View.UserSide;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.google.cloud.firestore.FieldValue;
import com.hardify.Model.CartManager;
import com.hardify.controller.Database;

import javafx.animation.*;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;

public class FavouriteOrderPage {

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

    Stage fvStage;
    Scene fvScene;

    public Stage getFvStage() {
        return fvStage;
    }

    public void setFvStage(Stage fvStage) {
        this.fvStage = fvStage;
    }

    public Scene getFvScene() {
        return fvScene;
    }

    public void setFvScene(Scene fvScene) {
        this.fvScene = fvScene;
    }

    VBox createFavouriteOrderPage(String username, Runnable rn) {
        VBox root = new VBox();
        root.setStyle(
                "-fx-background-color: linear-gradient(to bottom, " + PRIMARY_BLACK + " 0%, " +
                        SECONDARY_BLACK + " 50%, " + PRIMARY_BLACK + " 100%);");

        // Enhanced Header Section with dark theme
        VBox headerSection = createEnhancedHeader(rn);

        // Enhanced Orders Section with dark theme
        ScrollPane ordersScrollPane = createEnhancedOrdersSection(username);

        // Enhanced Suggestions Section with dark theme
        // VBox suggestionsSection = createEnhancedSuggestionsSection();

        root.getChildren().addAll(headerSection, ordersScrollPane);

        // Simple page fade-in animation
        FadeTransition fadeIn = new FadeTransition(Duration.millis(800), root);
        fadeIn.setFromValue(0.0);
        fadeIn.setToValue(1.0);
        fadeIn.play();

        return root;
    }

    private VBox createEnhancedHeader(Runnable rn) {
        VBox headerSection = new VBox(20);
        headerSection.setPadding(new Insets(30, 40, 20, 40));

        // Enhanced Back Button Row with dark theme
        HBox backRow = new HBox();
        backRow.setAlignment(Pos.CENTER_LEFT);

        Button back = createEnhancedButton("← BACK", ACCENT_RED);
        back.setOnAction(e -> rn.run()); // Preserving original functionality

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        // Enhanced Favorites Status Badge with red theme
        Label statusBadge = new Label("❤ Your Favorites");
        statusBadge.setStyle(
                "-fx-background-color: " + ACCENT_RED + ";" +
                        "-fx-text-fill: " + TEXT_WHITE + ";" +
                        "-fx-padding: 8 16 8 16;" +
                        "-fx-background-radius: 15;" +
                        "-fx-font-size: 12px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-effect: dropshadow(gaussian, " + DARK_RED + ", 5, 0.3, 0, 2);");

        backRow.getChildren().addAll(back, spacer, statusBadge);

        // Enhanced Title Section with dark theme
        VBox titleSection = new VBox(15);
        titleSection.setAlignment(Pos.CENTER);

        // Enhanced Favorite Icon with red glow (removed pulse animation)
        Text favoriteIcon = new Text("💖");
        favoriteIcon.setStyle(
                "-fx-font-size: 40px;" +
                        "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 8, 0.3, 0, 0);");

        // Simple icon hover animation
        ScaleTransition iconScale = new ScaleTransition(Duration.millis(200), favoriteIcon);
        favoriteIcon.setOnMouseEntered(e -> {
            iconScale.setToX(1.1);
            iconScale.setToY(1.1);
            iconScale.play();
        });
        favoriteIcon.setOnMouseExited(e -> {
            iconScale.setToX(1.0);
            iconScale.setToY(1.0);
            iconScale.play();
        });

        // Enhanced Title with white text (preserving original text)
        Text title = new Text("Favorite Orders");
        title.setStyle(
                "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-size: 32px;" +
                        "-fx-fill: " + TEXT_WHITE + ";" +
                        "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 5, 0.5, 2, 2);");

        // Enhanced Subtitle with light gray text
        Text subtitle = new Text("Your most loved purchases and wishlist items");
        subtitle.setStyle(
                "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-font-size: 16px;" +
                        "-fx-fill: " + TEXT_LIGHT_GRAY + ";");

        // Enhanced underline with red gradient
        Region underline = new Region();
        underline.setPrefHeight(3);
        underline.setPrefWidth(200);
        underline.setStyle(
                "-fx-background-color: linear-gradient(to right, " + ACCENT_RED + ", " + BRIGHT_RED + ");" +
                        "-fx-background-radius: 2;");

        // Simple underline animation
        ScaleTransition underlineScale = new ScaleTransition(Duration.millis(800), underline);
        underlineScale.setFromX(0.0);
        underlineScale.setToX(1.0);
        underlineScale.setDelay(Duration.millis(300));
        underlineScale.play();

        titleSection.getChildren().addAll(favoriteIcon, title, underline, subtitle);
        headerSection.getChildren().addAll(backRow, titleSection);

        return headerSection;
    }

    //

    private ScrollPane createEnhancedOrdersSection(String username) {
        VBox orderContainer = new VBox(25);
        orderContainer.setPadding(new Insets(20, 40, 20, 40));
        orderContainer.setStyle("-fx-background-color: #0D0D0D;");

        List<Map<String, Object>> favoriteItems = Database.getUserFavorites(username);

        HBox sectionHeader = new HBox(15);
        sectionHeader.setAlignment(Pos.CENTER_LEFT);

        Text sectionTitle = new Text("💝 Favorite Items");
        sectionTitle.setStyle("-fx-font-size: 20px; -fx-fill: white;");

        Label itemCount = new Label(favoriteItems.size() + " Items");
        itemCount.setStyle("-fx-background-color: #DC2626; -fx-text-fill: white;");

        sectionHeader.getChildren().addAll(sectionTitle, itemCount);

        VBox ordersBox = new VBox(15);
        ordersBox.setPadding(new Insets(30));
        ordersBox.setStyle("-fx-background-color: #1F1F1F;");

        for (Map<String, Object> product : favoriteItems) {
            String name = (String) product.getOrDefault("Name", "Unnamed Product");
            String description = (String) product.getOrDefault("Description", "No description");
            String imageUrl = (String) product.getOrDefault("ImageUrl", "");
            String price = (String) product.getOrDefault("Price", "0");
            String productId = (String) product.getOrDefault("ProductId", "No Product Id");

            HBox orderItem = createOrderItem(name, description, imageUrl, price, productId,username);
            orderItem.setOpacity(0);
            ordersBox.getChildren().add(orderItem);
            createOrderItemAnimation(orderItem, 200);
        }

        orderContainer.getChildren().addAll(sectionHeader, ordersBox);
        ScrollPane scrollPane = new ScrollPane(orderContainer);
        scrollPane.setStyle(
                "-fx-background-color: transparent;" + // overall ScrollPane
                        "-fx-background: transparent;" +
                        "-fx-control-inner-background: #0D0D0D;" // viewport background
        );
        scrollPane.setFitToWidth(true);
        return scrollPane;
    }

    private void createOrderItemAnimation(HBox orderItem, int delay) {
        FadeTransition itemFade = new FadeTransition(Duration.millis(400), orderItem);
        itemFade.setFromValue(0.0);
        itemFade.setToValue(1.0);
        itemFade.setDelay(Duration.millis(delay));

        TranslateTransition itemSlide = new TranslateTransition(Duration.millis(400), orderItem);
        itemSlide.setFromX(-30);
        itemSlide.setToX(0);
        itemSlide.setDelay(Duration.millis(delay));

        ParallelTransition itemAnimation = new ParallelTransition(itemFade, itemSlide);
        itemAnimation.play();
    }

    // Enhanced version of original createOrderItem method with dark theme
    // (preserving all functionality)
    private HBox createOrderItem(String name, String description, String imageUrl, String price, String productId,String username) {
        HBox orderRow = new HBox(20);
        orderRow.setAlignment(Pos.CENTER_LEFT);
        orderRow.setPadding(new Insets(15));
        orderRow.setStyle(
                "-fx-background-color: " + MEDIUM_GRAY + ";" +
                        "-fx-background-radius: 15;" +
                        "-fx-border-radius: 15;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 8, 0, 0, 3);");

        // Enhanced Image placeholder with dark theme (preserving original structure)
        VBox image = new VBox();
        image.setStyle(
                "-fx-background-color: " + LIGHT_GRAY + ";" +
                        "-fx-background-radius: 10;" +
                        "-fx-border-radius: 10;" +
                        "-fx-effect: innershadow(gaussian, rgba(0,0,0,0.3), 5, 0, 0, 2);");
        image.setPrefSize(80, 80); // Enhanced from original 70x70
        image.setAlignment(Pos.CENTER);

        ImageView productImageView;
        try {
            Image img = new Image(imageUrl, 80, 80, true, true); // Set width/height as needed
            productImageView = new ImageView(img);
        } catch (Exception e) {
            productImageView = new ImageView(); // fallback empty image
            System.out.println("Image loading failed: " + e.getMessage());
        }
        image.getChildren().add(productImageView);

        // Enhanced Info section with white text (preserving original structure)
        VBox infoBox = new VBox(8);
        infoBox.setAlignment(Pos.CENTER_LEFT);

        Label nameLabel = new Label(name);
        nameLabel.setStyle(
                "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-size: 16px;" +
                        "-fx-text-fill: " + TEXT_WHITE + ";");

        Label desc = new Label(description != null ? description : "No description available");
        desc.setStyle(
                "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-font-size: 13px;" +
                        "-fx-text-fill: " + TEXT_LIGHT_GRAY + ";");

        // Enhanced Buttons with red theme (preserving original functionality and
        // styling)
        HBox buttonBox = new HBox(10);
        Button addBtn = new Button("🛒 Add To Cart");
        addBtn.setOnAction(e -> {
            Map<String, Object> product = new HashMap<>();
            product.put("ProductId", productId);
            product.put("Name", name);
            product.put("Description", description);
            product.put("ImageUrl", imageUrl);
            product.put("Price", price);

            CartManager.addToCart(product); // Your existing method
            System.out.println("Added to cart: " + name);
        });
        Button deleteBtn = new Button("🗑 Delete");
        deleteBtn.setOnAction(e -> {
            try {
                Database.db.collection("userFavorites")
                        .document(username)
                        .update(productId, FieldValue.delete());
                System.out.println("Deleted from favorites: " + name);
            } catch (Exception ex) {
                System.out.println("Error deleting favorite: " + ex.getMessage());
            }
        });

        // Enhanced styling with red theme
        addBtn.setStyle(
                "-fx-background-color: " + ACCENT_RED + ";" +
                        "-fx-text-fill: " + TEXT_WHITE + ";" +
                        "-fx-font-size: 12px;" +
                        "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-padding: 8 15 8 15;" +
                        "-fx-background-radius: 15;" +
                        "-fx-cursor: hand;" +
                        "-fx-effect: dropshadow(gaussian, " + DARK_RED + ", 5, 0.3, 0, 2);");

        deleteBtn.setStyle(
                "-fx-background-color: " + DARK_GRAY + ";" +
                        "-fx-text-fill: " + TEXT_WHITE + ";" +
                        "-fx-font-size: 12px;" +
                        "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-padding: 8 15 8 15;" +
                        "-fx-background-radius: 15;" +
                        "-fx-cursor: hand;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.5), 5, 0, 0, 2);");

        // Enhanced button hover animations
        ScaleTransition addScale = new ScaleTransition(Duration.millis(150), addBtn);
        ScaleTransition deleteScale = new ScaleTransition(Duration.millis(150), deleteBtn);

        addBtn.setOnMouseEntered(e -> {
            addBtn.setStyle(
                    "-fx-background-color: " + BRIGHT_RED + ";" +
                            "-fx-text-fill: " + TEXT_WHITE + ";" +
                            "-fx-font-size: 12px;" +
                            "-fx-font-family: 'Segoe UI', 'Arial';" +
                            "-fx-padding: 8 15 8 15;" +
                            "-fx-background-radius: 15;" +
                            "-fx-cursor: hand;" +
                            "-fx-effect: dropshadow(gaussian, " + DARK_RED + ", 8, 0.4, 0, 3);");
            addScale.setToX(1.05);
            addScale.setToY(1.05);
            addScale.play();
        });

        addBtn.setOnMouseExited(e -> {
            addBtn.setStyle(
                    "-fx-background-color: " + ACCENT_RED + ";" +
                            "-fx-text-fill: " + TEXT_WHITE + ";" +
                            "-fx-font-size: 12px;" +
                            "-fx-font-family: 'Segoe UI', 'Arial';" +
                            "-fx-padding: 8 15 8 15;" +
                            "-fx-background-radius: 15;" +
                            "-fx-cursor: hand;" +
                            "-fx-effect: dropshadow(gaussian, " + DARK_RED + ", 5, 0.3, 0, 2);");
            addScale.setToX(1.0);
            addScale.setToY(1.0);
            addScale.play();
        });

        deleteBtn.setOnMouseEntered(e -> {
            deleteBtn.setStyle(
                    "-fx-background-color: " + MEDIUM_GRAY + ";" +
                            "-fx-text-fill: " + TEXT_WHITE + ";" +
                            "-fx-font-size: 12px;" +
                            "-fx-font-family: 'Segoe UI', 'Arial';" +
                            "-fx-padding: 8 15 8 15;" +
                            "-fx-background-radius: 15;" +
                            "-fx-cursor: hand;" +
                            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.7), 8, 0, 0, 3);");
            deleteScale.setToX(1.05);
            deleteScale.setToY(1.05);
            deleteScale.play();
        });

        deleteBtn.setOnMouseExited(e -> {
            deleteBtn.setStyle(
                    "-fx-background-color: " + DARK_GRAY + ";" +
                            "-fx-text-fill: " + TEXT_WHITE + ";" +
                            "-fx-font-size: 12px;" +
                            "-fx-font-family: 'Segoe UI', 'Arial';" +
                            "-fx-padding: 8 15 8 15;" +
                            "-fx-background-radius: 15;" +
                            "-fx-cursor: hand;" +
                            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.5), 5, 0, 0, 2);");
            deleteScale.setToX(1.0);
            deleteScale.setToY(1.0);
            deleteScale.play();
        });

        buttonBox.getChildren().addAll(addBtn, deleteBtn);
        infoBox.getChildren().addAll(nameLabel, desc, buttonBox);

        // Spacer + Enhanced Price with red theme (preserving original structure)
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        VBox priceSection = new VBox(5);
        priceSection.setAlignment(Pos.CENTER_RIGHT);

        Label priceLabel = new Label("Price\n" + (price != null ? price + "/-" : "NA"));
        priceLabel.setStyle(
                "-fx-font-weight: bold;" +
                        "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-font-size: 16px;" +
                        "-fx-text-fill: " + BRIGHT_RED + ";" +
                        "-fx-text-alignment: center;");

        // Enhanced favorite indicator with red glow
        Text favoriteHeart = new Text("❤");
        favoriteHeart.setStyle(
                "-fx-font-size: 20px;" +
                        "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 5, 0.3, 0, 0);");

        priceSection.getChildren().addAll(favoriteHeart, priceLabel);
        orderRow.getChildren().addAll(image, infoBox, spacer, priceSection);

        // Enhanced hover effect for entire row
        ScaleTransition rowScale = new ScaleTransition(Duration.millis(150), orderRow);

        orderRow.setOnMouseEntered(e -> {
            orderRow.setStyle(
                    "-fx-background-color: " + LIGHT_GRAY + ";" +
                            "-fx-background-radius: 15;" +
                            "-fx-border-radius: 15;" +
                            "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 12, 0.3, 0, 5);");
            rowScale.setToX(1.02);
            rowScale.setToY(1.02);
            rowScale.play();
        });

        orderRow.setOnMouseExited(e -> {
            orderRow.setStyle(
                    "-fx-background-color: " + MEDIUM_GRAY + ";" +
                            "-fx-background-radius: 15;" +
                            "-fx-border-radius: 15;" +
                            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 8, 0, 0, 3);");
            rowScale.setToX(1.0);
            rowScale.setToY(1.0);
            rowScale.play();
        });

        return orderRow;
    }

    // Enhanced version of original createSuggestionCard method with dark theme
    // (preserving all functionality)
    // private VBox createSuggestionCard(String name, String info, String price) {
    // VBox card = new VBox(12);
    // card.setStyle(
    // "-fx-background-color: " + CARD_BACKGROUND + ";" +
    // "-fx-border-color: " + BORDER_GRAY + ";" +
    // "-fx-border-width: 1;" +
    // "-fx-background-radius: 20;" +
    // "-fx-border-radius: 20;" +
    // "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.6), 15, 0, 0, 5);" +
    // "-fx-cursor: hand;");
    // card.setAlignment(Pos.CENTER);
    // card.setPrefWidth(180); // Enhanced from original 150
    // card.setPrefHeight(280);
    // card.setPadding(new Insets(20, 15, 20, 15));

    // // Enhanced Image placeholder with dark theme (preserving original structure)
    // VBox imageBox = new VBox();
    // imageBox.setStyle(
    // "-fx-background-color: " + MEDIUM_GRAY + ";" +
    // "-fx-background-radius: 15;" +
    // "-fx-border-radius: 15;" +
    // "-fx-effect: innershadow(gaussian, rgba(0,0,0,0.3), 8, 0, 0, 2);");
    // imageBox.setPrefSize(120, 100); // Enhanced from original 100x100
    // imageBox.setAlignment(Pos.CENTER);

    // Text imageIcon = new Text("🛍");
    // imageIcon.setStyle(
    // "-fx-font-size: 28px;" +
    // "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 3, 0.3, 0, 0);");

    // Label imageLabel = new Label("Image of\nthe product");
    // imageLabel.setStyle(
    // "-fx-font-size: 10px;" +
    // "-fx-text-fill: " + TEXT_MEDIUM_GRAY + ";" +
    // "-fx-text-alignment: center;");

    // imageBox.getChildren().addAll(imageIcon, imageLabel);

    // // Enhanced Labels with white text (preserving original structure and
    // // properties)
    // Label nameLabel = new Label(name);
    // nameLabel.setStyle(
    // "-fx-font-family: 'Segoe UI', 'Arial';" +
    // "-fx-font-weight: bold;" +
    // "-fx-font-size: 14px;" +
    // "-fx-text-fill: " + TEXT_WHITE + ";" +
    // "-fx-text-alignment: center;");
    // nameLabel.setWrapText(true);
    // nameLabel.setMaxWidth(150);

    // Label infoLabel = new Label(info);
    // infoLabel.setStyle(
    // "-fx-font-family: 'Segoe UI', 'Arial';" +
    // "-fx-font-size: 12px;" +
    // "-fx-text-fill: " + TEXT_LIGHT_GRAY + ";" +
    // "-fx-text-alignment: center;");
    // infoLabel.setWrapText(true);
    // infoLabel.setMaxWidth(150);

    // Label priceLabel = new Label(price);
    // priceLabel.setStyle(
    // "-fx-font-weight: bold;" +
    // "-fx-font-family: 'Segoe UI', 'Arial';" +
    // "-fx-font-size: 16px;" +
    // "-fx-text-fill: " + BRIGHT_RED + ";");

    // // Enhanced Cart Button with red theme (preserving original styling and
    // shape)
    // Button cartButton = new Button("🛒");
    // cartButton.setStyle(
    // "-fx-background-color: " + ACCENT_RED + ";" +
    // "-fx-text-fill: " + TEXT_WHITE + ";" +
    // "-fx-font-size: 16px;" +
    // "-fx-padding: 10 12 10 12;" +
    // "-fx-background-radius: 20;" +
    // "-fx-cursor: hand;" +
    // "-fx-effect: dropshadow(gaussian, " + DARK_RED + ", 8, 0.3, 0, 3);");

    // // Enhanced button hover animation
    // ScaleTransition cartScale = new ScaleTransition(Duration.millis(150),
    // cartButton);

    // cartButton.setOnMouseEntered(e -> {
    // cartButton.setStyle(
    // "-fx-background-color: " + BRIGHT_RED + ";" +
    // "-fx-text-fill: " + TEXT_WHITE + ";" +
    // "-fx-font-size: 16px;" +
    // "-fx-padding: 10 12 10 12;" +
    // "-fx-background-radius: 20;" +
    // "-fx-cursor: hand;" +
    // "-fx-effect: dropshadow(gaussian, " + DARK_RED + ", 12, 0.5, 0, 4);");
    // cartScale.setToX(1.1);
    // cartScale.setToY(1.1);
    // cartScale.play();
    // });

    // cartButton.setOnMouseExited(e -> {
    // cartButton.setStyle(
    // "-fx-background-color: " + ACCENT_RED + ";" +
    // "-fx-text-fill: " + TEXT_WHITE + ";" +
    // "-fx-font-size: 16px;" +
    // "-fx-padding: 10 12 10 12;" +
    // "-fx-background-radius: 20;" +
    // "-fx-cursor: hand;" +
    // "-fx-effect: dropshadow(gaussian, " + DARK_RED + ", 8, 0.3, 0, 3);");
    // cartScale.setToX(1.0);
    // cartScale.setToY(1.0);
    // cartScale.play();
    // });

    // card.getChildren().addAll(imageBox, nameLabel, infoLabel, priceLabel,
    // cartButton);

    // // Enhanced hover animations for the entire card
    // ScaleTransition cardScale = new ScaleTransition(Duration.millis(150), card);
    // TranslateTransition cardFloat = new TranslateTransition(Duration.millis(150),
    // card);

    // card.setOnMouseEntered(e -> {
    // card.setStyle(
    // "-fx-background-color: " + MEDIUM_GRAY + ";" +
    // "-fx-border-color: " + ACCENT_RED + ";" +
    // "-fx-border-width: 2;" +
    // "-fx-background-radius: 20;" +
    // "-fx-border-radius: 20;" +
    // "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 20, 0.3, 0, 8);" +
    // "-fx-cursor: hand;");
    // cardScale.setToX(1.03);
    // cardScale.setToY(1.03);
    // cardFloat.setToY(-3);
    // cardScale.play();
    // cardFloat.play();
    // });

    // card.setOnMouseExited(e -> {
    // card.setStyle(
    // "-fx-background-color: " + CARD_BACKGROUND + ";" +
    // "-fx-border-color: " + BORDER_GRAY + ";" +
    // "-fx-border-width: 1;" +
    // "-fx-background-radius: 20;" +
    // "-fx-border-radius: 20;" +
    // "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.6), 15, 0, 0, 5);" +
    // "-fx-cursor: hand;");
    // cardScale.setToX(1.0);
    // cardScale.setToY(1.0);
    // cardFloat.setToY(0);
    // cardScale.play();
    // cardFloat.play();
    // });

    // return card;
    // }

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
}

// package com.hardify.View.UserSide;

// import javafx.animation.*;
// import javafx.geometry.Insets;
// import javafx.geometry.Pos;
// import javafx.scene.Scene;
// import javafx.scene.control.Button;
// import javafx.scene.control.Label;
// import javafx.scene.control.ScrollPane;
// import javafx.scene.layout.HBox;
// import javafx.scene.layout.Priority;
// import javafx.scene.layout.Region;
// import javafx.scene.layout.VBox;
// import javafx.scene.paint.Color;
// import javafx.scene.text.Font;
// import javafx.scene.text.Text;
// import javafx.stage.Stage;
// import javafx.util.Duration;

// public class FavouriteOrderPage {
// Stage fvStage;
// Scene fvScene;

// public Stage getFvStage() {
// return fvStage;
// }

// public void setFvStage(Stage fvStage) {
// this.fvStage = fvStage;
// }

// public Scene getFvScene() {
// return fvScene;
// }

// public void setFvScene(Scene fvScene) {
// this.fvScene = fvScene;
// }

// VBox createFavouriteOrderPage(Runnable rn) {
// VBox root = new VBox();
// root.setStyle(
// "-fx-background-color: linear-gradient(to bottom, #0f0f0f 0%, #1a1a1a 50%,
// #0f0f0f 100%);"
// );

// // Enhanced Header Section
// VBox headerSection = createEnhancedHeader(rn);

// // Enhanced Orders Section
// ScrollPane ordersScrollPane = createEnhancedOrdersSection();

// // Enhanced Suggestions Section
// VBox suggestionsSection = createEnhancedSuggestionsSection();

// root.getChildren().addAll(headerSection, ordersScrollPane,
// suggestionsSection);

// // Add page fade-in animation
// FadeTransition fadeIn = new FadeTransition(Duration.millis(800), root);
// fadeIn.setFromValue(0.0);
// fadeIn.setToValue(1.0);
// fadeIn.play();

// return root;
// }

// private VBox createEnhancedHeader(Runnable rn) {
// VBox headerSection = new VBox(20);
// headerSection.setPadding(new Insets(30, 40, 20, 40));

// // Enhanced Back Button Row
// HBox backRow = new HBox();
// backRow.setAlignment(Pos.CENTER_LEFT);

// Button back = createEnhancedButton("← BACK", "#667eea");
// back.setOnAction(e -> rn.run()); // Preserving original functionality

// Region spacer = new Region();
// HBox.setHgrow(spacer, Priority.ALWAYS);

// // Favorites Status Badge
// Label statusBadge = new Label("❤️ Your Favorites");
// statusBadge.setStyle(
// "-fx-background-color: #e74c3c;" +
// "-fx-text-fill: white;" +
// "-fx-padding: 8 16 8 16;" +
// "-fx-background-radius: 15;" +
// "-fx-font-size: 12px;" +
// "-fx-font-weight: bold;"
// );

// backRow.getChildren().addAll(back, spacer, statusBadge);

// // Enhanced Title Section
// VBox titleSection = new VBox(15);
// titleSection.setAlignment(Pos.CENTER);

// // Favorite Icon
// Text favoriteIcon = new Text("💖");
// favoriteIcon.setStyle("-fx-font-size: 40px;");

// // Add pulse animation to icon
// ScaleTransition iconPulse = new ScaleTransition(Duration.millis(1500),
// favoriteIcon);
// iconPulse.setFromX(1.0);
// iconPulse.setFromY(1.0);
// iconPulse.setToX(1.2);
// iconPulse.setToY(1.2);
// iconPulse.setAutoReverse(true);
// iconPulse.setCycleCount(Timeline.INDEFINITE);
// iconPulse.play();

// // Enhanced Title (preserving original text)
// Text title = new Text("Favorite Orders");
// title.setStyle(
// "-fx-font-family: 'Arial Black';" +
// "-fx-font-size: 32px;" +
// "-fx-fill: white;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.8), 5, 0, 2, 2);"
// );

// // Subtitle
// Text subtitle = new Text("Your most loved purchases and wishlist items");
// subtitle.setStyle(
// "-fx-font-family: 'Arial';" +
// "-fx-font-size: 16px;" +
// "-fx-fill: #bdc3c7;"
// );

// // Animated underline
// Region underline = new Region();
// underline.setPrefHeight(3);
// underline.setPrefWidth(200);
// underline.setStyle(
// "-fx-background-color: linear-gradient(to right, #e74c3c, #c0392b);" +
// "-fx-background-radius: 2;"
// );

// // Animate underline
// ScaleTransition underlineScale = new ScaleTransition(Duration.millis(1000),
// underline);
// underlineScale.setFromX(0.0);
// underlineScale.setToX(1.0);
// underlineScale.setDelay(Duration.millis(300));
// underlineScale.play();

// titleSection.getChildren().addAll(favoriteIcon, title, underline, subtitle);

// headerSection.getChildren().addAll(backRow, titleSection);
// return headerSection;
// }

// private ScrollPane createEnhancedOrdersSection() {
// VBox orderContainer = new VBox(25);
// orderContainer.setPadding(new Insets(20, 40, 20, 40));

// // Section Header
// HBox sectionHeader = new HBox(15);
// sectionHeader.setAlignment(Pos.CENTER_LEFT);

// Text sectionTitle = new Text("💝 Favorite Items");
// sectionTitle.setStyle(
// "-fx-font-family: 'Arial Black';" +
// "-fx-font-size: 20px;" +
// "-fx-fill: white;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.8), 3, 0, 1, 1);"
// );

// Label itemCount = new Label("2 Items");
// itemCount.setStyle(
// "-fx-background-color: #e74c3c;" +
// "-fx-text-fill: white;" +
// "-fx-padding: 6 12 6 12;" +
// "-fx-background-radius: 12;" +
// "-fx-font-size: 12px;" +
// "-fx-font-weight: bold;"
// );

// sectionHeader.getChildren().addAll(sectionTitle, itemCount);

// // Enhanced Orders Box (preserving original structure)
// VBox ordersBox = new VBox(15);
// ordersBox.setPadding(new Insets(30));
// ordersBox.setStyle(
// "-fx-background-color: white;" +
// "-fx-background-radius: 20;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 20, 0, 0, 8);"
// );

// // Preserving original order items creation
// HBox orderItem1 = createOrderItem("Product 1");
// HBox orderItem2 = createOrderItem("Product 1");

// // Add staggered animations for order items
// Timeline orderAnimation = new Timeline(
// new KeyFrame(Duration.millis(0),
// new KeyValue(orderItem1.translateXProperty(), -50),
// new KeyValue(orderItem1.opacityProperty(), 0)
// ),
// new KeyFrame(Duration.millis(400),
// new KeyValue(orderItem1.translateXProperty(), 0),
// new KeyValue(orderItem1.opacityProperty(), 1)
// ),
// new KeyFrame(Duration.millis(200),
// new KeyValue(orderItem2.translateXProperty(), -50),
// new KeyValue(orderItem2.opacityProperty(), 0)
// ),
// new KeyFrame(Duration.millis(600),
// new KeyValue(orderItem2.translateXProperty(), 0),
// new KeyValue(orderItem2.opacityProperty(), 1)
// )
// );
// orderAnimation.setDelay(Duration.millis(500));
// orderAnimation.play();

// ordersBox.getChildren().addAll(orderItem1, orderItem2);

// orderContainer.getChildren().addAll(sectionHeader, ordersBox);

// ScrollPane scrollPane = new ScrollPane(orderContainer);
// scrollPane.setFitToWidth(true);
// scrollPane.setPrefHeight(300);
// scrollPane.setStyle(
// "-fx-background-color: transparent;" +
// "-fx-background: transparent;"
// );
// scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
// scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);

// return scrollPane;
// }

// private VBox createEnhancedSuggestionsSection() {
// VBox suggestionsSection = new VBox(25);
// suggestionsSection.setPadding(new Insets(20, 40, 40, 40));

// // Enhanced Suggestions Title (preserving original text)
// HBox titleRow = new HBox(15);
// titleRow.setAlignment(Pos.CENTER_LEFT);

// Text suggestionLabel = new Text("Suggestions");
// suggestionLabel.setStyle(
// "-fx-font-family: 'Arial Black';" +
// "-fx-font-size: 24px;" +
// "-fx-fill: white;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.8), 3, 0, 1, 1);"
// );

// Label recommendationBadge = new Label("🔥 Recommended");
// recommendationBadge.setStyle(
// "-fx-background-color: #f39c12;" +
// "-fx-text-fill: white;" +
// "-fx-padding: 6 12 6 12;" +
// "-fx-background-radius: 12;" +
// "-fx-font-size: 12px;" +
// "-fx-font-weight: bold;"
// );

// titleRow.getChildren().addAll(suggestionLabel, recommendationBadge);

// // Enhanced Suggestions Cards (preserving original loop structure)
// HBox suggestionCards = new HBox(20);
// suggestionCards.setAlignment(Pos.CENTER);

// for (int i = 0; i < 4; i++) {
// VBox suggestionCard = createSuggestionCard("Product name", "Some info",
// "00.0");

// // Add staggered animation for suggestion cards
// final int index = i;
// Timeline cardAnimation = new Timeline(
// new KeyFrame(Duration.millis(100 * index),
// new KeyValue(suggestionCard.translateYProperty(), 30),
// new KeyValue(suggestionCard.opacityProperty(), 0)
// ),
// new KeyFrame(Duration.millis(100 * index + 500),
// new KeyValue(suggestionCard.translateYProperty(), 0),
// new KeyValue(suggestionCard.opacityProperty(), 1)
// )
// );
// cardAnimation.setDelay(Duration.millis(800));
// cardAnimation.play();

// suggestionCards.getChildren().add(suggestionCard);
// }

// suggestionsSection.getChildren().addAll(titleRow, suggestionCards);
// return suggestionsSection;
// }

// // Enhanced version of original createOrderItem method (preserving all
// functionality)
// private HBox createOrderItem(String name) {
// HBox orderRow = new HBox(20);
// orderRow.setAlignment(Pos.CENTER_LEFT);
// orderRow.setPadding(new Insets(15));
// orderRow.setStyle(
// "-fx-background-color: #f8f9fa;" +
// "-fx-background-radius: 15;" +
// "-fx-border-radius: 15;"
// );

// // Enhanced Image placeholder (preserving original structure)
// VBox image = new VBox();
// image.setStyle(
// "-fx-background-color: linear-gradient(45deg, #f1f2f6, #ddd);" +
// "-fx-background-radius: 10;" +
// "-fx-border-radius: 10;" +
// "-fx-effect: innershadow(gaussian, rgba(0,0,0,0.1), 5, 0, 0, 2);"
// );
// image.setPrefSize(80, 80); // Enhanced from original 70x70
// image.setAlignment(Pos.CENTER);

// Text imageIcon = new Text("💖");
// imageIcon.setStyle("-fx-font-size: 24px;");

// Label imageText = new Label("Image of\nthe product");
// imageText.setStyle(
// "-fx-font-size: 10px;" +
// "-fx-text-fill: #7f8c8d;" +
// "-fx-text-alignment: center;"
// );

// image.getChildren().addAll(imageIcon, imageText);

// // Enhanced Info section (preserving original structure)
// VBox infoBox = new VBox(8);
// infoBox.setAlignment(Pos.CENTER_LEFT);

// Label nameLabel = new Label(name);
// nameLabel.setStyle(
// "-fx-font-family: 'Arial Black';" +
// "-fx-font-size: 16px;" +
// "-fx-text-fill: #2c3e50;"
// );

// Label desc = new Label("with description");
// desc.setStyle(
// "-fx-font-family: 'Arial';" +
// "-fx-font-size: 13px;" +
// "-fx-text-fill: #7f8c8d;"
// );

// // Enhanced Buttons (preserving original functionality and styling)
// HBox buttonBox = new HBox(10);
// Button addBtn = new Button("🛒 Add To Cart");
// Button deleteBtn = new Button("🗑️ Delete");

// // Preserving original styling with enhancements
// addBtn.setStyle(
// "-fx-background-color: #D32F2F;" +
// "-fx-text-fill: WHITE;" +
// "-fx-font-size: 12px;" +
// "-fx-padding: 8 15 8 15;" +
// "-fx-background-radius: 15;" +
// "-fx-cursor: hand;" +
// "-fx-effect: dropshadow(gaussian, rgba(211,47,47,0.3), 5, 0, 0, 2);"
// );

// deleteBtn.setStyle(
// "-fx-background-color: BLACK;" +
// "-fx-text-fill: WHITE;" +
// "-fx-font-size: 12px;" +
// "-fx-padding: 8 15 8 15;" +
// "-fx-background-radius: 15;" +
// "-fx-cursor: hand;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 5, 0, 0, 2);"
// );

// // Button hover animations
// ScaleTransition addScale = new ScaleTransition(Duration.millis(100), addBtn);
// ScaleTransition deleteScale = new ScaleTransition(Duration.millis(100),
// deleteBtn);

// addBtn.setOnMouseEntered(e -> {
// addScale.setToX(1.05);
// addScale.setToY(1.05);
// addScale.play();
// });
// addBtn.setOnMouseExited(e -> {
// addScale.setToX(1.0);
// addScale.setToY(1.0);
// addScale.play();
// });

// deleteBtn.setOnMouseEntered(e -> {
// deleteScale.setToX(1.05);
// deleteScale.setToY(1.05);
// deleteScale.play();
// });
// deleteBtn.setOnMouseExited(e -> {
// deleteScale.setToX(1.0);
// deleteScale.setToY(1.0);
// deleteScale.play();
// });

// buttonBox.getChildren().addAll(addBtn, deleteBtn);
// infoBox.getChildren().addAll(nameLabel, desc, buttonBox);

// // Spacer + Enhanced Price (preserving original structure)
// Region spacer = new Region();
// HBox.setHgrow(spacer, Priority.ALWAYS);

// VBox priceSection = new VBox(5);
// priceSection.setAlignment(Pos.CENTER_RIGHT);

// Label price = new Label("Price\n000/-");
// price.setStyle(
// "-fx-font-weight: bold;" +
// "-fx-font-family: 'Arial Black';" +
// "-fx-font-size: 16px;" +
// "-fx-text-fill: #e74c3c;" +
// "-fx-text-alignment: center;"
// );

// // Favorite indicator
// Text favoriteHeart = new Text("❤️");
// favoriteHeart.setStyle("-fx-font-size: 20px;");

// priceSection.getChildren().addAll(favoriteHeart, price);

// orderRow.getChildren().addAll(image, infoBox, spacer, priceSection);

// // Enhanced hover effect for entire row
// orderRow.setOnMouseEntered(e -> {
// orderRow.setStyle(
// "-fx-background-color: white;" +
// "-fx-background-radius: 15;" +
// "-fx-border-radius: 15;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 15, 0, 0, 8);"
// );
// });

// orderRow.setOnMouseExited(e -> {
// orderRow.setStyle(
// "-fx-background-color: #f8f9fa;" +
// "-fx-background-radius: 15;" +
// "-fx-border-radius: 15;"
// );
// });

// return orderRow;
// }

// // Enhanced version of original createSuggestionCard method (preserving all
// functionality)
// private VBox createSuggestionCard(String name, String info, String price) {
// VBox card = new VBox(12);
// card.setStyle(
// "-fx-background-color: white;" +
// "-fx-background-radius: 20;" +
// "-fx-border-radius: 20;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 15, 0, 0, 5);" +
// "-fx-cursor: hand;"
// );
// card.setAlignment(Pos.CENTER);
// card.setPrefWidth(180); // Enhanced from original 150
// card.setPrefHeight(280);
// card.setPadding(new Insets(20, 15, 20, 15));

// // Enhanced Image placeholder (preserving original structure)
// VBox imageBox = new VBox();
// imageBox.setStyle(
// "-fx-background-color: linear-gradient(45deg, #f1f2f6, #ddd);" +
// "-fx-background-radius: 15;" +
// "-fx-border-radius: 15;" +
// "-fx-effect: innershadow(gaussian, rgba(0,0,0,0.1), 8, 0, 0, 2);"
// );
// imageBox.setPrefSize(120, 100); // Enhanced from original 100x100
// imageBox.setAlignment(Pos.CENTER);

// Text imageIcon = new Text("🛍️");
// imageIcon.setStyle("-fx-font-size: 28px;");

// Label imageLabel = new Label("Image of\nthe product");
// imageLabel.setStyle(
// "-fx-font-size: 10px;" +
// "-fx-text-fill: #7f8c8d;" +
// "-fx-text-alignment: center;"
// );

// imageBox.getChildren().addAll(imageIcon, imageLabel);

// // Enhanced Labels (preserving original structure and properties)
// Label nameLabel = new Label(name);
// nameLabel.setStyle(
// "-fx-font-family: 'Arial Black';" +
// "-fx-font-size: 14px;" +
// "-fx-text-fill: #2c3e50;" +
// "-fx-text-alignment: center;"
// );
// nameLabel.setWrapText(true);
// nameLabel.setMaxWidth(150);

// Label infoLabel = new Label(info);
// infoLabel.setStyle(
// "-fx-font-family: 'Arial';" +
// "-fx-font-size: 12px;" +
// "-fx-text-fill: #7f8c8d;" +
// "-fx-text-alignment: center;"
// );
// infoLabel.setWrapText(true);
// infoLabel.setMaxWidth(150);

// Label priceLabel = new Label(price);
// priceLabel.setStyle(
// "-fx-font-weight: bold;" +
// "-fx-font-family: 'Arial Black';" +
// "-fx-font-size: 16px;" +
// "-fx-text-fill: #e74c3c;"
// );

// // Enhanced Cart Button (preserving original styling and shape)
// Button cartButton = new Button("🛒");
// cartButton.setStyle(
// "-fx-background-color: #e74c3c;" +
// "-fx-text-fill: white;" +
// "-fx-font-size: 16px;" +
// "-fx-padding: 10 12 10 12;" +
// "-fx-background-radius: 20;" +
// "-fx-cursor: hand;" +
// "-fx-effect: dropshadow(gaussian, rgba(231,76,60,0.3), 8, 0, 0, 3);"
// );

// // Button hover animation
// ScaleTransition cartScale = new ScaleTransition(Duration.millis(100),
// cartButton);
// cartButton.setOnMouseEntered(e -> {
// cartButton.setStyle(
// "-fx-background-color: derive(#e74c3c, 20%);" +
// "-fx-text-fill: white;" +
// "-fx-font-size: 16px;" +
// "-fx-padding: 10 12 10 12;" +
// "-fx-background-radius: 20;" +
// "-fx-cursor: hand;" +
// "-fx-effect: dropshadow(gaussian, rgba(231,76,60,0.5), 12, 0, 0, 4);"
// );
// cartScale.setToX(1.1);
// cartScale.setToY(1.1);
// cartScale.play();
// });

// cartButton.setOnMouseExited(e -> {
// cartButton.setStyle(
// "-fx-background-color: #e74c3c;" +
// "-fx-text-fill: white;" +
// "-fx-font-size: 16px;" +
// "-fx-padding: 10 12 10 12;" +
// "-fx-background-radius: 20;" +
// "-fx-cursor: hand;" +
// "-fx-effect: dropshadow(gaussian, rgba(231,76,60,0.3), 8, 0, 0, 3);"
// );
// cartScale.setToX(1.0);
// cartScale.setToY(1.0);
// cartScale.play();
// });

// card.getChildren().addAll(imageBox, nameLabel, infoLabel, priceLabel,
// cartButton);

// // Enhanced hover animations for the entire card
// ScaleTransition cardScale = new ScaleTransition(Duration.millis(200), card);
// TranslateTransition cardFloat = new TranslateTransition(Duration.millis(200),
// card);

// card.setOnMouseEntered(e -> {
// card.setStyle(
// "-fx-background-color: white;" +
// "-fx-background-radius: 20;" +
// "-fx-border-radius: 20;" +
// "-fx-border-color: #e74c3c;" +
// "-fx-border-width: 2;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 25, 0, 0, 10);" +
// "-fx-cursor: hand;"
// );
// cardScale.setToX(1.03);
// cardScale.setToY(1.03);
// cardFloat.setToY(-5);
// cardScale.play();
// cardFloat.play();
// });

// card.setOnMouseExited(e -> {
// card.setStyle(
// "-fx-background-color: white;" +
// "-fx-background-radius: 20;" +
// "-fx-border-radius: 20;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 15, 0, 0, 5);" +
// "-fx-cursor: hand;"
// );
// cardScale.setToX(1.0);
// cardScale.setToY(1.0);
// cardFloat.setToY(0);
// cardScale.play();
// cardFloat.play();
// });

// return card;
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
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 8, 0, 0, 3);"
// );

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
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 12, 0, 0, 4);"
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
// "-fx-font-size: 14px;" +
// "-fx-padding: 12 25 12 25;" +
// "-fx-background-radius: 25;" +
// "-fx-border-radius: 25;" +
// "-fx-cursor: hand;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 8, 0, 0, 3);"
// );
// buttonScale.setToX(1.0);
// buttonScale.setToY(1.0);
// buttonScale.play();
// });

// return button;
// }
// }
