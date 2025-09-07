package com.hardify.View.UserSide;

import java.util.List;
import java.util.Map;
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

public class NameOfShopPage {

    // Professional Black, Gray, Red Color Palette (matching previous pages)
    private static final String PRIMARY_BLACK = "#0D0D0D";
    private static final String SECONDARY_BLACK = "#1A1A1A";
    private static final String DARK_GRAY = "#2D2D2D";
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

    Stage nsStage;
    Scene nScene, aScene, pmScene, pfScene, pdScene, pScene, cScene;
    String shopName;

    public Stage getNsStage() {
        return nsStage;
    }

    public void setNsStage(Stage nsStage) {
        this.nsStage = nsStage;
    }

    public Scene getnScene() {
        return nScene;
    }

    public void setnScene(Scene nScene) {
        this.nScene = nScene;
    }

    public VBox createNameOfShopPage() {
        VBox root = new VBox();
        root.setStyle(
            "-fx-background-color: linear-gradient(to bottom, " + PRIMARY_BLACK + " 0%, " + 
            SECONDARY_BLACK + " 50%, " + PRIMARY_BLACK + " 100%);"
        );

        // Enhanced Navigation Bar with dark theme
        HBox topBar = createEnhancedNavigation();
        
        // Enhanced Page Header Section with dark theme
        VBox headerSection = createHeaderSection();
        
        // Enhanced Shop List with ScrollPane
        ScrollPane shopScrollPane = createShopListSection();

        root.getChildren().addAll(topBar, headerSection, shopScrollPane);

        // Simple page fade-in animation
        FadeTransition fadeIn = new FadeTransition(Duration.millis(800), root);
        fadeIn.setFromValue(0.0);
        fadeIn.setToValue(1.0);
        fadeIn.play();

        return root;
    }

