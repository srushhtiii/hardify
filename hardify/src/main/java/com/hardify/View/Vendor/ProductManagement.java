package com.hardify.View.Vendor;

import java.util.List;
import java.util.Map;

import com.hardify.Model.AddProductModel;
import com.hardify.Model.LoginSession;
import com.hardify.controller.Database;

import javafx.animation.*;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;
import javafx.util.Duration;

public class ProductManagement {

    // Professional Black, Gray, Red Color Palette (matching previous pages)
    private static final String PRIMARY_BLACK = "#0D0D0D";
    private static final String SECONDARY_BLACK = "#1A1A1A";
    private static final String MEDIUM_GRAY = "#404040";
    private static final String LIGHT_GRAY = "#6B6B6B";
    private static final String ACCENT_RED = "#DC2626";
    private static final String BRIGHT_RED = "#EF4444";
    private static final String DARK_RED = "#B91C1C";
    private static final String TEXT_WHITE = "#FFFFFF";
    private static final String TEXT_LIGHT_GRAY = "#D1D5DB";
    private static final String BORDER_GRAY = "#374151";
    private static final String CARD_BACKGROUND = "#1F1F1F";

    Stage pmStage;
    Scene pmScene, vdScene, omScene, idScene, phScene, adScene, spScene;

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

    public BorderPane createProductmanagementPage() {
        BorderPane root = new BorderPane();

        // Enhanced Professional gradient background with dark theme
        root.setStyle(
                "-fx-background-color: linear-gradient(to bottom, " + PRIMARY_BLACK + " 0%, " +
                        SECONDARY_BLACK + " 50%, " + PRIMARY_BLACK + " 100%);");

        // Enhanced Top Navigation Bar with dark theme
        HBox nav = createEnhancedTopNavigation();
        root.setTop(nav);

        // Enhanced Main Content with dark theme
        VBox mainContent = createEnhancedMainContent();

        // Enhanced ScrollPane with dark theme
        ScrollPane scrollPane = new ScrollPane(mainContent);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle(
                "-fx-background-color: transparent;" +
                        "-fx-background: transparent;");
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);

        root.setCenter(scrollPane);

        // Simple page fade-in animation
        FadeTransition fadeIn = new FadeTransition(Duration.millis(800), root);
        fadeIn.setFromValue(0.0);
        fadeIn.setToValue(1.0);
        fadeIn.play();

