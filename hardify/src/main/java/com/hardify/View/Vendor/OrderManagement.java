package com.hardify.View.Vendor;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.hardify.Model.LoginModelVendor;
import com.hardify.controller.Database;
import javafx.animation.*;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import javafx.util.Duration;

public class OrderManagement {
    Scene omScene, vdScene, pmScene, idScene, phScene, spScene;
    Stage omStage;

    public Scene getOmScene() {
        return omScene;
    }

    public void setOmScene(Scene omScene) {
        this.omScene = omScene;
    }

    public Stage getOmStage() {
        return omStage;
    }

    public void setOmStage(Stage omStage) {
        this.omStage = omStage;
    }

    public BorderPane createOrderManagementPage() {
        BorderPane root = new BorderPane();

        // Professional gradient background
        Background gradientBackground = new Background(new BackgroundFill(
                new LinearGradient(
                        0, 0, 1, 1, true, CycleMethod.NO_CYCLE,
                        new Stop(0, Color.web("#000000")),
                        new Stop(0.3, Color.web("#1a0000")),
                        new Stop(0.7, Color.web("#0d0d0d")),
                        new Stop(1, Color.web("#000000"))),
                CornerRadii.EMPTY,
                Insets.EMPTY));
        root.setBackground(gradientBackground);

        // Top Navigation
        HBox nav = createTopNavigation();
        root.setTop(nav);

        // Main Content with enhanced styling
        VBox mainContent = new VBox(30);
        mainContent.setPadding(new Insets(40));
        mainContent.setStyle("-fx-background-color: transparent;");

        // Enhanced Header Section
        VBox headerSection = createHeaderSection();

        // Enhanced Summary Cards
        HBox summarySection = createSummarySection();

        // Enhanced Recent Orders Section
        VBox ordersSection = createRecentOrdersSection();

        mainContent.getChildren().addAll(headerSection, summarySection, ordersSection);
        mainContent.setAlignment(Pos.TOP_CENTER);

        // Animate main content entrance
        createMainContentAnimation(mainContent);

        ScrollPane scrollPane = new ScrollPane(mainContent);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background: transparent; -fx-background-color: transparent;");
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);