    private HBox createEnhancedNavigation() {
        HBox topBar = new HBox(25);
        topBar.setPadding(new Insets(20, 40, 20, 40));
        topBar.setStyle(
            "-fx-background-color: linear-gradient(135deg, " + DARK_GRAY + " 0%, " + SECONDARY_BLACK + " 50%, " + MEDIUM_GRAY + " 100%);" +
            "-fx-border-color: " + BORDER_GRAY + ";" +
            "-fx-border-width: 0 0 2 0;" +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.8), 10, 0, 0, 5);"
        );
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
        Label dashboard = createEnhancedNavLabel("DASHBOARD", false);
        Label profile = createEnhancedNavLabel("PROFILE", false);
        Label projectMode = createEnhancedNavLabel("PROJECT MODE", false);
        Label assistantTool = createEnhancedNavLabel("ASSISTANT TOOL", false);

        // Set click handlers (maintaining original functionality)
        dashboard.setOnMouseClicked(e -> {
            initializeDashBoard();
            nsStage.setScene(pdScene);
        });
        profile.setOnMouseClicked(e -> {
            initializeProfile();
            nsStage.setScene(pfScene);
        });
        projectMode.setOnMouseClicked(e -> {
            initializeProjectMode();
            nsStage.setScene(pmScene);
        });
        assistantTool.setOnMouseClicked(e -> {
            initializeAssistantMode();
            nsStage.setScene(aScene);
        });

        // Enhanced Search Components with dark theme
        TextField searchBar = createEnhancedSearchField();
        searchBar.setPrefWidth(250);
        
        Button searchBtn = createEnhancedButton("SEARCH", ACCENT_RED);
        Button cartBtn = createEnhancedButton("🛒 Go to Cart", BRIGHT_RED);

        cartBtn.setOnAction(e -> {
            initializeCart();
            nsStage.setScene(cScene);
        });

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        topBar.getChildren().addAll(logoimgV, dashboard, profile, projectMode, assistantTool,
                                    spacer, searchBar, searchBtn, cartBtn);
        return topBar;
    }

    private VBox createHeaderSection() {
        VBox headerSection = new VBox(15);
        headerSection.setPadding(new Insets(30, 40, 20, 40));
        headerSection.setAlignment(Pos.CENTER_LEFT);

        // Enhanced Main Title with white text
        Text mainTitle = new Text("Discover Amazing Shops");
        mainTitle.setStyle(
            "-fx-font-family: 'Segoe UI', 'Arial';" +
            "-fx-font-weight: bold;" +
            "-fx-font-size: 32px;" +
            "-fx-fill: " + TEXT_WHITE + ";" +
            "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 5, 0.5, 2, 2);"
        );

        // Enhanced Subtitle with light gray text
        Text subtitle = new Text("Browse through our curated collection of premium stores");
        subtitle.setStyle(
            "-fx-font-family: 'Segoe UI', 'Arial';" +
            "-fx-font-size: 16px;" +
            "-fx-fill: " + TEXT_LIGHT_GRAY + ";" +
            "-fx-font-weight: normal;"
        );

        // Enhanced underline with red gradient
        Region underline = new Region();
        underline.setPrefHeight(3);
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

        headerSection.getChildren().addAll(mainTitle, subtitle, underline);
        return headerSection;
    }

    private ScrollPane createShopListSection() {
        VBox shopList = new VBox(20);
        shopList.setPadding(new Insets(20, 40, 40, 40));
        shopList.setStyle("-fx-background-color: transparent;");

        // Fetch vendors from Database
        List<Map<String, Object>> vendors = Database.getAllVendors();

        for (int index = 0; index < vendors.size(); index++) {
            Map<String, Object> vendor = vendors.get(index);
            String shopName = vendor.getOrDefault("info:Store Name", "Unnamed Shop").toString();
            String category = vendor.getOrDefault("info:Category", "No Category").toString();
            String time = vendor.getOrDefault("hours:Weekdays", "9 AM - 5 PM").toString();
            String address = vendor.getOrDefault("contact:Email", "No Address").toString();
            String imageUrl = vendor.getOrDefault("vendorImage", "").toString();

            VBox shopCard = createEnhancedShopCard(shopName, category, time, address, imageUrl);

            // Simple staggered animation for shop cards
            shopCard.setOpacity(0.0);
            shopCard.setTranslateX(-30);

            FadeTransition cardFade = new FadeTransition(Duration.millis(400), shopCard);
            cardFade.setFromValue(0.0);
            cardFade.setToValue(1.0);
            cardFade.setDelay(Duration.millis(100 * index));

            TranslateTransition cardSlide = new TranslateTransition(Duration.millis(400), shopCard);
            cardSlide.setFromX(-30);
            cardSlide.setToX(0);
            cardSlide.setDelay(Duration.millis(100 * index));

            ParallelTransition cardAnimation = new ParallelTransition(cardFade, cardSlide);
            cardAnimation.play();

            shopCard.setOnMouseClicked(e -> {
                initializeProductPage(shopName);
                nsStage.setScene(pScene);
            });

            shopList.getChildren().add(shopCard);
        }

        ScrollPane scrollPane = new ScrollPane(shopList);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle(
            "-fx-background-color: transparent;" +
            "-fx-background: transparent;"
        );
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);

        return scrollPane;
    }

    private VBox createEnhancedShopCard(String shopName, String category, String time, String address, String imageUrl) {
        VBox shopCard = new VBox(15);
        shopCard.setPadding(new Insets(25));
        shopCard.setStyle(
            "-fx-background-color: " + CARD_BACKGROUND + ";" +
            "-fx-border-color: " + BORDER_GRAY + ";" +
            "-fx-border-width: 1;" +
            "-fx-background-radius: 20;" +
            "-fx-border-radius: 20;" +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.6), 20, 0, 0, 8);" +
            "-fx-cursor: hand;"
        );

        // Enhanced Shop Image with dark theme
        ImageView shopImage = new ImageView();
        shopImage.setFitHeight(80);
        shopImage.setFitWidth(80);
        shopImage.setPreserveRatio(true);
        shopImage.setStyle(
            "-fx-background-radius: 15;" +
            "-fx-border-radius: 15;" +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 10, 0, 0, 3);"
        );

        if (!imageUrl.isEmpty()) {
            try {
                Image img = new Image(imageUrl, 80, 80, true, true);
                shopImage.setImage(img);
            } catch (Exception e) {
                // Create placeholder if image fails to load
                shopImage.setImage(null);
                shopImage.setStyle(
                    "-fx-background-color: " + MEDIUM_GRAY + ";" +
                    "-fx-background-radius: 15;" +
                    "-fx-border-radius: 15;"
                );
            }
        } else {
            // Placeholder styling with dark theme
            shopImage.setStyle(
                "-fx-background-color: " + MEDIUM_GRAY + ";" +
                "-fx-background-radius: 15;" +
                "-fx-border-radius: 15;"
            );
        }

        // Enhanced Shop Information Section with white text
        VBox infoSection = new VBox(8);
        infoSection.setAlignment(Pos.CENTER_LEFT);

        // Shop Name with white text
        Text shopNameLabel = new Text(shopName);
        shopNameLabel.setStyle(
            "-fx-font-family: 'Segoe UI', 'Arial';" +
            "-fx-font-weight: bold;" +
            "-fx-font-size: 20px;" +
            "-fx-fill: " + TEXT_WHITE + ";"
        );

        // Category with red badge styling
        Label categoryLabel = new Label(category);
        categoryLabel.setStyle(
            "-fx-background-color: " + ACCENT_RED + ";" +
            "-fx-text-fill: " + TEXT_WHITE + ";" +
            "-fx-padding: 5 12 5 12;" +
            "-fx-background-radius: 15;" +
            "-fx-font-size: 12px;" +
            "-fx-font-weight: bold;" +
            "-fx-font-family: 'Segoe UI', 'Arial';" +
            "-fx-effect: dropshadow(gaussian, " + DARK_RED + ", 5, 0.3, 0, 2);"
        );

        // Time with icon styling and green color
        Text timeLabel = new Text("🕒 " + time);
        timeLabel.setStyle(
            "-fx-font-family: 'Segoe UI', 'Arial';" +
            "-fx-font-size: 14px;" +
            "-fx-fill: #10B981;" +
            "-fx-font-weight: bold;"
        );

        // Address/Contact with light gray text
        Text addressLabel = new Text("📧 " + address);
        addressLabel.setStyle(
            "-fx-font-family: 'Segoe UI', 'Arial';" +
            "-fx-font-size: 13px;" +
            "-fx-fill: " + TEXT_LIGHT_GRAY + ";"
        );

        infoSection.getChildren().addAll(shopNameLabel, categoryLabel, timeLabel, addressLabel);

        // Enhanced Action Section with red theme
        VBox actionSection = new VBox(10);
        actionSection.setAlignment(Pos.CENTER_RIGHT);

        Button visitButton = createEnhancedButton("Visit Shop", ACCENT_RED);
        visitButton.setStyle(
            visitButton.getStyle() +
            "-fx-padding: 10 20 10 20;" +
            "-fx-background-radius: 20;"
        );

        actionSection.getChildren().add(visitButton);

        // Main content layout
        HBox mainContent = new HBox(20);
        mainContent.setAlignment(Pos.CENTER_LEFT);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        mainContent.getChildren().addAll(shopImage, infoSection, spacer, actionSection);
        shopCard.getChildren().add(mainContent);

        // Enhanced hover animations for the entire card
        ScaleTransition cardScale = new ScaleTransition(Duration.millis(150), shopCard);
        TranslateTransition cardFloat = new TranslateTransition(Duration.millis(150), shopCard);

        shopCard.setOnMouseEntered(e -> {
            shopCard.setStyle(
                "-fx-background-color: " + MEDIUM_GRAY + ";" +
                "-fx-border-color: " + ACCENT_RED + ";" +
                "-fx-border-width: 2;" +
                "-fx-background-radius: 20;" +
                "-fx-border-radius: 20;" +
                "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 25, 0.3, 0, 12);" +
                "-fx-cursor: hand;"
            );
            cardScale.setToX(1.02);
            cardScale.setToY(1.02);
            cardFloat.setToY(-3);
            cardScale.play();
            cardFloat.play();
        });

        shopCard.setOnMouseExited(e -> {
            shopCard.setStyle(
                "-fx-background-color: " + CARD_BACKGROUND + ";" +
                "-fx-border-color: " + BORDER_GRAY + ";" +
                "-fx-border-width: 1;" +
                "-fx-background-radius: 20;" +
                "-fx-border-radius: 20;" +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.6), 20, 0, 0, 8);" +
                "-fx-cursor: hand;"
            );
            cardScale.setToX(1.0);
            cardScale.setToY(1.0);
            cardFloat.setToY(0);
            cardScale.play();
            cardFloat.play();
        });

        return shopCard;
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
            (isActive ? "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 8, 0.3, 0, 2);" : "")
        );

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
                "-fx-effect: dropshadow(gaussian, " + BRIGHT_RED + ", 10, 0.5, 0, 2);"
            );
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
                    "-fx-cursor: hand;"
                );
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
                    "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 8, 0.3, 0, 2);"
                );
            }
            scaleTransition.setToX(1.0);
            scaleTransition.setToY(1.0);
            scaleTransition.play();
        });

        return label;
    }

    private TextField createEnhancedSearchField() {
        TextField searchField = new TextField();
        searchField.setPromptText("🔍 Search shops...");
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
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 5, 0, 0, 2);"
        );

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
                    "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 8, 0.3, 0, 2);"
                );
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
                    "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 5, 0, 0, 2);"
                );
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

    // Original methods maintained for functionality
    void initializeAssistantMode() {
        AssistantModePage as = new AssistantModePage();
        as.setAsStage(nsStage);
        aScene = new Scene(as.createAssistantModePage(this::backbt), 1500, 800);
        as.setAsScene(aScene);
    }

    void initializeProjectMode() {
        ProjectModePage pg = new ProjectModePage();
        pg.setPmStage(nsStage);
        pmScene = new Scene(pg.createProjectModePage(this::backbt), 1500, 800);
        pg.setPmScene(pmScene);
    }

    void initializeProfile() {
        ProfilPage pf = new ProfilPage();
        pf.setPfStage(nsStage);
        pfScene = new Scene(pf.createProfilePage(this::backbt), 1500, 800);
        pf.setPfScene(pfScene);
    }

    void initializeDashBoard() {
        ProductDashboard pd = new ProductDashboard();
        pd.setPdStage(nsStage);
        pdScene = new Scene(pd.createHomePage(), 1500, 800);
        pd.setPdScene(pdScene);
    }

    void initializeProductPage(String shopName) {
        ProductPage p = new ProductPage();
        p.setpStage(nsStage);
        pScene = new Scene(p.createProductPage(shopName), 1500, 800);
        p.setpScene(pScene);
    }

    void initializeCart() {
        ShoppingCartPage pg = new ShoppingCartPage();
        pg.setSpStage(nsStage);
        cScene = new Scene(pg.createShoppingCart(), 1500, 800);
        pg.setSpScene(cScene);
    }

    void backbt() {
        nsStage.setScene(nScene);
    }
}