        return root;
    }

    private VBox createEnhancedMainContent() {
        VBox mainContent = new VBox(35);
        mainContent.setAlignment(Pos.CENTER);
        mainContent.setPadding(new Insets(40));
        mainContent.setStyle("-fx-background-color: transparent;");

        // Enhanced Header section with dark theme
        VBox headerSection = createEnhancedHeaderSection();

        // Enhanced Stats cards with dark theme
        HBox statsSection = createEnhancedStatsSection();

        // Enhanced Products grid section with dark theme
        VBox productsSection = createEnhancedProductsSection();

        mainContent.getChildren().addAll(headerSection, statsSection, productsSection);

        return mainContent;
    }

    private VBox createEnhancedHeaderSection() {
        VBox headerSection = new VBox(15);
        headerSection.setAlignment(Pos.CENTER_LEFT);
        headerSection.setPadding(new Insets(0, 0, 20, 0));

        // Enhanced Title with white text and red glow
        Label titleLabel = new Label("Product Management");
        titleLabel.setStyle(
                "-fx-text-fill: " + TEXT_WHITE + ";" +
                        "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-size: 32px;" +
                        "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 5, 0.5, 2, 2);");

        // Enhanced Subtitle with light gray text
        Label subtitleLabel = new Label("Manage your product catalog and inventory");
        subtitleLabel.setStyle(
                "-fx-text-fill: " + TEXT_LIGHT_GRAY + ";" +
                        "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-font-weight: normal;" +
                        "-fx-font-size: 16px;" +
                        "-fx-font-style: italic;");

        headerSection.getChildren().addAll(titleLabel, subtitleLabel);
        return headerSection;
    }

    private HBox createEnhancedTopNavigation() {
        HBox nav = new HBox(40);
        nav.setPadding(new Insets(25, 30, 25, 30));
        nav.setAlignment(Pos.CENTER_LEFT);
        nav.setStyle(
                "-fx-background-color: " + CARD_BACKGROUND + ";" +
                        "-fx-background-radius: 0 0 15 15;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.6), 8, 0, 0, 2);");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        // Enhanced Logo with dark theme
        ImageView logo = new ImageView(new Image("Assets\\Images\\Logo.jpg"));
        logo.setFitWidth(50);
        logo.setFitHeight(50);
        logo.setStyle("-fx-background-radius: 50%;");
        addEnhancedLogoAnimation(logo);

        // Enhanced Navigation labels with dark theme
        Label dashboard = createEnhancedNavLabel("Dashboard", false);
        dashboard.setOnMouseClicked(e -> {
            createNavTransition(() -> {
                initializeVendorPage();
                pmStage.setScene(vdScene);
            });
        });

        Label products = createEnhancedNavLabel("Products", true); // Current page

        Label orders = createEnhancedNavLabel("Orders", false);
        orders.setOnMouseClicked(e -> {
            createNavTransition(() -> {
                initializeOrdersPage();
                pmStage.setScene(omScene);
            });
        });

        Label inventory = createEnhancedNavLabel("Inventory", false);
        inventory.setOnMouseClicked(e -> {
            createNavTransition(() -> {
                initializeInventory();
                pmStage.setScene(idScene);
            });
        });

        Label payments = createEnhancedNavLabel("Payments", false);
        payments.setOnMouseClicked(e -> {
            createNavTransition(() -> {
                initializePaymentHistory();
                pmStage.setScene(phScene);
            });
        });

        // Enhanced Profile icon with dark theme
        ImageView profileIcon = new ImageView(new Image("Assets\\Images\\profile.jpg"));
        profileIcon.setFitWidth(45);
        profileIcon.setFitHeight(45);
        profileIcon.setClip(new Circle(22.5, 22.5, 22.5));
        profileIcon.setStyle("-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 5, 0.3, 0, 0);");
        addEnhancedProfileAnimation(profileIcon);

        profileIcon.setOnMouseClicked(e -> {
            createNavTransition(() -> {
                initializeStoreProfile();
                pmStage.setScene(spScene);
            });
        });

        nav.getChildren().addAll(logo, dashboard, products, orders, inventory, payments, spacer, profileIcon);
        return nav;
    }

    private Label createEnhancedNavLabel(String text, boolean isActive) {
        Label label = new Label(text);
        label.setStyle(
                "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-size: 16px;" +
                        "-fx-padding: 12 20 12 20;" +
                        "-fx-background-radius: 8;" +
                        "-fx-cursor: hand;" +
                        "-fx-min-width: 80;" +
                        "-fx-alignment: center;");

        if (isActive) {
            label.setStyle(label.getStyle() +
                    "-fx-text-fill: " + TEXT_WHITE + ";" +
                    "-fx-background-color: linear-gradient(to bottom, " + ACCENT_RED + ", " + DARK_RED + ");" +
                    "-fx-effect: dropshadow(gaussian, " + DARK_RED + ", 5, 0.3, 0, 2);");
        } else {
            label.setStyle(label.getStyle() +
                    "-fx-text-fill: " + TEXT_LIGHT_GRAY + ";");
            addEnhancedNavLabelAnimation(label);
        }

        return label;
    }

    private HBox createEnhancedStatsSection() {
        HBox statsSection = new HBox(25);
        statsSection.setAlignment(Pos.CENTER);
        statsSection.setPadding(new Insets(0, 0, 20, 0));

        String companyName = LoginSession.getLoggedInVendorCompanyName();
        List<Map<String, Object>> products = Database.getVendorProducts(companyName);

        int total = products.size();
        int active = 0;
        int lowStock = 0;

        for (Map<String, Object> product : products) {
            try {
                int qty = Integer.parseInt(String.valueOf(product.get("Quantity")));
                //String status = String.valueOf(product.get("status")).toLowerCase();

                if (qty>0)
                    active++;
                if (qty < 10)
                    lowStock++; // Customize low stock threshold here
            } catch (Exception e) {
                e.printStackTrace(); // In case of malformed data
            }
        }

        VBox totalCard = createEnhancedStatCard("Total Products", String.valueOf(total), "↻", ACCENT_RED, "📦");
        VBox activeCard = createEnhancedStatCard("Active Listings", String.valueOf(active), "↻", "#10B981", "✅");
        VBox lowStockCard = createEnhancedStatCard("Low Stock Items", String.valueOf(lowStock), "↻", "#F59E0B", "⚠");

        statsSection.getChildren().addAll(totalCard, activeCard, lowStockCard);

        return statsSection;
    }

    private VBox createEnhancedStatCard(String title, String value, String note, String accentColor, String icon) {
        VBox card = new VBox(15);
        card.setPadding(new Insets(25));
        card.setAlignment(Pos.CENTER_LEFT);
        card.setPrefWidth(280);
        card.setStyle(
                "-fx-background-color: " + CARD_BACKGROUND + ";" +
                        "-fx-background-radius: 12;" +
                        "-fx-border-radius: 12;" +
                        "-fx-border-color: " + BORDER_GRAY + ";" +
                        "-fx-border-width: 1;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.6), 10, 0, 0, 2);");

        HBox headerBox = new HBox(10);
        headerBox.setAlignment(Pos.CENTER_LEFT);

        Label iconLabel = new Label(icon);
        iconLabel.setStyle("-fx-font-size: 20px;");

        Label titleLabel = new Label(title);
        titleLabel.setStyle(
                "-fx-text-fill: " + TEXT_LIGHT_GRAY + ";" +
                        "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-font-weight: normal;" +
                        "-fx-font-size: 14px;");

        headerBox.getChildren().addAll(iconLabel, titleLabel);

        Label valueLabel = new Label(value);
        valueLabel.setStyle(
                "-fx-text-fill: " + TEXT_WHITE + ";" +
                        "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-size: 28px;");

        Label noteLabel = new Label(note);
        noteLabel.setStyle(
                "-fx-text-fill: " + accentColor + ";" +
                        "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-size: 12px;");

        // Enhanced accent line with theme color
        Region accentLine = new Region();
        accentLine.setPrefHeight(3);
        accentLine.setStyle(
                "-fx-background-color: " + accentColor + ";" +
                        "-fx-background-radius: 2;");

        card.getChildren().addAll(headerBox, valueLabel, noteLabel, accentLine);

        // Enhanced hover animation
        addEnhancedStatCardAnimation(card);

        return card;
    }

    private VBox createEnhancedProductsSection() {
        VBox section = new VBox(25);
        section.setAlignment(Pos.CENTER);

        // Enhanced Section Title with white text and red glow
        Label sectionTitle = new Label("🛍 Product Catalog");
        sectionTitle.setStyle(
                "-fx-text-fill: " + TEXT_WHITE + ";" +
                        "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-size: 22px;" +
                        "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 3, 0.3, 1, 1);");

        VBox productsContainer = new VBox(20);
        productsContainer.setStyle(
                "-fx-background-color: " + CARD_BACKGROUND + ";" +
                        "-fx-background-radius: 15;" +
                        "-fx-border-radius: 15;" +
                        "-fx-border-color: " + BORDER_GRAY + ";" +
                        "-fx-border-width: 1;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.6), 12, 0, 0, 3);");
        productsContainer.setPadding(new Insets(30));

        // Enhanced GridPane for products table with dark theme
        GridPane productGrid = createEnhancedProductGrid();

        productsContainer.getChildren().add(productGrid);
        section.getChildren().addAll(sectionTitle, productsContainer);

        return section;
    }

    private GridPane createEnhancedProductGrid() {
        GridPane grid = new GridPane();
        grid.setHgap(20);
        grid.setVgap(18);
        grid.setPadding(new Insets(15, 0, 0, 0));

        // Enhanced column constraints for proper spacing
        ColumnConstraints[] columns = {
                new ColumnConstraints(60), // Select
                new ColumnConstraints(200), // Product Name
                new ColumnConstraints(100), // Price
                new ColumnConstraints(80), // Stock
                new ColumnConstraints(120) // Actions
        };

        for (int i = 0; i < columns.length; i++) {
            columns[i].setHalignment(HPos.CENTER);
            if (i == 1)
                columns[i].setHalignment(HPos.LEFT); // Product Name left-aligned
        }

        grid.getColumnConstraints().addAll(columns);

        // Enhanced Header row with dark theme
        String[] headers = { "Select", "Product Name", "Price", "Stock", "Actions" };
        for (int i = 0; i < headers.length; i++) {
            Label headerLabel = new Label(headers[i]);
            headerLabel.setStyle(
                    "-fx-text-fill: " + TEXT_WHITE + ";" +
                            "-fx-font-family: 'Segoe UI', 'Arial';" +
                            "-fx-font-weight: bold;" +
                            "-fx-font-size: 15px;" +
                            "-fx-background-color: " + MEDIUM_GRAY + ";" +
                            "-fx-background-radius: 6;" +
                            "-fx-padding: 8 12;" +
                            "-fx-max-width: infinity;");
            grid.add(headerLabel, i, 0);
        }

        List<Map<String, Object>> products = Database.getVendorProducts(LoginSession.getLoggedInVendorCompanyName());

        for (int row = 0; row < products.size(); row++) {
            Map<String, Object> product = products.get(row);

            String name = String.valueOf(product.get("Name"));
            String price = "₹" + String.valueOf(product.get("Price"));
            String stock = String.valueOf(product.get("Quantity"));
            // String status = String.valueOf(product.get("status"));
            // String date = String.valueOf(product.get("date")); // or "addedOn" depending
            // on your field

            String[] rowData = { name, price, stock };

            // Reuse your existing layout code here
            // For example:
            VBox checkboxContainer = new VBox();
            checkboxContainer.setAlignment(Pos.CENTER);
            checkboxContainer.setStyle("-fx-background-color: #2D2D2D; -fx-background-radius: 6; -fx-padding: 8;");
            CheckBox checkBox = new CheckBox();
            checkboxContainer.getChildren().add(checkBox);
            grid.add(checkboxContainer, 0, row + 1);

            for (int col = 0; col < rowData.length; col++) {
                Label cell = new Label(rowData[col]);
                cell.setStyle(
                        "-fx-text-fill: white; -fx-padding: 10 12; -fx-background-color: #2D2D2D; -fx-background-radius: 6;");
                grid.add(cell, col + 1, row + 1);
            }

            // Add edit/delete buttons
            VBox actionContainer = new VBox();
            actionContainer.setAlignment(Pos.CENTER);

            Button editBtn = createEnhancedActionButton("✎", "#3B82F6");
            Button deleteBtn = createEnhancedActionButton("✖", "#EF4444");

            // "Edit" button
            for (AddProductModel product1 : Database.getAllProducts()) {
                String productId = product1.getProductId();
                String name1 = product1.getName();
                String price1 = "₹" + product1.getPrice(); // Assuming it's a string like "1000"
                String stock1 = product1.getQty();

                // Now set the edit button action
                editBtn.setOnAction(e -> {
                    showEditProductDialog(productId, name1, price1, stock1);
                });
            }

            // "Delete" button
            deleteBtn.setOnAction(e -> {
                String productId = String.valueOf(product.get("ProductId"));
                boolean confirm = showDeleteConfirmationDialog(productId);

                if (confirm) {
                    Database.deleteProductById(productId); // implement this in your Database class
                    // Refresh page after deletion
                    pmStage.setScene(new Scene(createProductmanagementPage(), 1500, 800));
                }
            });

            HBox actionButtons = new HBox(8, editBtn, deleteBtn);
            actionContainer.getChildren().add(actionButtons);
            grid.add(actionContainer, 4, row + 1);
        }

        // Enhanced Data rows with dark theme
        // String[][] sampleData = {
        // { "Smartphone X20 Pro", "$799.99", "150", "In Stock", "2023-01-15" },
        // { "Gaming Mouse", "$49.99", "0", "Out of Stock", "2023-03-10" },
        // { "Wireless Keyboard", "$89.99", "30", "In Stock", "2023-04-20" },
        // { "Bluetooth Headphones", "$129.99", "75", "In Stock", "2023-02-08" },
        // { "USB-C Cable", "$19.99", "5", "Low Stock", "2023-03-15" },
        // { "Laptop Stand", "$59.99", "25", "In Stock", "2023-01-22" }
        // };

        // for (int row = 0; row < sampleData.length; row++) {
        // String backgroundColor = row % 2 == 0 ? DARK_GRAY : MEDIUM_GRAY;

        // // Enhanced Checkbox with dark theme
        // VBox checkboxContainer = new VBox();
        // checkboxContainer.setAlignment(Pos.CENTER);
        // checkboxContainer.setStyle(
        // "-fx-background-color: " + backgroundColor + ";" +
        // "-fx-background-radius: 6;" +
        // "-fx-padding: 8 8;" +
        // "-fx-max-width: infinity;"
        // );

        // CheckBox checkBox = new CheckBox();
        // checkBox.setStyle(
        // "-fx-text-fill: " + TEXT_WHITE + ";" +
        // "-fx-font-family: 'Segoe UI', 'Arial';");
        // checkboxContainer.getChildren().add(checkBox);
        // grid.add(checkboxContainer, 0, row + 1);

        // for (int col = 0; col < sampleData[row].length; col++) {
        // if (col == 3) { // Status column with enhanced styling
        // String status = sampleData[row][col];
        // Label statusLabel = new Label(status);
        // statusLabel.setPadding(new Insets(6, 12, 6, 12));
        // statusLabel.setStyle(
        // "-fx-font-family: 'Segoe UI', 'Arial';" +
        // "-fx-font-weight: bold;" +
        // "-fx-font-size: 11px;" +
        // "-fx-background-radius: 15;" +
        // "-fx-border-radius: 15;" +
        // "-fx-text-fill: " + TEXT_WHITE + ";" +
        // getProductStatusColor(status));

        // VBox statusContainer = new VBox();
        // statusContainer.setAlignment(Pos.CENTER);
        // statusContainer.setStyle(
        // "-fx-background-color: " + backgroundColor + ";" +
        // "-fx-background-radius: 6;" +
        // "-fx-padding: 8 8;" +
        // "-fx-max-width: infinity;");
        // statusContainer.getChildren().add(statusLabel);
        // grid.add(statusContainer, col + 1, row + 1);
        // } else {
        // Label cell = new Label(sampleData[row][col]);
        // String textColor = TEXT_WHITE;
        // String fontWeight = "normal";

        // // Enhanced styling for different columns
        // if (col == 0) { // Product Name - white and bold
        // fontWeight = "bold";
        // } else if (col == 1) { // Price - green theme
        // textColor = "#10B981";
        // fontWeight = "bold";
        // } else if (col == 2) { // Stock - white and bold
        // fontWeight = "bold";
        // }

        // cell.setStyle(
        // "-fx-text-fill: " + textColor + ";" +
        // "-fx-font-family: 'Segoe UI', 'Arial';" +
        // "-fx-font-weight: " + fontWeight + ";" +
        // "-fx-font-size: 13px;" +
        // "-fx-background-color: " + backgroundColor + ";" +
        // "-fx-background-radius: 6;" +
        // "-fx-padding: 10 12;" +
        // "-fx-max-width: infinity;");
        // grid.add(cell, col + 1, row + 1);
        // }
        // }

        // // Enhanced Action Buttons with red theme
        // VBox actionContainer = new VBox();
        // actionContainer.setAlignment(Pos.CENTER);
        // actionContainer.setStyle(
        // "-fx-background-color: " + backgroundColor + ";" +
        // "-fx-background-radius: 6;" +
        // "-fx-padding: 8 8;" +
        // "-fx-max-width: infinity;");

        // HBox actionButtons = new HBox(8);
        // actionButtons.setAlignment(Pos.CENTER);

        // Button editBtn = createEnhancedActionButton("✎", "#3B82F6");
        // Button deleteBtn = createEnhancedActionButton("✖", ACCENT_RED);

        // actionButtons.getChildren().addAll(editBtn, deleteBtn);
        // actionContainer.getChildren().add(actionButtons);
        // grid.add(actionContainer, headers.length - 1, row + 1);

        // // Enhanced hover animations for each row
        // addEnhancedGridRowAnimation(grid, row + 1);
        // }

        // Enhanced Add Product button with red theme
        Button addMore = new Button(
                "+ Add Product");
        addMore.setStyle("-fx-background-color: linear-gradient(to bottom, " + ACCENT_RED + ", " + DARK_RED + ");"
                + "-fx-text-fill: " + TEXT_WHITE + ";" + "-fx-font-weight: bold;" + "-fx-font-size: 14px;"
                + "-fx-font-family: 'Segoe UI', 'Arial';" + "-fx-background-radius: 8;" + "-fx-border-radius: 8;"
                + "-fx-padding: 12 25;" + "-fx-cursor: hand;"
                + "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.5), 8, 0, 0, 3);");

        addEnhancedButtonAnimation(addMore);

        addMore.setOnMouseClicked(e -> {
            createNavTransition(() -> {
                initializeAddProduct();
                pmStage.setScene(adScene);
            });
        });

        // grid.add(addMore, 0, sampleData.length + 2, headers.length, 1);
        grid.add(addMore, 0, products.size() + 2, headers.length, 1);

        GridPane.setMargin(addMore, new Insets(25, 0, 0, 0));
        grid.setAlignment(Pos.CENTER);

        return grid;
    }

    private String getProductStatusColor(String status) {
        return switch (status.toLowerCase()) {
            case "in stock" -> "-fx-background-color: #10B981;"; // Green
            case "out of stock" -> "-fx-background-color: #EF4444;"; // Red
            case "low stock" -> "-fx-background-color: #F59E0B;"; // Yellow
            default -> "-fx-background-color: " + LIGHT_GRAY + ";"; // Gray fallback
        };
    }

    private Button createEnhancedActionButton(String text, String color) {
        Button button = new Button(text);
        button.setStyle(
                "-fx-background-color: " + color + ";" +
                        "-fx-text-fill: " + TEXT_WHITE + ";" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-size: 12px;" +
                        "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-background-radius: 6;" +
                        "-fx-border-radius: 6;" +
                        "-fx-padding: 6 10;" +
                        "-fx-cursor: hand;" +
                        "-fx-min-width: 30;" +
                        "-fx-min-height: 30;");
        addEnhancedActionButtonAnimation(button, color);
        return button;
    }

    // Enhanced Animation Methods with subtle effects
    private void addEnhancedLogoAnimation(ImageView logo) {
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
    }

    private void addEnhancedNavLabelAnimation(Label label) {
        ScaleTransition labelScale = new ScaleTransition(Duration.millis(150), label);

        label.setOnMouseEntered(e -> {
            label.setStyle(label.getStyle() +
                    "-fx-text-fill: " + TEXT_WHITE + ";" +
                    "-fx-background-color: " + MEDIUM_GRAY + ";");
            labelScale.setToX(1.05);
            labelScale.setToY(1.05);
            labelScale.play();
        });

        label.setOnMouseExited(e -> {
            label.setStyle(label.getStyle()
                    .replace("-fx-text-fill: " + TEXT_WHITE + ";", "-fx-text-fill: " + TEXT_LIGHT_GRAY + ";")
                    .replace("-fx-background-color: " + MEDIUM_GRAY + ";", ""));
            labelScale.setToX(1.0);
            labelScale.setToY(1.0);
            labelScale.play();
        });
    }

    private void addEnhancedProfileAnimation(ImageView profileIcon) {
        ScaleTransition profileScale = new ScaleTransition(Duration.millis(200), profileIcon);

        profileIcon.setOnMouseEntered(e -> {
            profileScale.setToX(1.1);
            profileScale.setToY(1.1);
            profileScale.play();

            profileIcon.setStyle("-fx-effect: dropshadow(gaussian, " + BRIGHT_RED + ", 8, 0.4, 0, 0);");
        });

        profileIcon.setOnMouseExited(e -> {
            profileScale.setToX(1.0);
            profileScale.setToY(1.0);
            profileScale.play();

            profileIcon.setStyle("-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 5, 0.3, 0, 0);");
        });
    }

    private void addEnhancedStatCardAnimation(VBox card) {
        ScaleTransition cardScale = new ScaleTransition(Duration.millis(200), card);

        card.setOnMouseEntered(e -> {
            card.setStyle(card.getStyle()
                    .replace("-fx-border-color: " + BORDER_GRAY + ";", "-fx-border-color: " + ACCENT_RED + ";"));
            cardScale.setToX(1.02);
            cardScale.setToY(1.02);
            cardScale.play();
        });

        card.setOnMouseExited(e -> {
            card.setStyle(card.getStyle()
                    .replace("-fx-border-color: " + ACCENT_RED + ";", "-fx-border-color: " + BORDER_GRAY + ";"));
            cardScale.setToX(1.0);
            cardScale.setToY(1.0);
            cardScale.play();
        });
    }

    private void addEnhancedButtonAnimation(Button button) {
        ScaleTransition buttonScale = new ScaleTransition(Duration.millis(150), button);

        button.setOnMouseEntered(e -> {
            button.setStyle(button.getStyle()
                    .replace("linear-gradient(to bottom, " + ACCENT_RED + ", " + DARK_RED + ")",
                            "linear-gradient(to bottom, " + BRIGHT_RED + ", " + ACCENT_RED + ")"));
            buttonScale.setToX(1.05);
            buttonScale.setToY(1.05);
            buttonScale.play();
        });

        button.setOnMouseExited(e -> {
            button.setStyle(button.getStyle()
                    .replace("linear-gradient(to bottom, " + BRIGHT_RED + ", " + ACCENT_RED + ")",
                            "linear-gradient(to bottom, " + ACCENT_RED + ", " + DARK_RED + ")"));
            buttonScale.setToX(1.0);
            buttonScale.setToY(1.0);
            buttonScale.play();
        });
    }

    private void addEnhancedActionButtonAnimation(Button button, String originalColor) {
        ScaleTransition buttonScale = new ScaleTransition(Duration.millis(150), button);

        button.setOnMouseEntered(e -> {
            String hoverColor = originalColor.equals(ACCENT_RED) ? BRIGHT_RED : "#60A5FA";
            button.setStyle(button.getStyle()
                    .replace("-fx-background-color: " + originalColor + ";",
                            "-fx-background-color: " + hoverColor + ";"));
            buttonScale.setToX(1.1);
            buttonScale.setToY(1.1);
            buttonScale.play();
        });

        button.setOnMouseExited(e -> {
            String hoverColor = originalColor.equals(ACCENT_RED) ? BRIGHT_RED : "#60A5FA";
            button.setStyle(button.getStyle()
                    .replace("-fx-background-color: " + hoverColor + ";",
                            "-fx-background-color: " + originalColor + ";"));
            buttonScale.setToX(1.0);
            buttonScale.setToY(1.0);
            buttonScale.play();
        });
    }

    private void addEnhancedGridRowAnimation(GridPane grid, int row) {
        for (int col = 0; col < grid.getColumnConstraints().size(); col++) {
            int index = row * grid.getColumnConstraints().size() + col;
            if (index < grid.getChildren().size()) {
                javafx.scene.Node cell = grid.getChildren().get(index);
                if (cell instanceof Region) {
                    Region cellRegion = (Region) cell;
                    ScaleTransition cellScale = new ScaleTransition(Duration.millis(150), cellRegion);

                    cellRegion.setOnMouseEntered(e -> {
                        // Highlight entire row
                        for (int c = 0; c < grid.getColumnConstraints().size(); c++) {
                            int rowIndex = row * grid.getColumnConstraints().size() + c;
                            if (rowIndex < grid.getChildren().size()) {
                                javafx.scene.Node rowCell = grid.getChildren().get(rowIndex);
                                if (rowCell instanceof Region) {
                                    Region rowCellRegion = (Region) rowCell;
                                    rowCellRegion.setStyle(rowCellRegion.getStyle() +
                                            "-fx-border-color: " + ACCENT_RED + ";" +
                                            "-fx-border-width: 1;" +
                                            "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 6, 0.3, 0, 1);");
                                }
                            }
                        }
                        cellScale.setToX(1.01);
                        cellScale.setToY(1.01);
                        cellScale.play();
                    });

                    cellRegion.setOnMouseExited(e -> {
                        // Remove highlight from entire row
                        for (int c = 0; c < grid.getColumnConstraints().size(); c++) {
                            int rowIndex = row * grid.getColumnConstraints().size() + c;
                            if (rowIndex < grid.getChildren().size()) {
                                javafx.scene.Node rowCell = grid.getChildren().get(rowIndex);
                                if (rowCell instanceof Region) {
                                    Region rowCellRegion = (Region) rowCell;
                                    rowCellRegion.setStyle(rowCellRegion.getStyle()
                                            .replace("-fx-border-color: " + ACCENT_RED + ";", "")
                                            .replace("-fx-border-width: 1;", "")
                                            .replace("-fx-effect: dropshadow(gaussian, " + ACCENT_RED
                                                    + ", 6, 0.3, 0, 1);", ""));
                                }
                            }
                        }
                        cellScale.setToX(1.0);
                        cellScale.setToY(1.0);
                        cellScale.play();
                    });
                }
            }
        }

    }

    private boolean showDeleteConfirmationDialog(String productId) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Delete Product");
        alert.setHeaderText("Are you sure you want to delete this product?");
        alert.setContentText("Product ID: " + productId);

        return alert.showAndWait()
                .filter(response -> response == ButtonType.OK)
                .isPresent();
    }

    private void showEditProductDialog(String productId, String currentName, String currentPrice, String currentStock) {
        Dialog<ButtonType> dialog = new Dialog<>();
        dialog.setTitle("Edit Product");
        dialog.setHeaderText("Update the product details");

        // Name field
        TextField nameField = new TextField(currentName);
        nameField.setPromptText("Product Name");

        // Price field
        TextField priceField = new TextField(currentPrice.replace("₹", ""));
        priceField.setPromptText("Price");

        // Stock field
        TextField stockField = new TextField(currentStock);
        stockField.setPromptText("Stock");

        VBox content = new VBox(15, new Label("Name:"), nameField, new Label("Price:"), priceField, new Label("Stock:"),
                stockField);
        content.setPadding(new Insets(20));
        dialog.getDialogPane().setContent(content);

        dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

        dialog.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                String updatedName = nameField.getText();
                String updatedPrice = priceField.getText();
                String updatedStock = stockField.getText();

                // Step 4: Call Database update
                Database.updateProduct(productId, updatedName, updatedPrice, updatedStock);

                // Step 5: Reload the scene
                pmStage.setScene(new Scene(createProductmanagementPage(), 1500, 800));
            }
        });
    }

    private void createNavTransition(Runnable action) {
        Timeline transition = new Timeline(
                new KeyFrame(Duration.millis(200), e -> action.run()));
        transition.play();
    }

    // Navigation methods (preserved from original)
    void initializeVendorPage() {
        VendorDashboard vd = new VendorDashboard();
        vd.setVdStage(pmStage);
        vdScene = new Scene(vd.createVendorPage(), 1500, 800);
        vd.setVdScene(vdScene);
    }

    void initializeOrdersPage() {
        OrderManagement om = new OrderManagement();
        om.setOmStage(pmStage);
        omScene = new Scene(om.createOrderManagementPage(), 1500, 800);
        om.setOmScene(omScene);
    }

    void initializeInventory() {
        InventoryDashboard id = new InventoryDashboard();
        id.setIdStage(pmStage);
        idScene = new Scene(id.createInventoryPage(), 1500, 800);
        id.setIdScene(idScene);
    }

    void initializePaymentHistory() {
        PaymentHistoryDashboard ph = new PaymentHistoryDashboard();
        ph.setPhStage(pmStage);
        phScene = new Scene(ph.createPaymentHistoryPage(), 1500, 800);
        ph.setPhScene(phScene);
    }

    void initializeAddProduct() {
        AddProductPage ad = new AddProductPage();
        ad.setApStage(pmStage);
        adScene = new Scene(ad.createAddProductPage(this::backbtn), 1500, 800);
        ad.setApScene(adScene);
    }

    void initializeStoreProfile() {
        StoreProfileUI sp = new StoreProfileUI();
        sp.setSpStage(pmStage);
        spScene = new Scene(sp.createStoreProfileUI(this::backbtn), 1500, 800);
        sp.setSpScene(spScene);
    }

    void backbtn() {
        pmStage.setScene(pmScene);
    }
}

