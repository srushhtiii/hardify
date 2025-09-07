package com.hardify.View.Vendor;

import java.util.List;
import java.util.Map;

import com.hardify.Model.LoginSession;
import com.hardify.controller.Database;

import javafx.animation.*;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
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

public class InventoryDashboard {
    Scene idScene, vdScene, pmScene, omScene, phScene, spScene;
    Stage idStage, vdStage;

    public Scene getIdScene() {
        return idScene;
    }

    public void setIdScene(Scene idScene) {
        this.idScene = idScene;
    }

    public Stage getIdStage() {
        return idStage;
    }

    public void setIdStage(Stage idStage) {
        this.idStage = idStage;
    }

    public BorderPane createInventoryPage() {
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

        // Top Navigation Bar
        HBox nav = createTopNavigation();
        root.setTop(nav);

        // Main Content
        VBox mainContent = new VBox(30);
        mainContent.setPadding(new Insets(40));
        mainContent.setStyle("-fx-background-color: transparent;");

        // Title section
        VBox titleSection = createTitleSection();

        // Stats row
        HBox statsRow = createStatsRow();

        // MODIFIED: Inventory grid with proper spacing
        VBox inventorySection = createInventoryGridSection();

        // Bottom grids
        HBox bottomGrids = createBottomGrids();

        mainContent.getChildren().addAll(titleSection, statsRow, inventorySection, bottomGrids);

        ScrollPane scrollPane = new ScrollPane(mainContent);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background: transparent; -fx-background-color: transparent;");
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);