// package com.hardify.View.UserSide;

// import java.util.List;
// import java.util.Map;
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
// import javafx.scene.image.Image;
// import javafx.scene.image.ImageView;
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

// public class NameOfShopPage {
//     Stage nsStage;
//     Scene nScene, aScene, pmScene, pfScene, pdScene, pScene, cScene;
//     String shopName;

//     public Stage getNsStage() {
//         return nsStage;
//     }

//     public void setNsStage(Stage nsStage) {
//         this.nsStage = nsStage;
//     }

//     public Scene getnScene() {
//         return nScene;
//     }

//     public void setnScene(Scene nScene) {
//         this.nScene = nScene;
//     }

//     public VBox createNameOfShopPage() {
//         VBox root = new VBox();
//         root.setStyle(
//             "-fx-background-color: linear-gradient(to bottom, #1a1a1a 0%, #2d2d2d 50%, #1a1a1a 100%);"
//         );

//         // Enhanced Navigation Bar
//         HBox topBar = createEnhancedNavigation();
        
//         // Page Header Section
//         VBox headerSection = createHeaderSection();
        
//         // Shop List with ScrollPane
//         ScrollPane shopScrollPane = createShopListSection();
        
//         root.getChildren().addAll(topBar, headerSection, shopScrollPane);
        
