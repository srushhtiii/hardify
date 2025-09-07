package com.hardify.View.UserSide;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.hardify.Model.CartManager;
import com.hardify.Model.LoginModelUser;
import com.hardify.Model.LoginSession;
import com.hardify.controller.Database;

import javafx.animation.*;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;

public class YourOrdersPage {

    // Professional Black, Gray, Red Color Palette (matching previous pages)
    private static final String PRIMARY_BLACK = "#0D0D0D";
    private static final String SECONDARY_BLACK = "#1A1A1A";

    private static final String MEDIUM_GRAY = "#404040";
    private static final String ACCENT_RED = "#DC2626";
    private static final String BRIGHT_RED = "#EF4444";
    private static final String DARK_RED = "#B91C1C";
    private static final String TEXT_WHITE = "#FFFFFF";
    private static final String TEXT_LIGHT_GRAY = "#D1D5DB";

    private static final String BORDER_GRAY = "#374151";
    private static final String CARD_BACKGROUND = "#1F1F1F";

    Stage yoStage;
    Scene yoScene,nsScene;

    public Stage getYoStage() {
        return yoStage;
    }

    public void setYoStage(Stage yoStage) {
        this.yoStage = yoStage;
    }

    public Scene getYoScene() {
        return yoScene;
    }

    public void setYoScene(Scene yoScene) {
        this.yoScene = yoScene;
    }

    VBox createYourOrderPage(Runnable rn) {
        VBox root = new VBox();
        root.setStyle(
                "-fx-background-color: linear-gradient(to bottom, " + PRIMARY_BLACK + " 0%, " +
                        SECONDARY_BLACK + " 50%, " + PRIMARY_BLACK + " 100%);");

        // Enhanced Header Section with dark theme
        VBox headerSection = createEnhancedHeader(rn);

        // Enhanced Orders Section with dark theme
        ScrollPane ordersScrollPane = createEnhancedOrdersSection();

        // Enhanced Suggestions Section with dark theme
        VBox suggestionsSection = createEnhancedSuggestionsSection();

        root.getChildren().addAll(headerSection, ordersScrollPane, suggestionsSection);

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

        // Enhanced Back Button and Title Row with dark theme
        HBox topRow = new HBox();
        topRow.setAlignment(Pos.CENTER_LEFT);
        topRow.setSpacing(20);

        // Enhanced Back Button with red theme
        Button back = createEnhancedButton("← BACK", ACCENT_RED);
        back.setOnAction(e -> rn.run());

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        // Order Status Badge with green theme
        Label statusBadge = new Label("Active Orders");
        statusBadge.setStyle(
                "-fx-background-color: #10B981;" +
                        "-fx-text-fill: " + TEXT_WHITE + ";" +
                        "-fx-padding: 8 16 8 16;" +
                        "-fx-background-radius: 15;" +
                        "-fx-font-size: 12px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-effect: dropshadow(gaussian, rgba(16,185,129,0.3), 5, 0, 0, 2);");

        topRow.getChildren().addAll(back, spacer, statusBadge);

        // Enhanced Title with white text
        Text title = new Text("Your Orders");
        title.setStyle(
                "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-size: 32px;" +
                        "-fx-fill: " + TEXT_WHITE + ";" +
                        "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 5, 0.5, 2, 2);");

        // Subtitle with light gray text
        Text subtitle = new Text("Track and manage your recent purchases");
        subtitle.setStyle(
                "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-font-size: 16px;" +
                        "-fx-fill: " + TEXT_LIGHT_GRAY + ";");

        // Enhanced underline with red gradient
        Region underline = new Region();
        underline.setPrefHeight(3);
        underline.setPrefWidth(150);
        underline.setStyle(
                "-fx-background-color: linear-gradient(to right, " + ACCENT_RED + ", " + BRIGHT_RED + ");" +
                        "-fx-background-radius: 2;");

        // Simple underline animation
        ScaleTransition underlineScale = new ScaleTransition(Duration.millis(800), underline);
        underlineScale.setFromX(0.0);
        underlineScale.setToX(1.0);
        underlineScale.setDelay(Duration.millis(300));
        underlineScale.play();

        VBox titleSection = new VBox(10, title, underline, subtitle);
        titleSection.setAlignment(Pos.CENTER_LEFT);

        headerSection.getChildren().addAll(topRow, titleSection);
        return headerSection;
    }