// package com.hardify.View.Vendor;

// import javafx.geometry.Insets;
// import javafx.geometry.Pos;
// import javafx.scene.Scene;
// import javafx.scene.control.*;
// import javafx.scene.image.Image;
// import javafx.scene.image.ImageView;
// import javafx.scene.layout.*;
// import javafx.scene.paint.Color;
// import javafx.scene.shape.Circle;
// import javafx.scene.text.Font;
// import javafx.stage.Stage;

// public class ProductManagement {

// Stage pmStage;
// Scene pmScene, vdScene, omScene, idScene, phScene, adScene, spScene;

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

// public BorderPane createProductmanagementPage() {
// BorderPane root = new BorderPane();
// root.setStyle("-fx-background-color: #0d0d0d;");

// VBox mainContent = new VBox(60);
// mainContent.setAlignment(Pos.CENTER);
// mainContent.setPadding(new Insets(20));
// mainContent.setStyle("-fx-background-color: #0d0d0d;");

// HBox nav = createTopNavigation();

// Label heading = new Label("Product Management");
// heading.setTextFill(Color.WHITE);
// heading.setFont(Font.font("Arial", 20));
// HBox hb = new HBox(heading);

// HBox cardRow = new HBox(40,
// createStatCard("Total Products", "10", "↑12%"),
// createStatCard("Active Listings", "7", "0%"),
// createStatCard("Products Low on Stock", "2", "↓5%"));
// cardRow.setAlignment(Pos.CENTER);