        root.setCenter(scrollPane);
        return root;
    }

    // MODIFIED: New method for proper grid layout
    private VBox createInventoryGridSection() {
        VBox section = new VBox(25);

        Label sectionTitle = new Label("📊 Product Inventory Overview");
        sectionTitle.setTextFill(Color.WHITE);
        sectionTitle.setFont(Font.font("Segoe UI", FontWeight.BOLD, 22));
        sectionTitle.setStyle("-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.5), 3, 0, 0, 1);");

        // Container for the grid
        VBox inventoryContainer = new VBox(20);
        inventoryContainer.setStyle("-fx-background-color: rgba(30, 30, 30, 0.95); " +
                "-fx-background-radius: 15; " +
                "-fx-border-radius: 15; " +
                "-fx-border-color: rgba(220, 20, 60, 0.3); " +
                "-fx-border-width: 1; " +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 12, 0, 0, 3);");
        inventoryContainer.setPadding(new Insets(30));

        // Create the actual grid
        GridPane inventoryGrid = createProperInventoryGrid();

        inventoryContainer.getChildren().add(inventoryGrid);
        section.getChildren().addAll(sectionTitle, inventoryContainer);

        return section;
    }

    // NEW: Proper GridPane implementation with spacing
    private GridPane createProperInventoryGrid() {
        GridPane grid = new GridPane();

        // IMPORTANT: Set proper spacing between grid cells
        grid.setHgap(20); // Horizontal gap between columns
        grid.setVgap(15); // Vertical gap between rows
        grid.setPadding(new Insets(10));

        // Set column constraints for proper width distribution
        ColumnConstraints col1 = new ColumnConstraints();
        col1.setPercentWidth(35); // Product Name - 35%
        col1.setHalignment(HPos.LEFT);

        ColumnConstraints col2 = new ColumnConstraints();
        col2.setPercentWidth(20); // Category - 20%
        col2.setHalignment(HPos.LEFT);

        ColumnConstraints col3 = new ColumnConstraints();
        col3.setPercentWidth(15); // Price - 15%
        col3.setHalignment(HPos.LEFT);

        ColumnConstraints col4 = new ColumnConstraints();
        col4.setPercentWidth(15); // Stock - 15%
        col4.setHalignment(HPos.CENTER);

        ColumnConstraints col5 = new ColumnConstraints();
        col5.setPercentWidth(15); // Status - 15%
        col5.setHalignment(HPos.CENTER);

        grid.getColumnConstraints().addAll(col1, col2, col3, col4, col5);

        // Create header row with enhanced styling
        createGridHeader(grid);

        // Add separator after header
        Separator headerSeparator = new Separator();
        headerSeparator.setStyle("-fx-background-color: rgba(220, 20, 60, 0.4); -fx-pref-height: 2;");
        grid.add(headerSeparator, 0, 1, 5, 1); // Span across all columns
        GridPane.setMargin(headerSeparator, new Insets(10, 0, 10, 0));

        // // Product data
        // String[][] products = {
        // { "Artisan Sourdough Bread", "Bakery", "$5.75", "0", "Out of Stock" },
        // { "Bamboo Cutting Board", "Kitchenware", "$29.00", "0", "Out of Stock" },
        // { "Eco-Friendly Cleaning Spray", "Home Goods", "$7.99", "12", "Low Stock" },
        // { "Handcrafted Ceramic Mug", "Kitchenware", "$18.50", "5", "Low Stock" },
        // { "Local Honey 500g", "Groceries", "$9.25", "80", "In Stock" }
        // };

        // // Add product rows with proper spacing and styling
        // for (int i = 0; i < products.length; i++) {
        // createGridProductRow(grid, products[i], i + 2); // +2 because of header and
        // separator
        // }
        try {
            String vendorName = LoginSession.getLoggedInVendorCompanyName();
            List<Map<String, Object>> products = Database.getVendorInventory(vendorName);

            System.out.println("Vendor name from session: " + vendorName);

            for (int i = 0; i < products.size(); i++) {
                Map<String, Object> product = products.get(i);
                String name = product.getOrDefault("Name", "Unnamed").toString();
                String category = product.getOrDefault("Category", "N/A").toString();
                String price = product.getOrDefault("Price", "0.0").toString();
                String stockStr = product.getOrDefault("Quantity", "0").toString();
                int stock = Integer.parseInt(stockStr);

                String status;
                if (stock == 0)
                    status = "Out of Stock";
                else if (stock < 10)
                    status = "Low Stock";
                else
                    status = "In Stock";

                String[] productRow = { name, category, "₹" + price, stockStr, status };
                createGridProductRow(grid, productRow, i + 2);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return grid;
    }

    // NEW: Create grid header with proper styling
    private void createGridHeader(GridPane grid) {
        String[] headers = { "Product Name", "Category", "Price", "Stock", "Status" };

        for (int i = 0; i < headers.length; i++) {
            Label headerLabel = new Label(headers[i]);
            headerLabel.setTextFill(Color.WHITE);
            headerLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 15));
            headerLabel.setPadding(new Insets(15, 10, 15, 10));
            headerLabel.setStyle("-fx-background-color: rgba(220, 20, 60, 0.1); " +
                    "-fx-background-radius: 8; " +
                    "-fx-border-radius: 8;");

            grid.add(headerLabel, i, 0);
            GridPane.setMargin(headerLabel, new Insets(5));
        }
    }

    // NEW: Create individual product row in grid
    private void createGridProductRow(GridPane grid, String[] productData, int rowIndex) {
        for (int col = 0; col < productData.length; col++) {
            VBox cellContainer = new VBox();
            cellContainer.setAlignment(Pos.CENTER_LEFT);
            cellContainer.setPadding(new Insets(15, 10, 15, 10));

            // Alternating row background colors
            String backgroundColor = (rowIndex % 2 == 0) ? "rgba(50, 50, 50, 0.4)" : "rgba(60, 60, 60, 0.4)";

            cellContainer.setStyle("-fx-background-color: " + backgroundColor + "; " +
                    "-fx-background-radius: 10; " +
                    "-fx-border-radius: 10;");

            if (col == 4) { // Status column - special handling
                Label statusBadge = createStatusBadge(productData[col]);
                cellContainer.getChildren().add(statusBadge);
                cellContainer.setAlignment(Pos.CENTER);
            } else {
                Label label = new Label(productData[col]);

                // Style different columns differently
                switch (col) {
                    case 0: // Product Name
                        label.setTextFill(Color.WHITE);
                        label.setFont(Font.font("Segoe UI", FontWeight.BOLD, 15));
                        break;
                    case 1: // Category
                        label.setTextFill(Color.web("#CCCCCC"));
                        label.setFont(Font.font("Segoe UI", FontWeight.NORMAL, 13));
                        break;
                    case 2: // Price
                        label.setTextFill(Color.web("#4CAF50"));
                        label.setFont(Font.font("Segoe UI", FontWeight.BOLD, 14));
                        break;
                    case 3: // Stock
                        label.setTextFill(Color.WHITE);
                        label.setFont(Font.font("Segoe UI", FontWeight.BOLD, 14));
                        cellContainer.setAlignment(Pos.CENTER);
                        break;
                }

                cellContainer.getChildren().add(label);
            }

            // Add hover animation
            addCellHoverAnimation(cellContainer);

            grid.add(cellContainer, col, rowIndex);
            GridPane.setMargin(cellContainer, new Insets(5)); // Extra margin for spacing
        }
    }

    // NEW: Create styled status badge
    private Label createStatusBadge(String status) {
        Label statusBadge = new Label(status);
        statusBadge.setPadding(new Insets(8, 15, 8, 15));
        statusBadge.setFont(Font.font("Segoe UI", FontWeight.BOLD, 12));
        statusBadge.setStyle("-fx-background-radius: 15; -fx-border-radius: 15;");

        switch (status) {
            case "Out of Stock":
                statusBadge.setTextFill(Color.WHITE);
                statusBadge.setStyle(statusBadge.getStyle() +
                        "-fx-background-color: rgba(244, 67, 54, 0.8); " +
                        "-fx-border-color: #F44336; -fx-border-width: 1;");
                break;
            case "Low Stock":
                statusBadge.setTextFill(Color.WHITE);
                statusBadge.setStyle(statusBadge.getStyle() +
                        "-fx-background-color: rgba(255, 152, 0, 0.8); " +
                        "-fx-border-color: #FF9800; -fx-border-width: 1;");
                break;
            case "In Stock":
                statusBadge.setTextFill(Color.WHITE);
                statusBadge.setStyle(statusBadge.getStyle() +
                        "-fx-background-color: rgba(76, 175, 80, 0.8); " +
                        "-fx-border-color: #4CAF50; -fx-border-width: 1;");
                break;
        }

        return statusBadge;
    }

    // NEW: Cell hover animation
    private void addCellHoverAnimation(VBox cell) {
        cell.setOnMouseEntered(e -> {
            ScaleTransition scale = new ScaleTransition(Duration.millis(150), cell);
            scale.setToX(1.02);
            scale.setToY(1.02);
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

    // Keep all your existing methods below (createTitleSection,
    // createTopNavigation, etc.)
    private VBox createTitleSection() {
        VBox titleSection = new VBox(10);
        titleSection.setAlignment(Pos.CENTER_LEFT);

        Label title = new Label("Inventory Management");
        title.setTextFill(Color.WHITE);
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 32));
        title.setStyle("-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.5), 3, 0, 0, 1);");

        Label subtitle = new Label("Monitor and manage your product inventory in real-time");
        subtitle.setTextFill(Color.web("#CCCCCC"));
        subtitle.setFont(Font.font("Segoe UI", FontWeight.NORMAL, 16));
        subtitle.setStyle("-fx-font-style: italic;");

        titleSection.getChildren().addAll(title, subtitle);
        return titleSection;
    }

    private HBox createTopNavigation() {
        HBox nav = new HBox(30);
        nav.setPadding(new Insets(20));
        nav.setAlignment(Pos.CENTER_LEFT);
        nav.setStyle("-fx-background-color: rgba(26, 26, 26, 0.95); " +
                "-fx-background-radius: 0 0 15 15; " +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 8, 0, 0, 2);");

        ImageView logo = new ImageView(new Image("Assets\\Images\\Logo.jpg"));
        logo.setFitWidth(45);
        logo.setFitHeight(45);
        logo.setStyle("-fx-background-radius: 50%;");

        Label dashboard = createNavLabel("Dashboard", false);
        dashboard.setOnMouseClicked(e -> {
            initializeDashboard();
            idStage.setScene(vdScene);
        });

        Label products = createNavLabel("Products", false);
        products.setOnMouseClicked(e -> {
            initializeProductsPage();
            idStage.setScene(pmScene);
        });

        Label orders = createNavLabel("Orders", false);
        orders.setOnMouseClicked(e -> {
            initializeOrdersPage();
            idStage.setScene(omScene);
        });

        Label inventory = createNavLabel("Inventory", true);

        Label payments = createNavLabel("Payments", false);
        payments.setOnMouseClicked(e -> {
            initializePaymentHistory();
            idStage.setScene(phScene);
        });

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        ImageView profileIcon = new ImageView(new Image("Assets\\Images\\profile.jpg"));
        profileIcon.setFitWidth(40);
        profileIcon.setFitHeight(40);
        profileIcon.setClip(new Circle(20, 20, 20));
        profileIcon.setStyle("-fx-effect: dropshadow(gaussian, rgba(220,20,60,0.4), 5, 0, 0, 0);");

        profileIcon.setOnMouseClicked(e -> {
            initializeStoreProfile();
            idStage.setScene(spScene);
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
        }

        return label;
    }

    // private HBox createStatsRow() {
    // HBox statsRow = new HBox(25);
    // statsRow.setAlignment(Pos.CENTER);

    // VBox totalItems = createStatBox("Total Items", "12", "#4CAF50", "📦");
    // VBox inStock = createStatBox("Items in Stock", "5", "#2196F3", "✅");
    // VBox lowStock = createStatBox("Low Stock Alerts", "5", "#FF9800", "⚠");
    // VBox outOfStock = createStatBox("Out of Stock", "2", "#F44336", "❌");

    // statsRow.getChildren().addAll(totalItems, inStock, lowStock, outOfStock);
    // return statsRow;
    // }

    private HBox createStatsRow() {
        HBox statsRow = new HBox(25);
        statsRow.setAlignment(Pos.CENTER);

        try {
            String companyName = LoginSession.getLoggedInVendorCompanyName();
            Map<String, Integer> summary = Database.getInventorySummary(companyName);

            VBox totalItems = createStatBox("Total Items", String.valueOf(summary.get("total")), "#4CAF50", "📦");
            VBox inStock = createStatBox("Items in Stock", String.valueOf(summary.get("inStock")), "#2196F3", "✅");
            VBox lowStock = createStatBox("Low Stock Alerts", String.valueOf(summary.get("lowStock")), "#FF9800", "⚠");
            VBox outOfStock = createStatBox("Out of Stock", String.valueOf(summary.get("outOfStock")), "#F44336", "❌");

            statsRow.getChildren().addAll(totalItems, inStock, lowStock, outOfStock);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return statsRow;
    }

    private VBox createStatBox(String title, String count, String accentColor, String icon) {
        VBox box = new VBox(15);
        box.setPadding(new Insets(25));
        box.setAlignment(Pos.CENTER_LEFT);
        box.setPrefWidth(240);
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

        Region accentLine = new Region();
        accentLine.setPrefHeight(3);
        accentLine.setStyle("-fx-background-color: " + accentColor + "; -fx-background-radius: 2;");

        box.getChildren().addAll(headerBox, countLabel, accentLine);
        return box;
    }

    private HBox createBottomGrids() {
        HBox bottomGrids = new HBox(30);
        bottomGrids.setAlignment(Pos.CENTER);
        bottomGrids.setPadding(new Insets(20, 0, 0, 0));

        VBox lowStockGrid = createLowStockGrid();
        VBox recentActivityGrid = createRecentActivityGrid();

        bottomGrids.getChildren().addAll(lowStockGrid, recentActivityGrid);
        return bottomGrids;
    }

    // private VBox createLowStockGrid() {
    // VBox box = new VBox(15);
    // box.setPrefWidth(480);
    // box.setStyle("-fx-background-color: rgba(30, 30, 30, 0.95); " +
    // "-fx-background-radius: 12; " +
    // "-fx-border-radius: 12; " +
    // "-fx-border-color: rgba(220, 20, 60, 0.3); " +
    // "-fx-border-width: 1; " +
    // "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 10, 0, 0, 2);");
    // box.setPadding(new Insets(25));

    // Label title = new Label("⚠ Low Stock Alerts");
    // title.setTextFill(Color.WHITE);
    // title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));

    // VBox itemsContainer = new VBox(12);
    // itemsContainer.getChildren().addAll(
    // createLowStockItem("Handcrafted Ceramic Mug", "Only 5 left", "#FF9800"),
    // createLowStockItem("Eco-Friendly Cleaning Spray", "Only 12 left", "#FF9800"),
    // createLowStockItem("Handmade Soap Bar (Lavender)", "Only 3 left",
    // "#F44336"));

    // box.getChildren().addAll(title, new Separator(), itemsContainer);
    // return box;
    // }

    private VBox createLowStockGrid() {
        VBox box = new VBox(15);
        box.setPrefWidth(480);
        box.setStyle("-fx-background-color: rgba(30, 30, 30, 0.95); " +
                "-fx-background-radius: 12; " +
                "-fx-border-radius: 12; " +
                "-fx-border-color: rgba(220, 20, 60, 0.3); " +
                "-fx-border-width: 1; " +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 10, 0, 0, 2);");
        box.setPadding(new Insets(25));

        Label title = new Label("⚠ Low Stock Alerts");
        title.setTextFill(Color.WHITE);
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));

        VBox itemsContainer = new VBox(12);

        try {
            String vendorName = LoginSession.getLoggedInVendorCompanyName();
            List<Map<String, Object>> products = Database.getVendorInventory(vendorName);

            boolean hasLowStock = false;
            for (Map<String, Object> product : products) {
                String name = product.getOrDefault("Name", "Unnamed").toString();
                String stockStr = product.getOrDefault("Quantity", "0").toString();

                int stock = Integer.parseInt(stockStr);

                if (stock < 10) {
                    String message = "Only " + stock + " left";
                    String color = (stock == 0) ? "#F44336" : "#FF9800";
                    itemsContainer.getChildren().add(createLowStockItem(name, message, color));
                    hasLowStock = true;
                }
            }

            if (!hasLowStock) {
                Label noAlerts = new Label("✅ All items sufficiently stocked");
                noAlerts.setTextFill(Color.LIGHTGREEN);
                noAlerts.setFont(Font.font("Segoe UI", FontWeight.NORMAL, 13));
                itemsContainer.getChildren().add(noAlerts);
            }

        } catch (Exception e) {
            e.printStackTrace();
            Label errorLabel = new Label("⚠ Failed to load alerts");
            errorLabel.setTextFill(Color.RED);
            itemsContainer.getChildren().add(errorLabel);
        }

        box.getChildren().addAll(title, new Separator(), itemsContainer);
        return box;
    }

    private HBox createLowStockItem(String name, String stock, String color) {
        HBox item = new HBox(15);
        item.setAlignment(Pos.CENTER_LEFT);
        item.setPadding(new Insets(10));
        item.setStyle("-fx-background-color: rgba(60, 60, 60, 0.5); " +
                "-fx-background-radius: 6; " +
                "-fx-border-radius: 6;");

        Label nameLabel = new Label(name);
        nameLabel.setTextFill(Color.WHITE);
        nameLabel.setFont(Font.font("Segoe UI", 13));

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label stockLabel = new Label(stock);
        stockLabel.setTextFill(Color.web(color));
        stockLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 12));

        item.getChildren().addAll(nameLabel, spacer, stockLabel);
        return item;
    }

    //
    private VBox createRecentActivityGrid() {
        VBox box = new VBox(15);
        box.setPrefWidth(480);
        box.setStyle("-fx-background-color: rgba(30, 30, 30, 0.95); " +
                "-fx-background-radius: 12; " +
                "-fx-border-radius: 12; " +
                "-fx-border-color: rgba(220, 20, 60, 0.3); " +
                "-fx-border-width: 1; " +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 10, 0, 0, 2);");
        box.setPadding(new Insets(25));

        Label title = new Label("📈 Recent Inventory Activity");
        title.setTextFill(Color.WHITE);
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));

        VBox activitiesContainer = new VBox(12);

        try {
            String vendorName = LoginSession.getLoggedInVendorCompanyName();
            List<Map<String, Object>> logs = Database.getRecentInventoryLogs(vendorName); // You'll define this

            if (logs.isEmpty()) {
                Label noActivity = new Label("No recent activities found.");
                noActivity.setTextFill(Color.GRAY);
                noActivity.setFont(Font.font("Segoe UI", 12));
                activitiesContainer.getChildren().add(noActivity);
            } else {
                for (Map<String, Object> log : logs) {
                    String message = log.getOrDefault("message", "No message").toString();
                    String time = log.getOrDefault("timestamp", "Unknown time").toString();
                    String icon = log.getOrDefault("icon", "📦").toString();

                    activitiesContainer.getChildren().add(createActivity(message, time, icon));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
            Label errorLabel = new Label("⚠ Failed to load activities");
            errorLabel.setTextFill(Color.RED);
            activitiesContainer.getChildren().add(errorLabel);
        }

        box.getChildren().addAll(title, new Separator(), activitiesContainer);
        return box;
    }

    private VBox createActivity(String text, String time, String icon) {
        VBox activity = new VBox(5);
        activity.setPadding(new Insets(10));
        activity.setStyle("-fx-background-color: rgba(60, 60, 60, 0.5); " +
                "-fx-background-radius: 6; " +
                "-fx-border-radius: 6;");

        HBox actionBox = new HBox(10);
        actionBox.setAlignment(Pos.CENTER_LEFT);

        Label iconLabel = new Label(icon);
        iconLabel.setFont(Font.font(16));

        Label action = new Label(text);
        action.setTextFill(Color.WHITE);
        action.setFont(Font.font("Segoe UI", 13));

        actionBox.getChildren().addAll(iconLabel, action);

        Label timeLabel = new Label(time);
        timeLabel.setTextFill(Color.web("#999999"));
        timeLabel.setFont(Font.font("Segoe UI", 11));

        activity.getChildren().addAll(actionBox, timeLabel);
        return activity;
    }

    // Navigation methods
    void initializeDashboard() {
        VendorDashboard vd = new VendorDashboard();
        vd.setVdStage(idStage);
        vdScene = new Scene(vd.createVendorPage(), 1500, 800);
        vd.setVdScene(vdScene);
    }

    void initializeProductsPage() {
        ProductManagement pm = new ProductManagement();
        pm.setPmStage(idStage);
        pmScene = new Scene(pm.createProductmanagementPage(), 1500, 800);
        pm.setPmScene(pmScene);
    }

    void initializeOrdersPage() {
        OrderManagement om = new OrderManagement();
        om.setOmStage(idStage);
        omScene = new Scene(om.createOrderManagementPage(), 1500, 800);
        om.setOmScene(omScene);
    }

    void initializePaymentHistory() {
        PaymentHistoryDashboard ph = new PaymentHistoryDashboard();
        ph.setPhStage(idStage);
        phScene = new Scene(ph.createPaymentHistoryPage(), 1500, 800);
        ph.setPhScene(phScene);
    }

    void initializeStoreProfile() {
        StoreProfileUI sp = new StoreProfileUI();
        sp.setSpStage(idStage);
        spScene = new Scene(sp.createStoreProfileUI(this::backbtn), 1500, 800);
        sp.setSpScene(spScene);
    }

    void backbtn() {
        idStage.setScene(idScene);
    }
}