    private ScrollPane createEnhancedOrdersSection() {
        VBox orderContainer = new VBox(20);
        orderContainer.setPadding(new Insets(20, 40, 20, 40));

        VBox orderBox = new VBox(20);
        orderBox.setPadding(new Insets(30));
        orderBox.setStyle(
                "-fx-background-color: " + CARD_BACKGROUND + ";" +
                        "-fx-border-color: " + BORDER_GRAY + ";" +
                        "-fx-border-width: 1;" +
                        "-fx-background-radius: 20;" +
                        "-fx-border-radius: 20;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.6), 20, 0, 0, 8);");

        //String email = LoginSession.getLoggedInEmail();
        List<Map<String, Object>> orderList = Database.getCustomerBillsByEmail(LoginModelUser.getUsername());

        int delay = 200;
        double subtotal = 0;

        for (Map<String, Object> order : orderList) {
            List<Map<String, Object>> items = (List<Map<String, Object>>) order.get("items");

            if (items != null) {
                for (Map<String, Object> item : items) {
                    String name = (String) item.getOrDefault("name", "Unknown");
                    String priceStr = String.valueOf(item.getOrDefault("price", 0));
                    String quantityStr = String.valueOf(item.getOrDefault("quantity", 1));

                    double price = 0;
                    int quantity = 1;
                    try {
                        price = Double.parseDouble(priceStr);
                        quantity = Integer.parseInt(quantityStr);
                    } catch (NumberFormatException e) {
                        e.printStackTrace();
                    }

                    subtotal += price * quantity;

                    HBox itemBox = createEnhancedOrderItem(
                            name,
                            "Qty: " + quantityStr,
                            "₹" + priceStr);

                    itemBox.setOpacity(0.0);
                    itemBox.setTranslateX(-30);

                    FadeTransition fade = new FadeTransition(Duration.millis(400), itemBox);
                    fade.setFromValue(0.0);
                    fade.setToValue(1.0);
                    fade.setDelay(Duration.millis(delay));

                    TranslateTransition slide = new TranslateTransition(Duration.millis(400), itemBox);
                    slide.setFromX(-30);
                    slide.setToX(0);
                    slide.setDelay(Duration.millis(delay));

                    new ParallelTransition(fade, slide).play();
                    delay += 100;

                    orderBox.getChildren().add(itemBox);
                }
            }
        }

        HBox subtotalRow = new HBox();
        subtotalRow.setAlignment(Pos.CENTER_RIGHT);
        subtotalRow.setPadding(new Insets(20, 0, 0, 0));
        subtotalRow.setStyle(
                "-fx-border-color: " + BORDER_GRAY + ";" +
                        "-fx-border-width: 1 0 0 0;");

        Text subtotalLabel = new Text("Subtotal: ");
        subtotalLabel.setStyle(
                "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-font-size: 18px;" +
                        "-fx-fill: " + TEXT_WHITE + ";");

        Text subtotalAmount = new Text("\u20b9" + subtotal + "/-");
        subtotalAmount.setStyle(
                "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-size: 20px;" +
                        "-fx-fill: " + BRIGHT_RED + ";");

        subtotalRow.getChildren().addAll(subtotalLabel, subtotalAmount);

        orderBox.getChildren().add(subtotalRow);
        orderContainer.getChildren().add(orderBox);

        ScrollPane scrollPane = new ScrollPane(orderContainer);
        scrollPane.setFitToWidth(true);
        scrollPane.setPrefHeight(300);
        scrollPane.setStyle("-fx-background-color: transparent;" + "-fx-background: transparent;");
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);