// GridPane productGrid = createProductGrid();

// mainContent.getChildren().addAll(hb, cardRow, productGrid);

// ScrollPane scrollPane = new ScrollPane(mainContent);
// scrollPane.setFitToWidth(true);
// scrollPane.setStyle("-fx-background: #0d0d0d; -fx-background-color:
// #0d0d0d;");
// mainContent.setStyle("-fx-background-color: #0d0d0d;");
// scrollPane.setContent(mainContent);

// root.setTop(nav);
// root.setCenter(scrollPane);

// return root;

// }

// private HBox createTopNavigation() {
// Region spacer = new Region();
// HBox.setHgrow(spacer, Priority.ALWAYS);

// ImageView logo = new ImageView(new Image("Assets\\Images\\Logo.jpg"));
// logo.setFitWidth(40);
// logo.setFitHeight(40);

// Label dashboard = createNavLabel("Dashboard");
// dashboard.setTextFill(Color.WHITE);
// dashboard.setFont(Font.font(14));
// dashboard.setStyle("-fx-font-weight : bold;");
// dashboard.setOnMouseClicked(e -> {
// initializeVendorPage();
// pmStage.setScene(vdScene);
// });

// Label products = createNavLabel("Products");
// products.setTextFill(Color.WHITE);
// products.setFont(Font.font(14));
// products.setStyle("-fx-font-weight : bold;");