//         // Add page fade-in animation
//         FadeTransition fadeIn = new FadeTransition(Duration.millis(800), root);
//         fadeIn.setFromValue(0.0);
//         fadeIn.setToValue(1.0);
//         fadeIn.play();

//         return root;
//     }

//     private HBox createEnhancedNavigation() {
//         HBox topBar = new HBox(25);
//         topBar.setPadding(new Insets(20, 40, 20, 40));
//         topBar.setStyle(
//             "-fx-background-color: linear-gradient(to right, #000000, #1a1a1a, #000000);" +
//             "-fx-border-color: #333333;" +
//             "-fx-border-width: 0 0 2 0;" +
//             "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.8), 10, 0, 0, 5);"
//         );
//         topBar.setAlignment(Pos.CENTER_LEFT);

//         // Enhanced Logo
//         ImageView logoimgV = new ImageView(new Image("Assets\\\\Images\\\\Logo.jpg"));
//         logoimgV.setFitHeight(40);
//         logoimgV.setFitWidth(40);
//         logoimgV.setStyle("-fx-effect: dropshadow(gaussian, #ff6b6b, 15, 0.7, 0, 0);");
        
//         // Logo rotation animation on hover
//         RotateTransition logoRotate = new RotateTransition(Duration.millis(500), logoimgV);
//         logoRotate.setByAngle(360);
//         logoimgV.setOnMouseEntered(e -> logoRotate.play());

