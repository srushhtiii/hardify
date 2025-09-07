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
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;

public class ShoppingCartPage {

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

    Scene spScene, pdScene, pfScene, pmScene, aScene, nsScene, cbScene;
    Stage spStage;
    String name;
    String Price;
    String description;
    List<Map<String, Object>> productListData;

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

    public ShoppingCartPage() {
        initialize();
    }

    void initialize() {
        try {
            productListData = CartManager.getCartItems(); // Only show what's added
            for (Map<String, Object> item : productListData) {
                System.out.println(item); // Optional: Debug log
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public VBox createShoppingCart() {
        // Enhanced Root Layout with dark theme
        VBox root = new VBox(0);
        root.setStyle(
                "-fx-background-color: linear-gradient(to bottom, " + PRIMARY_BLACK + " 0%, " +
                        SECONDARY_BLACK + " 50%, " + PRIMARY_BLACK + " 100%);");

        // Enhanced Top Navigation with dark theme
        HBox topNav = createEnhancedTopNavigation();

        // Enhanced Header Section with dark theme
        VBox headerSection = createEnhancedHeaderSection();

        // Enhanced Cart Content with dark theme
        ScrollPane cartScrollPane = createEnhancedCartContent();

        root.getChildren().addAll(topNav, headerSection, cartScrollPane);

        // Simple page fade-in animation
        FadeTransition fadeIn = new FadeTransition(Duration.millis(800), root);
        fadeIn.setFromValue(0.0);
        fadeIn.setToValue(1.0);
        fadeIn.play();

        return root;
    }

    private HBox createEnhancedTopNavigation() {
        HBox topNav = new HBox(25);
        topNav.setPadding(new Insets(20, 40, 20, 40));
        topNav.setStyle(
                "-fx-background-color: linear-gradient(135deg, " + DARK_GRAY + " 0%, " + SECONDARY_BLACK + " 50%, "
                        + MEDIUM_GRAY + " 100%);" +
                        "-fx-border-color: " + BORDER_GRAY + ";" +
                        "-fx-border-width: 0 0 2 0;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.8), 10, 0, 0, 5);");
        topNav.setAlignment(Pos.CENTER_LEFT);

        // Enhanced Logo with red glow
        ImageView imgV = new ImageView(new Image("Assets\\Images\\Logo.jpg"));
        imgV.setFitHeight(40);
        imgV.setFitWidth(40);
        imgV.setStyle("-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 15, 0.7, 0, 0);");

        // Simple logo hover animation (no rotation)
        ScaleTransition logoScale = new ScaleTransition(Duration.millis(200), imgV);
        imgV.setOnMouseEntered(e -> {
            logoScale.setToX(1.1);
            logoScale.setToY(1.1);
            logoScale.play();
        });
        imgV.setOnMouseExited(e -> {
            logoScale.setToX(1.0);
            logoScale.setToY(1.0);
            logoScale.play();
        });

        // Enhanced Navigation Labels with dark theme
        Label dashboard = createEnhancedNavLabel("DASHBOARD", false);
        dashboard.setOnMouseClicked(e -> {
            initializeDashBoard();
            spStage.setScene(pdScene);
        });

        Label profile = createEnhancedNavLabel("PROFILE", false);
        profile.setOnMouseClicked(e -> {
            initializeProfile();
            spStage.setScene(pfScene);
        });

        Label projectMode = createEnhancedNavLabel("PROJECT MODE", false);
        projectMode.setOnMouseClicked(e -> {
            initializeProjectMode();
            spStage.setScene(pmScene);
        });

        Label assistantTool = createEnhancedNavLabel("ASSISTANT TOOL", false);
        assistantTool.setOnMouseClicked(e -> {
            initializeAssistantMode();
            spStage.setScene(aScene);
        });

        // Enhanced Search Components with dark theme
        TextField searchBar = createEnhancedSearchField();
        searchBar.setPrefWidth(250);

        Button searchButton = createEnhancedButton("SEARCH", ACCENT_RED);
        searchButton.setOnAction(e -> {
            initializeNameOfShopPage();
            spStage.setScene(nsScene);
        });

        Button cartButton = createEnhancedButton("🛒 Shopping Cart", BRIGHT_RED);
        cartButton.setStyle(cartButton.getStyle() + "-fx-opacity: 0.8;"); // Indicate current page

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        topNav.getChildren().addAll(imgV, dashboard, profile, projectMode, assistantTool,
                spacer, searchBar, searchButton, cartButton);

        return topNav;
    }

    private VBox createEnhancedHeaderSection() {
        VBox headerSection = new VBox(20);
        headerSection.setPadding(new Insets(30, 40, 20, 40));

        // Enhanced Cart Title with white text
        HBox titleRow = new HBox(15);
        titleRow.setAlignment(Pos.CENTER_LEFT);

        Text cartIcon = new Text("🛒");
        cartIcon.setStyle(
                "-fx-font-size: 32px;" +
                        "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 8, 0.5, 0, 0);");

        Text cartTitle = new Text("Shopping Cart");
        cartTitle.setStyle(
                "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-size: 32px;" +
                        "-fx-fill: " + TEXT_WHITE + ";" +
                        "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 5, 0.5, 2, 2);");

        // Cart Items Count Badge with red theme
        int itemCount = productListData != null ? productListData.size() : 0;
        Label itemCountBadge = new Label(itemCount + " items");
        itemCountBadge.setStyle(
                "-fx-background-color: " + ACCENT_RED + ";" +
                        "-fx-text-fill: " + TEXT_WHITE + ";" +
                        "-fx-padding: 8 16 8 16;" +
                        "-fx-background-radius: 15;" +
                        "-fx-font-size: 14px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-effect: dropshadow(gaussian, " + DARK_RED + ", 5, 0.3, 0, 2);");

        titleRow.getChildren().addAll(cartIcon, cartTitle, itemCountBadge);

        // Subtitle with light gray text
        Text subtitle = new Text("Review your selected items and proceed to checkout");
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

        headerSection.getChildren().addAll(titleRow, underline, subtitle);
        return headerSection;
    }

    private ScrollPane createEnhancedCartContent() {
        VBox cartContainer = new VBox(30);
        cartContainer.setPadding(new Insets(20, 40, 40, 40));

        if (productListData == null || productListData.isEmpty()) {
            // Enhanced Empty Cart State with dark theme
            VBox emptyCartBox = createEmptyCartState();
            cartContainer.getChildren().add(emptyCartBox);
        } else {
            // Enhanced Cart Items Section with dark theme
            VBox cartItemsSection = createEnhancedCartItemsSection();

            // Enhanced Summary Section with dark theme
            VBox summarySection = createEnhancedSummarySection();

            cartContainer.getChildren().addAll(cartItemsSection, summarySection);
        }

        ScrollPane scrollPane = new ScrollPane(cartContainer);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle(
                "-fx-background-color: transparent;" +
                        "-fx-background: transparent;");
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);

        return scrollPane;
    }

    private VBox createEmptyCartState() {
        VBox emptyCartBox = new VBox(25);
        emptyCartBox.setAlignment(Pos.CENTER);
        emptyCartBox.setPadding(new Insets(60));
        emptyCartBox.setStyle(
                "-fx-background-color: " + CARD_BACKGROUND + ";" +
                        "-fx-border-color: " + BORDER_GRAY + ";" +
                        "-fx-border-width: 1;" +
                        "-fx-background-radius: 20;" +
                        "-fx-border-radius: 20;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.6), 20, 0, 0, 8);");

        // Empty cart icon
        Text emptyIcon = new Text("🛒");
        emptyIcon.setStyle(
                "-fx-font-size: 64px;" +
                        "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 10, 0.3, 0, 0);");

        // Empty cart message with white text
        Text emptyTitle = new Text("Your cart is empty");
        emptyTitle.setStyle(
                "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-size: 24px;" +
                        "-fx-fill: " + TEXT_WHITE + ";");

        Text emptySubtitle = new Text("Add some products to get started");
        emptySubtitle.setStyle(
                "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-font-size: 16px;" +
                        "-fx-fill: " + TEXT_MEDIUM_GRAY + ";");

        // Continue Shopping Button
        Button continueShoppingBtn = createEnhancedButton("🛍 Continue Shopping", ACCENT_RED);
        continueShoppingBtn.setOnAction(e -> {
            initializeDashBoard();
            spStage.setScene(pdScene);
        });

        emptyCartBox.getChildren().addAll(emptyIcon, emptyTitle, emptySubtitle, continueShoppingBtn);
        return emptyCartBox;
    }

    private VBox createEnhancedCartItemsSection() {
        VBox cartItemsSection = new VBox(20);

        // Section Header with white text
        Text sectionTitle = new Text("Cart Items");
        sectionTitle.setStyle(
                "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-size: 20px;" +
                        "-fx-fill: " + TEXT_WHITE + ";" +
                        "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 3, 0.3, 1, 1);");

        // Enhanced Cart Items Container with dark theme
        VBox productList = new VBox(15);
        productList.setStyle(
                "-fx-background-color: " + CARD_BACKGROUND + ";" +
                        "-fx-border-color: " + BORDER_GRAY + ";" +
                        "-fx-border-width: 1;" +
                        "-fx-background-radius: 20;" +
                        "-fx-border-radius: 20;" +
                        "-fx-padding: 25;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.6), 20, 0, 0, 8);");

        if (productListData != null) {
            int itemIndex = 0;
            for (Map<String, Object> product : productListData) {
                String name = product.get("Name") != null ? product.get("Name").toString() : "Unnamed";
                String desc = product.get("Description") != null ? product.get("Description").toString()
                        : "No description";
                String priceStr = product.get("Price") != null ? product.get("Price").toString() : "0.0";
                String imgUrl = product.get("ImageUrl") != null ? product.get("ImageUrl").toString() : "";

                HBox productItem = createEnhancedProductItem(name, desc, priceStr, imgUrl, () -> {
                    // Rebuild the entire cart content
                    spStage.setScene(new Scene(createShoppingCart(), 1500, 800));
                });

                // Simple staggered animation for each item
                productItem.setOpacity(0.0);
                productItem.setTranslateX(-30);

                FadeTransition itemFade = new FadeTransition(Duration.millis(400), productItem);
                itemFade.setFromValue(0.0);
                itemFade.setToValue(1.0);
                itemFade.setDelay(Duration.millis(100 * itemIndex));

                TranslateTransition itemSlide = new TranslateTransition(Duration.millis(400), productItem);
                itemSlide.setFromX(-30);
                itemSlide.setToX(0);
                itemSlide.setDelay(Duration.millis(100 * itemIndex));

                ParallelTransition itemAnimation = new ParallelTransition(itemFade, itemSlide);
                itemAnimation.play();

                productList.getChildren().add(productItem);
                itemIndex++;
            }
        }

        cartItemsSection.getChildren().addAll(sectionTitle, productList);
        return cartItemsSection;
    }

    private VBox createEnhancedSummarySection() {
        VBox summarySection = new VBox(20);

        // Section Header with white text
        Text summaryTitle = new Text("Order Summary");
        summaryTitle.setStyle(
                "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-size: 20px;" +
                        "-fx-fill: " + TEXT_WHITE + ";" +
                        "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 3, 0.3, 1, 1);");

        // Enhanced Summary Box with dark theme
        VBox summaryBox = new VBox(20);
        summaryBox.setStyle(
                "-fx-background-color: " + CARD_BACKGROUND + ";" +
                        "-fx-border-color: " + BORDER_GRAY + ";" +
                        "-fx-border-width: 1;" +
                        "-fx-background-radius: 20;" +
                        "-fx-border-radius: 20;" +
                        "-fx-padding: 30;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.6), 20, 0, 0, 8);");
        summaryBox.setMaxWidth(400);

        // Calculate subtotal
        double subtotalAmount = 0.0;
        if (productListData != null) {
            for (Map<String, Object> product : productListData) {
                String priceStr = product.get("Price") != null ? product.get("Price").toString() : "0.0";
                double price = Double.parseDouble(priceStr);
                subtotalAmount += price;
            }
        }

        // Enhanced Subtotal Display with white text
        HBox subtotalRow = new HBox();
        subtotalRow.setAlignment(Pos.CENTER_LEFT);

        Text subtotalLabel = new Text("Subtotal:");
        subtotalLabel.setStyle(
                "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-font-size: 16px;" +
                        "-fx-fill: " + TEXT_WHITE + ";");

        Region subtotalSpacer = new Region();
        HBox.setHgrow(subtotalSpacer, Priority.ALWAYS);

        Text subtotalAmount_text = new Text("₹ " + String.format("%.2f", subtotalAmount));
        subtotalAmount_text.setStyle(
                "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-size: 18px;" +
                        "-fx-fill: " + ACCENT_RED + ";");

        subtotalRow.getChildren().addAll(subtotalLabel, subtotalSpacer, subtotalAmount_text);

        // Enhanced Divider with gray color
        Region divider = new Region();
        divider.setPrefHeight(2);
        divider.setStyle(
                "-fx-background-color: " + BORDER_GRAY + ";" +
                        "-fx-background-radius: 1;");

        // Enhanced Total Row with dark theme
        HBox totalRow = new HBox();
        totalRow.setAlignment(Pos.CENTER_LEFT);
        totalRow.setStyle(
                "-fx-background-color: " + MEDIUM_GRAY + ";" +
                        "-fx-background-radius: 10;" +
                        "-fx-padding: 15;");

        Text totalLabel = new Text("Total:");
        totalLabel.setStyle(
                "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-size: 20px;" +
                        "-fx-fill: " + TEXT_WHITE + ";");

        Region totalSpacer = new Region();
        HBox.setHgrow(totalSpacer, Priority.ALWAYS);

        Text totalAmount = new Text("₹ " + String.format("%.2f", subtotalAmount));
        totalAmount.setStyle(
                "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-size: 24px;" +
                        "-fx-fill: " + BRIGHT_RED + ";" +
                        "-fx-effect: dropshadow(gaussian, " + DARK_RED + ", 5, 0.3, 1, 1);");

        totalRow.getChildren().addAll(totalLabel, totalSpacer, totalAmount);

        // Enhanced Buy Now Button with red theme
        Button buyButton = createEnhancedButton("🛍 Proceed to Checkout", ACCENT_RED);
        buyButton.setPrefWidth(300);
        buyButton.setStyle(
                buyButton.getStyle() +
                        "-fx-font-size: 18px;" +
                        "-fx-padding: 18 35 18 35;");

        // Preserve original functionality
        buyButton.setOnAction(e -> {
            initializeBillingPage();
            spStage.setScene(cbScene);
        });

        summaryBox.getChildren().addAll(subtotalRow, divider, totalRow, buyButton);
        summarySection.getChildren().addAll(summaryTitle, summaryBox);
        return summarySection;
    }

    private HBox createEnhancedProductItem(String productName, String description, String priceText, String imageUrl,
            Runnable refreshCartCallback) {
        HBox itemBox = new HBox(20);
        itemBox.setPadding(new Insets(20));
        itemBox.setStyle(
                "-fx-background-color: " + MEDIUM_GRAY + ";" +
                        "-fx-background-radius: 15;" +
                        "-fx-border-radius: 15;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 8, 0, 0, 3);");
        itemBox.setAlignment(Pos.CENTER_LEFT);

        // Enhanced Product Image
        ImageView productImage = new ImageView();
        try {
            productImage.setImage(new Image(imageUrl, 100, 100, true, true));
        } catch (Exception e) {
            productImage.setImage(new Image("Assets/Images/Logo.jpg")); // fallback
        }
        productImage.setFitWidth(100);
        productImage.setFitHeight(100);
        productImage.setPreserveRatio(true);
        productImage.setStyle(
                "-fx-background-radius: 10;" +
                        "-fx-border-radius: 10;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 8, 0, 0, 3);");

        // Enhanced Product Info with white text
        VBox info = new VBox(8);
        info.setAlignment(Pos.CENTER_LEFT);

        Text nameLabel = new Text(productName);
        nameLabel.setStyle(
                "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-size: 16px;" +
                        "-fx-fill: " + TEXT_WHITE + ";");

        Text descLabel = new Text(description);
        descLabel.setStyle(
                "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-font-size: 13px;" +
                        "-fx-fill: " + TEXT_LIGHT_GRAY + ";");
        descLabel.setWrappingWidth(300);

        // Product Status Badge with green theme
        Label statusBadge = new Label("✓ In Stock");
        statusBadge.setStyle(
                "-fx-background-color: #10B981;" +
                        "-fx-text-fill: " + TEXT_WHITE + ";" +
                        "-fx-padding: 4 8 4 8;" +
                        "-fx-background-radius: 10;" +
                        "-fx-font-size: 11px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-family: 'Segoe UI', 'Arial';");

        info.getChildren().addAll(nameLabel, descLabel, statusBadge);

        // Spacer
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        // Enhanced Price Section with red theme
        VBox priceSection = new VBox(10);
        priceSection.setAlignment(Pos.CENTER_RIGHT);

        Text priceLabel = new Text("₹ " + priceText);
        priceLabel.setStyle(
                "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-size: 20px;" +
                        "-fx-fill: " + BRIGHT_RED + ";" +
                        "-fx-effect: dropshadow(gaussian, " + DARK_RED + ", 3, 0.3, 1, 1);");

        // Action Buttons with enhanced styling
        HBox actionButtons = new HBox(8);
        actionButtons.setAlignment(Pos.CENTER_RIGHT);

        Button removeBtn = new Button("🗑");
        removeBtn.setOnAction(e -> {
            CartManager.removeFromCart(productName);
            refreshCartCallback.run(); // rebuild the scene
        });

        removeBtn.setStyle(
                "-fx-background-color: " + BRIGHT_RED + ";" +
                        "-fx-text-fill: " + TEXT_WHITE + ";" +
                        "-fx-font-size: 14px;" +
                        "-fx-padding: 8 12 8 12;" +
                        "-fx-background-radius: 20;" +
                        "-fx-cursor: hand;" +
                        "-fx-effect: dropshadow(gaussian, " + DARK_RED + ", 5, 0.3, 0, 2);");

//         Button favoriteBtn = new Button("❤");
//         favoriteBtn.setOnAction(e -> {
//     String username = LoginSession.getLoggedInUsername();
//     String productId = (String) product.get("productId");

//     // To Add to Favorites
//     Database.addToFavorites(username, product);  // Make sure 'product' contains 'productId'

//     // To Remove from Favorites
//     Database.removeFromFavorites(username, productId);
// });
        // favoriteBtn.setStyle(
        //         "-fx-background-color: " + ACCENT_RED + ";" +
        //                 "-fx-text-fill: " + TEXT_WHITE + ";" +
        //                 "-fx-font-size: 14px;" +
        //                 "-fx-padding: 8 12 8 12;" +
        //                 "-fx-background-radius: 20;" +
        //                 "-fx-cursor: hand;" +
        //                 "-fx-effect: dropshadow(gaussian, " + DARK_RED + ", 5, 0.3, 0, 2);");

        // Simple button hover animations
        ScaleTransition removeScale = new ScaleTransition(Duration.millis(150), removeBtn);
        // ScaleTransition favoriteScale = new ScaleTransition(Duration.millis(150), favoriteBtn);

        removeBtn.setOnMouseEntered(e -> {
            removeScale.setToX(1.1);
            removeScale.setToY(1.1);
            removeScale.play();
        });
        removeBtn.setOnMouseExited(e -> {
            removeScale.setToX(1.0);
            removeScale.setToY(1.0);
            removeScale.play();
        });

        // favoriteBtn.setOnMouseEntered(e -> {
        //     favoriteScale.setToX(1.1);
        //     favoriteScale.setToY(1.1);
        //     favoriteScale.play();
        // });
        // favoriteBtn.setOnMouseExited(e -> {
        //     favoriteScale.setToX(1.0);
        //     favoriteScale.setToY(1.0);
        //     favoriteScale.play();
        // });

        actionButtons.getChildren().addAll( removeBtn);
        priceSection.getChildren().addAll(priceLabel, actionButtons);

        itemBox.getChildren().addAll(productImage, info, spacer, priceSection);

        // Enhanced hover effect for entire item
        ScaleTransition itemScale = new ScaleTransition(Duration.millis(150), itemBox);

        itemBox.setOnMouseEntered(e -> {
            itemBox.setStyle(
                    "-fx-background-color: " + LIGHT_GRAY + ";" +
                            "-fx-background-radius: 15;" +
                            "-fx-border-radius: 15;" +
                            "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 15, 0.3, 0, 8);");
            itemScale.setToX(1.02);
            itemScale.setToY(1.02);
            itemScale.play();
        });

        itemBox.setOnMouseExited(e -> {
            itemBox.setStyle(
                    "-fx-background-color: " + MEDIUM_GRAY + ";" +
                            "-fx-background-radius: 15;" +
                            "-fx-border-radius: 15;" +
                            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 8, 0, 0, 3);");
            itemScale.setToX(1.0);
            itemScale.setToY(1.0);
            itemScale.play();
        });

        return itemBox;
    }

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
        searchField.setPromptText("🔍  Search products...");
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

    // All original navigation methods preserved exactly
    void initializeDashBoard() {
        ProductDashboard pd = new ProductDashboard();
        pd.setPdStage(spStage);
        pdScene = new Scene(pd.createHomePage(), 1500, 800);
        pd.setPdScene(pdScene);
    }

    void initializeProfile() {
        ProfilPage pf = new ProfilPage();
        pf.setPfStage(spStage);
        pfScene = new Scene(pf.createProfilePage(this::backbt), 1500, 800);
        pf.setPfScene(pfScene);
    }

    void initializeProjectMode() {
        ProjectModePage pg = new ProjectModePage();
        pg.setPmStage(spStage);
        pmScene = new Scene(pg.createProjectModePage(this::backbt), 1500, 800);
        pg.setPmScene(pmScene);
    }

    void initializeAssistantMode() {
        AssistantModePage as = new AssistantModePage();
        as.setAsStage(spStage);
        aScene = new Scene(as.createAssistantModePage(this::backbt), 1500, 800);
        as.setAsScene(aScene);
    }

    void initializeNameOfShopPage() {
        NameOfShopPage ns = new NameOfShopPage();
        ns.setNsStage(spStage);
        nsScene = new Scene(ns.createNameOfShopPage(), 1500, 800);
        ns.setnScene(nsScene);
    }

    void initializeBillingPage() {
        CustomerBillingPage cb = new CustomerBillingPage();
        cb.setCbStage(spStage);
        List<Map<String, Object>> cartItems = CartManager.getCartItems(); // All cart items
        cbScene = new Scene(cb.createCustomerBillingPage(this::backbt, cartItems), 1500, 800);
        cb.setCbScene(cbScene);
    }

    void backbt() {
        spStage.setScene(spScene);
    }
}

// package com.hardify.View.UserSide;

// import java.util.List;
// import java.util.Map;
// import com.hardify.Model.CartManager;
// import javafx.animation.*;
// import javafx.geometry.Insets;
// import javafx.geometry.Pos;
// import javafx.scene.Scene;
// import javafx.scene.control.Button;
// import javafx.scene.control.Label;
// import javafx.scene.control.ScrollPane;
// import javafx.scene.control.TextField;
// import javafx.scene.image.Image;
// import javafx.scene.image.ImageView;
// import javafx.scene.layout.HBox;
// import javafx.scene.layout.Priority;
// import javafx.scene.layout.Region;
// import javafx.scene.layout.VBox;
// import javafx.scene.paint.Color;
// import javafx.scene.text.Font;
// import javafx.scene.text.Text;
// import javafx.stage.Stage;
// import javafx.util.Duration;

// public class ShoppingCartPage {
// Scene spScene, pdScene, pfScene, pmScene, aScene, nsScene, cbScene;
// Stage spStage;
// String name;
// String Price;
// String description;
// List<Map<String, Object>> productListData;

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

// public ShoppingCartPage() {
// initialize();
// }

// void initialize() {
// try {
// productListData = CartManager.getCartItems(); // ✅ Only show what's added
// for (Map<String, Object> item : productListData) {
// System.out.println(item); // Optional: Debug log
// }
// } catch (Exception e) {
// e.printStackTrace();
// }
// }

// public VBox createShoppingCart() {
// // Enhanced Root Layout
// VBox root = new VBox(0);
// root.setStyle(
// "-fx-background-color: linear-gradient(to bottom, #0f0f0f 0%, #1a1a1a 50%,
// #0f0f0f 100%);"
// );

// // Enhanced Top Navigation
// HBox topNav = createEnhancedTopNavigation();

// // Enhanced Header Section
// VBox headerSection = createEnhancedHeaderSection();

// // Enhanced Cart Content
// ScrollPane cartScrollPane = createEnhancedCartContent();

// root.getChildren().addAll(topNav, headerSection, cartScrollPane);

// // Add page fade-in animation
// FadeTransition fadeIn = new FadeTransition(Duration.millis(800), root);
// fadeIn.setFromValue(0.0);
// fadeIn.setToValue(1.0);
// fadeIn.play();

// return root;
// }

// private HBox createEnhancedTopNavigation() {
// HBox topNav = new HBox(25);
// topNav.setPadding(new Insets(20, 40, 20, 40));
// topNav.setStyle(
// "-fx-background-color: linear-gradient(to right, #000000, #1a1a1a, #000000);"
// +
// "-fx-border-color: #333333;" +
// "-fx-border-width: 0 0 2 0;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.8), 10, 0, 0, 5);"
// );
// topNav.setAlignment(Pos.CENTER_LEFT);

// // Enhanced Logo
// ImageView imgV = new ImageView(new Image("Assets\\Images\\Logo.jpg"));
// imgV.setFitHeight(40);
// imgV.setFitWidth(40);
// imgV.setStyle("-fx-effect: dropshadow(gaussian, #ff6b6b, 15, 0.7, 0, 0);");

// // Logo rotation animation on hover
// RotateTransition logoRotate = new RotateTransition(Duration.millis(500),
// imgV);
// logoRotate.setByAngle(360);
// imgV.setOnMouseEntered(e -> logoRotate.play());

// // Enhanced Navigation Labels
// Label dashboard = createEnhancedNavLabel("DASHBOARD", false);
// dashboard.setOnMouseClicked(e -> {
// initializeDashBoard();
// spStage.setScene(pdScene);
// });

// Label profile = createEnhancedNavLabel("PROFILE", false);
// profile.setOnMouseClicked(e -> {
// initializeProfile();
// spStage.setScene(pfScene);
// });

// Label projectMode = createEnhancedNavLabel("PROJECT MODE", false);
// projectMode.setOnMouseClicked(e -> {
// initializeProjectMode();
// spStage.setScene(pmScene);
// });

// Label assistantTool = createEnhancedNavLabel("ASSISTANT TOOL", false);
// assistantTool.setOnMouseClicked(e -> {
// initializeAssistantMode();
// spStage.setScene(aScene);
// });

// // Enhanced Search Components
// TextField searchBar = createEnhancedSearchField();
// searchBar.setPrefWidth(250);

// Button searchButton = createEnhancedButton("SEARCH", "#4CAF50");
// searchButton.setOnAction(e -> {
// initializeNameOfShopPage();
// spStage.setScene(nsScene);
// });

// Button cartButton = createEnhancedButton("🛒 Shopping Cart", "#ff4757");
// cartButton.setStyle(cartButton.getStyle() + "-fx-opacity: 0.7;"); // Indicate
// current page

// Region spacer = new Region();
// HBox.setHgrow(spacer, Priority.ALWAYS);

// topNav.getChildren().addAll(imgV, dashboard, profile, projectMode,
// assistantTool,
// spacer, searchBar, searchButton, cartButton);
// return topNav;
// }

// private VBox createEnhancedHeaderSection() {
// VBox headerSection = new VBox(20);
// headerSection.setPadding(new Insets(30, 40, 20, 40));

// // Enhanced Cart Title
// HBox titleRow = new HBox(15);
// titleRow.setAlignment(Pos.CENTER_LEFT);

// Text cartIcon = new Text("🛒");
// cartIcon.setStyle("-fx-font-size: 32px;");

// Text cartTitle = new Text("Shopping Cart");
// cartTitle.setStyle(
// "-fx-font-family: 'Arial Black';" +
// "-fx-font-size: 32px;" +
// "-fx-fill: white;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.8), 5, 0, 2, 2);"
// );

// // Cart Items Count Badge
// int itemCount = productListData != null ? productListData.size() : 0;
// Label itemCountBadge = new Label(itemCount + " items");
// itemCountBadge.setStyle(
// "-fx-background-color: #ff4757;" +
// "-fx-text-fill: white;" +
// "-fx-padding: 8 16 8 16;" +
// "-fx-background-radius: 15;" +
// "-fx-font-size: 14px;" +
// "-fx-font-weight: bold;"
// );

// titleRow.getChildren().addAll(cartIcon, cartTitle, itemCountBadge);

// // Subtitle
// Text subtitle = new Text("Review your selected items and proceed to
// checkout");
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
// "-fx-background-color: linear-gradient(to right, #ff4757, #ff6b6b);" +
// "-fx-background-radius: 2;"
// );

// // Animate underline
// ScaleTransition underlineScale = new ScaleTransition(Duration.millis(1000),
// underline);
// underlineScale.setFromX(0.0);
// underlineScale.setToX(1.0);
// underlineScale.setDelay(Duration.millis(300));
// underlineScale.play();

// headerSection.getChildren().addAll(titleRow, underline, subtitle);
// return headerSection;
// }

// private ScrollPane createEnhancedCartContent() {
// VBox cartContainer = new VBox(30);
// cartContainer.setPadding(new Insets(20, 40, 40, 40));

// if (productListData == null || productListData.isEmpty()) {
// // Enhanced Empty Cart State
// VBox emptyCartBox = createEmptyCartState();
// cartContainer.getChildren().add(emptyCartBox);
// } else {
// // Enhanced Cart Items Section
// VBox cartItemsSection = createEnhancedCartItemsSection();

// // Enhanced Summary Section
// VBox summarySection = createEnhancedSummarySection();

// cartContainer.getChildren().addAll(cartItemsSection, summarySection);
// }

// ScrollPane scrollPane = new ScrollPane(cartContainer);
// scrollPane.setFitToWidth(true);
// scrollPane.setStyle(
// "-fx-background-color: transparent;" +
// "-fx-background: transparent;"
// );
// scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
// scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);

// return scrollPane;
// }

// private VBox createEmptyCartState() {
// VBox emptyCartBox = new VBox(25);
// emptyCartBox.setAlignment(Pos.CENTER);
// emptyCartBox.setPadding(new Insets(60));
// emptyCartBox.setStyle(
// "-fx-background-color: white;" +
// "-fx-background-radius: 20;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 20, 0, 0, 8);"
// );

// // Empty cart icon
// Text emptyIcon = new Text("🛒");
// emptyIcon.setStyle("-fx-font-size: 64px;");

// // Empty cart message
// Text emptyTitle = new Text("Your cart is empty");
// emptyTitle.setStyle(
// "-fx-font-family: 'Arial Black';" +
// "-fx-font-size: 24px;" +
// "-fx-fill: #2c3e50;"
// );

// Text emptySubtitle = new Text("Add some products to get started");
// emptySubtitle.setStyle(
// "-fx-font-family: 'Arial';" +
// "-fx-font-size: 16px;" +
// "-fx-fill: #7f8c8d;"
// );

// // Continue Shopping Button
// Button continueShoppingBtn = createEnhancedButton("🛍️ Continue Shopping",
// "#667eea");
// continueShoppingBtn.setOnAction(e -> {
// initializeDashBoard();
// spStage.setScene(pdScene);
// });

// emptyCartBox.getChildren().addAll(emptyIcon, emptyTitle, emptySubtitle,
// continueShoppingBtn);
// return emptyCartBox;
// }

// private VBox createEnhancedCartItemsSection() {
// VBox cartItemsSection = new VBox(20);

// // Section Header
// Text sectionTitle = new Text("Cart Items");
// sectionTitle.setStyle(
// "-fx-font-family: 'Arial Black';" +
// "-fx-font-size: 20px;" +
// "-fx-fill: white;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.8), 3, 0, 1, 1);"
// );

// // Enhanced Cart Items Container
// VBox productList = new VBox(15);
// productList.setStyle(
// "-fx-background-color: white;" +
// "-fx-background-radius: 20;" +
// "-fx-padding: 25;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 20, 0, 0, 8);"
// );

// if (productListData != null) {
// int itemIndex = 0;
// for (Map<String, Object> product : productListData) {
// String name = product.get("Name") != null ? product.get("Name").toString() :
// "Unnamed";
// String desc = product.get("Description") != null ?
// product.get("Description").toString() : "No description";
// String priceStr = product.get("Price") != null ?
// product.get("Price").toString() : "0.0";
// String imgUrl = product.get("ImageUrl") != null ?
// product.get("ImageUrl").toString() : "";

// HBox productItem = createEnhancedProductItem(name, desc, priceStr, imgUrl);

// // Add staggered animation for each item
// final int index = itemIndex;
// Timeline itemAnimation = new Timeline(
// new KeyFrame(Duration.millis(100 * index),
// new KeyValue(productItem.translateXProperty(), -50),
// new KeyValue(productItem.opacityProperty(), 0)
// ),
// new KeyFrame(Duration.millis(100 * index + 400),
// new KeyValue(productItem.translateXProperty(), 0),
// new KeyValue(productItem.opacityProperty(), 1)
// )
// );
// itemAnimation.setDelay(Duration.millis(500));
// itemAnimation.play();

// productList.getChildren().add(productItem);
// itemIndex++;
// }
// }

// cartItemsSection.getChildren().addAll(sectionTitle, productList);
// return cartItemsSection;
// }

// private VBox createEnhancedSummarySection() {
// VBox summarySection = new VBox(20);

// // Section Header
// Text summaryTitle = new Text("Order Summary");
// summaryTitle.setStyle(
// "-fx-font-family: 'Arial Black';" +
// "-fx-font-size: 20px;" +
// "-fx-fill: white;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.8), 3, 0, 1, 1);"
// );

// // Enhanced Summary Box
// VBox summaryBox = new VBox(20);
// summaryBox.setStyle(
// "-fx-background-color: white;" +
// "-fx-background-radius: 20;" +
// "-fx-padding: 30;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 20, 0, 0, 8);"
// );
// summaryBox.setMaxWidth(400);

// // Calculate subtotal
// double subtotalAmount = 0.0;
// if (productListData != null) {
// for (Map<String, Object> product : productListData) {
// String priceStr = product.get("Price") != null ?
// product.get("Price").toString() : "0.0";
// double price = Double.parseDouble(priceStr);
// subtotalAmount += price;
// }
// }

// // Enhanced Subtotal Display
// HBox subtotalRow = new HBox();
// subtotalRow.setAlignment(Pos.CENTER_LEFT);

// Text subtotalLabel = new Text("Subtotal:");
// subtotalLabel.setStyle(
// "-fx-font-family: 'Arial';" +
// "-fx-font-size: 16px;" +
// "-fx-fill: #2c3e50;"
// );

// Region subtotalSpacer = new Region();
// HBox.setHgrow(subtotalSpacer, Priority.ALWAYS);

// Text subtotalAmount_text = new Text("₹ " + String.format("%.2f",
// subtotalAmount));
// subtotalAmount_text.setStyle(
// "-fx-font-family: 'Arial Black';" +
// "-fx-font-size: 18px;" +
// "-fx-fill: #e74c3c;"
// );

// subtotalRow.getChildren().addAll(subtotalLabel, subtotalSpacer,
// subtotalAmount_text);

// // Enhanced Divider
// Region divider = new Region();
// divider.setPrefHeight(2);
// divider.setStyle(
// "-fx-background-color: #e9ecef;" +
// "-fx-background-radius: 1;"
// );

// // Enhanced Total Row
// HBox totalRow = new HBox();
// totalRow.setAlignment(Pos.CENTER_LEFT);
// totalRow.setStyle(
// "-fx-background-color: #f8f9fa;" +
// "-fx-background-radius: 10;" +
// "-fx-padding: 15;"
// );

// Text totalLabel = new Text("Total:");
// totalLabel.setStyle(
// "-fx-font-family: 'Arial Black';" +
// "-fx-font-size: 20px;" +
// "-fx-fill: #2c3e50;"
// );

// Region totalSpacer = new Region();
// HBox.setHgrow(totalSpacer, Priority.ALWAYS);

// Text totalAmount = new Text("₹ " + String.format("%.2f", subtotalAmount));
// totalAmount.setStyle(
// "-fx-font-family: 'Arial Black';" +
// "-fx-font-size: 24px;" +
// "-fx-fill: #e74c3c;" +
// "-fx-effect: dropshadow(gaussian, rgba(231,76,60,0.3), 5, 0, 1, 1);"
// );

// totalRow.getChildren().addAll(totalLabel, totalSpacer, totalAmount);

// // Enhanced Buy Now Button
// Button buyButton = new Button("🛍️ Proceed to Checkout");
// buyButton.setStyle(
// "-fx-background-color: linear-gradient(to right, #ff4757, #ff6b6b);" +
// "-fx-text-fill: white;" +
// "-fx-font-weight: bold;" +
// "-fx-font-size: 18px;" +
// "-fx-padding: 18 35 18 35;" +
// "-fx-background-radius: 25;" +
// "-fx-border-radius: 25;" +
// "-fx-cursor: hand;" +
// "-fx-effect: dropshadow(gaussian, rgba(255,71,87,0.4), 15, 0, 0, 6);"
// );
// buyButton.setPrefWidth(300);

// // Enhanced button animations
// ScaleTransition buyButtonScale = new ScaleTransition(Duration.millis(100),
// buyButton);

// buyButton.setOnMouseEntered(e -> {
// buyButton.setStyle(
// "-fx-background-color: linear-gradient(to right, #ff3742, #ff5757);" +
// "-fx-text-fill: white;" +
// "-fx-font-weight: bold;" +
// "-fx-font-size: 18px;" +
// "-fx-padding: 18 35 18 35;" +
// "-fx-background-radius: 25;" +
// "-fx-border-radius: 25;" +
// "-fx-cursor: hand;" +
// "-fx-effect: dropshadow(gaussian, rgba(255,71,87,0.6), 20, 0, 0, 8);"
// );
// buyButtonScale.setToX(1.05);
// buyButtonScale.setToY(1.05);
// buyButtonScale.play();
// });

// buyButton.setOnMouseExited(e -> {
// buyButton.setStyle(
// "-fx-background-color: linear-gradient(to right, #ff4757, #ff6b6b);" +
// "-fx-text-fill: white;" +
// "-fx-font-weight: bold;" +
// "-fx-font-size: 18px;" +
// "-fx-padding: 18 35 18 35;" +
// "-fx-background-radius: 25;" +
// "-fx-border-radius: 25;" +
// "-fx-cursor: hand;" +
// "-fx-effect: dropshadow(gaussian, rgba(255,71,87,0.4), 15, 0, 0, 6);"
// );
// buyButtonScale.setToX(1.0);
// buyButtonScale.setToY(1.0);
// buyButtonScale.play();
// });

// // Preserve original functionality
// buyButton.setOnAction(e -> {
// initializeBillingPage();
// spStage.setScene(cbScene);
// });

// summaryBox.getChildren().addAll(subtotalRow, divider, totalRow, buyButton);
// summarySection.getChildren().addAll(summaryTitle, summaryBox);
// return summarySection;
// }

// private HBox createEnhancedProductItem(String productName, String
// description, String priceText, String imageUrl) {
// HBox itemBox = new HBox(20);
// itemBox.setPadding(new Insets(20));
// itemBox.setStyle(
// "-fx-background-color: #f8f9fa;" +
// "-fx-background-radius: 15;" +
// "-fx-border-radius: 15;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.05), 8, 0, 0, 3);"
// );
// itemBox.setAlignment(Pos.CENTER_LEFT);

// // Enhanced Product Image
// ImageView productImage = new ImageView();
// try {
// productImage.setImage(new Image(imageUrl, 100, 100, true, true));
// } catch (Exception e) {
// productImage.setImage(new Image("Assets/Images/Logo.jpg")); // fallback
// }
// productImage.setFitWidth(100);
// productImage.setFitHeight(100);
// productImage.setPreserveRatio(true);
// productImage.setStyle(
// "-fx-background-radius: 10;" +
// "-fx-border-radius: 10;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 8, 0, 0, 3);"
// );

// // Enhanced Product Info
// VBox info = new VBox(8);
// info.setAlignment(Pos.CENTER_LEFT);

// Text nameLabel = new Text(productName);
// nameLabel.setStyle(
// "-fx-font-family: 'Arial Black';" +
// "-fx-font-size: 16px;" +
// "-fx-fill: #2c3e50;"
// );

// Text descLabel = new Text(description);
// descLabel.setStyle(
// "-fx-font-family: 'Arial';" +
// "-fx-font-size: 13px;" +
// "-fx-fill: #7f8c8d;"
// );
// descLabel.setWrappingWidth(300);

// // Product Status Badge
// Label statusBadge = new Label("✓ In Stock");
// statusBadge.setStyle(
// "-fx-background-color: #2ed573;" +
// "-fx-text-fill: white;" +
// "-fx-padding: 4 8 4 8;" +
// "-fx-background-radius: 10;" +
// "-fx-font-size: 11px;" +
// "-fx-font-weight: bold;"
// );

// info.getChildren().addAll(nameLabel, descLabel, statusBadge);

// // Spacer
// Region spacer = new Region();
// HBox.setHgrow(spacer, Priority.ALWAYS);

// // Enhanced Price Section
// VBox priceSection = new VBox(10);
// priceSection.setAlignment(Pos.CENTER_RIGHT);

// Text priceLabel = new Text("₹ " + priceText);
// priceLabel.setStyle(
// "-fx-font-family: 'Arial Black';" +
// "-fx-font-size: 20px;" +
// "-fx-fill: #e74c3c;" +
// "-fx-effect: dropshadow(gaussian, rgba(231,76,60,0.2), 3, 0, 1, 1);"
// );

// // Action Buttons
// HBox actionButtons = new HBox(8);
// actionButtons.setAlignment(Pos.CENTER_RIGHT);

// Button removeBtn = new Button("🗑️");
// removeBtn.setStyle(
// "-fx-background-color: #ff4757;" +
// "-fx-text-fill: white;" +
// "-fx-font-size: 14px;" +
// "-fx-padding: 8 12 8 12;" +
// "-fx-background-radius: 20;" +
// "-fx-cursor: hand;" +
// "-fx-effect: dropshadow(gaussian, rgba(255,71,87,0.3), 5, 0, 0, 2);"
// );

// Button favoriteBtn = new Button("❤️");
// favoriteBtn.setStyle(
// "-fx-background-color: #667eea;" +
// "-fx-text-fill: white;" +
// "-fx-font-size: 14px;" +
// "-fx-padding: 8 12 8 12;" +
// "-fx-background-radius: 20;" +
// "-fx-cursor: hand;" +
// "-fx-effect: dropshadow(gaussian, rgba(102,126,234,0.3), 5, 0, 0, 2);"
// );

// // Button hover animations
// ScaleTransition removeScale = new ScaleTransition(Duration.millis(100),
// removeBtn);
// ScaleTransition favoriteScale = new ScaleTransition(Duration.millis(100),
// favoriteBtn);

// removeBtn.setOnMouseEntered(e -> {
// removeScale.setToX(1.1);
// removeScale.setToY(1.1);
// removeScale.play();
// });
// removeBtn.setOnMouseExited(e -> {
// removeScale.setToX(1.0);
// removeScale.setToY(1.0);
// removeScale.play();
// });

// favoriteBtn.setOnMouseEntered(e -> {
// favoriteScale.setToX(1.1);
// favoriteScale.setToY(1.1);
// favoriteScale.play();
// });
// favoriteBtn.setOnMouseExited(e -> {
// favoriteScale.setToX(1.0);
// favoriteScale.setToY(1.0);
// favoriteScale.play();
// });

// actionButtons.getChildren().addAll(favoriteBtn, removeBtn);
// priceSection.getChildren().addAll(priceLabel, actionButtons);

// itemBox.getChildren().addAll(productImage, info, spacer, priceSection);

// // Enhanced hover effect for entire item
// itemBox.setOnMouseEntered(e -> {
// itemBox.setStyle(
// "-fx-background-color: white;" +
// "-fx-background-radius: 15;" +
// "-fx-border-radius: 15;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 15, 0, 0, 8);"
// );
// });

// itemBox.setOnMouseExited(e -> {
// itemBox.setStyle(
// "-fx-background-color: #f8f9fa;" +
// "-fx-background-radius: 15;" +
// "-fx-border-radius: 15;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.05), 8, 0, 0, 3);"
// );
// });

// return itemBox;
// }

// private Label createEnhancedNavLabel(String text, boolean isActive) {
// Label label = new Label(text);
// label.setStyle(
// "-fx-text-fill: " + (isActive ? "#ff6b6b" : "white") + ";" +
// "-fx-font-weight: bold;" +
// "-fx-font-size: 14px;" +
// "-fx-padding: 10 15 10 15;" +
// "-fx-background-radius: 20;" +
// "-fx-cursor: hand;" +
// (isActive ? "-fx-background-color: rgba(255, 107, 107, 0.2);" : "")
// );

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
// "-fx-effect: dropshadow(gaussian, #ff6b6b, 10, 0.5, 0, 0);"
// );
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
// "-fx-cursor: hand;"
// );
// }
// scaleDown.play();
// });

// return label;
// }

// private TextField createEnhancedSearchField() {
// TextField searchField = new TextField();
// searchField.setPromptText("Search products...");
// searchField.setStyle(
// "-fx-background-color: rgba(255, 255, 255, 0.9);" +
// "-fx-background-radius: 25;" +
// "-fx-border-radius: 25;" +
// "-fx-border-color: #ddd;" +
// "-fx-border-width: 2;" +
// "-fx-padding: 10 20 10 20;" +
// "-fx-font-size: 14px;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 5, 0, 0, 2);"
// );

// searchField.setOnMouseEntered(e -> {
// searchField.setStyle(
// "-fx-background-color: white;" +
// "-fx-background-radius: 25;" +
// "-fx-border-radius: 25;" +
// "-fx-border-color: #ff6b6b;" +
// "-fx-border-width: 2;" +
// "-fx-padding: 10 20 10 20;" +
// "-fx-font-size: 14px;" +
// "-fx-effect: dropshadow(gaussian, rgba(255,107,107,0.3), 10, 0, 0, 2);"
// );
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
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 5, 0, 0, 2);"
// );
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

// // Helper method to create navigation labels (preserved for compatibility)
// private Label createNavLabel(String text) {
// Label label = new Label(text);
// label.setTextFill(Color.WHITE);
// label.setFont(Font.font(14));
// return label;
// }

// // ✅ All original navigation methods preserved exactly
// void initializeDashBoard() {
// ProductDashboard pd = new ProductDashboard();
// pd.setPdStage(spStage);
// pdScene = new Scene(pd.createHomePage(), 1000, 800);
// pd.setPdScene(pdScene);
// }

// void initializeProfile() {
// ProfilPage pf = new ProfilPage();
// pf.setPfStage(spStage);
// pfScene = new Scene(pf.createProfilePage(this::backbt), 1000, 800);
// pf.setPfScene(pfScene);
// }

// void initializeProjectMode() {
// ProjectModePage pg = new ProjectModePage();
// pg.setPmStage(spStage);
// pmScene = new Scene(pg.createProjectModePage(this::backbt), 1000, 800);
// pg.setPmScene(pmScene);
// }

// void initializeAssistantMode() {
// AssistantModePage as = new AssistantModePage();
// as.setAsStage(spStage);
// aScene = new Scene(as.createAssistantModePage(this::backbt), 1000, 800);
// as.setAsScene(aScene);
// }

// void initializeNameOfShopPage() {
// NameOfShopPage ns = new NameOfShopPage();
// ns.setNsStage(spStage);
// nsScene = new Scene(ns.createNameOfShopPage(), 1000, 800);
// ns.setnScene(nsScene);
// }

// void initializeBillingPage() {
// CustomerBillingPage cb = new CustomerBillingPage();
// cb.setCbStage(spStage);
// List<Map<String, Object>> cartItems = CartManager.getCartItems(); // All cart
// items
// cbScene = new Scene(cb.createCustomerBillingPage(this::backbt, cartItems),
// 1000, 800);
// cb.setCbScene(cbScene);
// }

// void backbt() {
// spStage.setScene(spScene);
// }
// }