// Label orders = createNavLabel("Orders");
// orders.setTextFill(Color.WHITE);
// orders.setFont(Font.font(14));
// orders.setStyle("-fx-font-weight : bold;");
// orders.setOnMouseClicked(e -> {
// initializeOrdersPage();
// pmStage.setScene(omScene);
// });

// Label inventory = createNavLabel("Inventory");
// inventory.setTextFill(Color.WHITE);
// inventory.setFont(Font.font(14));
// inventory.setStyle("-fx-font-weight : bold;");
// inventory.setOnMouseClicked(e -> {
// initializeInventory();
// pmStage.setScene(idScene);
// });

// Label payments = createNavLabel("Payments");
// payments.setTextFill(Color.WHITE);
// payments.setFont(Font.font(14));
// payments.setStyle("-fx-font-weight : bold;");
// payments.setOnMouseClicked(e -> {
// initializePaymentHistory();
// pmStage.setScene(phScene);
// });
// /*
// TextField search = new TextField();
// search.setPromptText("Search...");
// search.setPrefWidth(200);

// Button addBtn = new Button("Search");
// addBtn.setStyle("-fx-background-color: #ff3c1f; -fx-text-fill: white;"); */

// ImageView profileIcon = new ImageView(new
// Image("Assets\\Images\\profile.jpg"));
// profileIcon.setFitWidth(32);
// profileIcon.setFitHeight(32);
// profileIcon.setClip(new Circle(16, 16, 16));
// profileIcon.setOnMouseClicked(e->{
// initializeStoreProfile();
// pmStage.setScene(spScene);
// });