//         // Enhanced Navigation Labels
//         Label dashboard = createEnhancedNavLabel("DASHBOARD", false);
//         Label profile = createEnhancedNavLabel("PROFILE", false);
//         Label projectMode = createEnhancedNavLabel("PROJECT MODE", false);
//         Label assistantTool = createEnhancedNavLabel("ASSISTANT TOOL", false);

//         // Set click handlers (maintaining original functionality)
//         dashboard.setOnMouseClicked(e -> {
//             initializeDashBoard();
//             nsStage.setScene(pdScene);
//         });

//         profile.setOnMouseClicked(e -> {
//             initializeProfile();
//             nsStage.setScene(pfScene);
//         });

//         projectMode.setOnMouseClicked(e -> {
//             initializeProjectMode();
//             nsStage.setScene(pmScene);
//         });

//         assistantTool.setOnMouseClicked(e -> {
//             initializeAssistantMode();
//             nsStage.setScene(aScene);
//         });

//         // Enhanced Search Components
//         TextField searchBar = createEnhancedSearchField();
//         Button searchBtn = createEnhancedButton("SEARCH", "#4CAF50");
//         Button cartBtn = createEnhancedButton("🛒 Go to Cart", "#ff4757");
        
//         cartBtn.setOnAction(e -> {
//             initializeCart();
//             nsStage.setScene(cScene);
//         });

//         Region spacer = new Region();
//         HBox.setHgrow(spacer, Priority.ALWAYS);

//         topBar.getChildren().addAll(logoimgV, dashboard, profile, projectMode, assistantTool, 
//                                    spacer, searchBar, searchBtn, cartBtn);
//         return topBar;
//     }

//     private VBox createHeaderSection() {
//         VBox headerSection = new VBox(15);
//         headerSection.setPadding(new Insets(30, 40, 20, 40));
//         headerSection.setAlignment(Pos.CENTER_LEFT);

//         // Main Title
//         Text mainTitle = new Text("Discover Amazing Shops");
//         mainTitle.setStyle(
//             "-fx-font-family: 'Arial Black';" +
//             "-fx-font-size: 32px;" +
//             "-fx-fill: white;" +
//             "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.8), 5, 0, 2, 2);"
//         );

//         // Subtitle
//         Text subtitle = new Text("Browse through our curated collection of premium stores");
//         subtitle.setStyle(
//             "-fx-font-family: 'Arial';" +
//             "-fx-font-size: 16px;" +
//             "-fx-fill: #bdc3c7;" +
//             "-fx-font-weight: normal;"
//         );

//         // Animated underline
//         Region underline = new Region();
//         underline.setPrefHeight(3);
//         underline.setPrefWidth(200);
//         underline.setStyle(
//             "-fx-background-color: linear-gradient(to right, #ff6b6b, #4ecdc4);" +
//             "-fx-background-radius: 2;"
//         );

//         // Animate underline width
//         ScaleTransition underlineScale = new ScaleTransition(Duration.millis(1000), underline);
//         underlineScale.setFromX(0.0);
//         underlineScale.setToX(1.0);
//         underlineScale.play();

//         headerSection.getChildren().addAll(mainTitle, subtitle, underline);
//         return headerSection;
//     }

//     private ScrollPane createShopListSection() {
//         VBox shopList = new VBox(20);
//         shopList.setPadding(new Insets(20, 40, 40, 40));
//         shopList.setStyle("-fx-background-color: transparent;");

//         // Fetch vendors from Database
//         List<Map<String, Object>> vendors = Database.getAllVendors();
        
//         for (int index = 0; index < vendors.size(); index++) {
//             Map<String, Object> vendor = vendors.get(index);
//             String shopName = vendor.getOrDefault("info:Store Name", "Unnamed Shop").toString();
//             String category = vendor.getOrDefault("info:Category", "No Category").toString();
//             String time = vendor.getOrDefault("hours:Weekdays", "9 AM - 5 PM").toString();
//             String address = vendor.getOrDefault("contact:Email", "No Address").toString();
//             String imageUrl = vendor.getOrDefault("vendorImage", "").toString();

//             VBox shopCard = createEnhancedShopCard(shopName, category, time, address, imageUrl);
            
