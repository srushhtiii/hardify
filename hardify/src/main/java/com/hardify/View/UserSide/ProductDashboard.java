package com.hardify.View.UserSide;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

import com.hardify.Model.SearchSession;
import com.hardify.controller.Database;
import javafx.animation.*;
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

public class ProductDashboard {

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

    Stage pdStage;
    Scene pdScene, pmScene, aScene, pfScene, nsScene, cScene;
    String name;
    String Price;
    String description;

    public ProductDashboard() {
        initialize();
    }

    void initialize() {
        try {
            List<Map<String, Object>> productdata = Database.getAllProducts("addproducts");
            for (int i = 0; i < productdata.size(); i++) {
                Map<String, Object> item = productdata.get(i);
                name = item.get("Name") != null ? item.get("Name").toString() : "N/A";
                System.out.println(item);
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        } catch (ExecutionException e) {
            e.printStackTrace();
        }
    }

    public Stage getPdStage() {
        return pdStage;
    }

    public void setPdStage(Stage pdStage) {
        this.pdStage = pdStage;
    }

    public Scene getPdScene() {
        return pdScene;
    }

    public void setPdScene(Scene pdScene) {
        this.pdScene = pdScene;
    }

    public VBox createHomePage() {
        // Enhanced Navigation Bar with professional dark theme
        HBox topNav = createEnhancedNavigation();

        // Hero Section with professional styling
        VBox heroSection = createHeroSection();

        // Product Grid with enhanced dark theme
        // ScrollPane productScrollPane = createProductGrid();

        GridPane productGrid = new GridPane();
        productGrid.setPadding(new Insets(30, 40, 30, 40));
        productGrid.setHgap(25);
        productGrid.setVgap(25);
        productGrid.setAlignment(Pos.TOP_CENTER);
        productGrid.setStyle("-fx-background-color: transparent;");

        // Initial load
        filterProducts("", productGrid);

        ScrollPane productScrollPane = new ScrollPane(productGrid);
        productScrollPane.setFitToWidth(true);
        productScrollPane.setStyle(
                "-fx-background-color: transparent;" +
                        "-fx-background: transparent;");
        productScrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        productScrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);

        // Main layout with professional background
        VBox root = new VBox();
        root.setStyle(
                "-fx-background-color: linear-gradient(to bottom, " + PRIMARY_BLACK + " 0%, " +
                        SECONDARY_BLACK + " 50%, " + PRIMARY_BLACK + " 100%);");
        root.getChildren().addAll(topNav, heroSection, productScrollPane);

        // Simple fade-in animation
        FadeTransition fadeIn = new FadeTransition(Duration.millis(800), root);
        fadeIn.setFromValue(0.0);
        fadeIn.setToValue(1.0);
        fadeIn.play();

        return root;
    }