// HBox nav = new HBox(15, logo, dashboard, products, orders, inventory,
// payments, spacer, profileIcon);
// nav.setPadding(new Insets(15));
// nav.setStyle("-fx-background-color: #1a1a1a;");
// nav.setAlignment(Pos.CENTER_LEFT);
// return nav;
// }

// private Label createNavLabel(String text) {
// Label label = new Label(text);
// label.setTextFill(Color.WHITE);
// label.setFont(Font.font(14));
// return label;
// }

// private VBox createStatCard(String title, String value, String note) {
// Label titleLabel = new Label(title);
// titleLabel.setTextFill(Color.LIGHTGRAY);
// titleLabel.setStyle("-fx-font-size : 20");
// Label valueLabel = new Label(value);
// valueLabel.setTextFill(Color.WHITE);
// valueLabel.setFont(Font.font(22));
// Label noteLabel = new Label(note);
// noteLabel.setTextFill(Color.GREEN);
// noteLabel.setStyle("-fx-Text-fill : #d9534f;; -fx-font-size : 20");

// VBox card = new VBox(5, titleLabel, valueLabel, noteLabel);
// card.setPadding(new Insets(25));
// card.setStyle("-fx-background-color: #474747ff; -fx-border-radius: 10;
// -fx-border-color : lightblue;");
// card.setMinWidth(250);
// return card;
// }