        return scrollPane;
    }

    private VBox createEnhancedSuggestionsSection() {
        VBox suggestionsSection = new VBox(25);
        suggestionsSection.setOnMouseClicked(e->{
            initializeNameOfShopPage();
            yoStage.setScene(nsScene);
        });
        suggestionsSection.setPadding(new Insets(20, 40, 40, 40));

        // Enhanced Suggestions Title with white text
        HBox titleRow = new HBox(15);
        titleRow.setAlignment(Pos.CENTER_LEFT);

        Text suggestionTitle = new Text("Recommended for You");
        suggestionTitle.setStyle(
                "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-size: 24px;" +
                        "-fx-fill: " + TEXT_WHITE + ";" +
                        "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 3, 0.3, 1, 1);");

        Label recommendationBadge = new Label("🔥 Hot Picks");
        recommendationBadge.setStyle(
                "-fx-background-color: " + BRIGHT_RED + ";" +
                        "-fx-text-fill: " + TEXT_WHITE + ";" +
                        "-fx-padding: 6 12 6 12;" +
                        "-fx-background-radius: 12;" +
                        "-fx-font-size: 12px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-effect: dropshadow(gaussian, " + DARK_RED + ", 5, 0.3, 0, 2);");

        titleRow.getChildren().addAll(suggestionTitle, recommendationBadge);

        // Enhanced Suggestions Grid with dark theme
        HBox suggestionBox = new HBox(20);
        suggestionBox.setAlignment(Pos.CENTER);

        List<Map<String, Object>> recommendedProducts = Database.getRecommendedProducts();

        for (int i = 0; i < Math.min(4, recommendedProducts.size()); i++) {
            Map<String, Object> product = recommendedProducts.get(i);
            String id = (String) product.getOrDefault("ProductId", "N/A");
            String name = (String) product.getOrDefault("Name", "Unknown");
            String info = (String) product.getOrDefault("Description", "No details");
            double price = 0.0;
            try {
                price = Double.parseDouble(String.valueOf(product.get("Price")));
            } catch (Exception e) {
                e.printStackTrace(); // Optional: Log or ignore
            }

            String imageUrl = (String) product.getOrDefault("ImageUrl", "https://via.placeholder.com/100");

            VBox suggestionItem = createEnhancedSuggestionItem(id, name, info, price, imageUrl);
            suggestionBox.getChildren().add(suggestionItem);
        }

        suggestionsSection.getChildren().addAll(titleRow, suggestionBox);
        return suggestionsSection;
    }

    private HBox createEnhancedOrderItem(String title, String subtitle1, String price) {
        VBox textBox = new VBox(5);

        Label titleLabel = new Label(title);
        titleLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: white;");

        Label sub1 = new Label(subtitle1);
        sub1.setStyle("-fx-text-fill: #ccc;");

        textBox.getChildren().addAll(titleLabel, sub1);

        Label priceLabel = new Label(price);
        priceLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #FF5252;");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        HBox box = new HBox(10, textBox, spacer, priceLabel);
        box.setPadding(new Insets(10));
        box.setStyle("-fx-background-color: #2e2e2e; -fx-background-radius: 12;");
        return box;
    }

    private VBox createEnhancedSuggestionItem(String productId, String name, String info, double price,
            String imageUrl) {
        VBox box = new VBox(15);
        box.setStyle(
                "-fx-background-color: " + CARD_BACKGROUND + ";" +
                        "-fx-border-color: " + BORDER_GRAY + ";" +
                        "-fx-border-width: 1;" +
                        "-fx-background-radius: 20;" +
                        "-fx-border-radius: 20;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.6), 15, 0, 0, 5);" +
                        "-fx-cursor: hand;");
        box.setPrefWidth(180);
        box.setPrefHeight(250);
        box.setAlignment(Pos.CENTER);
        box.setPadding(new Insets(20, 15, 20, 15));

        // Enhanced Image Placeholder with dark theme
        VBox image = new VBox();
        image.setStyle(
                "-fx-background-color: " + MEDIUM_GRAY + ";" +
                        "-fx-background-radius: 15;" +
                        "-fx-border-radius: 15;" +
                        "-fx-effect: innershadow(gaussian, rgba(0,0,0,0.3), 8, 0, 0, 2);");
        image.setPrefSize(120, 100);
        image.setAlignment(Pos.CENTER);

        ImageView productImage = new ImageView(imageUrl);
        productImage.setFitWidth(100);
        productImage.setFitHeight(80);
        productImage.setPreserveRatio(true);
        image.getChildren().add(productImage);

        // Enhanced Product Name with white text
        Text nameLabel = new Text(name);
        nameLabel.setStyle(
                "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-size: 14px;" +
                        "-fx-fill: " + TEXT_WHITE + ";" +
                        "-fx-text-alignment: center;");
        nameLabel.setWrappingWidth(150);

        // Enhanced Info Label with light gray text
        Text infoLabel = new Text(info);
        infoLabel.setStyle(
                "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-font-size: 12px;" +
                        "-fx-fill: " + TEXT_LIGHT_GRAY + ";" +
                        "-fx-text-alignment: center;");
        infoLabel.setWrappingWidth(150);

        // Enhanced Price Label with red theme
        Text priceLabel = new Text("₹" + String.format("%.2f", price)); // ✅ formatted price string

        priceLabel.setStyle(
                "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-size: 16px;" +
                        "-fx-fill: " + BRIGHT_RED + ";");

        // Enhanced Cart Button with red theme
        Button cartButton = createEnhancedButton("🛒 Add", ACCENT_RED);
        cartButton.setOnAction(e -> {
            Map<String, Object> cartItem = new HashMap<>();
            cartItem.put("ProductId", productId);
            cartItem.put("Name", name);
            cartItem.put("Price", price);
            cartItem.put("Quantity", 1); // default value
            cartItem.put("ImageUrl", imageUrl);
            CartManager.addToCart(cartItem);
        });

        cartButton.setStyle(
                cartButton.getStyle() +
                        "-fx-font-size: 12px;" +
                        "-fx-padding: 8 16 8 16;" +
                        "-fx-background-radius: 20;");

        // Enhanced hover animations for the entire card
        ScaleTransition cardScale = new ScaleTransition(Duration.millis(150), box);
        TranslateTransition cardFloat = new TranslateTransition(Duration.millis(150), box);

        box.setOnMouseEntered(e -> {
            box.setStyle(
                    "-fx-background-color: " + MEDIUM_GRAY + ";" +
                            "-fx-border-color: " + ACCENT_RED + ";" +
                            "-fx-border-width: 2;" +
                            "-fx-background-radius: 20;" +
                            "-fx-border-radius: 20;" +
                            "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 20, 0.3, 0, 8);" +
                            "-fx-cursor: hand;");
            cardScale.setToX(1.03);
            cardScale.setToY(1.03);
            cardFloat.setToY(-3);
            cardScale.play();
            cardFloat.play();
        });

        box.setOnMouseExited(e -> {
            box.setStyle(
                    "-fx-background-color: " + CARD_BACKGROUND + ";" +
                            "-fx-border-color: " + BORDER_GRAY + ";" +
                            "-fx-border-width: 1;" +
                            "-fx-background-radius: 20;" +
                            "-fx-border-radius: 20;" +
                            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.6), 15, 0, 0, 5);" +
                            "-fx-cursor: hand;");
            cardScale.setToX(1.0);
            cardScale.setToY(1.0);
            cardFloat.setToY(0);
            cardScale.play();
            cardFloat.play();
        });

        box.getChildren().addAll(image, nameLabel, infoLabel, priceLabel, cartButton);
        return box;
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

    void initializeNameOfShopPage() {
        NameOfShopPage ns = new NameOfShopPage();
        ns.setNsStage(yoStage);
        nsScene = new Scene(ns.createNameOfShopPage(), 1500, 800);
        ns.setnScene(nsScene);
    }
}