//             // Add staggered animation for shop cards
//             final int cardIndex = index;
//             Timeline cardAnimation = new Timeline(
//                 new KeyFrame(Duration.millis(150 * cardIndex), 
//                     new KeyValue(shopCard.translateXProperty(), -100),
//                     new KeyValue(shopCard.opacityProperty(), 0)
//                 ),
//                 new KeyFrame(Duration.millis(150 * cardIndex + 600),
//                     new KeyValue(shopCard.translateXProperty(), 0),
//                     new KeyValue(shopCard.opacityProperty(), 1)
//                 )
//             );
//             cardAnimation.play();

//             shopCard.setOnMouseClicked(e -> {
//                 initializeProductPage(shopName);
//                 nsStage.setScene(pScene);
//             });

//             shopList.getChildren().add(shopCard);
//         }

//         ScrollPane scrollPane = new ScrollPane(shopList);
//         scrollPane.setFitToWidth(true);
//         scrollPane.setStyle(
//             "-fx-background-color: transparent;" +
//             "-fx-background: transparent;"
//         );
//         scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
//         scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        
//         return scrollPane;
//     }

//     private VBox createEnhancedShopCard(String shopName, String category, String time, String address, String imageUrl) {
//         VBox shopCard = new VBox(15);
//         shopCard.setPadding(new Insets(25));
//         shopCard.setStyle(
//             "-fx-background-color: white;" +
//             "-fx-background-radius: 20;" +
//             "-fx-border-radius: 20;" +
//             "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 20, 0, 0, 8);" +
//             "-fx-cursor: hand;"
//         );

//         // Shop Image with enhanced styling
//         ImageView shopImage = new ImageView();
//         shopImage.setFitHeight(80);
//         shopImage.setFitWidth(80);
//         shopImage.setPreserveRatio(true);
//         shopImage.setStyle(
//             "-fx-background-radius: 15;" +
//             "-fx-border-radius: 15;" +
//             "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 10, 0, 0, 3);"
//         );

//         if (!imageUrl.isEmpty()) {
//             try {
//                 Image img = new Image(imageUrl, 80, 80, true, true);
//                 shopImage.setImage(img);
//             } catch (Exception e) {
//                 // Create placeholder if image fails to load
//                 shopImage.setImage(null);
//                 shopImage.setStyle(
//                     "-fx-background-color: linear-gradient(45deg, #f1f2f6, #ddd);" +
//                     "-fx-background-radius: 15;" +
//                     "-fx-border-radius: 15;"
//                 );
//             }
//         } else {
//             // Placeholder styling
//             shopImage.setStyle(
//                 "-fx-background-color: linear-gradient(45deg, #f1f2f6, #ddd);" +
//                 "-fx-background-radius: 15;" +
//                 "-fx-border-radius: 15;"
//             );
//         }

//         // Shop Information Section
//         VBox infoSection = new VBox(8);
//         infoSection.setAlignment(Pos.CENTER_LEFT);

//         // Shop Name
//         Text shopNameLabel = new Text(shopName);
//         shopNameLabel.setStyle(
//             "-fx-font-family: 'Arial Black';" +
//             "-fx-font-size: 20px;" +
//             "-fx-fill: #2c3e50;" +
//             "-fx-font-weight: bold;"
//         );

//         // Category with badge styling
//         Label categoryLabel = new Label(category);
//         categoryLabel.setStyle(
//             "-fx-background-color: #3498db;" +
//             "-fx-text-fill: white;" +
//             "-fx-padding: 5 12 5 12;" +
//             "-fx-background-radius: 15;" +
//             "-fx-font-size: 12px;" +
//             "-fx-font-weight: bold;"
//         );

//         // Time with icon styling
//         Text timeLabel = new Text("🕒 " + time);
//         timeLabel.setStyle(
//             "-fx-font-family: 'Arial';" +
//             "-fx-font-size: 14px;" +
//             "-fx-fill: #27ae60;" +
//             "-fx-font-weight: bold;"
//         );

//         // Address/Contact
//         Text addressLabel = new Text("📧 " + address);
//         addressLabel.setStyle(
//             "-fx-font-family: 'Arial';" +
//             "-fx-font-size: 13px;" +
//             "-fx-fill: #7f8c8d;"
//         );

//         infoSection.getChildren().addAll(shopNameLabel, categoryLabel, timeLabel, addressLabel);

//         // Action Section
//         VBox actionSection = new VBox(10);
//         actionSection.setAlignment(Pos.CENTER_RIGHT);

//         Button visitButton = new Button("Visit Shop");
//         visitButton.setStyle(
//             "-fx-background-color: #e74c3c;" +
//             "-fx-text-fill: white;" +
//             "-fx-font-weight: bold;" +
//             "-fx-padding: 10 20 10 20;" +
//             "-fx-background-radius: 20;" +
//             "-fx-cursor: hand;" +
//             "-fx-effect: dropshadow(gaussian, rgba(231,76,60,0.3), 8, 0, 0, 3);"
//         );