    private HBox createEnhancedNavigation() {
        HBox topNav = new HBox(25);
        topNav.setPadding(new Insets(20, 40, 20, 40));
        topNav.setStyle(
                "-fx-background-color: linear-gradient(135deg, " + DARK_GRAY + " 0%, " + SECONDARY_BLACK + " 50%, "
                        + MEDIUM_GRAY + " 100%);" +
                        "-fx-border-color: " + BORDER_GRAY + ";" +
                        "-fx-border-width: 0 0 2 0;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.8), 10, 0, 0, 5);");
        topNav.setAlignment(Pos.CENTER_LEFT);

        // Enhanced Logo with red glow effect
        ImageView logo = new ImageView("Assets\\Images\\Logo.jpg");
        logo.setFitHeight(40);
        logo.setFitWidth(40);
        logo.setStyle("-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 15, 0.7, 0, 0);");

        // Simple logo hover animation (no rotation)
        ScaleTransition logoScale = new ScaleTransition(Duration.millis(200), logo);
        logo.setOnMouseEntered(e -> {
            logoScale.setToX(1.1);
            logoScale.setToY(1.1);
            logoScale.play();
        });
        logo.setOnMouseExited(e -> {
            logoScale.setToX(1.0);
            logoScale.setToY(1.0);
            logoScale.play();
        });

        // Enhanced Navigation Labels with consistent styling
        Label dashBoard = createEnhancedNavLabel("DASHBOARD", true);
        Label profile = createEnhancedNavLabel("PROFILE", false);
        Label project = createEnhancedNavLabel("PROJECT MODE", false);
        Label tool = createEnhancedNavLabel("ASSISTANT TOOL", false);

        // Set click handlers (keeping original functionality)
        profile.setOnMouseClicked(e -> {
            initializeProfile();
            pdStage.setScene(pfScene);
        });

        project.setOnMouseClicked(e -> {
            initializeProjectMode();
            pdStage.setScene(pmScene);
        });

        tool.setOnMouseClicked(e -> {
            initializeAssistantMode();
            pdStage.setScene(aScene);
        });

        // Enhanced Search Field matching theme
        TextField searchField = createEnhancedSearchField();
        Button searchBtn = createEnhancedButton("SEARCH", ACCENT_RED);
        searchBtn.setOnAction(e -> {
            SearchSession.searchQuery = searchField.getText(); // store query
            initializeNameOfShopPage(); // navigate
            pdStage.setScene(nsScene);
        });

        // Enhanced Cart Button
        Button cartBtn = createEnhancedButton("🛒 CART", BRIGHT_RED);
        cartBtn.setOnAction(e -> {
            initializeCart();
            pdStage.setScene(cScene);
        });

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        topNav.getChildren().addAll(logo, dashBoard, profile, project, tool, spacer, searchField, searchBtn, cartBtn);
        return topNav;
    }