// package com.hardify.View.Vendor;

// import javafx.animation.*;
// import javafx.geometry.*;
// import javafx.scene.Scene;
// import javafx.scene.control.*;
// import javafx.scene.effect.DropShadow;
// import javafx.scene.effect.GaussianBlur;
// import javafx.scene.image.Image;
// import javafx.scene.image.ImageView;
// import javafx.scene.layout.*;
// import javafx.scene.paint.*;
// import javafx.scene.shape.Circle;
// import javafx.scene.text.Font;
// import javafx.scene.text.FontWeight;
// import javafx.stage.Stage;
// import javafx.util.Duration;

// public class InventoryDashboard {
// Scene idScene, vdScene, pmScene, omScene, phScene, spScene;
// Stage idStage, vdStage;

// public Scene getIdScene() {
// return idScene;
// }

// public void setIdScene(Scene idScene) {
// this.idScene = idScene;
// }

// public Stage getIdStage() {
// return idStage;
// }

// public void setIdStage(Stage idStage) {
// this.idStage = idStage;
// }

// public BorderPane createInventoryPage() {
// BorderPane root = new BorderPane();

// // Professional gradient background
// Background gradientBackground = new Background(new BackgroundFill(
// new LinearGradient(
// 0, 0, 1, 1, true, CycleMethod.NO_CYCLE,
// new Stop(0, Color.web("#000000")),
// new Stop(0.3, Color.web("#1a0000")),
// new Stop(0.7, Color.web("#0d0d0d")),
// new Stop(1, Color.web("#000000"))
// ),
// CornerRadii.EMPTY,
// Insets.EMPTY
// ));
// root.setBackground(gradientBackground);

