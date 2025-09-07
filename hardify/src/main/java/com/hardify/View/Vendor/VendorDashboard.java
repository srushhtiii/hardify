package com.hardify.View.Vendor;

import java.util.List;
import java.util.Map;

import com.hardify.Model.LoginModelVendor;
import com.hardify.Model.LoginSession;
import com.hardify.controller.Database;

import javafx.animation.*;
import javafx.application.Platform;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.chart.PieChart;
import javafx.scene.chart.XYChart;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Separator;
import javafx.scene.control.Tooltip;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.*;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import javafx.util.Duration;

public class VendorDashboard {
    Scene vdScene, pmScene, omScene, idScene, phScene, spScene, adScene;
    Stage vdStage;

    public Scene getVdScene() {
        return vdScene;
    }

    public void setVdScene(Scene vdScene) {
        this.vdScene = vdScene;
    }

    public Stage getVdStage() {
        return vdStage;
    }

    public void setVdStage(Stage vdStage) {
        this.vdStage = vdStage;
    }

    public BorderPane createVendorPage() {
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

        // Top Navigation Bar with animations
        HBox topNav = createTopNavigation();
        root.setTop(topNav);

        // Main content with professional styling
        VBox centerContent = createMainContent();

        // Make center content scrollable
        ScrollPane scrollPane = new ScrollPane(centerContent);
        scrollPane.setFitToWidth(true);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scrollPane.setStyle("-fx-background: transparent; -fx-background-color: transparent;");

        root.setCenter(scrollPane);
        return root;
    }

    private VBox createMainContent() {
        VBox centerContent = new VBox(35);
        centerContent.setPadding(new Insets(40));
        centerContent.setAlignment(Pos.CENTER);
        centerContent.setStyle("-fx-background-color: transparent;");

        // Welcome section with animation
        VBox welcomeSection = createWelcomeSection();

        // Stats cards with enhanced styling
        VBox cardsRow = createStatsCards();

        // Charts section with professional design
        VBox chartsSection = createChartsSection();

        // Tables section with enhanced layout
        HBox tablesSection = createTablesSection();

        centerContent.getChildren().addAll(welcomeSection, cardsRow, chartsSection, tablesSection);

        // Animate main content entrance
        createMainContentAnimation(centerContent);

        return centerContent;
    }