// private GridPane createProductGrid() {

// GridPane grid = new GridPane();
// grid.setVgap(15);
// grid.setHgap(70);
// grid.setMaxWidth(1100);
// grid.setPadding(new Insets(20));
// grid.setStyle("-fx-background-color: #1e1e1e; -fx-background-radius: 10;");

// String[] headers = { "Select", "Product Name", "Price", "Stock", "Status",
// "Added On", "Actions" };
// for (int i = 0; i < headers.length; i++) {
// Label header = new Label(headers[i]);
// header.setTextFill(Color.LIGHTGRAY);
// header.setFont(Font.font("Arial", 14));
// grid.add(header, i, 0);
// }

// String[][] sampleData = {
// { "Smartphone X20 Pro", "$799.99", "150", "In Stock", "2023-01-15" },
// { "Gaming Mouse", "$49.99", "0", "Out of Stock", "2023-03-10" },
// { "Wireless Keyboard", "$89.99", "30", "In Stock", "2023-04-20" },
// { "Smartphone X20 Pro", "$799.99", "150", "In Stock", "2023-01-15" },
// { "Gaming Mouse", "$49.99", "0", "Out of Stock", "2023-03-10" },
// { "Wireless Keyboard", "$89.99", "30", "In Stock", "2023-04-20" }
// };