// // Top Navigation Bar with animations
// HBox nav = createTopNavigation();
// root.setTop(nav);

// // Main Content with professional styling
// VBox mainContent = new VBox(30);
// mainContent.setPadding(new Insets(40));
// mainContent.setStyle("-fx-background-color: transparent;");

// // Animated title section
// VBox titleSection = createTitleSection();

// // Stats row with enhanced styling
// HBox statsRow = createStatsRow();

// // Main inventory grid with professional design
// VBox inventorySection = createInventorySection();

// // Bottom grids with enhanced layout
// HBox bottomGrids = createBottomGrids();

// mainContent.getChildren().addAll(titleSection, statsRow, inventorySection,
// bottomGrids);

// // Animate main content entrance
// createMainContentAnimation(mainContent);

// ScrollPane scrollPane = new ScrollPane(mainContent);
// scrollPane.setFitToWidth(true);
// scrollPane.setStyle("-fx-background: transparent; -fx-background-color:
// transparent;");
// scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
// scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);

// root.setCenter(scrollPane);
// return root;
// }

// private VBox createTitleSection() {
// VBox titleSection = new VBox(10);
// titleSection.setAlignment(Pos.CENTER_LEFT);

// Label title = new Label("Inventory Management");
// title.setTextFill(Color.WHITE);
// title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 32));
// title.setStyle("-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.5), 3, 0, 0,
// 1);");

// Label subtitle = new Label("Monitor and manage your product inventory in
// real-time");
// subtitle.setTextFill(Color.web("#CCCCCC"));
// subtitle.setFont(Font.font("Segoe UI", FontWeight.NORMAL, 16));
// subtitle.setStyle("-fx-font-style: italic;");

// titleSection.getChildren().addAll(title, subtitle);

// // Animate title entrance
// createTitleAnimation(title, subtitle);

// return titleSection;
// }

// private HBox createTopNavigation() {
// HBox nav = new HBox(30);
// nav.setPadding(new Insets(20));
// nav.setAlignment(Pos.CENTER_LEFT);
// nav.setStyle("-fx-background-color: rgba(26, 26, 26, 0.95); " +
// "-fx-background-radius: 0 0 15 15; " +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 8, 0, 0, 2);");

// // Logo with hover animation
// ImageView logo = new ImageView(new Image("Assets\\Images\\Logo.jpg"));
// logo.setFitWidth(45);
// logo.setFitHeight(45);
// logo.setStyle("-fx-background-radius: 50%;");
// addLogoAnimation(logo);

// // Navigation labels with enhanced styling
// Label dashboard = createNavLabel("Dashboard", false);
// dashboard.setOnMouseClicked(e -> {
// createNavTransition(() -> {
// initializeDashboard();
// idStage.setScene(vdScene);
// });
// });

// Label products = createNavLabel("Products", false);
// products.setOnMouseClicked(e -> {
// createNavTransition(() -> {
// initializeProductsPage();
// idStage.setScene(pmScene);
// });
// });

// Label orders = createNavLabel("Orders", false);
// orders.setOnMouseClicked(e -> {
// createNavTransition(() -> {
// initializeOrdersPage();
// idStage.setScene(omScene);
// });
// });

// Label inventory = createNavLabel("Inventory", true); // Current page

// Label payments = createNavLabel("Payments", false);
// payments.setOnMouseClicked(e -> {
// createNavTransition(() -> {
// initializePaymentHistory();
// idStage.setScene(phScene);
// });
// });

// Region spacer = new Region();
// HBox.setHgrow(spacer, Priority.ALWAYS);

// // Profile icon with enhanced styling
// ImageView profileIcon = new ImageView(new
// Image("Assets\\Images\\profile.jpg"));
// profileIcon.setFitWidth(40);
// profileIcon.setFitHeight(40);
// profileIcon.setClip(new Circle(20, 20, 20));
// profileIcon.setStyle("-fx-effect: dropshadow(gaussian, rgba(220,20,60,0.4),
// 5, 0, 0, 0);");
// addProfileAnimation(profileIcon);

// profileIcon.setOnMouseClicked(e -> {
// createNavTransition(() -> {
// initializeStoreProfile();
// idStage.setScene(spScene);
// });
// });

// nav.getChildren().addAll(logo, dashboard, products, orders, inventory,
// payments, spacer, profileIcon);
// return nav;
// }

// private Label createNavLabel(String text, boolean isActive) {
// Label label = new Label(text);
// label.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
// label.setPadding(new Insets(10, 15, 10, 15));
// label.setStyle("-fx-background-radius: 8; -fx-cursor: hand;");

// if (isActive) {
// label.setTextFill(Color.WHITE);
// label.setStyle(label.getStyle() +
// "-fx-background-color: linear-gradient(to bottom, #DC143C, #B22222); " +
// "-fx-effect: dropshadow(gaussian, rgba(220,20,60,0.4), 5, 0, 0, 2);");
// } else {
// label.setTextFill(Color.web("#CCCCCC"));
// addNavLabelAnimation(label);
// }

// return label;
// }

// private HBox createStatsRow() {
// HBox statsRow = new HBox(25);
// statsRow.setAlignment(Pos.CENTER);

// VBox totalItems = createStatBox("Total Items", "12", "#4CAF50", "📦");
// VBox inStock = createStatBox("Items in Stock", "5", "#2196F3", "✅");
// VBox lowStock = createStatBox("Low Stock Alerts", "5", "#FF9800", "⚠");
// VBox outOfStock = createStatBox("Out of Stock", "2", "#F44336", "❌");

// statsRow.getChildren().addAll(totalItems, inStock, lowStock, outOfStock);

// // Animate stats boxes
// createStatsAnimation(statsRow);

// return statsRow;
// }

// private VBox createStatBox(String title, String count, String accentColor,
// String icon) {
// VBox box = new VBox(15);
// box.setPadding(new Insets(25));
// box.setAlignment(Pos.CENTER_LEFT);
// box.setPrefWidth(240);
// box.setStyle("-fx-background-color: rgba(40, 40, 40, 0.95); " +
// "-fx-background-radius: 12; " +
// "-fx-border-radius: 12; " +
// "-fx-border-color: rgba(220, 20, 60, 0.3); " +
// "-fx-border-width: 1; " +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 10, 0, 0, 2);");

// HBox headerBox = new HBox(10);
// headerBox.setAlignment(Pos.CENTER_LEFT);

// Label iconLabel = new Label(icon);
// iconLabel.setFont(Font.font(20));

// Label titleLabel = new Label(title);
// titleLabel.setTextFill(Color.web("#CCCCCC"));
// titleLabel.setFont(Font.font("Segoe UI", FontWeight.NORMAL, 14));

// headerBox.getChildren().addAll(iconLabel, titleLabel);

// Label countLabel = new Label(count);
// countLabel.setTextFill(Color.WHITE);
// countLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 28));

// // Add accent line
// Region accentLine = new Region();
// accentLine.setPrefHeight(3);
// accentLine.setStyle("-fx-background-color: " + accentColor + ";
// -fx-background-radius: 2;");

// box.getChildren().addAll(headerBox, countLabel, accentLine);