// Original methods preserved for compatibility
// private HBox createOrderItem(String productName) {
// HBox itemBox = new HBox(15);
// itemBox.setAlignment(Pos.CENTER_LEFT);

// VBox imageBox = new VBox();
// imageBox.setStyle("-fx-background-color: grey;");
// imageBox.setPrefSize(60, 60);

// Label imageText = new Label("Image\nof the\nproduct");
// imageText.setFont(Font.font(10));
// imageBox.getChildren().add(imageText);

// VBox infoBox = new VBox(5);
// Label nameLabel = new Label(productName);
// Label details = new Label("Size: xyz | Material: abc");
// infoBox.getChildren().addAll(nameLabel, details);

// Region spacer = new Region();
// HBox.setHgrow(spacer, Priority.ALWAYS);

// Label priceLabel = new Label("Price\n000/-");
// priceLabel.setStyle("-fx-font-weight: bold;");

// itemBox.getChildren().addAll(imageBox, infoBox, spacer, priceLabel);
// return itemBox;
// }

// private VBox createSuggestionItem(String name, String info, String price) {
// VBox box = new VBox(5);
// box.setStyle("-fx-background-color: white; -fx-padding: 10;");
// box.setPrefWidth(150);
// box.setAlignment(Pos.CENTER);

// VBox image = new VBox();
// image.setStyle("-fx-background-color: grey;");
// image.setPrefSize(100, 100);

// Label imageLabel = new Label("Image\nof the\nproduct");
// imageLabel.setFont(Font.font(10));
// image.getChildren().add(imageLabel);

// Label nameLabel = new Label(name);
// nameLabel.setWrapText(true);
// nameLabel.setFont(Font.font(12));

// Label infoLabel = new Label(info);
// infoLabel.setFont(Font.font(10));
// infoLabel.setWrapText(true);

// Label priceLabel = new Label(price);
// priceLabel.setStyle("-fx-font-weight: bold;");

// Button cartButton = new Button("🛒");
// cartButton.setStyle("-fx-background-color: red; -fx-text-fill: white;
// -fx-shape: 'circle';");