    private VBox createHeroSection() {
        VBox heroSection = new VBox(15);
        heroSection.setPadding(new Insets(40, 20, 40, 20));
        heroSection.setAlignment(Pos.CENTER);
        heroSection.setStyle(
                "-fx-background-color: linear-gradient(135deg, " + DARK_GRAY + " 0%, " + CARD_BACKGROUND + " 50%, "
                        + MEDIUM_GRAY + " 100%);" +
                        "-fx-background-radius: 15;" +
                        "-fx-border-color: " + BORDER_GRAY + ";" +
                        "-fx-border-width: 1;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.6), 20, 0, 0, 10);");
        heroSection.setMaxHeight(200);

        Text heroTitle = new Text("Welcome to Hardify Store");
        heroTitle.setStyle(
                "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-font-size: 36px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-fill: " + TEXT_WHITE + ";" +
                        "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 5, 0.5, 2, 2);");

        Text heroSubtitle = new Text("Discover Amazing Hardware Products at Unbeatable Prices");
        heroSubtitle.setStyle(
                "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-font-size: 18px;" +
                        "-fx-fill: " + TEXT_LIGHT_GRAY + ";" +
                        "-fx-font-weight: normal;");

        // Simple entrance animation (no infinite scaling)
        FadeTransition titleFade = new FadeTransition(Duration.millis(1000), heroTitle);
        titleFade.setFromValue(0.0);
        titleFade.setToValue(1.0);
        titleFade.setDelay(Duration.millis(200));
        titleFade.play();

        FadeTransition subtitleFade = new FadeTransition(Duration.millis(1000), heroSubtitle);
        subtitleFade.setFromValue(0.0);
        subtitleFade.setToValue(1.0);
        subtitleFade.setDelay(Duration.millis(400));
        subtitleFade.play();

        heroSection.getChildren().addAll(heroTitle, heroSubtitle);

        VBox heroContainer = new VBox(heroSection);
        heroContainer.setPadding(new Insets(20, 40, 20, 40));
        heroContainer.setStyle("-fx-background-color: transparent;");

        return heroContainer;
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

        // Enhanced hover animations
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
        searchField.setPrefWidth(250);
        searchField.setStyle(
                "-fx-background-color: " + INPUT_BACKGROUND + ";" +
                        "-fx-border-color: " + BORDER_GRAY + ";" +
                        "-fx-border-width: 2;" +
                        "-fx-border-radius: 25;" +
                        "-fx-background-radius: 25;" +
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
                                "-fx-border-radius: 25;" +
                                "-fx-background-radius: 25;" +
                                "-fx-padding: 12 20 12 20;" +
                                "-fx-font-size: 14px;" +
                                "-fx-text-fill: " + TEXT_WHITE + ";" +
                                "-fx-prompt-text-fill: " + TEXT_LIGHT_GRAY + ";" +
                                "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 8, 0.3, 0, 3);");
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
                                "-fx-border-radius: 25;" +
                                "-fx-background-radius: 25;" +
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

        searchField.focusedProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal) {
                searchField.setStyle(
                        "-fx-background-color: " + MEDIUM_GRAY + ";" +
                                "-fx-border-color: " + BRIGHT_RED + ";" +
                                "-fx-border-width: 2;" +
                                "-fx-border-radius: 25;" +
                                "-fx-background-radius: 25;" +
                                "-fx-padding: 12 20 12 20;" +
                                "-fx-font-size: 14px;" +
                                "-fx-text-fill: " + TEXT_WHITE + ";" +
                                "-fx-prompt-text-fill: " + TEXT_LIGHT_GRAY + ";" +
                                "-fx-effect: dropshadow(gaussian, " + BRIGHT_RED + ", 10, 0.4, 0, 3);");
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
                        "-fx-font-size: 12px;" +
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
                            "-fx-font-size: 12px;" +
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
                            "-fx-font-size: 12px;" +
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

    private VBox createEnhancedProductCard(String imgUrl, String productName, String details, String price) {
        VBox card = new VBox(12);
        card.setOnMouseClicked(e -> {
            initializeNameOfShopPage();
            pdStage.setScene(nsScene);
        });
        card.setPadding(new Insets(20));
        card.setStyle(
                "-fx-background-color: " + CARD_BACKGROUND + ";" +
                        "-fx-border-color: " + BORDER_GRAY + ";" +
                        "-fx-border-width: 1;" +
                        "-fx-background-radius: 15;" +
                        "-fx-border-radius: 15;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 15, 0, 0, 5);" +
                        "-fx-cursor: hand;");
        card.setPrefSize(200, 280);
        card.setAlignment(Pos.TOP_CENTER);

        // Enhanced image placeholder with dark theme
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

        // Enhanced product name
        Text name = new Text(productName);
        name.setStyle(
                "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-size: 16px;" +
                        "-fx-fill: " + TEXT_WHITE + ";");
        name.setWrappingWidth(160);

        // Enhanced description
        Text info = new Text(details.length() > 50 ? details.substring(0, 47) + "..." : details);
        info.setStyle(
                "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-font-size: 12px;" +
                        "-fx-fill: " + TEXT_MEDIUM_GRAY + ";");
        info.setWrappingWidth(160);

        // Enhanced price with red accent
        Text priceText = new Text("₹" + price);
        priceText.setStyle(
                "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-size: 18px;" +
                        "-fx-fill: " + ACCENT_RED + ";" +
                        "-fx-effect: dropshadow(gaussian, " + DARK_RED + ", 3, 0.3, 1, 1);");

        card.getChildren().addAll(imgV, name, info, priceText);

        // Simple hover animations
        ScaleTransition cardHover = new ScaleTransition(Duration.millis(200), card);
        TranslateTransition cardFloat = new TranslateTransition(Duration.millis(200), card);

        card.setOnMouseEntered(e -> {
            card.setStyle(
                    "-fx-background-color: " + MEDIUM_GRAY + ";" +
                            "-fx-border-color: " + ACCENT_RED + ";" +
                            "-fx-border-width: 2;" +
                            "-fx-background-radius: 15;" +
                            "-fx-border-radius: 15;" +
                            "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 20, 0.3, 0, 8);" +
                            "-fx-cursor: hand;");
            cardHover.setToX(1.02);
            cardHover.setToY(1.02);
            cardFloat.setToY(-3);
            cardHover.play();
            cardFloat.play();
        });

        card.setOnMouseExited(e -> {
            card.setStyle(
                    "-fx-background-color: " + CARD_BACKGROUND + ";" +
                            "-fx-border-color: " + BORDER_GRAY + ";" +
                            "-fx-border-width: 1;" +
                            "-fx-background-radius: 15;" +
                            "-fx-border-radius: 15;" +
                            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 15, 0, 0, 5);" +
                            "-fx-cursor: hand;");
            cardHover.setToX(1.0);
            cardHover.setToY(1.0);
            cardFloat.setToY(0);
            cardHover.play();
            cardFloat.play();
        });

        return card;
    }