// // Add hover animation
// addStatBoxAnimation(box);

// return box;
// }

// private VBox createInventorySection() {
// VBox section = new VBox(25);

// Label sectionTitle = new Label("📊 Product Inventory Overview");
// sectionTitle.setTextFill(Color.WHITE);
// sectionTitle.setFont(Font.font("Segoe UI", FontWeight.BOLD, 22));
// sectionTitle.setStyle("-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.5), 3,
// 0, 0, 1);");

// VBox inventoryContainer = new VBox(20);
// inventoryContainer.setStyle("-fx-background-color: rgba(30, 30, 30, 0.95); "
// +
// "-fx-background-radius: 15; " +
// "-fx-border-radius: 15; " +
// "-fx-border-color: rgba(220, 20, 60, 0.3); " +
// "-fx-border-width: 1; " +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 12, 0, 0, 3);");
// inventoryContainer.setPadding(new Insets(30));

// // Table header with enhanced styling
// HBox header = createInventoryHeader();

// // Add separator after header
// Separator headerSeparator = new Separator();
// headerSeparator.setStyle("-fx-background-color: rgba(220, 20, 60, 0.4);
// -fx-pref-height: 2;");

// // Product rows with enhanced spacing
// VBox productRows = new VBox(18); // Increased spacing between rows
// String[][] products = {
// {"Artisan Sourdough Bread", "Bakery", "$5.75", "0", "Out of Stock"},
// {"Bamboo Cutting Board", "Kitchenware", "$29.00", "0", "Out of Stock"},
// {"Eco-Friendly Cleaning Spray", "Home Goods", "$7.99", "12", "Low Stock"},
// {"Handcrafted Ceramic Mug", "Kitchenware", "$18.50", "5", "Low Stock"},
// {"Local Honey 500g", "Groceries", "$9.25", "80", "In Stock"}
// };

// for (int i = 0; i < products.length; i++) {
// HBox row = createProductRow(products[i], i);
// productRows.getChildren().add(row);

// // Add subtle separator between rows (except for the last row)
// if (i < products.length - 1) {
// Separator rowSeparator = new Separator();
// rowSeparator.setStyle("-fx-background-color: rgba(100, 100, 100, 0.2); " +
// "-fx-pref-height: 1; " +
// "-fx-padding: 8 0 8 0;");
// productRows.getChildren().add(rowSeparator);
// }
// }

// inventoryContainer.getChildren().addAll(header, headerSeparator,
// productRows);
// section.getChildren().addAll(sectionTitle, inventoryContainer);

// return section;
// }

// private HBox createInventoryHeader() {
// HBox header = new HBox();
// header.setAlignment(Pos.CENTER_LEFT);
// header.setPadding(new Insets(15, 0, 15, 0));
// header.setStyle("-fx-background-color: rgba(220, 20, 60, 0.1); " +
// "-fx-background-radius: 8; " +
// "-fx-border-radius: 8;");

// String[] headers = {"Product Name", "Category", "Price", "Stock", "Status"};
// double[] widths = {0.35, 0.2, 0.15, 0.15, 0.15};

// for (int i = 0; i < headers.length; i++) {
// Label headerLabel = new Label(headers[i]);
// headerLabel.setTextFill(Color.WHITE);
// headerLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 15));
// headerLabel.setPrefWidth(280 * widths[i]); // Increased width for better
// spacing
// headerLabel.setPadding(new Insets(0, 15, 0, 15));
// header.getChildren().add(headerLabel);
// }

// return header;
// }

// private HBox createProductRow(String[] productData, int index) {
// HBox row = new HBox();
// row.setAlignment(Pos.CENTER_LEFT);
// row.setPadding(new Insets(20, 0, 20, 0)); // Increased vertical padding

// // Alternating row colors for better readability
// String backgroundColor = (index % 2 == 0) ?
// "rgba(50, 50, 50, 0.4)" : "rgba(60, 60, 60, 0.4)";

// row.setStyle("-fx-background-color: " + backgroundColor + "; " +
// "-fx-background-radius: 10; " +
// "-fx-border-radius: 10;");

// double[] widths = {0.35, 0.2, 0.15, 0.15, 0.15};

// for (int i = 0; i < productData.length; i++) {
// VBox cellContainer = new VBox();
// cellContainer.setAlignment(Pos.CENTER_LEFT);
// cellContainer.setPrefWidth(280 * widths[i]);
// cellContainer.setPadding(new Insets(0, 15, 0, 15));

// Label label = new Label(productData[i]);
// label.setFont(Font.font("Segoe UI", FontWeight.NORMAL, 14));

// // Enhanced styling for different columns
// if (i == 0) { // Product Name - make it prominent
// label.setTextFill(Color.WHITE);
// label.setFont(Font.font("Segoe UI", FontWeight.BOLD, 15));
// } else if (i == 1) { // Category
// label.setTextFill(Color.web("#CCCCCC"));
// label.setFont(Font.font("Segoe UI", FontWeight.NORMAL, 13));
// } else if (i == 2) { // Price
// label.setTextFill(Color.web("#4CAF50"));
// label.setFont(Font.font("Segoe UI", FontWeight.BOLD, 14));
// } else if (i == 3) { // Stock
// label.setTextFill(Color.WHITE);
// label.setFont(Font.font("Segoe UI", FontWeight.BOLD, 14));
// } else if (i == 4) { // Status column with enhanced styling
// String status = productData[i];
// Label statusBadge = new Label(status);
// statusBadge.setPadding(new Insets(6, 12, 6, 12));
// statusBadge.setFont(Font.font("Segoe UI", FontWeight.BOLD, 12));
// statusBadge.setStyle("-fx-background-radius: 15; -fx-border-radius: 15;");

// if (status.equals("Out of Stock")) {
// statusBadge.setTextFill(Color.WHITE);
// statusBadge.setStyle(statusBadge.getStyle() +
// "-fx-background-color: rgba(244, 67, 54, 0.8); " +
// "-fx-border-color: #F44336; -fx-border-width: 1;");
// } else if (status.equals("Low Stock")) {
// statusBadge.setTextFill(Color.WHITE);
// statusBadge.setStyle(statusBadge.getStyle() +
// "-fx-background-color: rgba(255, 152, 0, 0.8); " +
// "-fx-border-color: #FF9800; -fx-border-width: 1;");
// } else {
// statusBadge.setTextFill(Color.WHITE);
// statusBadge.setStyle(statusBadge.getStyle() +
// "-fx-background-color: rgba(76, 175, 80, 0.8); " +
// "-fx-border-color: #4CAF50; -fx-border-width: 1;");
// }

// cellContainer.getChildren().add(statusBadge);
// }

// if (i != 4) { // Don't add regular label for status column
// cellContainer.getChildren().add(label);
// }

// row.getChildren().add(cellContainer);
// }

// // Add enhanced hover animation
// addRowHoverAnimation(row);

// return row;
// }

// private HBox createBottomGrids() {
// HBox bottomGrids = new HBox(30);
// bottomGrids.setAlignment(Pos.CENTER);
// bottomGrids.setPadding(new Insets(20, 0, 0, 0));

// VBox lowStockGrid = createLowStockGrid();
// VBox recentActivityGrid = createRecentActivityGrid();

// bottomGrids.getChildren().addAll(lowStockGrid, recentActivityGrid);

// // Animate bottom grids
// createBottomGridsAnimation(bottomGrids);

// return bottomGrids;
// }

// private VBox createLowStockGrid() {
// VBox box = new VBox(15);
// box.setPrefWidth(480);
// box.setStyle("-fx-background-color: rgba(30, 30, 30, 0.95); " +
// "-fx-background-radius: 12; " +
// "-fx-border-radius: 12; " +
// "-fx-border-color: rgba(220, 20, 60, 0.3); " +
// "-fx-border-width: 1; " +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 10, 0, 0, 2);");
// box.setPadding(new Insets(25));

// Label title = new Label("⚠ Low Stock Alerts");
// title.setTextFill(Color.WHITE);
// title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));