// box.getChildren().addAll(image, nameLabel, infoLabel, priceLabel,
// cartButton);
// return box;
// }
// }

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
// import javafx.scene.text.FontWeight;
// import javafx.scene.text.Text;
// import javafx.stage.Stage;
// import javafx.util.Duration;

// public class YourOrdersPage {
// Stage yoStage;
// Scene yoScene;

// public Stage getYoStage() {
// return yoStage;
// }

// public void setYoStage(Stage yoStage) {
// this.yoStage = yoStage;
// }

// public Scene getYoScene() {
// return yoScene;
// }

// public void setYoScene(Scene yoScene) {
// this.yoScene = yoScene;
// }

// VBox createYourOrderPage(Runnable rn) {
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

// // Enhanced Back Button and Title Row
// HBox topRow = new HBox();
// topRow.setAlignment(Pos.CENTER_LEFT);
// topRow.setSpacing(20);

// // Enhanced Back Button
// Button back = createEnhancedButton("← BACK", "#667eea");
// back.setOnAction(e -> rn.run());

// Region spacer = new Region();
// HBox.setHgrow(spacer, Priority.ALWAYS);

// // Order Status Badge
// Label statusBadge = new Label("Active Orders");
// statusBadge.setStyle(
// "-fx-background-color: #2ed573;" +
// "-fx-text-fill: white;" +
// "-fx-padding: 8 16 8 16;" +
// "-fx-background-radius: 15;" +
// "-fx-font-size: 12px;" +
// "-fx-font-weight: bold;"
// );

// topRow.getChildren().addAll(back, spacer, statusBadge);

// // Enhanced Title
// Text title = new Text("Your Orders");
// title.setStyle(
// "-fx-font-family: 'Arial Black';" +
// "-fx-font-size: 32px;" +
// "-fx-fill: white;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.8), 5, 0, 2, 2);"
// );

// // Subtitle
// Text subtitle = new Text("Track and manage your recent purchases");
// subtitle.setStyle(
// "-fx-font-family: 'Arial';" +
// "-fx-font-size: 16px;" +
// "-fx-fill: #bdc3c7;"
// );

// // Animated underline
// Region underline = new Region();
// underline.setPrefHeight(3);
// underline.setPrefWidth(150);
// underline.setStyle(
// "-fx-background-color: linear-gradient(to right, #667eea, #764ba2);" +
// "-fx-background-radius: 2;"
// );

// // Animate underline
// ScaleTransition underlineScale = new ScaleTransition(Duration.millis(1000),
// underline);
// underlineScale.setFromX(0.0);
// underlineScale.setToX(1.0);
// underlineScale.setDelay(Duration.millis(300));
// underlineScale.play();

// VBox titleSection = new VBox(10, title, underline, subtitle);
// titleSection.setAlignment(Pos.CENTER_LEFT);

// headerSection.getChildren().addAll(topRow, titleSection);
// return headerSection;
// }

// private ScrollPane createEnhancedOrdersSection() {
// VBox orderContainer = new VBox(20);
// orderContainer.setPadding(new Insets(20, 40, 20, 40));

// // Enhanced Order Box
// VBox orderBox = new VBox(20);
// orderBox.setPadding(new Insets(30));
// orderBox.setStyle(
// "-fx-background-color: white;" +
// "-fx-background-radius: 20;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 20, 0, 0, 8);"
// );

// // Order Items with animations
// HBox orderItem1 = createEnhancedOrderItem("Premium Drill Set", "Professional
// Grade", "₹2,499");
// HBox orderItem2 = createEnhancedOrderItem("Hammer Tool Kit", "Heavy Duty
// Steel", "₹1,299");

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

// // Enhanced Subtotal
// HBox subtotalRow = new HBox();
// subtotalRow.setAlignment(Pos.CENTER_RIGHT);
// subtotalRow.setPadding(new Insets(20, 0, 0, 0));
// subtotalRow.setStyle(
// "-fx-border-color: #e9ecef;" +
// "-fx-border-width: 1 0 0 0;"
// );

// Text subtotalLabel = new Text("Subtotal: ");
// subtotalLabel.setStyle(
// "-fx-font-family: 'Arial';" +
// "-fx-font-size: 18px;" +
// "-fx-fill: #2c3e50;"
// );

// Text subtotalAmount = new Text("₹3,798/-");
// subtotalAmount.setStyle(
// "-fx-font-family: 'Arial Black';" +
// "-fx-font-size: 20px;" +
// "-fx-fill: #e74c3c;"
// );

// subtotalRow.getChildren().addAll(subtotalLabel, subtotalAmount);