    private void filterProducts(String searchText, GridPane productGrid) {
        productGrid.getChildren().clear();
        try {
            List<Map<String, Object>> productdata = Database.getAllProducts("addproducts");
            int col = 0;
            int row = 0;

            for (Map<String, Object> item : productdata) {
                String name = item.get("Name") != null ? item.get("Name").toString() : "";
                String desc = item.get("Description") != null ? item.get("Description").toString() : "";
                String price = item.get("Price") != null ? item.get("Price").toString() : "0.0";
                String imgUrl = item.getOrDefault("ImageUrl", "").toString();

                if (name.toLowerCase().contains(searchText.toLowerCase())
                        || desc.toLowerCase().contains(searchText.toLowerCase())) {
                    VBox card = createEnhancedProductCard(imgUrl, name, desc, price);
                    productGrid.add(card, col, row);
                    col++;
                    if (col == 4) {
                        col = 0;
                        row++;
                    }
                }
            }
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
        }
    }

    // Original methods preserved exactly
    // private Label createNavLabel(String text) {
    // Label label = new Label(text);
    // label.setTextFill(Color.WHITE);
    // label.setFont(Font.font("Arial", FontWeight.BOLD, 12));
    // return label;
    // }

    // private VBox createProductCard(String productName, String details, String
    // price) {
    // VBox card = new VBox(5);
    // card.setPadding(new Insets(10));
    // card.setStyle("-fx-background-color: white; -fx-border-color: lightgray;");
    // card.setPrefSize(150, 220);
    // card.setAlignment(Pos.TOP_CENTER);

    // Region imageBox = new Region();
    // imageBox.setStyle("-fx-background-color: lightgray;");
    // imageBox.setPrefSize(100, 120);

    // Text name = new Text(productName);
    // name.setFont(Font.font("Arial", FontWeight.BOLD, 12));

    // Text info = new Text(details);
    // info.setFont(Font.font("Arial", 10));

    // Text priceText = new Text("Price: ₹" + price);
    // priceText.setFont(Font.font("Arial", FontWeight.BOLD, 12));

    // card.getChildren().addAll(imageBox, name, info, priceText);
    // return card;
    // }

    void initializeProjectMode() {
        ProjectModePage pg = new ProjectModePage();
        pg.setPmStage(pdStage);
        pmScene = new Scene(pg.createProjectModePage(this::backbt), 1500, 800);
        pg.setPmScene(pmScene);
    }

    void initializeAssistantMode() {
        AssistantModePage as = new AssistantModePage();
        as.setAsStage(pdStage);
        aScene = new Scene(as.createAssistantModePage(this::backbt), 1500, 800);
        as.setAsScene(aScene);
    }

    void initializeProfile() {
        ProfilPage pf = new ProfilPage();
        pf.setPfStage(pdStage);
        pfScene = new Scene(pf.createProfilePage(this::backbt), 1500, 800);
        pf.setPfScene(pfScene);
    }