// for (int row = 0; row < sampleData.length; row++) {
// CheckBox checkBox = new CheckBox();
// grid.add(checkBox, 0, row + 1);

// for (int col = 0; col < sampleData[row].length; col++) {
// Label label = new Label(sampleData[row][col]);
// label.setTextFill(Color.WHITE);

// // Styling for status tag
// if (col == 3) {
// String status = sampleData[row][col];
// label.setStyle("-fx-background-color: " +
// (status.equals("In Stock") ? "#007bff;" : "#d9534f;") +
// " -fx-text-fill: white; -fx-padding: 3 10 3 10; -fx-background-radius: 15;");
// }
// grid.add(label, col + 1, row + 1);
// }

// // Add edit/delete buttons
// HBox actionButtons = new HBox(10);
// Button editBtn = new Button("✎");
// Button deleteBtn = new Button("✖");
// // styleActionButton(editBtn);
// // styleActionButton(deleteBtn);
// actionButtons.getChildren().addAll(editBtn, deleteBtn);
// grid.add(actionButtons, headers.length - 1, row + 1);
// }

// // Add Product button at bottom
// Button addMore = new Button("+ Add Product");
// addMore.setStyle("-fx-background-color: #ff3c1f; -fx-text-fill: white;");
// addMore.setOnMouseClicked(e -> {
// initializeAddProduct();
// pmStage.setScene(adScene);

// });

// grid.add(addMore, 0, sampleData.length + 2, headers.length, 1);
// GridPane.setMargin(addMore, new Insets(20, 0, 0, 0));
// grid.setAlignment(Pos.CENTER);

// return grid;
// }

// void initializeVendorPage() {
// VendorDashboard vd = new VendorDashboard();
// vd.setVdStage(pmStage);
// vdScene = new Scene(vd.createVendorPage(), 1000, 800);
// vd.setVdScene(vdScene);
// }

// void initializeOrdersPage() {
// OrderManagement om = new OrderManagement();
// om.setOmStage(pmStage);
// omScene = new Scene(om.createOrderManagementPage(), 1000, 800);
// om.setOmScene(omScene);

// }

// void initializeInventory() {
// InventoryDashboard id = new InventoryDashboard();
// id.setIdStage(pmStage);
// idScene = new Scene(id.createInventoryPage(), 1000, 800);
// id.setIdScene(idScene);

// }

// void initializePaymentHistory() {
// PaymentHistoryDashboard ph = new PaymentHistoryDashboard();
// ph.setPhStage(pmStage);
// phScene = new Scene(ph.createPaymentHistoryPage(), 1000, 800);
// ph.setPhScene(phScene);

// }

// void initializeAddProduct(){
// AddProductPage ad = new AddProductPage();
// ad.setApStage(pmStage);
// adScene = new Scene(ad.createAddProductPage(this::backbtn),1000,800);
// ad.setApScene(adScene);
// }

// void initializeStoreProfile(){
// StoreProfileUI sp = new StoreProfileUI();
// sp.setSpStage(pmStage);
// spScene = new Scene(sp.createStoreProfileUI(this::backbtn),1000,800);
// sp.setSpScene(spScene);

// }
// void backbtn(){
// pmStage.setScene(pmScene);
// }
// }