//         // Button hover animation
//         ScaleTransition buttonHover = new ScaleTransition(Duration.millis(200), visitButton);
//         visitButton.setOnMouseEntered(e -> {
//             visitButton.setStyle(
//                 "-fx-background-color: derive(#e74c3c, 20%);" +
//                 "-fx-text-fill: white;" +
//                 "-fx-font-weight: bold;" +
//                 "-fx-padding: 10 20 10 20;" +
//                 "-fx-background-radius: 20;" +
//                 "-fx-cursor: hand;" +
//                 "-fx-effect: dropshadow(gaussian, rgba(231,76,60,0.5), 12, 0, 0, 4);"
//             );
//             buttonHover.setToX(1.05);
//             buttonHover.setToY(1.05);
//             buttonHover.play();
//         });

//         visitButton.setOnMouseExited(e -> {
//             visitButton.setStyle(
//                 "-fx-background-color: #e74c3c;" +
//                 "-fx-text-fill: white;" +
//                 "-fx-font-weight: bold;" +
//                 "-fx-padding: 10 20 10 20;" +
//                 "-fx-background-radius: 20;" +
//                 "-fx-cursor: hand;" +
//                 "-fx-effect: dropshadow(gaussian, rgba(231,76,60,0.3), 8, 0, 0, 3);"
//             );
//             buttonHover.setToX(1.0);
//             buttonHover.setToY(1.0);
//             buttonHover.play();
//         });

//         actionSection.getChildren().add(visitButton);

//         // Main content layout
//         HBox mainContent = new HBox(20);
//         mainContent.setAlignment(Pos.CENTER_LEFT);
        
//         Region spacer = new Region();
//         HBox.setHgrow(spacer, Priority.ALWAYS);
        
//         mainContent.getChildren().addAll(shopImage, infoSection, spacer, actionSection);
//         shopCard.getChildren().add(mainContent);

//         // Enhanced hover animations for the entire card
//         ScaleTransition cardScale = new ScaleTransition(Duration.millis(300), shopCard);
//         TranslateTransition cardFloat = new TranslateTransition(Duration.millis(300), shopCard);
        
//         shopCard.setOnMouseEntered(e -> {
//             shopCard.setStyle(
//                 "-fx-background-color: white;" +
//                 "-fx-background-radius: 20;" +
//                 "-fx-border-radius: 20;" +
//                 "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 30, 0, 0, 15);" +
//                 "-fx-cursor: hand;"
//             );
//             cardScale.setToX(1.02);
//             cardScale.setToY(1.02);
//             cardFloat.setToY(-5);
//             cardScale.play();
//             cardFloat.play();
//         });

//         shopCard.setOnMouseExited(e -> {
//             shopCard.setStyle(
//                 "-fx-background-color: white;" +
//                 "-fx-background-radius: 20;" +
//                 "-fx-border-radius: 20;" +
//                 "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 20, 0, 0, 8);" +
//                 "-fx-cursor: hand;"
//             );
//             cardScale.setToX(1.0);
//             cardScale.setToY(1.0);
//             cardFloat.setToY(0);
//             cardScale.play();
//             cardFloat.play();
//         });

//         return shopCard;
//     }

//     private Label createEnhancedNavLabel(String text, boolean isActive) {
//         Label label = new Label(text);
//         label.setStyle(
//             "-fx-text-fill: " + (isActive ? "#ff6b6b" : "white") + ";" +
//             "-fx-font-weight: bold;" +
//             "-fx-font-size: 14px;" +
//             "-fx-padding: 10 15 10 15;" +
//             "-fx-background-radius: 20;" +
//             "-fx-cursor: hand;" +
//             (isActive ? "-fx-background-color: rgba(255, 107, 107, 0.2);" : "")
//         );

//         ScaleTransition scaleUp = new ScaleTransition(Duration.millis(200), label);
//         scaleUp.setToX(1.1);
//         scaleUp.setToY(1.1);
        
//         ScaleTransition scaleDown = new ScaleTransition(Duration.millis(200), label);
//         scaleDown.setToX(1.0);
//         scaleDown.setToY(1.0);