    void initializeNameOfShopPage() {
        NameOfShopPage ns = new NameOfShopPage();
        ns.setNsStage(pdStage);
        nsScene = new Scene(ns.createNameOfShopPage(), 1500, 800);
        ns.setnScene(nsScene);
    }

    void initializeCart() {
        ShoppingCartPage pg = new ShoppingCartPage();
        pg.setSpStage(pdStage);
        cScene = new Scene(pg.createShoppingCart(), 1500, 800);
        pg.setSpScene(cScene);
    }

    void backbt() {
        pdStage.setScene(pdScene);
    }
}

// package com.hardify.View.UserSide;

// import java.util.List;
// import java.util.Map;
// import java.util.concurrent.ExecutionException;
// import com.hardify.controller.Database;
// import javafx.animation.*;
// import javafx.geometry.Insets;
// import javafx.geometry.Pos;
// import javafx.scene.Scene;
// import javafx.scene.control.*;
// import javafx.scene.effect.DropShadow;
// import javafx.scene.effect.GaussianBlur;
// import javafx.scene.image.ImageView;
// import javafx.scene.layout.*;
// import javafx.scene.paint.Color;
// import javafx.scene.paint.LinearGradient;
// import javafx.scene.paint.Stop;
// import javafx.scene.shape.Rectangle;
// import javafx.scene.text.Font;
// import javafx.scene.text.FontWeight;
// import javafx.scene.text.Text;
// import javafx.stage.Stage;
// import javafx.util.Duration;

// public class ProductDashboard {
// Stage pdStage;
// Scene pdScene, pmScene, aScene, pfScene, nsScene, cScene;
// String name;
// String Price;
// String description;
// private ScrollPane mainScrollPane;

// public ProductDashboard() {
// initialize();
// }

// void initialize() {
// try {
// List<Map<String, Object>> productdata =
// Database.getAllProducts("addproducts");
// for (int i = 0; i < productdata.size(); i++) {
// Map<String, Object> item = productdata.get(i);
// name = item.get("Name") != null ? item.get("Name").toString() : "N/A";
// System.out.println(item);
// }
// } catch (InterruptedException e) {
// e.printStackTrace();
// } catch (ExecutionException e) {
// e.printStackTrace();
// }
// }

// public Stage getPdStage() {
// return pdStage;
// }

// public void setPdStage(Stage pdStage) {
// this.pdStage = pdStage;
// }

// public Scene getPdScene() {
// return pdScene;
// }

// public void setPdScene(Scene pdScene) {
// this.pdScene = pdScene;
// }

// public VBox createHomePage() {
// // Enhanced Navigation Bar with gradient and shadow
// HBox topNav = createEnhancedNavigation();

// // Hero Section with animated banner
// VBox heroSection = createHeroSection();

// // Product Grid with enhanced styling
// ScrollPane productScrollPane = createProductGrid();

// // Main layout with smooth transitions
// VBox root = new VBox();
// root.setStyle(
// "-fx-background-color: linear-gradient(to bottom, #1a1a1a 0%, #2d2d2d 50%,
// #1a1a1a 100%);");

// root.getChildren().addAll(topNav, heroSection, productScrollPane);

// // Add fade-in animation for the entire page
// FadeTransition fadeIn = new FadeTransition(Duration.millis(800), root);
// fadeIn.setFromValue(0.0);
// fadeIn.setToValue(1.0);
// fadeIn.play();

// return root;
// }

// private HBox createEnhancedNavigation() {
// HBox topNav = new HBox(25);
// topNav.setPadding(new Insets(20, 40, 20, 40));
// topNav.setStyle(
// "-fx-background-color: linear-gradient(to right, #000000, #1a1a1a, #000000);"
// +
// "-fx-border-color: #333333;" +
// "-fx-border-width: 0 0 2 0;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.8), 10, 0, 0, 5);");
// topNav.setAlignment(Pos.CENTER_LEFT);