// VBox itemsContainer = new VBox(12);
// itemsContainer.getChildren().addAll(
// createLowStockItem("Handcrafted Ceramic Mug", "Only 5 left", "#FF9800"),
// createLowStockItem("Eco-Friendly Cleaning Spray", "Only 12 left", "#FF9800"),
// createLowStockItem("Handmade Soap Bar (Lavender)", "Only 3 left", "#F44336")
// );

// box.getChildren().addAll(title, new Separator(), itemsContainer);
// return box;
// }

// private HBox createLowStockItem(String name, String stock, String color) {
// HBox item = new HBox(15);
// item.setAlignment(Pos.CENTER_LEFT);
// item.setPadding(new Insets(10));
// item.setStyle("-fx-background-color: rgba(60, 60, 60, 0.5); " +
// "-fx-background-radius: 6; " +
// "-fx-border-radius: 6;");

// Label nameLabel = new Label(name);
// nameLabel.setTextFill(Color.WHITE);
// nameLabel.setFont(Font.font("Segoe UI", 13));

// Region spacer = new Region();
// HBox.setHgrow(spacer, Priority.ALWAYS);

// Label stockLabel = new Label(stock);
// stockLabel.setTextFill(Color.web(color));
// stockLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 12));

// item.getChildren().addAll(nameLabel, spacer, stockLabel);

// // Add hover animation
// addItemHoverAnimation(item);

// return item;
// }

// private VBox createRecentActivityGrid() {
// VBox box = new VBox(15);
// box.setPrefWidth(480);
// box.setStyle("-fx-background-color: rgba(30, 30, 30, 0.95); " +
// "-fx-background-radius: 12; " +
// "-fx-border-radius: 12; " +
// "-fx-border-color: rgba(220, 20, 60, 0.3); " +
// "-fx-border-width: 1; " +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 10, 0, 0, 2);");
// box.setPadding(new Insets(25));

// Label title = new Label("📈 Recent Inventory Activity");
// title.setTextFill(Color.WHITE);
// title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));

// VBox activitiesContainer = new VBox(12);
// activitiesContainer.getChildren().addAll(
// createActivity("Updated stock for Organic Coffee Beans", "2 hours ago",
// "🔄"),
// createActivity("Disabled Artisan Sourdough Bread", "3 hours ago", "🚫"),
// createActivity("Restocked Eco-Friendly Spray", "2 days ago", "📦"),
// createActivity("Price adjustment for Ceramic Mug", "1 day ago", "💰")
// );

// box.getChildren().addAll(title, new Separator(), activitiesContainer);
// return box;
// }

// private VBox createActivity(String text, String time, String icon) {
// VBox activity = new VBox(5);
// activity.setPadding(new Insets(10));
// activity.setStyle("-fx-background-color: rgba(60, 60, 60, 0.5); " +
// "-fx-background-radius: 6; " +
// "-fx-border-radius: 6;");

// HBox actionBox = new HBox(10);
// actionBox.setAlignment(Pos.CENTER_LEFT);

// Label iconLabel = new Label(icon);
// iconLabel.setFont(Font.font(16));

// Label action = new Label(text);
// action.setTextFill(Color.WHITE);
// action.setFont(Font.font("Segoe UI", 13));

// actionBox.getChildren().addAll(iconLabel, action);

// Label timeLabel = new Label(time);
// timeLabel.setTextFill(Color.web("#999999"));
// timeLabel.setFont(Font.font("Segoe UI", 11));

// activity.getChildren().addAll(actionBox, timeLabel);

// // Add hover animation
// addItemHoverAnimation(activity);

// return activity;
// }

// // Animation Methods
// private void createTitleAnimation(Label title, Label subtitle) {
// TranslateTransition titleSlide = new
// TranslateTransition(Duration.millis(800), title);
// titleSlide.setFromY(-30);
// titleSlide.setToY(0);

// FadeTransition titleFade = new FadeTransition(Duration.millis(800), title);
// titleFade.setFromValue(0);
// titleFade.setToValue(1);

// TranslateTransition subtitleSlide = new
// TranslateTransition(Duration.millis(600), subtitle);
// subtitleSlide.setFromY(20);
// subtitleSlide.setToY(0);
// subtitleSlide.setDelay(Duration.millis(400));

// FadeTransition subtitleFade = new FadeTransition(Duration.millis(600),
// subtitle);
// subtitleFade.setFromValue(0);
// subtitleFade.setToValue(1);
// subtitleFade.setDelay(Duration.millis(400));

// ParallelTransition titleAnimation = new ParallelTransition(titleSlide,
// titleFade);
// ParallelTransition subtitleAnimation = new ParallelTransition(subtitleSlide,
// subtitleFade);

// SequentialTransition sequence = new SequentialTransition(titleAnimation,
// subtitleAnimation);
// sequence.play();
// }

// private void createMainContentAnimation(VBox mainContent) {
// TranslateTransition slide = new TranslateTransition(Duration.millis(1000),
// mainContent);
// slide.setFromY(50);
// slide.setToY(0);
// slide.setDelay(Duration.millis(200));

// FadeTransition fade = new FadeTransition(Duration.millis(1000), mainContent);
// fade.setFromValue(0);
// fade.setToValue(1);
// fade.setDelay(Duration.millis(200));

// ParallelTransition entrance = new ParallelTransition(slide, fade);
// entrance.play();
// }

// private void createStatsAnimation(HBox statsRow) {
// for (int i = 0; i < statsRow.getChildren().size(); i++) {
// VBox statBox = (VBox) statsRow.getChildren().get(i);

// TranslateTransition slide = new TranslateTransition(Duration.millis(600),
// statBox);
// slide.setFromY(30);
// slide.setToY(0);
// slide.setDelay(Duration.millis(800 + (i * 150)));

// FadeTransition fade = new FadeTransition(Duration.millis(600), statBox);
// fade.setFromValue(0);
// fade.setToValue(1);
// fade.setDelay(Duration.millis(800 + (i * 150)));

// ScaleTransition scale = new ScaleTransition(Duration.millis(600), statBox);
// scale.setFromX(0.8);
// scale.setFromY(0.8);
// scale.setToX(1.0);
// scale.setToY(1.0);
// scale.setDelay(Duration.millis(800 + (i * 150)));

// ParallelTransition animation = new ParallelTransition(slide, fade, scale);
// animation.play();
// }
// }

// private void createBottomGridsAnimation(HBox bottomGrids) {
// TranslateTransition slide = new TranslateTransition(Duration.millis(800),
// bottomGrids);
// slide.setFromY(40);
// slide.setToY(0);
// slide.setDelay(Duration.millis(1500));

// FadeTransition fade = new FadeTransition(Duration.millis(800), bottomGrids);
// fade.setFromValue(0);
// fade.setToValue(1);
// fade.setDelay(Duration.millis(1500));

// ParallelTransition animation = new ParallelTransition(slide, fade);
// animation.play();
// }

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

// private void addNavLabelAnimation(Label label) {
// label.setOnMouseEntered(e -> {
// label.setTextFill(Color.WHITE);
// label.setStyle(label.getStyle() + "-fx-background-color: rgba(220, 20, 60,
// 0.2);");

// ScaleTransition scale = new ScaleTransition(Duration.millis(150), label);
// scale.setToX(1.05);
// scale.setToY(1.05);
// scale.play();
// });

// label.setOnMouseExited(e -> {
// label.setTextFill(Color.web("#CCCCCC"));
// label.setStyle(label.getStyle().replace("-fx-background-color: rgba(220, 20,
// 60, 0.2);", ""));

// ScaleTransition scale = new ScaleTransition(Duration.millis(150), label);
// scale.setToX(1.0);
// scale.setToY(1.0);
// scale.play();
// });
// }

// private void addProfileAnimation(ImageView profileIcon) {
// profileIcon.setOnMouseEntered(e -> {
// ScaleTransition scale = new ScaleTransition(Duration.millis(200),
// profileIcon);
// scale.setToX(1.1);
// scale.setToY(1.1);
// scale.play();

// DropShadow glow = new DropShadow();
// glow.setColor(Color.web("#DC143C"));
// glow.setRadius(15);
// profileIcon.setEffect(glow);
// });