//         label.setOnMouseEntered(e -> {
//             label.setStyle(
//                 "-fx-text-fill: #ff6b6b;" +
//                 "-fx-font-weight: bold;" +
//                 "-fx-font-size: 14px;" +
//                 "-fx-padding: 10 15 10 15;" +
//                 "-fx-background-color: rgba(255, 107, 107, 0.2);" +
//                 "-fx-background-radius: 20;" +
//                 "-fx-cursor: hand;" +
//                 "-fx-effect: dropshadow(gaussian, #ff6b6b, 10, 0.5, 0, 0);"
//             );
//             scaleUp.play();
//         });

//         label.setOnMouseExited(e -> {
//             if (!isActive) {
//                 label.setStyle(
//                     "-fx-text-fill: white;" +
//                     "-fx-font-weight: bold;" +
//                     "-fx-font-size: 14px;" +
//                     "-fx-padding: 10 15 10 15;" +
//                     "-fx-background-radius: 20;" +
//                     "-fx-cursor: hand;"
//                 );
//             }
//             scaleDown.play();
//         });

//         return label;
//     }

//     private TextField createEnhancedSearchField() {
//         TextField searchField = new TextField();
//         searchField.setPromptText("Search shops...");
//         searchField.setPrefWidth(250);
//         searchField.setStyle(
//             "-fx-background-color: rgba(255, 255, 255, 0.9);" +
//             "-fx-background-radius: 25;" +
//             "-fx-border-radius: 25;" +
//             "-fx-border-color: #ddd;" +
//             "-fx-border-width: 2;" +
//             "-fx-padding: 10 20 10 20;" +
//             "-fx-font-size: 14px;" +
//             "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 5, 0, 0, 2);"
//         );

//         searchField.setOnMouseEntered(e -> {
//             searchField.setStyle(
//                 "-fx-background-color: white;" +
//                 "-fx-background-radius: 25;" +
//                 "-fx-border-radius: 25;" +
//                 "-fx-border-color: #ff6b6b;" +
//                 "-fx-border-width: 2;" +
//                 "-fx-padding: 10 20 10 20;" +
//                 "-fx-font-size: 14px;" +
//                 "-fx-effect: dropshadow(gaussian, rgba(255,107,107,0.3), 10, 0, 0, 2);"
//             );
//         });

//         searchField.setOnMouseExited(e -> {
//             if (!searchField.isFocused()) {
//                 searchField.setStyle(
//                     "-fx-background-color: rgba(255, 255, 255, 0.9);" +
//                     "-fx-background-radius: 25;" +
//                     "-fx-border-radius: 25;" +
//                     "-fx-border-color: #ddd;" +
//                     "-fx-border-width: 2;" +
//                     "-fx-padding: 10 20 10 20;" +
//                     "-fx-font-size: 14px;" +
//                     "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 5, 0, 0, 2);"
//                 );
//             }
//         });

//         return searchField;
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

//     // Original methods maintained for functionality
//     void initializeAssistantMode() {
//         AssistantModePage as = new AssistantModePage();
//         as.setAsStage(nsStage);
//         aScene = new Scene(as.createAssistantModePage(this::backbt), 1000, 800);
//         as.setAsScene(aScene);
//     }

//     void initializeProjectMode() {
//         ProjectModePage pg = new ProjectModePage();
//         pg.setPmStage(nsStage);
//         pmScene = new Scene(pg.createProjectModePage(this::backbt), 1000, 800);
//         pg.setPmScene(pmScene);
//     }

//     void initializeProfile() {
//         ProfilPage pf = new ProfilPage();
//         pf.setPfStage(nsStage);
//         pfScene = new Scene(pf.createProfilePage(this::backbt), 1000, 800);
//         pf.setPfScene(pfScene);
//     }

//     void initializeDashBoard() {
//         ProductDashboard pd = new ProductDashboard();
//         pd.setPdStage(nsStage);
//         pdScene = new Scene(pd.createHomePage(), 1000, 800);
//         pd.setPdScene(pdScene);
//     }

//     void initializeProductPage(String shopName) {
//         ProductPage p = new ProductPage();
//         p.setpStage(nsStage);
//         pScene = new Scene(p.createProductPage(shopName), 1000, 800);
//         p.setpScene(pScene);
//     }

//     void initializeCart() {
//         ShoppingCartPage pg = new ShoppingCartPage();
//         pg.setSpStage(nsStage);
//         cScene = new Scene(pg.createShoppingCart(), 1000, 800);
//         pg.setSpScene(cScene);
//     }

//     void backbt() {
//         nsStage.setScene(nScene);
//     }
// }