// // Enhanced Logo with glow effect
// ImageView logo = new ImageView("Assets\\Images\\Logo.jpg");
// logo.setFitHeight(40);
// logo.setFitWidth(40);
// logo.setStyle("-fx-effect: dropshadow(gaussian, #ff6b6b, 15, 0.7, 0, 0);");

// // Animated logo rotation on hover
// RotateTransition logoRotate = new RotateTransition(Duration.millis(500),
// logo);
// logoRotate.setByAngle(360);
// logo.setOnMouseEntered(e -> logoRotate.play());

// // Enhanced Navigation Labels
// Label dashBoard = createEnhancedNavLabel("DASHBOARD", true);
// Label profile = createEnhancedNavLabel("PROFILE", false);
// Label project = createEnhancedNavLabel("PROJECT MODE", false);
// Label tool = createEnhancedNavLabel("ASSISTANT TOOL", false);

// // Set click handlers (keeping original functionality)
// profile.setOnMouseClicked(e -> {
// initializeProfile();
// pdStage.setScene(pfScene);
// });

// project.setOnMouseClicked(e -> {
// initializeProjectMode();
// pdStage.setScene(pmScene);
// });

// tool.setOnMouseClicked(e -> {
// initializeAssistantMode();
// pdStage.setScene(aScene);
// });

// // Enhanced Search Field
// TextField searchField = createEnhancedSearchField();
// Button searchBtn = createEnhancedButton("SEARCH", "#4CAF50");
// searchBtn.setOnAction(e -> {
// initializeNameOfShopPage();
// pdStage.setScene(nsScene);
// });

// // Enhanced Cart Button
// Button cartBtn = createEnhancedButton("🛒 Go to Cart", "#ff4757");
// cartBtn.setOnAction(e -> {
// initializeCart();
// pdStage.setScene(cScene);
// });

// Region spacer = new Region();
// HBox.setHgrow(spacer, Priority.ALWAYS);

// topNav.getChildren().addAll(logo, dashBoard, profile, project, tool, spacer,
// searchField, searchBtn, cartBtn);
// return topNav;
// }

// private VBox createHeroSection() {
// VBox heroSection = new VBox(15);
// heroSection.setPadding(new Insets(40, 20, 40, 20));
// heroSection.setAlignment(Pos.CENTER);
// heroSection.setStyle(
// "-fx-background-color: linear-gradient(45deg, #667eea 0%, #764ba2 100%);" +
// "-fx-background-radius: 15;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 20, 0, 0, 10);");
// heroSection.setMaxHeight(200);

// Text heroTitle = new Text("Welcome to Hardify Store");
// heroTitle.setStyle(
// "-fx-font-family: 'Arial Black';" +
// "-fx-font-size: 36px;" +
// "-fx-fill: white;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.8), 5, 0, 2, 2);");

// Text heroSubtitle = new Text("Discover Amazing Products at Unbeatable
// Prices");
// heroSubtitle.setStyle(
// "-fx-font-family: 'Arial';" +
// "-fx-font-size: 18px;" +
// "-fx-fill: #f1f2f6;" +
// "-fx-font-weight: normal;");

// // Animated text effects
// ScaleTransition titleScale = new ScaleTransition(Duration.millis(1000),
// heroTitle);
// titleScale.setFromX(0.8);
// titleScale.setFromY(0.8);
// titleScale.setToX(1.0);
// titleScale.setToY(1.0);
// titleScale.setAutoReverse(true);
// titleScale.setCycleCount(Timeline.INDEFINITE);
// titleScale.play();

// heroSection.getChildren().addAll(heroTitle, heroSubtitle);

// VBox heroContainer = new VBox(heroSection);
// heroContainer.setPadding(new Insets(20, 40, 20, 40));
// heroContainer.setStyle("-fx-background-color: transparent;");

// return heroContainer;
// }

// private ScrollPane createProductGrid() {
// GridPane productGrid = new GridPane();
// productGrid.setPadding(new Insets(30, 40, 30, 40));
// productGrid.setHgap(25);
// productGrid.setVgap(25);
// productGrid.setAlignment(Pos.TOP_CENTER);
// productGrid.setStyle("-fx-background-color: transparent;");