    private VBox createWelcomeSection() {
        VBox welcomeSection = new VBox(15);
        welcomeSection.setAlignment(Pos.CENTER_LEFT);
        welcomeSection.setPadding(new Insets(0, 0, 20, 0));

        Label welcomeLabel = new Label("Welcome back," + LoginModelVendor.getUsername() + "!");
        welcomeLabel.setTextFill(Color.WHITE);
        welcomeLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 32));
        welcomeLabel.setStyle("-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.5), 3, 0, 0, 1);");

        Label subtitleLabel = new Label("Here's what's happening with your business today");
        subtitleLabel.setTextFill(Color.web("#CCCCCC"));
        subtitleLabel.setFont(Font.font("Segoe UI", FontWeight.NORMAL, 16));
        subtitleLabel.setStyle("-fx-font-style: italic;");

        welcomeSection.getChildren().addAll(welcomeLabel, subtitleLabel);

        // Animate welcome section
        createWelcomeAnimation(welcomeLabel, subtitleLabel);

        return welcomeSection;
    }

    private HBox createTopNavigation() {
        HBox nav = new HBox(40); // Increased spacing from 30 to 40
        nav.setPadding(new Insets(25, 30, 25, 30)); // Increased padding for more space
        nav.setAlignment(Pos.CENTER_LEFT);
        nav.setStyle("-fx-background-color: rgba(26, 26, 26, 0.98); " + // Slightly more opaque
                "-fx-background-radius: 0 0 15 15; " +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 8, 0, 0, 2);");

        // Logo with animation (no rotation)
        ImageView logo = new ImageView(new Image("Assets\\Images\\Logo.jpg"));
        logo.setFitWidth(50); // Slightly larger logo
        logo.setFitHeight(50);
        logo.setStyle("-fx-background-radius: 50%;");
        addLogoAnimation(logo);

        // Navigation labels with better spacing
        Label dashboard = createNavLabel("Dashboard", true); // Current page

        Label products = createNavLabel("Products", false);
        products.setOnMouseClicked(e -> {
            createNavTransition(() -> {
                initializeproduct();
                vdStage.setScene(pmScene);
            });
        });

        Label orders = createNavLabel("Orders", false);
        orders.setOnMouseClicked(e -> {
            createNavTransition(() -> {
                initializeorders();
                vdStage.setScene(omScene);
            });
        });

        Label inventory = createNavLabel("Inventory", false);
        inventory.setOnMouseClicked(e -> {
            createNavTransition(() -> {
                initializeInventory();
                vdStage.setScene(idScene);
            });
        });

        Label payments = createNavLabel("Payments", false);
        payments.setOnMouseClicked(e -> {
            createNavTransition(() -> {
                initializePaymentHistory();
                vdStage.setScene(phScene);
            });
        });

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        // Add Product button with enhanced styling
        Button addProduct = new Button("+ Add Product");
        addProduct.setStyle("-fx-background-color: linear-gradient(to bottom, #DC143C, #B22222); " +
                "-fx-text-fill: white; " +
                "-fx-font-weight: bold; " +
                "-fx-font-size: 12px; " +
                "-fx-background-radius: 8; " +
                "-fx-border-radius: 8; " +
                "-fx-padding: 12 24; " + // Increased padding
                "-fx-cursor: hand; " +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 5, 0, 0, 2);");
        addButtonAnimation(addProduct);
        addProduct.setOnAction(e -> {
            createNavTransition(() -> {
                initializeAddProduct();
                vdStage.setScene(adScene);
            });
        });

        // Profile icon with enhanced styling
        ImageView profileIcon = new ImageView(new Image("Assets\\Images\\profile.jpg"));
        profileIcon.setFitWidth(45); // Slightly larger
        profileIcon.setFitHeight(45);
        profileIcon.setClip(new Circle(22.5, 22.5, 22.5)); // Adjusted for new size
        profileIcon.setStyle("-fx-effect: dropshadow(gaussian, rgba(220,20,60,0.4), 5, 0, 0, 0);");
        addProfileAnimation(profileIcon);

        profileIcon.setOnMouseClicked(e -> {
            createNavTransition(() -> {
                initializeStoreProfile();
                vdStage.setScene(spScene);
            });
        });

        nav.getChildren().addAll(logo, dashboard, products, orders, inventory, payments,
                spacer, addProduct, profileIcon);
        return nav;
    }

    private Label createNavLabel(String text, boolean isActive) {
        Label label = new Label(text);
        label.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        label.setPadding(new Insets(12, 20, 12, 20)); // Increased padding for better spacing
        label.setStyle("-fx-background-radius: 8; -fx-cursor: hand;");
        label.setMinWidth(80); // Minimum width to ensure text visibility
        label.setAlignment(Pos.CENTER); // Center align text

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

    private VBox createStatsCards() {
        VBox wrapper = new VBox(20);
        wrapper.setAlignment(Pos.CENTER);

        Label sectionTitle = new Label("📊 Overview");
        sectionTitle.setTextFill(Color.WHITE);
        sectionTitle.setFont(Font.font("Segoe UI", FontWeight.BOLD, 22));
        sectionTitle.setStyle("-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.5), 3, 0, 0, 1);");

        HBox row = new HBox(25);
        row.setAlignment(Pos.CENTER);

        // VBox salesCard = createStatCard("Today's Sales", "$1,234.56", "+5.2% from
        // yesterday", "#4CAF50", "💰");
        // VBox ordersCard = createStatCard("Total Orders", "156", "+8 orders today",
        // "#2196F3", "📦");
        // VBox customersCard = createStatCard("New Customers", "12", "Same as
        // yesterday", "#FF9800", "👥");
        // VBox deliveriesCard = createStatCard("Completed Deliveries", "148", "95%
        // success rate", "#9C27B0", "🚚");

        Label ordersValueLabel = new Label("0");
        Label deliveriesValueLabel = new Label("0");
        Label customersValueLabel = new Label("0");
        Label salesValueLabel = new Label("₹0");

        VBox ordersCard = createStatCard("Total Orders", ordersValueLabel, "+8 orders today", "#2196F3", "📦");
        VBox deliveriesCard = createStatCard("Completed Deliveries", deliveriesValueLabel, "95% success", "#9C27B0",
                "🚚");
        VBox customersCard = createStatCard("New Customers", customersValueLabel, "Same as yesterday", "#FF9800", "👥");
        VBox salesCard = createStatCard("Total Sales", salesValueLabel, "+5.2% from yesterday", "#4CAF50", "💰");

        Database.updateDashboardStats(LoginSession.getLoggedInVendorCompanyName(), ordersValueLabel,
                deliveriesValueLabel, customersValueLabel, salesValueLabel);

        row.getChildren().addAll(salesCard, ordersCard, customersCard, deliveriesCard);
        wrapper.getChildren().addAll(sectionTitle, row);

        // Animate stats cards
        createStatsAnimation(row);

        return wrapper;
    }

    private VBox createStatCard(String title, Label valueLabel, String description, String colorHex, String emoji) {
        Label titleLabel = new Label(title);
        titleLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: #fff;");

        valueLabel.setStyle("-fx-font-size: 24px; -fx-text-fill: #fff; -fx-font-weight: bold;");

        Label descLabel = new Label(description);
        descLabel.setStyle("-fx-font-size: 12px; -fx-text-fill: #ddd;");

        VBox box = new VBox(5, new Label(emoji), titleLabel, valueLabel, descLabel);
        box.setStyle("-fx-background-color: " + colorHex + "; -fx-padding: 15px; -fx-background-radius: 10;");
        return box;
    }


    private VBox createChartsSection() {
        VBox chartsSection = new VBox(30);
        chartsSection.setAlignment(Pos.CENTER);

        Label sectionTitle = new Label("📈 Analytics & Insights");
        sectionTitle.setTextFill(Color.WHITE);
        sectionTitle.setFont(Font.font("Segoe UI", FontWeight.BOLD, 22));
        sectionTitle.setStyle("-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.5), 3, 0, 0, 1);");

        HBox chartsRow = new HBox(40);
        chartsRow.setAlignment(Pos.CENTER);

        VBox salesChartContainer = createChartContainer(createSalesTrendChart(LoginModelVendor.getUsername()),
                "Sales Trend Analysis");
        VBox pieChartContainer = createChartContainer(createOrderStatusPieChart(LoginModelVendor.getUsername()),
                "Order Status Distribution");

        chartsRow.getChildren().addAll(salesChartContainer, pieChartContainer);
        chartsSection.getChildren().addAll(sectionTitle, chartsRow);

        // Animate charts section
        createChartsAnimation(chartsSection);

        return chartsSection;
    }

    private VBox createChartContainer(Region chart, String title) {
        VBox container = new VBox(15);
        container.setAlignment(Pos.CENTER);
        container.setStyle("-fx-background-color: rgba(30, 30, 30, 0.95); " +
                "-fx-background-radius: 15; " +
                "-fx-border-radius: 15; " +
                "-fx-border-color: rgba(220, 20, 60, 0.3); " +
                "-fx-border-width: 1; " +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 12, 0, 0, 3);");
        container.setPadding(new Insets(25));

        Label chartTitle = new Label(title);
        chartTitle.setTextFill(Color.WHITE);
        chartTitle.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));

        container.getChildren().addAll(chartTitle, chart);
        return container;
    }

    private LineChart<Number, Number> createSalesTrendChart(String vendorName) {
        NumberAxis xAxis = new NumberAxis(1, 7, 1);
        xAxis.setLabel("Days");
        xAxis.setStyle("-fx-text-fill: white;");

        NumberAxis yAxis = new NumberAxis();
        yAxis.setLabel("Sales ($)");
        yAxis.setStyle("-fx-text-fill: white;");

        LineChart<Number, Number> lineChart = new LineChart<>(xAxis, yAxis);
        lineChart.setTitle("Last 7 Days Performance");
        lineChart.setLegendVisible(false);
        lineChart.setStyle("-fx-background-color: transparent; -fx-text-fill: white;");
        lineChart.setPrefWidth(500);
        lineChart.setPrefHeight(300);

        // Initial dummy series
        XYChart.Series<Number, Number> series = new XYChart.Series<>();
        lineChart.getData().add(series);

        Database.fetchSalesTrendData(vendorName, salesMap -> {
            Platform.runLater(() -> {
                series.getData().clear();
                for (int day = 1; day <= 7; day++) {
                    double value = salesMap.getOrDefault(day, 0.0);
                    series.getData().add(new XYChart.Data<>(day, value));
                }
            });
        });

        return lineChart;
    }


    public PieChart createOrderStatusPieChart(String vendorName) {
        PieChart pieChart = new PieChart();
        pieChart.setTitle("Order Status - Last 30 Days");
        pieChart.setLabelsVisible(true);
        pieChart.setLegendVisible(true);
        pieChart.setStyle("-fx-background-color: transparent; -fx-text-fill: white;");
        pieChart.setPrefSize(400, 300);

        // Add loading data initially
        pieChart.getData().add(new PieChart.Data("Loading...", 1));

        // Fetch data from Firebase and update chart
        Database.fetchOrderStatusData(vendorName, statusData -> {
            Platform.runLater(() -> {
                pieChart.getData().clear();

                if (statusData.isEmpty()) {
                    pieChart.getData().add(new PieChart.Data("No Data", 1));
                } else {
                    for (Map.Entry<String, Integer> entry : statusData.entrySet()) {
                        String status = entry.getKey();
                        Integer count = entry.getValue();
                        PieChart.Data data = new PieChart.Data(status, count);
                        pieChart.getData().add(data);
                    }

                    // Add tooltips AFTER nodes are added and rendered
                    for (PieChart.Data data : pieChart.getData()) {
                        Platform.runLater(() -> {
                            if (data.getNode() != null) {
                                Tooltip tooltip = new Tooltip(
                                        data.getName() + ": " + (int) data.getPieValue() + " orders");
                                Tooltip.install(data.getNode(), tooltip);
                            }
                        });
                    }
                }
            });
        });

        return pieChart;
    }

    // Alternative method if you want to update an existing chart
    private void updatePieChartWithFirebaseData(PieChart pieChart, String vendorName) {
        Database.fetchOrderStatusData(vendorName, statusData -> {
            Platform.runLater(() -> {
                pieChart.getData().clear();

                if (statusData.isEmpty()) {
                    pieChart.getData().add(new PieChart.Data("No Data", 1));
                } else {
                    for (Map.Entry<String, Integer> entry : statusData.entrySet()) {
                        String status = entry.getKey();
                        Integer count = entry.getValue();
                        pieChart.getData().add(new PieChart.Data(status, count));
                    }
                }
            });
        });
    }

    // Method to refresh chart data
    public void refreshChart(PieChart pieChart, String vendorName) {
        // Show loading state
        Platform.runLater(() -> {
            pieChart.getData().clear();
            pieChart.getData().add(new PieChart.Data("Refreshing...", 1));
        });

        updatePieChartWithFirebaseData(pieChart, vendorName);
    }

    private HBox createTablesSection() {
        HBox tablesSection = new HBox(40);
        tablesSection.setAlignment(Pos.CENTER);
        tablesSection.setPadding(new Insets(20, 0, 0, 0));

        VBox topSellingSection = createTopSellingSection();
        VBox recentOrdersSection = createRecentOrdersSection();

        tablesSection.getChildren().addAll(topSellingSection, recentOrdersSection);

        // Animate tables section
        createTablesAnimation(tablesSection);

        return tablesSection;
    }

    private VBox createTopSellingSection() {
        VBox section = new VBox(20);
        section.setPrefWidth(480);
        section.setStyle("-fx-background-color: rgba(30, 30, 30, 0.95); " +
                "-fx-background-radius: 15; " +
                "-fx-border-radius: 15; " +
                "-fx-border-color: rgba(220, 20, 60, 0.3); " +
                "-fx-border-width: 1; " +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 12, 0, 0, 3);");
        section.setPadding(new Insets(25));

        HBox titleRow = new HBox();
        titleRow.setAlignment(Pos.CENTER_LEFT);

        Label title = new Label("🏆 Top Selling Products");
        title.setTextFill(Color.WHITE);
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label viewAll = new Label("View All →");
        viewAll.setTextFill(Color.web("#DC143C"));
        viewAll.setFont(Font.font("Segoe UI", FontWeight.BOLD, 12));
        viewAll.setStyle("-fx-cursor: hand;");
        addViewAllAnimation(viewAll);

        titleRow.getChildren().addAll(title, spacer, viewAll);

        // Create GridPane for products table
        GridPane productsGrid = createProductsGrid();

        section.getChildren().addAll(titleRow, new Separator(), productsGrid);
        return section;
    }

    private GridPane createProductsGrid() {
        GridPane grid = new GridPane();
        grid.setHgap(20);
        grid.setVgap(18);
        grid.setPadding(new Insets(15, 0, 0, 0));

        ColumnConstraints col1 = new ColumnConstraints(220, 220, Double.MAX_VALUE);
        col1.setHgrow(Priority.ALWAYS);
        ColumnConstraints col2 = new ColumnConstraints(80);
        col2.setHalignment(HPos.CENTER);
        ColumnConstraints col3 = new ColumnConstraints(100);
        col3.setHalignment(HPos.RIGHT);
        grid.getColumnConstraints().addAll(col1, col2, col3);

        // Header row
        Label productHeader = new Label("Product");
        Label soldHeader = new Label("Sold");
        Label revenueHeader = new Label("Revenue");

        productHeader.setTextFill(Color.WHITE);
        soldHeader.setTextFill(Color.WHITE);
        revenueHeader.setTextFill(Color.WHITE);

        productHeader.setFont(Font.font("Segoe UI", FontWeight.BOLD, 15));
        soldHeader.setFont(Font.font("Segoe UI", FontWeight.BOLD, 15));
        revenueHeader.setFont(Font.font("Segoe UI", FontWeight.BOLD, 15));

        grid.add(productHeader, 0, 0);
        grid.add(soldHeader, 1, 0);
        grid.add(revenueHeader, 2, 0);

        // ✅ Load products
        String company = LoginSession.getLoggedInVendorCompanyName();
        List<Map<String, Object>> products = Database.getVendorProducts(company);
        List<Map<String, Object>> orders = Database.getOrdersByCompany(company);

        int rowIndex = 1;

        for (Map<String, Object> product : products) {
            String productName = (String) product.get("Name");

            int totalSold = 0;
            double totalRevenue = 0.0;

            for (Map<String, Object> order : orders) {
                List<Map<String, Object>> items = (List<Map<String, Object>>) order.get("items");
                if (items != null) {
                    for (Map<String, Object> item : items) {
                        String itemName = (String) item.get("name");
                        if (productName.equals(itemName)) {
                            int qty = ((Number) item.get("quantity")).intValue();
                            double price = ((Number) item.get("price")).doubleValue();
                            totalSold += qty;
                            totalRevenue += qty * price;
                        }
                    }
                }
            }

            // UI display
            Label nameLabel = new Label(productName);
            nameLabel.setTextFill(Color.WHITE);
            nameLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 14));
            nameLabel.setStyle(
                    "-fx-background-color: rgba(60,60,60,0.4); -fx-background-radius: 6; -fx-padding: 10 12;");

            Label soldLabel = new Label(String.valueOf(totalSold));
            soldLabel.setTextFill(Color.web("#CCCCCC"));
            soldLabel.setFont(Font.font("Segoe UI", FontWeight.NORMAL, 14));
            soldLabel.setStyle(
                    "-fx-background-color: rgba(60,60,60,0.4); -fx-background-radius: 6; -fx-padding: 10 12;");

            Label revenueLabel = new Label("₹" + String.format("%.2f", totalRevenue));
            revenueLabel.setTextFill(Color.web("#4CAF50"));
            revenueLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 14));
            revenueLabel.setStyle(
                    "-fx-background-color: rgba(60,60,60,0.4); -fx-background-radius: 6; -fx-padding: 10 12;");

            grid.add(nameLabel, 0, rowIndex);
            grid.add(soldLabel, 1, rowIndex);
            grid.add(revenueLabel, 2, rowIndex);

            rowIndex++;
        }

        return grid;
    }

    private VBox createRecentOrdersSection() {
        VBox section = new VBox(20);
        section.setPrefWidth(480);
        section.setStyle("-fx-background-color: rgba(30, 30, 30, 0.95); " +
                "-fx-background-radius: 15; " +
                "-fx-border-radius: 15; " +
                "-fx-border-color: rgba(220, 20, 60, 0.3); " +
                "-fx-border-width: 1; " +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 12, 0, 0, 3);");
        section.setPadding(new Insets(25));

        HBox titleRow = new HBox();
        titleRow.setAlignment(Pos.CENTER_LEFT);

        Label title = new Label("📋 Recent Orders");
        title.setTextFill(Color.WHITE);
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label viewAll = new Label("View All →");
        viewAll.setTextFill(Color.web("#DC143C"));
        viewAll.setFont(Font.font("Segoe UI", FontWeight.BOLD, 12));
        viewAll.setStyle("-fx-cursor: hand;");
        addViewAllAnimation(viewAll);

        titleRow.getChildren().addAll(title, spacer, viewAll);

        // Create GridPane for orders table
        VBox ordersBox = new VBox();
        ordersBox.setPadding(new Insets(10));

        Database.getVendorRecentOrders(LoginSession.getLoggedInVendorCompanyName(), orders -> {
            Platform.runLater(() -> {
                GridPane grid = createOrdersGrid(orders);
                ordersBox.getChildren().clear();
                ordersBox.getChildren().add(grid);
            });
        });

        section.getChildren().addAll(titleRow, new Separator(), ordersBox);
        return section;
    }

    // Animation Methods
    private void createWelcomeAnimation(Label welcome, Label subtitle) {
        TranslateTransition welcomeSlide = new TranslateTransition(Duration.millis(800), welcome);
        welcomeSlide.setFromY(-30);
        welcomeSlide.setToY(0);

        FadeTransition welcomeFade = new FadeTransition(Duration.millis(800),
                welcome);
        welcomeFade.setFromValue(0);
        welcomeFade.setToValue(1);

        TranslateTransition subtitleSlide = new TranslateTransition(Duration.millis(600), subtitle);
        subtitleSlide.setFromY(20);
        subtitleSlide.setToY(0);
        subtitleSlide.setDelay(Duration.millis(400));

        FadeTransition subtitleFade = new FadeTransition(Duration.millis(600),
                subtitle);
        subtitleFade.setFromValue(0);
        subtitleFade.setToValue(1);
        subtitleFade.setDelay(Duration.millis(400));

        ParallelTransition welcomeAnimation = new ParallelTransition(welcomeSlide,
                welcomeFade);
        ParallelTransition subtitleAnimation = new ParallelTransition(subtitleSlide,
                subtitleFade);

        SequentialTransition sequence = new SequentialTransition(welcomeAnimation,
                subtitleAnimation);
        sequence.play();
    }

    private GridPane createOrdersGrid(List<Map<String, Object>> orders) {
        GridPane grid = new GridPane();
        grid.setHgap(15);
        grid.setVgap(18);
        grid.setPadding(new Insets(15, 0, 0, 0));

        ColumnConstraints col1 = new ColumnConstraints(90, 90, Double.MAX_VALUE);
        ColumnConstraints col2 = new ColumnConstraints(100, 100, Double.MAX_VALUE);
        ColumnConstraints col3 = new ColumnConstraints(90, 90, Double.MAX_VALUE);
        ColumnConstraints col4 = new ColumnConstraints(100, 100, Double.MAX_VALUE);
        grid.getColumnConstraints().addAll(col1, col2, col3, col4);

        // Headers
        String[] headers = { "Order ID", "Customer", "Amount", "Status" };
        for (int i = 0; i < headers.length; i++) {
            Label header = new Label(headers[i]);
            header.setTextFill(Color.WHITE);
            header.setFont(Font.font("Segoe UI", FontWeight.BOLD, 15));
            header.setStyle(
                    "-fx-background-color: rgba(220, 20, 60, 0.1); -fx-background-radius: 6; -fx-padding: 8 12;");
            grid.add(header, i, 0);
        }

        // Data Rows
        for (int i = 0; i < orders.size(); i++) {
            Map<String, Object> order = orders.get(i);

            String orderId = String.valueOf(order.get("orderId"));
            String customer = String.valueOf(order.get("customerName")); // or "customerName"
            String amount = "₹" + String.valueOf(order.get("total"));
            String status = String.valueOf(order.get("status"));

            String bg = (i % 2 == 0) ? "rgba(50,50,50,0.4)" : "rgba(60,60,60,0.4)";

            // Order ID
            Label orderIdLabel = new Label(orderId);
            orderIdLabel.setTextFill(Color.CRIMSON);
            orderIdLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 13));
            orderIdLabel.setStyle("-fx-background-color: " + bg + "; -fx-background-radius: 6; -fx-padding: 10 12;");
            grid.add(orderIdLabel, 0, i + 1);

            // Customer
            Label customerLabel = new Label(customer);
            customerLabel.setTextFill(Color.WHITE);
            customerLabel.setFont(Font.font("Segoe UI", FontWeight.NORMAL, 13));
            customerLabel.setStyle("-fx-background-color: " + bg + "; -fx-background-radius: 6; -fx-padding: 10 12;");
            grid.add(customerLabel, 1, i + 1);

            // Amount
            Label amountLabel = new Label(amount);
            amountLabel.setTextFill(Color.web("#4CAF50"));
            amountLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 13));
            amountLabel.setStyle("-fx-background-color: " + bg + "; -fx-background-radius: 6; -fx-padding: 10 12;");
            grid.add(amountLabel, 2, i + 1);

            // Status
            VBox statusContainer = new VBox();
            statusContainer.setAlignment(Pos.CENTER);
            statusContainer.setStyle("-fx-background-color: " + bg + "; -fx-background-radius: 6; -fx-padding: 10 12;");
            Label statusBadge = new Label(status);
            statusBadge.setFont(Font.font("Segoe UI", FontWeight.BOLD, 11));
            statusBadge.setPadding(new Insets(4, 8, 4, 8));
            statusBadge.setTextFill(Color.WHITE);

            switch (status.toLowerCase()) {
                case "completed" -> statusBadge.setStyle(
                        "-fx-background-color: rgba(76,175,80,0.8); -fx-border-color: #4CAF50; -fx-border-width: 1; -fx-background-radius: 12;");
                case "pending" -> statusBadge.setStyle(
                        "-fx-background-color: rgba(255,193,7,0.8); -fx-border-color: #FFC107; -fx-border-width: 1; -fx-background-radius: 12;");
                case "cancelled" -> statusBadge.setStyle(
                        "-fx-background-color: rgba(244,67,54,0.8); -fx-border-color: #F44336; -fx-border-width: 1; -fx-background-radius: 12;");
            }

            statusContainer.getChildren().add(statusBadge);
            grid.add(statusContainer, 3, i + 1);
        }

        return grid;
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

    private void createStatsAnimation(HBox statsRow) {
        for (int i = 0; i < statsRow.getChildren().size(); i++) {
            VBox statCard = (VBox) statsRow.getChildren().get(i);

            TranslateTransition slide = new TranslateTransition(Duration.millis(600), statCard);
            slide.setFromY(30);
            slide.setToY(0);
            slide.setDelay(Duration.millis(800 + (i * 150)));

            FadeTransition fade = new FadeTransition(Duration.millis(600), statCard);
            fade.setFromValue(0);
            fade.setToValue(1);
            fade.setDelay(Duration.millis(800 + (i * 150)));

            ScaleTransition scale = new ScaleTransition(Duration.millis(600), statCard);
            scale.setFromX(0.8);
            scale.setFromY(0.8);
            scale.setToX(1.0);
            scale.setToY(1.0);
            scale.setDelay(Duration.millis(800 + (i * 150)));

            ParallelTransition animation = new ParallelTransition(slide, fade, scale);
            animation.play();
        }
    }

    private void createChartsAnimation(VBox chartsSection) {
        TranslateTransition slide = new TranslateTransition(Duration.millis(800), chartsSection);
        slide.setFromY(40);
        slide.setToY(0);
        slide.setDelay(Duration.millis(1200));

        FadeTransition fade = new FadeTransition(Duration.millis(800), chartsSection);
        fade.setFromValue(0);
        fade.setToValue(1);
        fade.setDelay(Duration.millis(1200));

        ParallelTransition animation = new ParallelTransition(slide, fade);
        animation.play();
    }

    private void createTablesAnimation(HBox tablesSection) {
        TranslateTransition slide = new TranslateTransition(Duration.millis(800), tablesSection);
        slide.setFromY(40);
        slide.setToY(0);
        slide.setDelay(Duration.millis(1600));

        FadeTransition fade = new FadeTransition(Duration.millis(800), tablesSection);
        fade.setFromValue(0);
        fade.setToValue(1);
        fade.setDelay(Duration.millis(1600));

        ParallelTransition animation = new ParallelTransition(slide, fade);
        animation.play();
    }

    private void addLogoAnimation(ImageView logo) {
        // Remove the rotation animation - keep only hover effects
        logo.setOnMouseEntered(e -> {
            ScaleTransition scale = new ScaleTransition(Duration.millis(200), logo);
            scale.setToX(1.1);
            scale.setToY(1.1);
            scale.play();
        });

        logo.setOnMouseExited(e -> {
            ScaleTransition scale = new ScaleTransition(Duration.millis(200), logo);
            scale.setToX(1.0);
            scale.setToY(1.0);
            scale.play();
        });
    }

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

    private void addButtonAnimation(Button button) {
        button.setOnMouseEntered(e -> {
            ScaleTransition scale = new ScaleTransition(Duration.millis(150), button);
            scale.setToX(1.05);
            scale.setToY(1.05);
            scale.play();

            DropShadow glow = new DropShadow();
            glow.setColor(Color.web("#DC143C"));
            glow.setRadius(10);
            button.setEffect(glow);
        });

        button.setOnMouseExited(e -> {
            ScaleTransition scale = new ScaleTransition(Duration.millis(150), button);
            scale.setToX(1.0);
            scale.setToY(1.0);
            scale.play();

            button.setEffect(null);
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

    private void addStatCardAnimation(VBox card) {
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

    private void addViewAllAnimation(Label viewAll) {
        viewAll.setOnMouseEntered(e -> {
            viewAll.setTextFill(Color.WHITE);

            ScaleTransition scale = new ScaleTransition(Duration.millis(150), viewAll);
            scale.setToX(1.1);
            scale.setToY(1.1);
            scale.play();
        });

        viewAll.setOnMouseExited(e -> {
            viewAll.setTextFill(Color.web("#DC143C"));

            ScaleTransition scale = new ScaleTransition(Duration.millis(150), viewAll);
            scale.setToX(1.0);
            scale.setToY(1.0);
            scale.play();
        });
    }

    private void addGridRowAnimation(Region... cells) {
        for (Region cell : cells) {
            cell.setOnMouseEntered(e -> {
                for (Region c : cells) {
                    c.setStyle(c.getStyle() +
                            "-fx-border-color: rgba(220, 20, 60, 0.5); " +
                            "-fx-border-width: 1; " +
                            "-fx-effect: dropshadow(gaussian, rgba(220,20,60,0.3), 6, 0, 0, 1);");

                    ScaleTransition scale = new ScaleTransition(Duration.millis(150), c);
                    scale.setToX(1.01);
                    scale.setToY(1.01);
                    scale.play();
                }
            });

            cell.setOnMouseExited(e -> {
                for (Region c : cells) {
                    c.setStyle(c.getStyle()
                            .replace("-fx-border-color: rgba(220, 20, 60, 0.5); ", "")
                            .replace("-fx-border-width: 1; ", "")
                            .replace("-fx-effect: dropshadow(gaussian, rgba(220,20,60,0.3), 6, 0, 0, 1);", ""));

                    ScaleTransition scale = new ScaleTransition(Duration.millis(150), c);
                    scale.setToX(1.0);
                    scale.setToY(1.0);
                    scale.play();
                }
            });
        }
    }

    private void createNavTransition(Runnable action) {
        Timeline transition = new Timeline(
                new KeyFrame(Duration.millis(200), e -> action.run()));
        transition.play();
    }

    // Navigation methods remain the same
    void initializeproduct() {
        ProductManagement pm = new ProductManagement();
        pm.setPmStage(vdStage);
        pmScene = new Scene(pm.createProductmanagementPage(), 1500, 800);
        pm.setPmScene(pmScene);
    }

    void initializeorders() {
        OrderManagement om = new OrderManagement();
        om.setOmStage(vdStage);
        omScene = new Scene(om.createOrderManagementPage(), 1500, 800);
        om.setOmScene(omScene);
    }

    void initializeInventory() {
        InventoryDashboard id = new InventoryDashboard();
        id.setIdStage(vdStage);
        idScene = new Scene(id.createInventoryPage(), 1500, 800);
        id.setIdScene(idScene);
    }

    void initializePaymentHistory() {
        PaymentHistoryDashboard ph = new PaymentHistoryDashboard();
        ph.setPhStage(vdStage);
        phScene = new Scene(ph.createPaymentHistoryPage(), 1500, 800);
        ph.setPhScene(phScene);
    }

    void initializeStoreProfile() {
        StoreProfileUI sp = new StoreProfileUI();
        sp.setSpStage(vdStage);
        spScene = new Scene(sp.createStoreProfileUI(this::backbtn), 1500, 800);
        sp.setSpScene(spScene);
    }

    void initializeAddProduct() {
        AddProductPage ad = new AddProductPage();
        ad.setApStage(vdStage);
        adScene = new Scene(ad.createAddProductPage(this::backbtn), 1500, 800);
        ad.setApScene(adScene);
    }

    void backbtn() {
        vdStage.setScene(vdScene);
    }
}

// package com.hardify.View.Vendor;

// import javafx.geometry.Insets;
// import javafx.geometry.Pos;
// import javafx.scene.Scene;
// import javafx.scene.chart.PieChart;
// import javafx.scene.chart.XYChart;
// import javafx.scene.chart.LineChart;
// import javafx.scene.chart.NumberAxis;
// import javafx.scene.control.Button;
// import javafx.scene.control.Label;
// import javafx.scene.control.ScrollPane;
// import javafx.scene.image.Image;
// import javafx.scene.image.ImageView;
// import javafx.scene.layout.*;
// import javafx.scene.paint.Color;
// import javafx.scene.shape.Circle;
// import javafx.scene.text.Font;
// import javafx.stage.Stage;

// public class VendorDashboard{
// Scene vdScene,pmScene,omScene,idScene,phScene, spScene,adScene;
// Stage vdStage;

// public Scene getVdScene() {
// return vdScene;
// }

// public void setVdScene(Scene vdScene) {
// this.vdScene = vdScene;
// }

// public Stage getVdStage() {
// return vdStage;
// }

// public void setVdStage(Stage vdStage) {
// this.vdStage = vdStage;
// }

// public BorderPane createVendorPage() {
// BorderPane root = new BorderPane();
// root.setStyle("-fx-background-color: #0d0d0d;");

// // Top Navigation Bar
// HBox topNav = createTopNavigation();
// root.setTop(topNav);

// // Welcome Label
// Label lb = new Label("Welcome back!");
// lb.setStyle("-fx-font-size: 25; -fx-font-family: 'Arial'; -fx-font-weight:
// bold; -fx-text-fill: WHITE;");
// HBox hb = new HBox(lb);
// hb.setPadding(new Insets(20, 0, 0, 20));

// // Stats and Charts Rows
// VBox cardsRow = createStatsCards();
// HBox chartsRow1 = createChartsRow();
// chartsRow1.setAlignment(Pos.CENTER);
// HBox chartsRow2 = createChartsRow();
// chartsRow2.setAlignment(Pos.CENTER);
// HBox report = createTableLayout();
// report.setAlignment(Pos.CENTER);

// // Combine all center content vertically
// VBox centerContent = new VBox(20, hb, cardsRow, chartsRow1, chartsRow2,
// report);
// centerContent.setPadding(new Insets(20));
// centerContent.setAlignment(Pos.CENTER);

// // Make center content scrollable
// ScrollPane scrollPane = new ScrollPane(centerContent);
// scrollPane.setFitToWidth(true);
// scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER); // ❌ no
// horizontal scroll
// scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED); // ✅ vertical
// scroll when needed
// scrollPane.setStyle("-fx-background: #0d0d0d;");

// root.setCenter(scrollPane);
// return root;
// }

// private HBox createTopNavigation() {
// Region spacer = new Region();
// HBox.setHgrow(spacer, Priority.ALWAYS);

// ImageView logo = new ImageView(new Image("Assets\\Images\\Logo.jpg"));
// logo.setFitWidth(40);
// logo.setFitHeight(40);

// Label dashboard = new Label("Dashboard");
// dashboard.setTextFill(Color.WHITE);
// dashboard.setFont(Font.font(14));
// dashboard.setStyle("-fx-font-weight : bold;");

// Label products = new Label("Products");
// products.setTextFill(Color.WHITE);
// products.setFont(Font.font(14));
// products.setStyle("-fx-font-weight : bold;");
// products.setOnMouseClicked(e->{
// initializeproduct();
// vdStage.setScene(pmScene);

// });

// Label orders = new Label("Orders");
// orders.setTextFill(Color.WHITE);
// orders.setFont(Font.font(14));
// orders.setStyle("-fx-font-weight : bold;");
// orders.setOnMouseClicked(e->{
// initializeorders();
// vdStage.setScene(omScene);
// });

// Label inventory = new Label("Inventory");
// inventory.setTextFill(Color.WHITE);
// inventory.setFont(Font.font(14));
// inventory.setStyle("-fx-font-weight : bold;");
// inventory.setOnMouseClicked(e->{
// initializeInventory();
// vdStage.setScene(idScene);
// });

// Label payments = new Label("Payments");
// payments.setTextFill(Color.WHITE);
// payments.setFont(Font.font(14));
// payments.setStyle("-fx-font-weight : bold;");
// payments.setOnMouseClicked(e->{
// initializePaymentHistory();
// vdStage.setScene(phScene);
// });

// /* TextField searchBox = new TextField();
// searchBox.setPromptText("Search...");
// searchBox.setPrefWidth(200);

// Button searchBtn = new Button("search");
// searchBtn.setStyle("-fx-background-color: #ff3c1f; -fx-text-fill: white;
// -fx-font-size : 12"); */

// Button addProduct = new Button("Add Product");
// addProduct.setStyle("-fx-background-color: #ff3c1f; -fx-text-fill: white;
// -fx-font-size : 12");
// addProduct.setOnAction(e -> {
// initializeAddProduct();
// vdStage.setScene(adScene);
// });

// ImageView profileIcon = new ImageView(new
// Image("Assets\\Images\\profile.jpg"));
// profileIcon.setFitWidth(32);
// profileIcon.setFitHeight(32);
// profileIcon.setStyle("-fx-background-radius: 50%;");
// profileIcon.setOnMouseClicked(e->{
// initializeStoreProfile();
// vdStage.setScene(spScene);
// });

// Circle clip = new Circle(16, 16, 16);
// profileIcon.setClip(clip);

// HBox nav = new HBox(20, logo, dashboard, products, orders, inventory,
// payments,
// spacer, addProduct, profileIcon);
// nav.setPadding(new Insets(20));
// nav.setStyle("-fx-background-color: #1a1a1a;");
// nav.setAlignment(Pos.CENTER_LEFT);

// return nav;
// }

// private VBox createStatsCards() {
// VBox wrapper = new VBox(10);
// wrapper.setPadding(new Insets(10));

// HBox row = new HBox(20,
// createStatCard("Today's Sales", "$1,234.56", "+5.2% from yesterday",
// "#ff3c1f"),
// createStatCard("Total Orders", "156", "+8 orders today", "#4CAF50"),
// createStatCard("New Customers", "12", "Same as yesterday", "#b0bec5"),
// createStatCard("Completed Deliveries", "148", "95% success rate",
// "#4CAF50"));
// wrapper.getChildren().add(row);
// row.setAlignment(Pos.CENTER);
// return wrapper;
// }

// private VBox createStatCard(String title, String value, String subtitle,
// String accentColor) {
// Label titleLabel = new Label(title);
// titleLabel.setTextFill(Color.GRAY);
// Label valueLabel = new Label(value);
// valueLabel.setTextFill(Color.WHITE);
// valueLabel.setFont(Font.font(24));
// Label subLabel = new Label(subtitle);
// subLabel.setTextFill(Color.web(accentColor));

// VBox card = new VBox(5, titleLabel, valueLabel, subLabel);
// card.setPadding(new Insets(20));
// card.setStyle("-fx-background-color: #474747ff; -fx-border-radius: 10;
// -fx-border-color : lightblue;");
// card.setMinWidth(220);
// return card;
// }

// private HBox createChartsRow() {
// HBox charts = new HBox(30);
// charts.setPadding(new Insets(30));

// LineChart<Number, Number> salesChart = createSalesTrendChart();
// PieChart orderPie = createOrderStatusPieChart();

// charts.getChildren().addAll(salesChart, orderPie);
// return charts;
// }

// private LineChart<Number, Number> createSalesTrendChart() {
// NumberAxis xAxis = new NumberAxis(1, 7, 1);
// xAxis.setLabel("Days");

// NumberAxis yAxis = new NumberAxis(0, 8000, 2000);
// yAxis.setLabel("Sales");

// LineChart<Number, Number> lineChart = new LineChart<>(xAxis, yAxis);
// lineChart.setTitle("Sales Trend (Last 7 Days)");
// lineChart.setLegendVisible(false);
// lineChart.setStyle("-fx-background-color: #1e1e1e;");
// lineChart.setPrefWidth(600);
// lineChart.setPrefHeight(300);

// XYChart.Series<Number, Number> series = new XYChart.Series<>();
// series.getData().add(new XYChart.Data<>(1, 4000));
// series.getData().add(new XYChart.Data<>(2, 3000));
// series.getData().add(new XYChart.Data<>(3, 5000));
// series.getData().add(new XYChart.Data<>(4, 4500));
// series.getData().add(new XYChart.Data<>(5, 6000));
// series.getData().add(new XYChart.Data<>(6, 7500));
// series.getData().add(new XYChart.Data<>(7, 5500));

// lineChart.getData().add(series);
// return lineChart;
// }

// private PieChart createOrderStatusPieChart() {
// PieChart pieChart = new PieChart();
// pieChart.setTitle("Order Status (Last 30 Days)");
// pieChart.getData().add(new PieChart.Data("Completed", 400));
// pieChart.getData().add(new PieChart.Data("Pending", 150));
// pieChart.getData().add(new PieChart.Data("Cancelled", 50));
// pieChart.setLabelsVisible(true);
// pieChart.setLegendVisible(true);
// pieChart.setStyle("-fx-background-color: #1e1e1e;");
// pieChart.setPrefSize(400, 300);
// return pieChart;
// }

// private HBox createTableLayout() {
// // ----- Top Selling Products -----
// VBox topSelling = new VBox(10);
// topSelling.setPadding(new Insets(15));
// topSelling.setStyle("-fx-background-color: #1e1e1e; -fx-background-radius:
// 10;");
// topSelling.setPrefWidth(450);

// HBox topTitleRow = new HBox();
// Label topTitle = new Label("Top Selling Products");
// Label viewAll = new Label("View All Products");
// topTitle.setStyle("-fx-text-fill: white; -fx-font-size: 16px;
// -fx-font-weight: bold;");
// viewAll.setStyle("-fx-text-fill: #ff3c1f; -fx-font-size: 12px;");
// Region spacer1 = new Region();
// HBox.setHgrow(spacer1, Priority.ALWAYS);
// topTitleRow.getChildren().addAll(topTitle, spacer1, viewAll);

// GridPane topTable = new GridPane();
// topTable.setVgap(15);
// topTable.setHgap(100);
// topTable.add(new Label("Product"), 0, 0);
// topTable.add(new Label("Sold"), 1, 0);
// topTable.add(new Label("Revenue"), 2, 0);

// String[][] products = {
// {"Organic Apples (1kg)", "120", "$360.00"},
// {"Sourdough Bread", "95", "$475.00"},
// {"Coffee Beans (250g)", "80", "$640.00"},
// {"Ceramic Mug", "70", "$560.00"},
// {"Honey (500g)", "65", "$325.00"},
// {"Chili Sauce (200ml)", "60", "$240.00"},
// };

// for (int i = 0; i < products.length; i++) {
// for (int j = 0; j < products[i].length; j++) {
// Label lbl = new Label(products[i][j]);
// lbl.setTextFill(Color.LIGHTGRAY);
// if (j == 2) lbl.setStyle("-fx-font-weight: bold;");
// topTable.add(lbl, j, i + 1);
// }
// }

// topSelling.getChildren().addAll(topTitleRow, topTable);

// // ----- Recent Orders -----
// VBox recentOrders = new VBox(10);
// recentOrders.setPadding(new Insets(15));
// recentOrders.setStyle("-fx-background-color: #1e1e1e; -fx-background-radius:
// 10;");
// recentOrders.setPrefWidth(450);

// HBox orderTitleRow = new HBox();
// Label recentTitle = new Label("Recent Orders");
// Label viewOrders = new Label("View All Orders");
// recentTitle.setStyle("-fx-text-fill: white; -fx-font-size: 16px;
// -fx-font-weight: bold;");
// viewOrders.setStyle("-fx-text-fill: #ff3c1f; -fx-font-size: 12px;");
// Region spacer2 = new Region();
// HBox.setHgrow(spacer2, Priority.ALWAYS);
// orderTitleRow.getChildren().addAll(recentTitle, spacer2, viewOrders);

// GridPane orderTable = new GridPane();
// orderTable.setVgap(15);
// orderTable.setHgap(60);
// orderTable.add(new Label("Order ID"), 0, 0);
// orderTable.add(new Label("Customer"), 1, 0);
// orderTable.add(new Label("Amount"), 2, 0);
// orderTable.add(new Label("Status"), 3, 0);

// String[][] orders = {
// {"ORD001", "Alice", "$45.99", "Completed"},
// {"ORD002", "Bob", "$89.50", "Pending"},
// {"ORD003", "Charlie", "$12.75", "Completed"},
// {"ORD004", "Diana", "$67.20", "Cancelled"},
// {"ORD005", "Eve", "$33.10", "Completed"},
// {"ORD006", "Frank", "$102.00", "Pending"}
// };

// for (int i = 0; i < orders.length; i++) {
// for (int j = 0; j < orders[i].length; j++) {
// Label lbl = new Label(orders[i][j]);
// lbl.setTextFill(Color.LIGHTGRAY);

// if (j == 0) lbl.setStyle("-fx-font-weight: bold;");
// if (j == 2) lbl.setStyle("-fx-font-weight: bold;");
// if (j == 3) {
// switch (orders[i][j]) {
// case "Completed" -> lbl.setTextFill(Color.LIMEGREEN);
// case "Pending" -> lbl.setTextFill(Color.GOLD);
// case "Cancelled" -> lbl.setTextFill(Color.RED);
// }
// }

// orderTable.add(lbl, j, i + 1);
// }
// }

// recentOrders.getChildren().addAll(orderTitleRow, orderTable);

// return new HBox(30, topSelling, recentOrders);
// }

// void initializeproduct(){
// ProductManagement pm = new ProductManagement();
// pm.setPmStage(vdStage);
// pmScene = new Scene(pm.createProductmanagementPage(),1000,800);
// pm.setPmScene(pmScene);
// }

// void initializeorders(){
// OrderManagement om = new OrderManagement();
// om.setOmStage(vdStage);
// omScene = new Scene(om.createOrderManagementPage(),1000,800);
// om.setOmScene(omScene);
// }

// void initializeInventory(){
// InventoryDashboard id = new InventoryDashboard();
// id.setIdStage(vdStage);
// idScene = new Scene(id.createInventoryPage(),1000,800);
// id.setIdScene(idScene);

// }

// void initializePaymentHistory(){
// PaymentHistoryDashboard ph = new PaymentHistoryDashboard();
// ph.setPhStage(vdStage);
// phScene = new Scene(ph.createPaymentHistoryPage(),1000,800);
// ph.setPhScene(phScene);

// }

// void initializeStoreProfile(){
// StoreProfileUI sp = new StoreProfileUI();
// sp.setSpStage(vdStage);
// spScene = new Scene(sp.createStoreProfileUI(this::backbtn),1000,800);
// sp.setSpScene(spScene);

// }
// void initializeAddProduct(){
// AddProductPage ad = new AddProductPage();
// ad.setApStage(vdStage);
// adScene = new Scene(ad.createAddProductPage(this::backbtn),1000,800);
// ad.setApScene(adScene);
// }

// void backbtn(){
// vdStage.setScene(vdScene);
// }
// }