// orderBox.getChildren().addAll(orderItem1, orderItem2, subtotalRow);
// orderContainer.getChildren().add(orderBox);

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

// // Enhanced Suggestions Title
// HBox titleRow = new HBox(15);
// titleRow.setAlignment(Pos.CENTER_LEFT);

// Text suggestionTitle = new Text("Recommended for You");
// suggestionTitle.setStyle(
// "-fx-font-family: 'Arial Black';" +
// "-fx-font-size: 24px;" +
// "-fx-fill: white;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.8), 3, 0, 1, 1);"
// );

// Label recommendationBadge = new Label("🔥 Hot Picks");
// recommendationBadge.setStyle(
// "-fx-background-color: #ff4757;" +
// "-fx-text-fill: white;" +
// "-fx-padding: 6 12 6 12;" +
// "-fx-background-radius: 12;" +
// "-fx-font-size: 12px;" +
// "-fx-font-weight: bold;"
// );

// titleRow.getChildren().addAll(suggestionTitle, recommendationBadge);

// // Enhanced Suggestions Grid
// HBox suggestionBox = new HBox(20);
// suggestionBox.setAlignment(Pos.CENTER);

// String[] productNames = {"Power Drill Pro", "Wrench Set Deluxe", "Screwdriver
// Kit", "Measuring Tape"};
// String[] productInfo = {"High Performance", "Premium Quality",
// "Multi-Purpose", "Professional Grade"};
// String[] productPrices = {"₹1,899", "₹899", "₹599", "₹299"};

// for (int i = 0; i < 4; i++) {
// VBox suggestionItem = createEnhancedSuggestionItem(
// productNames[i],
// productInfo[i],
// productPrices[i]
// );

// // Add staggered animation for suggestion items
// final int index = i;
// Timeline itemAnimation = new Timeline(
// new KeyFrame(Duration.millis(100 * index),
// new KeyValue(suggestionItem.translateYProperty(), 30),
// new KeyValue(suggestionItem.opacityProperty(), 0)
// ),
// new KeyFrame(Duration.millis(100 * index + 500),
// new KeyValue(suggestionItem.translateYProperty(), 0),
// new KeyValue(suggestionItem.opacityProperty(), 1)
// )
// );
// itemAnimation.setDelay(Duration.millis(800));
// itemAnimation.play();

// suggestionBox.getChildren().add(suggestionItem);
// }

// suggestionsSection.getChildren().addAll(titleRow, suggestionBox);
// return suggestionsSection;
// }

// private HBox createEnhancedOrderItem(String productName, String details,
// String price) {
// HBox itemBox = new HBox(20);
// itemBox.setAlignment(Pos.CENTER_LEFT);
// itemBox.setPadding(new Insets(15));
// itemBox.setStyle(
// "-fx-background-color: #f8f9fa;" +
// "-fx-background-radius: 15;" +
// "-fx-border-radius: 15;"
// );

// // Enhanced Image Box
// VBox imageBox = new VBox();
// imageBox.setStyle(
// "-fx-background-color: linear-gradient(45deg, #f1f2f6, #ddd);" +
// "-fx-background-radius: 10;" +
// "-fx-border-radius: 10;" +
// "-fx-effect: innershadow(gaussian, rgba(0,0,0,0.1), 5, 0, 0, 2);"
// );
// imageBox.setPrefSize(80, 80);
// imageBox.setAlignment(Pos.CENTER);

// Text imageText = new Text("📦");
// imageText.setStyle(
// "-fx-font-size: 24px;"
// );
// imageBox.getChildren().add(imageText);

// // Enhanced Info Section
// VBox infoBox = new VBox(8);
// infoBox.setAlignment(Pos.CENTER_LEFT);

// Text nameLabel = new Text(productName);
// nameLabel.setStyle(
// "-fx-font-family: 'Arial Black';" +
// "-fx-font-size: 16px;" +
// "-fx-fill: #2c3e50;"
// );

// Text detailsLabel = new Text(details);
// detailsLabel.setStyle(
// "-fx-font-family: 'Arial';" +
// "-fx-font-size: 13px;" +
// "-fx-fill: #7f8c8d;"
// );

// // Order Status
// Label statusLabel = new Label("✓ Delivered");
// statusLabel.setStyle(
// "-fx-background-color: #2ed573;" +
// "-fx-text-fill: white;" +
// "-fx-padding: 4 8 4 8;" +
// "-fx-background-radius: 10;" +
// "-fx-font-size: 11px;" +
// "-fx-font-weight: bold;"
// );