// try {
// List<Map<String, Object>> productdata =
// Database.getAllProducts("addproducts");
// int col = 0;
// int row = 0;

// for (Map<String, Object> item : productdata) {
// String name = item.get("Name") != null ? item.get("Name").toString() : "N/A";
// String desc = item.get("Description") != null ?
// item.get("Description").toString() : "No Description";
// String price = item.get("Price") != null ? item.get("Price").toString() :
// "0.0";

// VBox card = createEnhancedProductCard(name, desc, price);

// // Add staggered animation for cards
// Timeline cardAnimation = new Timeline(
// new KeyFrame(Duration.millis(100 * (row * 4 + col)),
// new KeyValue(card.translateYProperty(), -50),
// new KeyValue(card.opacityProperty(), 0)),
// new KeyFrame(Duration.millis(100 * (row * 4 + col) + 600),
// new KeyValue(card.translateYProperty(), 0),
// new KeyValue(card.opacityProperty(), 1)));
// cardAnimation.play();

// card.setOnMouseClicked(e -> {
// initializeNameOfShopPage();
// pdStage.setScene(nsScene);
// });

// productGrid.add(card, col, row);
// col++;
// if (col == 4) {
// col = 0;
// row++;
// }
// }
// } catch (InterruptedException | ExecutionException e) {
// e.printStackTrace();
// }

// ScrollPane scrollPane = new ScrollPane(productGrid);
// scrollPane.setFitToWidth(true);
// scrollPane.setStyle(
// "-fx-background-color: transparent;" +
// "-fx-background: transparent;");
// scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
// scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);

// return scrollPane;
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
// (isActive ? "-fx-background-color: rgba(255, 107, 107, 0.2);" : ""));

// // Enhanced hover animations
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
// searchField.setPromptText("Search products...");
// searchField.setPrefWidth(250);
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

// button.setOnMousePressed(e -> {
// buttonScale.setToX(0.95);
// buttonScale.setToY(0.95);
// buttonScale.play();
// });

// button.setOnMouseReleased(e -> {
// buttonScale.setToX(1.05);
// buttonScale.setToY(1.05);
// buttonScale.play();
// });

// return button;
// }

// private VBox createEnhancedProductCard(String productName, String details,
// String price) {
// VBox card = new VBox(12);
// card.setPadding(new Insets(20));
// card.setStyle(
// "-fx-background-color: white;" +
// "-fx-background-radius: 15;" +
// "-fx-border-radius: 15;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 15, 0, 0, 5);" +
// "-fx-cursor: hand;");
// card.setPrefSize(200, 280);
// card.setAlignment(Pos.TOP_CENTER);

// // Enhanced image placeholder with gradient
// Region imageBox = new Region();
// imageBox.setStyle(
// "-fx-background-color: linear-gradient(45deg, #f1f2f6, #ddd);" +
// "-fx-background-radius: 10;" +
// "-fx-border-radius: 10;" +
// "-fx-effect: innershadow(gaussian, rgba(0,0,0,0.1), 5, 0, 0, 2);");
// imageBox.setPrefSize(140, 140);

// // Enhanced product name
// Text name = new Text(productName);
// name.setStyle(
// "-fx-font-family: 'Arial';" +
// "-fx-font-weight: bold;" +
// "-fx-font-size: 16px;" +
// "-fx-fill: #2c3e50;");
// name.setWrappingWidth(160);

// // Enhanced description
// Text info = new Text(details.length() > 50 ? details.substring(0, 47) + "..."
// : details);
// info.setStyle(
// "-fx-font-family: 'Arial';" +
// "-fx-font-size: 12px;" +
// "-fx-fill: #7f8c8d;");
// info.setWrappingWidth(160);