        root.setCenter(scrollPane);
        return root;
    }

    private VBox createHeaderSection() {
        VBox headerSection = new VBox(10);
        headerSection.setAlignment(Pos.CENTER_LEFT);

        Label title = new Label("Order Management");
        title.setTextFill(Color.WHITE);
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 32));
        title.setStyle("-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.5), 3, 0, 0, 1);");

        Label subtitle = new Label("Streamlining Your Sales Process");
        subtitle.setTextFill(Color.web("#CCCCCC"));
        subtitle.setFont(Font.font("Segoe UI", FontWeight.NORMAL, 16));
        subtitle.setStyle("-fx-font-style: italic;");

        headerSection.getChildren().addAll(title, subtitle);

        // Animate header entrance
        createHeaderAnimation(title, subtitle);

        return headerSection;
    }

    private HBox createTopNavigation() {
        HBox nav = new HBox(30);
        nav.setPadding(new Insets(20));
        nav.setAlignment(Pos.CENTER_LEFT);
        nav.setStyle("-fx-background-color: rgba(26, 26, 26, 0.95); " +
                "-fx-background-radius: 0 0 15 15; " +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 8, 0, 0, 2);");

        // Enhanced Logo
        ImageView logo = new ImageView(new Image("Assets\\Images\\Logo.jpg"));
        logo.setFitWidth(45);
        logo.setFitHeight(45);
        logo.setStyle("-fx-background-radius: 50%;");
        // addLogoAnimation(logo);

        // Enhanced Navigation Labels
        Label dashboard = createNavLabel("Dashboard", false);
        dashboard.setOnMouseClicked(e -> {
            createNavTransition(() -> {
                initializeDashboard();
                omStage.setScene(vdScene);
            });
        });

        Label products = createNavLabel("Products", false);
        products.setOnMouseClicked(e -> {
            createNavTransition(() -> {
                initializeProductsPage();
                omStage.setScene(pmScene);
            });
        });

        Label orders = createNavLabel("Orders", true); // Current page

        Label inventory = createNavLabel("Inventory", false);
        inventory.setOnMouseClicked(e -> {
            createNavTransition(() -> {
                initializeInventory();
                omStage.setScene(idScene);
            });
        });

        Label payments = createNavLabel("Payments", false);
        payments.setOnMouseClicked(e -> {
            createNavTransition(() -> {
                initializePaymentHistory();
                omStage.setScene(phScene);
            });
        });

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        // Enhanced Profile Icon
        ImageView profileIcon = new ImageView(new Image("Assets\\Images\\profile.jpg"));
        profileIcon.setFitWidth(40);
        profileIcon.setFitHeight(40);
        profileIcon.setClip(new Circle(20, 20, 20));
        profileIcon.setStyle("-fx-effect: dropshadow(gaussian, rgba(220,20,60,0.4), 5, 0, 0, 0);");
        addProfileAnimation(profileIcon);

        profileIcon.setOnMouseClicked(e -> {
            createNavTransition(() -> {
                initializeStoreProfile();
                omStage.setScene(spScene);
            });
        });

        nav.getChildren().addAll(logo, dashboard, products, orders, inventory, payments, spacer, profileIcon);
        return nav;
    }

    private Label createNavLabel(String text, boolean isActive) {
        Label label = new Label(text);
        label.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        label.setPadding(new Insets(10, 15, 10, 15));
        label.setStyle("-fx-background-radius: 8; -fx-cursor: hand;");

        if (isActive) {
            label.setTextFill(Color.WHITE);
            label.setStyle(label.getStyle() +
                    "-fx-background-color: linear-gradient(to bottom, #DC143C, #B22222); " +
                    "-fx-effect: dropshadow(gaussian, rgba(220,20,60,0.4), 5, 0, 0, 2);");
        } else {
            label.setTextFill(Color.web("#CCCCCC"));
            addNavLabelAnimation(label);
        }

        return label;
    }

    private HBox createSummarySection() {
        HBox summaryBox = new HBox(25);
        summaryBox.setAlignment(Pos.CENTER);
        summaryBox.setPadding(new Insets(10, 0, 10, 0));

        Map<String, Integer> counts = getOrderStatusCounts();

        VBox totalOrders = createSummaryCard("Total Orders", String.valueOf(counts.get("Total")), "📦", "#4CAF50");
        VBox pendingOrders = createSummaryCard("Pending Orders", String.valueOf(counts.get("Pending")), "⏳", "#FF9800");
        VBox completedOrders = createSummaryCard("Completed Orders", String.valueOf(counts.get("Completed")), "✅",
                "#2196F3");

        summaryBox.getChildren().addAll(totalOrders, pendingOrders, completedOrders);

        // Animate summary cards
        createSummaryAnimation(summaryBox);

        return summaryBox;
    }

    private VBox createSummaryCard(String title, String count, String icon, String accentColor) {
        VBox box = new VBox(15);
        box.setPadding(new Insets(25));
        box.setAlignment(Pos.CENTER_LEFT);
        box.setPrefWidth(280);
        box.setStyle("-fx-background-color: rgba(40, 40, 40, 0.95); " +
                "-fx-background-radius: 12; " +
                "-fx-border-radius: 12; " +
                "-fx-border-color: rgba(220, 20, 60, 0.3); " +
                "-fx-border-width: 1; " +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 10, 0, 0, 2);");

        HBox headerBox = new HBox(10);
        headerBox.setAlignment(Pos.CENTER_LEFT);

        Label iconLabel = new Label(icon);
        iconLabel.setFont(Font.font(20));

        Label titleLabel = new Label(title);
        titleLabel.setTextFill(Color.web("#CCCCCC"));
        titleLabel.setFont(Font.font("Segoe UI", FontWeight.NORMAL, 14));

        headerBox.getChildren().addAll(iconLabel, titleLabel);

        Label countLabel = new Label(count);
        countLabel.setTextFill(Color.WHITE);
        countLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 28));

        // Add accent line
        Region accentLine = new Region();
        accentLine.setPrefHeight(3);
        accentLine.setStyle("-fx-background-color: " + accentColor + "; -fx-background-radius: 2;");

        box.getChildren().addAll(headerBox, countLabel, accentLine);

        // Add hover animation
        addCardHoverAnimation(box);

        return box;
    }

    private VBox createRecentOrdersSection() {
        VBox section = new VBox(25);

        Label sectionTitle = new Label("📋 Recent Orders");
        sectionTitle.setTextFill(Color.WHITE);
        sectionTitle.setFont(Font.font("Segoe UI", FontWeight.BOLD, 22));
        sectionTitle.setStyle("-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.5), 3, 0, 0, 1);");

        VBox ordersContainer = new VBox(20);
        ordersContainer.setStyle("-fx-background-color: rgba(30, 30, 30, 0.95); " +
                "-fx-background-radius: 15; " +
                "-fx-border-radius: 15; " +
                "-fx-border-color: rgba(220, 20, 60, 0.3); " +
                "-fx-border-width: 1; " +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 12, 0, 0, 3);");
        ordersContainer.setPadding(new Insets(30));

        // Enhanced GridPane
        GridPane grid = createOrdersGrid();
        ordersContainer.getChildren().add(grid);

        section.getChildren().addAll(sectionTitle, ordersContainer);
        return section;
    }

    private GridPane createOrdersGrid() {
        GridPane grid = new GridPane();
        grid.setHgap(15); // Reduced gap for better alignment
        grid.setVgap(12);
        grid.setPadding(new Insets(15));
        grid.setAlignment(Pos.CENTER);

        // Improved column constraints for better alignment
        double[] columnWidths = { 0.10, 0.20, 0.15, 0.18, 0.12, 0.12, 0.08, 0.05 };
        for (int i = 0; i < columnWidths.length; i++) {
            ColumnConstraints col = new ColumnConstraints();
            col.setPercentWidth(columnWidths[i] * 100);
            col.setHalignment(i == 0 || i == 4 || i == 5 ? javafx.geometry.HPos.CENTER : javafx.geometry.HPos.LEFT);
            grid.getColumnConstraints().add(col);
        }

        // Enhanced Headers with consistent styling
        String[] headers = { "Order ID", "Customer Name", "Phone", "Date", "Total", "Status", "Action" };
        for (int i = 0; i < headers.length; i++) {
            Label headerLabel = new Label(headers[i]);
            headerLabel.setTextFill(Color.WHITE);
            headerLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 14));
            headerLabel.setPadding(new Insets(12, 8, 12, 8));
            headerLabel.setAlignment(Pos.CENTER);
            headerLabel.setMaxWidth(Double.MAX_VALUE);
            headerLabel.setStyle("-fx-background-color: rgba(220, 20, 60, 0.15); " +
                    "-fx-background-radius: 8; " +
                    "-fx-border-radius: 8; " +
                    "-fx-alignment: center;");

            // Create container for consistent alignment
            VBox headerContainer = new VBox(headerLabel);
            headerContainer.setAlignment(Pos.CENTER);
            headerContainer.setMaxWidth(Double.MAX_VALUE);
            grid.add(headerContainer, i, 0);
        }

        // Add separator after header
        Separator headerSeparator = new Separator();
        headerSeparator.setStyle("-fx-background-color: rgba(220, 20, 60, 0.4); -fx-pref-height: 2;");
        grid.add(headerSeparator, 0, 1, 8, 1);
        GridPane.setMargin(headerSeparator, new Insets(8, 0, 8, 0));

        // Add order data
        // List<Map<String, Object>> orders = Database.getAllOrders();
        LoginModelVendor login = new LoginModelVendor();
        String company = login.getCompany();

        List<Map<String, Object>> orders = Database.getOrdersByCompany(company);

        System.out.println("⏳ Loading orders for vendor: " + company);
        List<Map<String, Object>> or = Database.getOrdersByCompany(company);
        System.out.println("📦 Total orders fetched: " + or.size());
        int row = 2;
        for (Map<String, Object> order : orders) {
            createOrderRow(grid, order, row);
            row++;
        }

        return grid;
    }

    private void createOrderRow(GridPane grid, Map<String, Object> order, int rowIndex) {
        String orderId = (String) order.get("orderId");
        String name = (String) order.get("customerName");
        String phone = (String) order.get("customerPhone");
        String date = (String) order.get("date");
        String total = "₹" + order.get("total").toString();
        String status = "New Order";

        // Alternating row background
        String backgroundColor = (rowIndex % 2 == 0) ? "rgba(45, 45, 45, 0.6)" : "rgba(55, 55, 55, 0.6)";

        // Create consistently styled and aligned cells
        VBox orderIdCell = createAlignedCell(orderId, Color.web("#4CAF50"), FontWeight.BOLD, Pos.CENTER);
        VBox nameCell = createAlignedCell(name, Color.WHITE, FontWeight.NORMAL, Pos.CENTER_LEFT);
        VBox phoneCell = createAlignedCell(phone, Color.web("#CCCCCC"), FontWeight.NORMAL, Pos.CENTER_LEFT);
        VBox dateCell = createAlignedCell(date, Color.web("#CCCCCC"), FontWeight.NORMAL, Pos.CENTER_LEFT);
        VBox totalCell = createAlignedCell(total, Color.web("#4CAF50"), FontWeight.BOLD, Pos.CENTER);

        // Apply consistent styling to all cells
        VBox[] cells = { orderIdCell, nameCell, phoneCell, dateCell, totalCell };
        for (VBox cell : cells) {
            cell.setStyle("-fx-background-color: " + backgroundColor + "; " +
                    "-fx-background-radius: 8; " +
                    "-fx-border-radius: 8; " +
                    "-fx-padding: 12 8 12 8;");
            cell.setMaxWidth(Double.MAX_VALUE);
            cell.setPrefHeight(45);
            addCellHoverAnimation(cell);
        }

        // Add cells to grid
        grid.add(orderIdCell, 0, rowIndex);
        grid.add(nameCell, 1, rowIndex);
        grid.add(phoneCell, 2, rowIndex);
        grid.add(dateCell, 3, rowIndex);
        grid.add(totalCell, 4, rowIndex);

        // Enhanced Status ComboBox with proper alignment
        ComboBox<String> statusCombo = createStyledComboBox();
        statusCombo.getItems().addAll("New Order", "On Delivery", "Completed", "Cancelled");
        statusCombo.setValue(status);
        statusCombo.setMaxWidth(Double.MAX_VALUE);
        statusCombo.setPrefWidth(120);
        updateComboBoxStyle(statusCombo, status);

        statusCombo.setOnAction(e -> {
            String newStatus = statusCombo.getValue();
            String orderDocId = order.get("orderId").toString();
            updateComboBoxStyle(statusCombo, newStatus);
            Database.updateOrderStatus(orderDocId, newStatus);
        });

        VBox comboContainer = new VBox(statusCombo);
        comboContainer.setAlignment(Pos.CENTER);
        comboContainer.setPadding(new Insets(12, 8, 12, 8));
        comboContainer.setMaxWidth(Double.MAX_VALUE);
        comboContainer.setPrefHeight(45);
        comboContainer.setStyle("-fx-background-color: " + backgroundColor + "; " +
                "-fx-background-radius: 8; " +
                "-fx-border-radius: 8;");
        grid.add(comboContainer, 5, rowIndex);

        // Enhanced Action Button with proper alignment
        Button actionBtn = createStyledButton("View");
        actionBtn.setMaxWidth(Double.MAX_VALUE);
        actionBtn.setPrefWidth(70);
        actionBtn.setOnAction(e -> showOrderDetailsPopup(order));

        VBox buttonContainer = new VBox(actionBtn);
        buttonContainer.setAlignment(Pos.CENTER);
        buttonContainer.setPadding(new Insets(12, 8, 12, 8));
        buttonContainer.setMaxWidth(Double.MAX_VALUE);
        buttonContainer.setPrefHeight(45);
        buttonContainer.setStyle("-fx-background-color: " + backgroundColor + "; " +
                "-fx-background-radius: 8; " +
                "-fx-border-radius: 8;");
        grid.add(buttonContainer, 6, rowIndex);
    }

    // Helper method for creating aligned cells
    private VBox createAlignedCell(String text, Color textColor, FontWeight weight, Pos alignment) {
        Label label = new Label(text);
        label.setTextFill(textColor);
        label.setFont(Font.font("Segoe UI", weight, 13));
        label.setMaxWidth(Double.MAX_VALUE);
        label.setWrapText(true); // Allow text wrapping for long content

        VBox container = new VBox(label);
        container.setAlignment(alignment);
        container.setMaxWidth(Double.MAX_VALUE);

        return container;
    }

    private ComboBox<String> createStyledComboBox() {
        ComboBox<String> combo = new ComboBox<>();
        combo.setPrefWidth(120);
        combo.setStyle("-fx-background-radius: 8; " +
                "-fx-border-radius: 8; " +
                "-fx-font-size: 12; " +
                "-fx-font-weight: bold;");
        return combo;
    }

    private Button createStyledButton(String text) {
        Button button = new Button(text);
        button.setPrefWidth(80);
        button.setStyle("-fx-background-color: linear-gradient(to bottom, #DC143C, #B22222); " +
                "-fx-text-fill: white; " +
                "-fx-font-weight: bold; " +
                "-fx-background-radius: 8; " +
                "-fx-border-radius: 8; " +
                "-fx-effect: dropshadow(gaussian, rgba(220,20,60,0.4), 5, 0, 0, 2);");
        addButtonHoverAnimation(button);
        return button;
    }

    private void showOrderDetailsPopup(Map<String, Object> order) {
        Stage popupStage = new Stage();
        popupStage.setTitle("Order Details");

        VBox root = new VBox(20);
        root.setPadding(new Insets(30));
        root.setAlignment(Pos.TOP_LEFT);

        // Enhanced popup styling
        Background popupBackground = new Background(new BackgroundFill(
                new LinearGradient(
                        0, 0, 1, 1, true, CycleMethod.NO_CYCLE,
                        new Stop(0, Color.web("#2c2c2c")),
                        new Stop(1, Color.web("#1a1a1a"))),
                new CornerRadii(15),
                Insets.EMPTY));
        root.setBackground(popupBackground);
        root.setStyle("-fx-border-color: rgba(220, 20, 60, 0.3); " +
                "-fx-border-width: 2; " +
                "-fx-border-radius: 15;");

        // Enhanced labels
        Label[] labels = {
                createPopupLabel("Customer Name: " + order.get("customerName")),
                createPopupLabel("Phone: " + order.get("customerPhone")),
                createPopupLabel("Address: " + order.get("customerAddress")),
                createPopupLabel("Payment Method: " + order.get("paymentMethod")),
                createPopupLabel("Total Amount: ₹" + order.get("total"))
        };

        VBox productBox = new VBox(10);
        productBox.setPadding(new Insets(15));
        productBox.setStyle("-fx-background-color: rgba(60, 60, 60, 0.5); " +
                "-fx-background-radius: 10; " +
                "-fx-border-radius: 10;");
        productBox.setPrefHeight(200);

        List<Map<String, Object>> items = (List<Map<String, Object>>) order.get("items");
        if (items != null) {
            for (Map<String, Object> item : items) {
                String itemName = item.get("name").toString();
                String qty = item.get("quantity").toString();
                String price = item.get("price").toString();
                Label itemLabel = new Label(itemName + " | Qty: " + qty + " | ₹" + price);
                itemLabel.setTextFill(Color.web("#CCCCCC"));
                itemLabel.setFont(Font.font("Segoe UI", FontWeight.NORMAL, 13));
                productBox.getChildren().add(itemLabel);
            }
        }

        ScrollPane scroll = new ScrollPane(productBox);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background: transparent; -fx-background-color: transparent;");

        Button closeBtn = createStyledButton("Close");
        closeBtn.setOnAction(e -> popupStage.close());

        root.getChildren().addAll(labels[0], labels[1], labels[2], labels[3], labels[4], scroll, closeBtn);

        Scene scene = new Scene(root, 500, 450);
        scene.setFill(Color.TRANSPARENT);
        popupStage.setScene(scene);
        popupStage.show();
    }

    private Label createPopupLabel(String text) {
        Label label = new Label(text);
        label.setTextFill(Color.WHITE);
        label.setFont(Font.font("Segoe UI", FontWeight.NORMAL, 14));
        return label;
    }

    private void updateComboBoxStyle(ComboBox<String> combo, String status) {
        String color;
        switch (status) {
            case "New Order":
                color = "#8E24AA"; // Purple
                break;
            case "On Delivery":
                color = "#1E88E5"; // Blue
                break;
            case "Completed":
                color = "#43A047"; // Green
                break;
            case "Cancelled":
                color = "#E53935"; // Red
                break;
            default:
                color = "#757575"; // Gray fallback
        }

        combo.setStyle("-fx-background-color: " + color + ";" +
                "-fx-text-fill: white;" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 8;" +
                "-fx-border-radius: 8;");
    }

    private Map<String, Integer> getOrderStatusCounts() {
        // List<Map<String, Object>> orders = Database.getAllOrders();
        // LoginModelVendor login = new LoginModelVendor();
        String company = LoginModelVendor.getCompany();

        List<Map<String, Object>> orders = Database.getOrdersByCompany(company);

        Map<String, Integer> counts = new HashMap<>();
        counts.put("Total", orders.size());
        counts.put("Pending", 0);
        counts.put("Completed", 0);

        for (Map<String, Object> order : orders) {
            String status = (String) order.getOrDefault("status", "New Order");
            if (status.equalsIgnoreCase("New Order") || status.equalsIgnoreCase("Pending")) {
                counts.put("Pending", counts.get("Pending") + 1);
            } else if (status.equalsIgnoreCase("Completed")) {
                counts.put("Completed", counts.get("Completed") + 1);
            }
        }

        return counts;
    }

    // Animation Methods
    private void createHeaderAnimation(Label title, Label subtitle) {
        TranslateTransition titleSlide = new TranslateTransition(Duration.millis(800), title);
        titleSlide.setFromY(-30);
        titleSlide.setToY(0);

        FadeTransition titleFade = new FadeTransition(Duration.millis(800), title);
        titleFade.setFromValue(0);
        titleFade.setToValue(1);

        TranslateTransition subtitleSlide = new TranslateTransition(Duration.millis(600), subtitle);
        subtitleSlide.setFromY(20);
        subtitleSlide.setToY(0);
        subtitleSlide.setDelay(Duration.millis(400));

        FadeTransition subtitleFade = new FadeTransition(Duration.millis(600), subtitle);
        subtitleFade.setFromValue(0);
        subtitleFade.setToValue(1);
        subtitleFade.setDelay(Duration.millis(400));

        ParallelTransition titleAnimation = new ParallelTransition(titleSlide, titleFade);
        ParallelTransition subtitleAnimation = new ParallelTransition(subtitleSlide, subtitleFade);

        SequentialTransition sequence = new SequentialTransition(titleAnimation, subtitleAnimation);
        sequence.play();
    }

    private void createMainContentAnimation(VBox mainContent) {
        TranslateTransition slide = new TranslateTransition(Duration.millis(1000), mainContent);
        slide.setFromY(50);
        slide.setToY(0);
        slide.setDelay(Duration.millis(200));

        FadeTransition fade = new FadeTransition(Duration.millis(1000), mainContent);
        fade.setFromValue(0);
        fade.setToValue(1);
        fade.setDelay(Duration.millis(200));

        ParallelTransition entrance = new ParallelTransition(slide, fade);
        entrance.play();
    }

    private void createSummaryAnimation(HBox summaryBox) {
        for (int i = 0; i < summaryBox.getChildren().size(); i++) {
            VBox card = (VBox) summaryBox.getChildren().get(i);

            TranslateTransition slide = new TranslateTransition(Duration.millis(600), card);
            slide.setFromY(30);
            slide.setToY(0);
            slide.setDelay(Duration.millis(800 + (i * 150)));

            FadeTransition fade = new FadeTransition(Duration.millis(600), card);
            fade.setFromValue(0);
            fade.setToValue(1);
            fade.setDelay(Duration.millis(800 + (i * 150)));

            ScaleTransition scale = new ScaleTransition(Duration.millis(600), card);
            scale.setFromX(0.8);
            scale.setFromY(0.8);
            scale.setToX(1.0);
            scale.setToY(1.0);
            scale.setDelay(Duration.millis(800 + (i * 150)));

            ParallelTransition animation = new ParallelTransition(slide, fade, scale);
            animation.play();
        }
    }

    // private void addLogoAnimation(ImageView logo) {
    // RotateTransition rotate = new RotateTransition(Duration.millis(2000), logo);
    // rotate.setByAngle(360);
    // rotate.setCycleCount(Timeline.INDEFINITE);
    // rotate.setRate(0.1);
    // rotate.play();

    // logo.setOnMouseEntered(e -> {
    // ScaleTransition scale = new ScaleTransition(Duration.millis(200), logo);
    // scale.setToX(1.1);
    // scale.setToY(1.1);
    // scale.play();
    // });

    // logo.setOnMouseExited(e -> {
    // ScaleTransition scale = new ScaleTransition(Duration.millis(200), logo);
    // scale.setToX(1.0);
    // scale.setToY(1.0);
    // scale.play();
    // });
    // }

    private void addNavLabelAnimation(Label label) {
        label.setOnMouseEntered(e -> {
            label.setTextFill(Color.WHITE);
            label.setStyle(label.getStyle() + "-fx-background-color: rgba(220, 20, 60, 0.2);");
            ScaleTransition scale = new ScaleTransition(Duration.millis(150), label);
            scale.setToX(1.05);
            scale.setToY(1.05);
            scale.play();
        });

        label.setOnMouseExited(e -> {
            label.setTextFill(Color.web("#CCCCCC"));
            label.setStyle(label.getStyle().replace("-fx-background-color: rgba(220, 20, 60, 0.2);", ""));
            ScaleTransition scale = new ScaleTransition(Duration.millis(150), label);
            scale.setToX(1.0);
            scale.setToY(1.0);
            scale.play();
        });
    }

    private void addProfileAnimation(ImageView profileIcon) {
        profileIcon.setOnMouseEntered(e -> {
            ScaleTransition scale = new ScaleTransition(Duration.millis(200), profileIcon);
            scale.setToX(1.1);
            scale.setToY(1.1);
            scale.play();

            DropShadow glow = new DropShadow();
            glow.setColor(Color.web("#DC143C"));
            glow.setRadius(15);
            profileIcon.setEffect(glow);
        });

        profileIcon.setOnMouseExited(e -> {
            ScaleTransition scale = new ScaleTransition(Duration.millis(200), profileIcon);
            scale.setToX(1.0);
            scale.setToY(1.0);
            scale.play();

            DropShadow normalShadow = new DropShadow();
            normalShadow.setColor(Color.web("#DC143C"));
            normalShadow.setRadius(5);
            profileIcon.setEffect(normalShadow);
        });
    }

    private void addCardHoverAnimation(VBox card) {
        card.setOnMouseEntered(e -> {
            ScaleTransition scale = new ScaleTransition(Duration.millis(200), card);
            scale.setToX(1.02);
            scale.setToY(1.02);
            scale.play();
            card.setStyle(card.getStyle() + "-fx-border-color: rgba(220, 20, 60, 0.6);");
        });

        card.setOnMouseExited(e -> {
            ScaleTransition scale = new ScaleTransition(Duration.millis(200), card);
            scale.setToX(1.0);
            scale.setToY(1.0);
            scale.play();
            card.setStyle(card.getStyle().replace("-fx-border-color: rgba(220, 20, 60, 0.6);",
                    "-fx-border-color: rgba(220, 20, 60, 0.3);"));
        });
    }

    private void addCellHoverAnimation(VBox cell) {
        cell.setOnMouseEntered(e -> {
            ScaleTransition scale = new ScaleTransition(Duration.millis(150), cell);
            scale.setToX(1.01);
            scale.setToY(1.01);
            scale.play();
            cell.setStyle(cell.getStyle() +
                    "-fx-border-color: rgba(220, 20, 60, 0.5); " +
                    "-fx-border-width: 1; " +
                    "-fx-effect: dropshadow(gaussian, rgba(220,20,60,0.3), 8, 0, 0, 2);");
        });

        cell.setOnMouseExited(e -> {
            ScaleTransition scale = new ScaleTransition(Duration.millis(150), cell);
            scale.setToX(1.0);
            scale.setToY(1.0);
            scale.play();
            cell.setStyle(cell.getStyle()
                    .replace("-fx-border-color: rgba(220, 20, 60, 0.5); ", "")
                    .replace("-fx-border-width: 1; ", "")
                    .replace("-fx-effect: dropshadow(gaussian, rgba(220,20,60,0.3), 8, 0, 0, 2);", ""));
        });
    }

    private void addButtonHoverAnimation(Button button) {
        button.setOnMouseEntered(e -> {
            ScaleTransition scale = new ScaleTransition(Duration.millis(150), button);
            scale.setToX(1.05);
            scale.setToY(1.05);
            scale.play();
        });

        button.setOnMouseExited(e -> {
            ScaleTransition scale = new ScaleTransition(Duration.millis(150), button);
            scale.setToX(1.0);
            scale.setToY(1.0);
            scale.play();
        });
    }

    private void createNavTransition(Runnable action) {
        Timeline transition = new Timeline(
                new KeyFrame(Duration.millis(200), e -> action.run()));
        transition.play();
    }

    // Navigation methods
    void initializeDashboard() {
        VendorDashboard vd = new VendorDashboard();
        vd.setVdStage(omStage);
        vdScene = new Scene(vd.createVendorPage(), 1500, 800);
        vd.setVdScene(vdScene);
    }

    void initializeProductsPage() {
        ProductManagement pm = new ProductManagement();
        pm.setPmStage(omStage);
        pmScene = new Scene(pm.createProductmanagementPage(), 1500, 800);
        pm.setPmScene(pmScene);
    }

    void initializeInventory() {
        InventoryDashboard id = new InventoryDashboard();
        id.setIdStage(omStage);
        idScene = new Scene(id.createInventoryPage(), 1500, 800);
        id.setIdScene(idScene);
    }

    void initializePaymentHistory() {
        PaymentHistoryDashboard ph = new PaymentHistoryDashboard();
        ph.setPhStage(omStage);
        phScene = new Scene(ph.createPaymentHistoryPage(), 1500, 800);
        ph.setPhScene(phScene);
    }

    void initializeStoreProfile() {
        StoreProfileUI sp = new StoreProfileUI();
        sp.setSpStage(omStage);
        spScene = new Scene(sp.createStoreProfileUI(this::backbtn), 1500, 800);
        sp.setSpScene(spScene);
    }

    void backbtn() {
        omStage.setScene(omScene);
    }
}