// profileIcon.setOnMouseExited(e -> {
// ScaleTransition scale = new ScaleTransition(Duration.millis(200),
// profileIcon);
// scale.setToX(1.0);
// scale.setToY(1.0);
// scale.play();

// DropShadow normalShadow = new DropShadow();
// normalShadow.setColor(Color.web("#DC143C"));
// normalShadow.setRadius(5);
// profileIcon.setEffect(normalShadow);
// });
// }

// private void addStatBoxAnimation(VBox box) {
// box.setOnMouseEntered(e -> {
// ScaleTransition scale = new ScaleTransition(Duration.millis(200), box);
// scale.setToX(1.02);
// scale.setToY(1.02);
// scale.play();

// box.setStyle(box.getStyle() + "-fx-border-color: rgba(220, 20, 60, 0.6);");
// });

// box.setOnMouseExited(e -> {
// ScaleTransition scale = new ScaleTransition(Duration.millis(200), box);
// scale.setToX(1.0);
// scale.setToY(1.0);
// scale.play();

// box.setStyle(box.getStyle().replace("-fx-border-color: rgba(220, 20, 60,
// 0.6);",
// "-fx-border-color: rgba(220, 20, 60, 0.3);"));
// });
// }

// private void addRowHoverAnimation(HBox row) {
// row.setOnMouseEntered(e -> {
// // Enhanced hover effect with border
// row.setStyle(row.getStyle() +
// "-fx-border-color: rgba(220, 20, 60, 0.5); " +
// "-fx-border-width: 1; " +
// "-fx-effect: dropshadow(gaussian, rgba(220,20,60,0.3), 8, 0, 0, 2);");

// ScaleTransition scale = new ScaleTransition(Duration.millis(150), row);
// scale.setToX(1.01);
// scale.setToY(1.01);
// scale.play();
// });

// row.setOnMouseExited(e -> {
// row.setStyle(row.getStyle()
// .replace("-fx-border-color: rgba(220, 20, 60, 0.5); ", "")
// .replace("-fx-border-width: 1; ", "")
// .replace("-fx-effect: dropshadow(gaussian, rgba(220,20,60,0.3), 8, 0, 0,
// 2);", ""));

// ScaleTransition scale = new ScaleTransition(Duration.millis(150), row);
// scale.setToX(1.0);
// scale.setToY(1.0);
// scale.play();
// });
// }

// private void addItemHoverAnimation(Region item) {
// item.setOnMouseEntered(e -> {
// ScaleTransition scale = new ScaleTransition(Duration.millis(150), item);
// scale.setToX(1.02);
// scale.setToY(1.02);
// scale.play();

// item.setStyle(item.getStyle() + "-fx-background-color: rgba(80, 80, 80,
// 0.7);");
// });

// item.setOnMouseExited(e -> {
// ScaleTransition scale = new ScaleTransition(Duration.millis(150), item);
// scale.setToX(1.0);
// scale.setToY(1.0);
// scale.play();

// item.setStyle(item.getStyle().replace("-fx-background-color: rgba(80, 80, 80,
// 0.7);",
// "-fx-background-color: rgba(60, 60, 60, 0.5);"));
// });
// }

// private void createNavTransition(Runnable action) {
// Timeline transition = new Timeline(
// new KeyFrame(Duration.millis(200), e -> action.run())
// );
// transition.play();
// }

// // Navigation methods remain the same
// void initializeDashboard() {
// VendorDashboard vd = new VendorDashboard();
// vd.setVdStage(idStage);
// vdScene = new Scene(vd.createVendorPage(), 1000, 800);
// vd.setVdScene(vdScene);
// }

// void initializeProductsPage() {
// ProductManagement pm = new ProductManagement();
// pm.setPmStage(idStage);
// pmScene = new Scene(pm.createProductmanagementPage(), 1000, 800);
// pm.setPmScene(pmScene);
// }

// void initializeOrdersPage() {
// OrderManagement om = new OrderManagement();
// om.setOmStage(idStage);
// omScene = new Scene(om.createOrderManagementPage(), 1000, 800);
// om.setOmScene(omScene);
// }

// void initializePaymentHistory() {
// PaymentHistoryDashboard ph = new PaymentHistoryDashboard();
// ph.setPhStage(idStage);
// phScene = new Scene(ph.createPaymentHistoryPage(), 1000, 800);
// ph.setPhScene(phScene);
// }

// void initializeStoreProfile() {
// StoreProfileUI sp = new StoreProfileUI();
// sp.setSpStage(idStage);
// spScene = new Scene(sp.createStoreProfileUI(this::backbtn), 1000, 800);
// sp.setSpScene(spScene);
// }

// void backbtn() {
// idStage.setScene(idScene);
// }
// }

// // package com.hardify.View.Vendor;

// // import javafx.geometry.*;
// // import javafx.scene.Scene;
// // import javafx.scene.control.*;
// // import javafx.scene.image.Image;
// // import javafx.scene.image.ImageView;
// // import javafx.scene.layout.*;
// // import javafx.scene.paint.Color;
// // import javafx.scene.shape.Circle;
// // import javafx.scene.text.Font;
// // import javafx.scene.text.FontWeight;
// // import javafx.stage.Stage;

// // public class InventoryDashboard {
// // Scene idScene, vdScene, pmScene, omScene, phScene, spScene;
// // Stage idStage, vdStage;

// // public Scene getIdScene() {
// // return idScene;
// // }

// // public void setIdScene(Scene idScene) {
// // this.idScene = idScene;
// // }

// // public Stage getIdStage() {
// // return idStage;
// // }

// // public void setIdStage(Stage idStage) {
// // this.idStage = idStage;
// // }

// // public BorderPane createInventoryPage() {
// // BorderPane root = new BorderPane();
// // root.setStyle("-fx-background-color: #0d0d0d;");

// // // Top Navigation Bar (Imported from ProductManagement)
// // HBox nav = createTopNavigation();
// // root.setTop(nav);

// // // Main Content
// // VBox mainContent = new VBox(20);
// // mainContent.setPadding(new Insets(20));

// // Label title = new Label("Inventory Management");
// // title.setTextFill(Color.WHITE);
// // title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 22));

// // HBox statsRow = new HBox(20);
// // statsRow.getChildren().addAll(
// // createStatBox("Total Items", "12"),
// // createStatBox("Items in Stock", "5"),
// // createStatBox("Low Stock Alerts", "5"),
// // createStatBox("Out of Stock", "2"));

// // GridPane inventoryGrid = createInventoryGrid();

// // HBox bottomGrids = new HBox(20);
// // bottomGrids.setPadding(new Insets(20, 0, 0, 0));
// // bottomGrids.getChildren().addAll(
// // createLowStockGrid(),
// // createRecentActivityGrid());

// // mainContent.getChildren().addAll(title, statsRow, inventoryGrid,
// bottomGrids);

// // ScrollPane scrollPane = new ScrollPane(mainContent);
// // scrollPane.setFitToWidth(true);
// // scrollPane.setStyle("-fx-background: #0d0d0d; -fx-background-color:
// #0d0d0d;");
// // mainContent.setStyle("-fx-background-color: #0d0d0d;");
// // scrollPane.setContent(mainContent);

// // root.setCenter(scrollPane);

// // return root;
// // }

// // private HBox createTopNavigation() {
// // HBox nav = new HBox(20);
// // nav.setPadding(new Insets(15));
// // nav.setAlignment(Pos.CENTER_LEFT);
// // nav.setStyle("-fx-background-color: #1a1a1a;");

// // ImageView logo = new ImageView(new Image("Assets\\Images\\Logo.jpg"));
// // logo.setFitWidth(40);
// // logo.setFitHeight(40);

// // Label dashboard = new Label("Dashboard");
// // dashboard.setTextFill(Color.WHITE);
// // dashboard.setFont(Font.font(14));
// // dashboard.setStyle("-fx-font-weight : bold;");
// // dashboard.setOnMouseClicked(e -> {
// // initializeDashboard();
// // idStage.setScene(vdScene);
// // });
// // Label products = new Label("Products");
// // products.setTextFill(Color.WHITE);
// // products.setFont(Font.font(14));
// // products.setStyle("-fx-font-weight : bold;");
// // products.setOnMouseClicked(e -> {
// // initializeProductsPage();
// // idStage.setScene(pmScene);
// // });