// // Enhanced price with styling
// Text priceText = new Text("₹" + price);
// priceText.setStyle(
// "-fx-font-family: 'Arial Black';" +
// "-fx-font-size: 18px;" +
// "-fx-fill: #e74c3c;" +
// "-fx-effect: dropshadow(gaussian, rgba(231,76,60,0.3), 3, 0, 1, 1);");

// card.getChildren().addAll(imageBox, name, info, priceText);

// // Enhanced hover animations
// ScaleTransition cardHover = new ScaleTransition(Duration.millis(200), card);
// TranslateTransition cardFloat = new TranslateTransition(Duration.millis(200),
// card);

// card.setOnMouseEntered(e -> {
// card.setStyle(
// "-fx-background-color: white;" +
// "-fx-background-radius: 15;" +
// "-fx-border-radius: 15;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 25, 0, 0, 10);" +
// "-fx-cursor: hand;");
// cardHover.setToX(1.03);
// cardHover.setToY(1.03);
// cardFloat.setToY(-5);
// cardHover.play();
// cardFloat.play();
// });

// card.setOnMouseExited(e -> {
// card.setStyle(
// "-fx-background-color: white;" +
// "-fx-background-radius: 15;" +
// "-fx-border-radius: 15;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 15, 0, 0, 5);" +
// "-fx-cursor: hand;");
// cardHover.setToX(1.0);
// cardHover.setToY(1.0);
// cardFloat.setToY(0);
// cardHover.play();
// cardFloat.play();
// });

// return card;
// }

// private Label createNavLabel(String text) {
// Label label = new Label(text);
// label.setTextFill(Color.WHITE);
// label.setFont(Font.font("Arial", FontWeight.BOLD, 12));
// return label;
// }

// private VBox createProductCard(String productName, String details, String
// price) {
// VBox card = new VBox(5);
// card.setPadding(new Insets(10));
// card.setStyle("-fx-background-color: white; -fx-border-color: lightgray;");
// card.setPrefSize(150, 220);
// card.setAlignment(Pos.TOP_CENTER);

// Region imageBox = new Region();
// imageBox.setStyle("-fx-background-color: lightgray;");
// imageBox.setPrefSize(100, 120);

// Text name = new Text(productName);
// name.setFont(Font.font("Arial", FontWeight.BOLD, 12));

// Text info = new Text(details);
// info.setFont(Font.font("Arial", 10));

// Text priceText = new Text("Price: ₹" + price);
// priceText.setFont(Font.font("Arial", FontWeight.BOLD, 12));

// card.getChildren().addAll(imageBox, name, info, priceText);
// return card;
// }

// void initializeProjectMode() {
// ProjectModePage pg = new ProjectModePage();
// pg.setPmStage(pdStage);
// pmScene = new Scene(pg.createProjectModePage(this::backbt), 1000, 800);
// pg.setPmScene(pmScene);
// }

// void initializeAssistantMode() {
// AssistantModePage as = new AssistantModePage();
// as.setAsStage(pdStage);
// aScene = new Scene(as.createAssistantModePage(this::backbt), 1000, 800);
// as.setAsScene(aScene);
// }

// void initializeProfile() {
// ProfilPage pf = new ProfilPage();
// pf.setPfStage(pdStage);
// pfScene = new Scene(pf.createProfilePage(this::backbt), 1000, 800);
// pf.setPfScene(pfScene);
// }

// void initializeNameOfShopPage() {
// NameOfShopPage ns = new NameOfShopPage();
// ns.setNsStage(pdStage);
// nsScene = new Scene(ns.createNameOfShopPage(), 1000, 800);
// ns.setnScene(nsScene);
// }

// void initializeCart() {
// ShoppingCartPage pg = new ShoppingCartPage();
// pg.setSpStage(pdStage);
// cScene = new Scene(pg.createShoppingCart(), 1000, 800);
// pg.setSpScene(cScene);
// }

// void backbt() {
// pdStage.setScene(pdScene);
// }
// }