// infoBox.getChildren().addAll(nameLabel, detailsLabel, statusLabel);

// Region spacer = new Region();
// HBox.setHgrow(spacer, Priority.ALWAYS);

// // Enhanced Price Section
// VBox priceBox = new VBox(5);
// priceBox.setAlignment(Pos.CENTER_RIGHT);

// Text priceLabel = new Text(price);
// priceLabel.setStyle(
// "-fx-font-family: 'Arial Black';" +
// "-fx-font-size: 18px;" +
// "-fx-fill: #e74c3c;"
// );

// Button reorderBtn = new Button("Reorder");
// reorderBtn.setStyle(
// "-fx-background-color: #667eea;" +
// "-fx-text-fill: white;" +
// "-fx-font-size: 12px;" +
// "-fx-padding: 6 12 6 12;" +
// "-fx-background-radius: 15;" +
// "-fx-cursor: hand;"
// );

// // Button hover animation
// ScaleTransition btnScale = new ScaleTransition(Duration.millis(100),
// reorderBtn);
// reorderBtn.setOnMouseEntered(e -> {
// reorderBtn.setStyle(
// "-fx-background-color: derive(#667eea, 20%);" +
// "-fx-text-fill: white;" +
// "-fx-font-size: 12px;" +
// "-fx-padding: 6 12 6 12;" +
// "-fx-background-radius: 15;" +
// "-fx-cursor: hand;"
// );
// btnScale.setToX(1.05);
// btnScale.setToY(1.05);
// btnScale.play();
// });

// reorderBtn.setOnMouseExited(e -> {
// reorderBtn.setStyle(
// "-fx-background-color: #667eea;" +
// "-fx-text-fill: white;" +
// "-fx-font-size: 12px;" +
// "-fx-padding: 6 12 6 12;" +
// "-fx-background-radius: 15;" +
// "-fx-cursor: hand;"
// );
// btnScale.setToX(1.0);
// btnScale.setToY(1.0);
// btnScale.play();
// });

// priceBox.getChildren().addAll(priceLabel, reorderBtn);

// itemBox.getChildren().addAll(imageBox, infoBox, spacer, priceBox);
// return itemBox;
// }

// private VBox createEnhancedSuggestionItem(String name, String info, String
// price) {
// VBox box = new VBox(15);
// box.setStyle(
// "-fx-background-color: white;" +
// "-fx-background-radius: 20;" +
// "-fx-border-radius: 20;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 15, 0, 0, 5);" +
// "-fx-cursor: hand;"
// );
// box.setPrefWidth(180);
// box.setPrefHeight(250);
// box.setAlignment(Pos.CENTER);
// box.setPadding(new Insets(20, 15, 20, 15));

// // Enhanced Image Placeholder
// VBox image = new VBox();
// image.setStyle(
// "-fx-background-color: linear-gradient(45deg, #f1f2f6, #ddd);" +
// "-fx-background-radius: 15;" +
// "-fx-border-radius: 15;" +
// "-fx-effect: innershadow(gaussian, rgba(0,0,0,0.1), 8, 0, 0, 2);"
// );
// image.setPrefSize(120, 100);
// image.setAlignment(Pos.CENTER);

// Text imageLabel = new Text("🔧");
// imageLabel.setStyle("-fx-font-size: 32px;");
// image.getChildren().add(imageLabel);

// // Enhanced Product Name
// Text nameLabel = new Text(name);
// nameLabel.setStyle(
// "-fx-font-family: 'Arial Black';" +
// "-fx-font-size: 14px;" +
// "-fx-fill: #2c3e50;" +
// "-fx-text-alignment: center;"
// );
// nameLabel.setWrappingWidth(150);

// // Enhanced Info Label
// Text infoLabel = new Text(info);
// infoLabel.setStyle(
// "-fx-font-family: 'Arial';" +
// "-fx-font-size: 12px;" +
// "-fx-fill: #7f8c8d;" +
// "-fx-text-alignment: center;"
// );
// infoLabel.setWrappingWidth(150);

// // Enhanced Price Label
// Text priceLabel = new Text(price);
// priceLabel.setStyle(
// "-fx-font-family: 'Arial Black';" +
// "-fx-font-size: 16px;" +
// "-fx-fill: #e74c3c;"
// );

// // Enhanced Cart Button
// Button cartButton = new Button("🛒 Add");
// cartButton.setStyle(
// "-fx-background-color: #ff4757;" +
// "-fx-text-fill: white;" +
// "-fx-font-size: 12px;" +
// "-fx-font-weight: bold;" +
// "-fx-padding: 8 16 8 16;" +
// "-fx-background-radius: 20;" +
// "-fx-cursor: hand;" +
// "-fx-effect: dropshadow(gaussian, rgba(255,71,87,0.3), 8, 0, 0, 3);"
// );