// // Label orders = new Label("Orders");
// // orders.setTextFill(Color.WHITE);
// // orders.setFont(Font.font(14));
// // orders.setStyle("-fx-font-weight : bold;");
// // orders.setOnMouseClicked(e -> {
// // initializeOrdersPage();
// // idStage.setScene(omScene);
// // });

// // Label inventory = new Label("Inventory");
// // inventory.setTextFill(Color.WHITE);
// // inventory.setFont(Font.font(14));
// // inventory.setStyle("-fx-font-weight : bold;");

// // Label payments = new Label("Payments");
// // payments.setTextFill(Color.WHITE);
// // payments.setFont(Font.font(14));
// // payments.setStyle("-fx-font-weight : bold;");
// // payments.setOnMouseClicked(e -> {
// // initializePaymentHistory();
// // idStage.setScene(phScene);
// // });

// // // Highlight the current tab (Inventory)
// // inventory.setTextFill(Color.ORANGE);

// // Label[] labels = { dashboard, products, orders, inventory, payments };
// // for (Label label : labels) {
// // label.setTextFill(Color.WHITE);
// // label.setFont(Font.font("Segoe UI", 14));
// // }

// // /*
// // * TextField searchField = new TextField();
// // * searchField.setPromptText("Search...");
// // * searchField.setPrefWidth(200);
// // *
// // * Button searchBtn = new Button("Search");
// // * searchBtn.setStyle("-fx-background-color: #ff3c1f; -fx-text-fill:
// white;");
// // */

// // Region spacer = new Region();
// // HBox.setHgrow(spacer, Priority.ALWAYS);

// // ImageView profileIcon = new ImageView(new
// Image("Assets\\Images\\profile.jpg"));
// // profileIcon.setFitWidth(32);
// // profileIcon.setFitHeight(32);
// // profileIcon.setClip(new Circle(16, 16, 16));
// // profileIcon.setOnMouseClicked(e -> {
// // initializeStoreProfile();
// // idStage.setScene(spScene);
// // });

// // nav.getChildren().addAll(logo, dashboard, products, orders, inventory,
// payments, spacer, profileIcon);
// // return nav;
// // }

// // private VBox createStatBox(String title, String count) {
// // VBox box = new VBox(10);
// // box.setPadding(new Insets(15));
// // box.setAlignment(Pos.CENTER_LEFT);
// // box.setPrefWidth(250);
// // box.setStyle("-fx-background-color: #2a2a2a; -fx-background-radius: 10;");
// // Label titleLabel = new Label(title);
// // titleLabel.setTextFill(Color.GRAY);
// // titleLabel.setFont(Font.font("Segoe UI", FontWeight.NORMAL, 14));
// // Label countLabel = new Label(count);
// // countLabel.setTextFill(Color.WHITE);
// // countLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 22));
// // box.getChildren().addAll(titleLabel, countLabel);
// // return box;
// // }

// // private GridPane createInventoryGrid() {
// // GridPane grid = new GridPane();
// // grid.setStyle("-fx-background-color: #1E1E1E; -fx-background-radius:
// 10;");
// // grid.setPadding(new Insets(20));
// // grid.setVgap(10);
// // grid.setHgap(20);

// // Label sectionTitle = new Label("Product Inventory");
// // sectionTitle.setTextFill(Color.WHITE);
// // sectionTitle.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));
// // grid.add(sectionTitle, 0, 0, 4, 1);

// // String[][] products = {
// // { "Artisan Sourdough Bread", "Bakery", "$5.75", "0", "Out of Stock" },
// // { "Bamboo Cutting Board", "Kitchenware", "$29.00", "0", "Out of Stock" },
// // { "Eco-Friendly Cleaning Spray", "Home Goods", "$7.99", "12", "Low Stock"
// },
// // { "Handcrafted Ceramic Mug", "Kitchenware", "$18.50", "5", "Low Stock" },
// // { "Local Honey 500g", "Groceries", "$9.25", "80", "In Stock" },
// // };

// // for (int i = 0; i < products.length; i++) {
// // for (int j = 0; j < products[i].length; j++) {
// // Label label = new Label(products[i][j]);
// // label.setTextFill(Color.WHITE);
// // grid.add(label, j, i + 1);
// // }
// // }

// // return grid;
// // }

// // private VBox createLowStockGrid() {
// // VBox box = new VBox(10);
// // box.setPrefWidth(500);
// // box.setStyle("-fx-background-color: #1E1E1E; -fx-background-radius: 10;");
// // box.setPadding(new Insets(20));

// // Label title = new Label("Low Stock Alerts");
// // title.setTextFill(Color.WHITE);
// // title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));

// // box.getChildren().addAll(title,
// // createLowStockItem("Handcrafted Ceramic Mug", "Only 5 left"),
// // createLowStockItem("Eco-Friendly Cleaning Spray", "Only 12 left"),
// // createLowStockItem("Handmade Soap Bar (Lavender)", "Only 3 left"));

// // return box;
// // }

// // private HBox createLowStockItem(String name, String stock) {
// // HBox item = new HBox(10);
// // Label nameLabel = new Label(name);
// // nameLabel.setTextFill(Color.WHITE);
// // Label stockLabel = new Label(stock);
// // stockLabel.setTextFill(Color.RED);
// // item.getChildren().addAll(nameLabel, stockLabel);
// // return item;
// // }

// // private VBox createRecentActivityGrid() {
// // VBox box = new VBox(10);
// // box.setPrefWidth(500);
// // box.setStyle("-fx-background-color: #1E1E1E; -fx-background-radius: 10;");
// // box.setPadding(new Insets(20));

// // Label title = new Label("Recent Inventory Activity");
// // title.setTextFill(Color.WHITE);
// // title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));

// // box.getChildren().addAll(title,
// // createActivity("Updated stock for Organic Coffee Beans", "2 hours ago"),
// // createActivity("Disabled Artisan Sourdough Bread", "3 hours ago"),
// // createActivity("Restocked Eco-Friendly Spray", "2 days ago"),
// // createActivity("Price adjustment for Ceramic Mug", "1 day ago"));

// // return box;
// // }

// // private VBox createActivity(String text, String time) {
// // VBox activity = new VBox(2);
// // Label action = new Label(text);
// // action.setTextFill(Color.WHITE);
// // Label timeLabel = new Label(time);
// // timeLabel.setTextFill(Color.GRAY);
// // activity.getChildren().addAll(action, timeLabel);
// // return activity;
// // }

// // void initializeDashboard() {
// // VendorDashboard vd = new VendorDashboard();
// // vd.setVdStage(idStage);
// // vdScene = new Scene(vd.createVendorPage(), 1000, 800);
// // vd.setVdScene(vdScene);
// // }

// // void initializeProductsPage() {
// // ProductManagement pm = new ProductManagement();
// // pm.setPmStage(idStage);
// // pmScene = new Scene(pm.createProductmanagementPage(), 1000, 800);
// // pm.setPmScene(pmScene);
// // }

// // void initializeOrdersPage() {
// // OrderManagement om = new OrderManagement();
// // om.setOmStage(idStage);
// // omScene = new Scene(om.createOrderManagementPage(), 1000, 800);
// // om.setOmScene(omScene);
// // }

// // void initializePaymentHistory() {
// // PaymentHistoryDashboard ph = new PaymentHistoryDashboard();
// // ph.setPhStage(idStage);
// // phScene = new Scene(ph.createPaymentHistoryPage(), 1000, 800);
// // ph.setPhScene(phScene);

// // }

// // void initializeStoreProfile() {
// // StoreProfileUI sp = new StoreProfileUI();
// // sp.setSpStage(idStage);
// // spScene = new Scene(sp.createStoreProfileUI(this::backbtn), 1000, 800);
// // sp.setSpScene(spScene);

// // }

// // void backbtn() {
// // idStage.setScene(idScene);
// // }
// // }