// // Enhanced hover animations for the entire card
// ScaleTransition cardScale = new ScaleTransition(Duration.millis(200), box);
// TranslateTransition cardFloat = new TranslateTransition(Duration.millis(200),
// box);

// box.setOnMouseEntered(e -> {
// box.setStyle(
// "-fx-background-color: white;" +
// "-fx-background-radius: 20;" +
// "-fx-border-radius: 20;" +
// "-fx-border-color: #667eea;" +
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

// box.setOnMouseExited(e -> {
// box.setStyle(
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

// // Button hover animation
// ScaleTransition btnScale = new ScaleTransition(Duration.millis(100),
// cartButton);
// cartButton.setOnMouseEntered(e -> {
// cartButton.setStyle(
// "-fx-background-color: derive(#ff4757, 20%);" +
// "-fx-text-fill: white;" +
// "-fx-font-size: 12px;" +
// "-fx-font-weight: bold;" +
// "-fx-padding: 8 16 8 16;" +
// "-fx-background-radius: 20;" +
// "-fx-cursor: hand;" +
// "-fx-effect: dropshadow(gaussian, rgba(255,71,87,0.5), 12, 0, 0, 4);"
// );
// btnScale.setToX(1.05);
// btnScale.setToY(1.05);
// btnScale.play();
// });

// cartButton.setOnMouseExited(e -> {
// cartButton.setStyle(
// "-fx-background-color: #ff4757;" +
// "-fx-text-fill: white;" +
// "-fx-font-size: 12px;" +
// "-fx-font-weight: bold;" +
// "-fx-padding: 8 16 8 16;" +
// "-fx-background-radius: 20;" +
// "-fx-cursor: hand;" +
// "-fx-effect: dropshadow(gaussian, rgba(255,71,87,0.3), 8, 0, 0, 3);"
// );
// btnScale.setToX(1.0);
// btnScale.setToY(1.0);
// btnScale.play();
// });

// box.getChildren().addAll(image, nameLabel, infoLabel, priceLabel,
// cartButton);
// return box;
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

// // Original methods preserved for compatibility
// private HBox createOrderItem(String productName) {
// HBox itemBox = new HBox(15);
// itemBox.setAlignment(Pos.CENTER_LEFT);

// VBox imageBox = new VBox();
// imageBox.setStyle("-fx-background-color: grey;");
// imageBox.setPrefSize(60, 60);

// Label imageText = new Label("Image\nof the\nproduct");
// imageText.setFont(Font.font(10));
// imageBox.getChildren().add(imageText);

// VBox infoBox = new VBox(5);
// Label nameLabel = new Label(productName);
// Label details = new Label("Size: xyz | Material: abc");
// infoBox.getChildren().addAll(nameLabel, details);

// Region spacer = new Region();
// HBox.setHgrow(spacer, Priority.ALWAYS);

// Label priceLabel = new Label("Price\n000/-");
// priceLabel.setStyle("-fx-font-weight: bold;");

// itemBox.getChildren().addAll(imageBox, infoBox, spacer, priceLabel);
// return itemBox;
// }

// private VBox createSuggestionItem(String name, String info, String price) {
// VBox box = new VBox(5);
// box.setStyle("-fx-background-color: white; -fx-padding: 10;");
// box.setPrefWidth(150);
// box.setAlignment(Pos.CENTER);

// VBox image = new VBox();
// image.setStyle("-fx-background-color: grey;");
// image.setPrefSize(100, 100);

// Label imageLabel = new Label("Image\nof the\nproduct");
// imageLabel.setFont(Font.font(10));
// image.getChildren().add(imageLabel);

// Label nameLabel = new Label(name);
// nameLabel.setWrapText(true);
// nameLabel.setFont(Font.font(12));

// Label infoLabel = new Label(info);
// infoLabel.setFont(Font.font(10));
// infoLabel.setWrapText(true);

// Label priceLabel = new Label(price);
// priceLabel.setStyle("-fx-font-weight: bold;");

// Button cartButton = new Button("🛒");
// cartButton.setStyle("-fx-background-color: red; -fx-text-fill: white;
// -fx-shape: 'circle';");

// box.getChildren().addAll(image, nameLabel, infoLabel, priceLabel,
// cartButton);
// return box;
// }
// }
