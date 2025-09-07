package com.hardify.View.Vendor;

import java.util.List;
import java.util.Map;

import org.checkerframework.checker.units.qual.t;

import com.hardify.Model.LoginSession;
import com.hardify.controller.Database;
import javafx.animation.*;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import javafx.util.Duration;

public class PaymentHistoryDashboard {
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

    Scene phScene, vdScene, pmScene, omScene, idScene, spScene;
    Stage phStage;

    public Scene getPhScene() {
        return phScene;
    }

    public void setPhScene(Scene phScene) {
        this.phScene = phScene;
    }

    public Stage getPhStage() {
        return phStage;
    }

    public void setPhStage(Stage phStage) {
        this.phStage = phStage;
    }

    public BorderPane createPaymentHistoryPage() {
        BorderPane root = new BorderPane();

        // Enhanced Professional gradient background with dark theme
        root.setStyle(
                "-fx-background-color: linear-gradient(to bottom, " + PRIMARY_BLACK + " 0%, " +
                        SECONDARY_BLACK + " 50%, " + PRIMARY_BLACK + " 100%);");

        // Enhanced Top Navigation Bar with dark theme
        HBox headerBox = createEnhancedTopNavigation();
        root.setTop(headerBox);

        // Enhanced Main Content with dark theme - FIXED WIDTH
        VBox mainContent = new VBox(30);
        mainContent.setPadding(new Insets(40));
        mainContent.setMaxWidth(Region.USE_PREF_SIZE);
        mainContent.setPrefWidth(1200); // Increased width for better alignment
        mainContent.setAlignment(Pos.TOP_CENTER);

        // Enhanced Header Section with dark theme
        VBox headerSection = createEnhancedHeaderSection();

        // Enhanced Payment History Section with dark theme
        VBox paymentHistorySection = createEnhancedPaymentHistorySection();

        // Enhanced Summary Section with dark theme
        HBox summaryBox = createEnhancedSummarySection();

        mainContent.getChildren().addAll(headerSection, paymentHistorySection, summaryBox);

        // 🔽 Extract labels from summaryBox (assuming known structure)
        VBox salesCard = (VBox) summaryBox.getChildren().get(0);
        VBox revenueCard = (VBox) summaryBox.getChildren().get(1);
        VBox pendingCard = (VBox) summaryBox.getChildren().get(2);

        // Labels: assuming second child of VBox is the value label
        Label totalSalesLabel = (Label) salesCard.getChildren().get(1);
        Label netRevenueLabel = (Label) revenueCard.getChildren().get(1);
        Label pendingPayoutLabel = (Label) pendingCard.getChildren().get(1);

        // 🔄 Call dynamic update method
        String vendorName = LoginSession.getLoggedInVendorCompanyName();
        // Database.updatePaymentSummary(vendorName, totalSalesLabel, netRevenueLabel, pendingPayoutLabel);

        // Enhanced ScrollPane with dark theme - PREVENT HORIZONTAL SCROLLING
        ScrollPane scrollPane = new ScrollPane(mainContent);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle(
                "-fx-background-color: transparent;" +
                        "-fx-background: transparent;");
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER); // Disable horizontal scrollbar
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);

        root.setCenter(scrollPane);

        // Simple page fade-in animation
        FadeTransition fadeIn = new FadeTransition(Duration.millis(800), root);
        fadeIn.setFromValue(0.0);
        fadeIn.setToValue(1.0);
        fadeIn.play();

        return root;
    }

    private VBox createEnhancedHeaderSection() {
        VBox headerSection = new VBox(15);
        headerSection.setAlignment(Pos.CENTER_LEFT);
        headerSection.setPadding(new Insets(0, 0, 20, 0));

        // Enhanced Title with white text and red glow
        Label titleLabel = new Label("Payment History Dashboard");
        titleLabel.setStyle(
                "-fx-text-fill: " + TEXT_WHITE + ";" +
                        "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-size: 32px;" +
                        "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 5, 0.5, 2, 2);");

        // Enhanced Subtitle with light gray text
        Label subtitleLabel = new Label("Track and monitor all payment transactions and revenue");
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
                initializeDashboard();
                phStage.setScene(vdScene);
            });
        });

        Label products = createEnhancedNavLabel("Products", false);
        products.setOnMouseClicked(e -> {
            createNavTransition(() -> {
                initializeProductsPage();
                phStage.setScene(pmScene);
            });
        });

        Label orders = createEnhancedNavLabel("Orders", false);
        orders.setOnMouseClicked(e -> {
            createNavTransition(() -> {
                initializeOrdersPage();
                phStage.setScene(omScene);
            });
        });

        Label inventory = createEnhancedNavLabel("Inventory", false);
        inventory.setOnMouseClicked(e -> {
            createNavTransition(() -> {
                initializeInventory();
                phStage.setScene(idScene);
            });
        });

        Label payments = createEnhancedNavLabel("Payments", true); // Current page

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
                phStage.setScene(spScene);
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

    private VBox createEnhancedPaymentHistorySection() {
        VBox section = new VBox(25);
        section.setAlignment(Pos.CENTER);
        section.setMaxWidth(Region.USE_PREF_SIZE);

        // Enhanced Section Title with white text and red glow
        Label sectionTitle = new Label("💳 Payment Transaction History");
        sectionTitle.setStyle(
                "-fx-text-fill: " + TEXT_WHITE + ";" +
                        "-fx-font-family: 'Segoe UI', 'Arial';" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-size: 22px;" +
                        "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 3, 0.3, 1, 1);");

        VBox historyContainer = new VBox(20);
        historyContainer.setStyle(
                "-fx-background-color: " + CARD_BACKGROUND + ";" +
                        "-fx-background-radius: 15;" +
                        "-fx-border-radius: 15;" +
                        "-fx-border-color: " + BORDER_GRAY + ";" +
                        "-fx-border-width: 1;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.6), 12, 0, 0, 3);");
        historyContainer.setPadding(new Insets(30));
        historyContainer.setMaxWidth(Region.USE_PREF_SIZE);

        // Enhanced GridPane for payment history table with dark theme - STRUCTURED
        // ALIGNMENT
        GridPane grid = createEnhancedPaymentGrid();
        grid.setMaxWidth(1000);

        // Wrap grid in ScrollPane for better table handling
        ScrollPane tableScrollPane = new ScrollPane(grid);
        tableScrollPane.setFitToWidth(true);
        tableScrollPane.setPrefWidth(1200);
        tableScrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        tableScrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        tableScrollPane.setPrefHeight(400); // Fixed height for table
        tableScrollPane.setStyle("-fx-background-color: transparent; -fx-background: transparent;");

        historyContainer.getChildren().add(tableScrollPane);
        section.getChildren().addAll(sectionTitle, historyContainer);
        return section;
    }

    // private GridPane createEnhancedPaymentGrid() {
    // GridPane grid = new GridPane();
    // grid.setAlignment(Pos.CENTER);
    // grid.setMaxWidth(800);
    // grid.setHgap(20); // Consistent gap
    // grid.setVgap(12);
    // grid.setPadding(new Insets(15));

    // // STRUCTURED column constraints for perfect alignment
    // double[] columnWidths = { 0.30, 0.30, 0.30, 0.30, 0.30, 0.30, 0.30, 0.40,
    // 0.30, 0.30, 0.40 };
    // for (int i = 0; i < columnWidths.length; i++) {
    // ColumnConstraints col = new ColumnConstraints();
    // col.setPercentWidth(columnWidths[i] * 100);
    // col.setHalignment(i == 0 || i == 6 || i == 7 ? HPos.CENTER : HPos.LEFT); //
    // Center align for Order, Amount,
    // // Status
    // grid.getColumnConstraints().add(col);
    // }

    // // Enhanced Header row with structured alignment
    // String[] headers = {
    // "Order", "Txn ID", "Type", "Customer", "Phone",
    // "Address", "Amount", "Status", "Date", "Method", "Description"
    // };

    // for (int i = 0; i < headers.length; i++) {
    // Label headerLabel = new Label(headers[i]);
    // headerLabel.setStyle(
    // "-fx-text-fill: " + TEXT_WHITE + ";" +
    // "-fx-font-family: 'Segoe UI', 'Arial';" +
    // "-fx-font-weight: bold;" +
    // "-fx-font-size: 12px;" +
    // "-fx-background-color: " + MEDIUM_GRAY + ";" +
    // "-fx-background-radius: 8;" +
    // "-fx-padding: 10 8;" +
    // "-fx-alignment: center;" +
    // "-fx-max-width: infinity;");

    // // Create container for consistent header alignment
    // VBox headerContainer = new VBox(headerLabel);
    // headerContainer.setAlignment(Pos.CENTER);
    // headerContainer.setMaxWidth(Double.MAX_VALUE);
    // headerContainer.setPrefHeight(40);

    // grid.add(headerContainer, i, 0);
    // }

    // // Enhanced Data rows with structured alignment - Fetch dynamic vendor orders
    // String vendorEmail = LoginSession.getLoggedInEmail();
    // String vendorName = Database.getCompanyNameByEmail(vendorEmail);
    // System.out.println("📩 Logged-in email: " + vendorEmail);
    // System.out.println("🏪 Vendor name: " + vendorName);

    // List<Map<String, Object>> orders = Database.getOrdersByVendor(vendorName);
    // System.out.println("🧾 Orders fetched: " + orders.size());

    // for (int i = 0; i < orders.size(); i++) {
    // Map<String, Object> order = orders.get(i);
    // createStructuredPaymentRow(grid, order, i + 1);
    // }

    // return grid;
    // }

    private GridPane createEnhancedPaymentGrid() {
        GridPane grid = new GridPane();
        grid.setMaxWidth(800);
        grid.setAlignment(Pos.TOP_CENTER); // Center the grid horizontally
        grid.setHgap(12);
        grid.setVgap(10);
        grid.setPadding(new Insets(20));
        grid.setMaxWidth(1300); // Set a large max width to fit all columns

        // Column headers
        String[] headers = {
                "Order", "Txn ID", "Type", "Customer", "Phone",
                "Address", "Amount", "Status", "Date", "Method", "Description"
        };

        int numColumns = headers.length;
        double totalWidth = 1200; // Adjust this based on your layout
        double colWidth = totalWidth / numColumns;

        // Set column constraints
        for (int i = 0; i < numColumns; i++) {
            ColumnConstraints col = new ColumnConstraints();
            col.setPrefWidth(colWidth);
            col.setHalignment(i == 0 || i == 6 || i == 7 ? HPos.CENTER : HPos.LEFT);
            grid.getColumnConstraints().add(col);
        }

        // Add headers
        for (int i = 0; i < headers.length; i++) {
            Label headerLabel = new Label(headers[i]);
            headerLabel.setStyle(
                    "-fx-text-fill: " + TEXT_WHITE + ";" +
                            "-fx-font-weight: bold;" +
                            "-fx-font-size: 12px;" +
                            "-fx-background-color: " + MEDIUM_GRAY + ";" +
                            "-fx-background-radius: 6;" +
                            "-fx-padding: 8 10;" +
                            "-fx-alignment: center;" +
                            "-fx-max-width: " + colWidth + "px;");
            headerLabel.setMaxWidth(Double.MAX_VALUE);
            grid.add(headerLabel, i, 0);
        }

        // Get vendor info
        String vendorEmail = LoginSession.getLoggedInEmail();
        String vendorName = Database.getCompanyNameByEmail(vendorEmail);
        List<Map<String, Object>> orders = Database.getOrdersByVendor(vendorName);

        // Add data rows
        for (int i = 0; i < orders.size(); i++) {
            Map<String, Object> order = orders.get(i);
            createStructuredPaymentRow(grid, order, i + 1); // row index starts from 1
        }

        return grid;
    }

    private void createStructuredPaymentRow(GridPane grid, Map<String, Object> order, int rowIndex) {
        String backgroundColor = rowIndex % 2 == 0 ? DARK_GRAY : MEDIUM_GRAY;

        String orderId = (String) order.get("orderId");
        String txnId = (String) order.getOrDefault("transactionId", "N/A");
        String customerName = (String) order.getOrDefault("customerName", "N/A");
        String phone = (String) order.getOrDefault("customerPhone", "N/A");
        String address = (String) order.getOrDefault("customerAddress", "N/A");
        String date = (String) order.getOrDefault("date", "N/A");
        String method = (String) order.getOrDefault("paymentMethod", "N/A");
        String status = (String) order.getOrDefault("status", "Pending");

        double total = (order.get("total") instanceof Number)
                ? ((Number) order.get("total")).doubleValue()
                : 0.0;
        List<Map<String, Object>> items = (List<Map<String, Object>>) order.get("items");
        String description = (items != null ? items.size() : 0) + " items";

        // TRUNCATE TEXT TO FIT COLUMNS with proper alignment
        String[] rowData = {
                orderId.length() > 8 ? orderId.substring(0, 8) + ".." : orderId,
                txnId.length() > 10 ? txnId.substring(0, 10) + ".." : txnId,
                "Sale",
                customerName.length() > 12 ? customerName.substring(0, 12) + ".." : customerName,
                phone.length() > 10 ? phone.substring(0, 10) + ".." : phone,
                address.length() > 15 ? address.substring(0, 15) + ".." : address,
                "₹" + String.format("%.0f", total),
                status,
                date.length() > 8 ? date.substring(0, 8) + ".." : date,
                method.length() > 8 ? method.substring(0, 8) + ".." : method,
                description
        };

        for (int col = 0; col < rowData.length; col++) {
            if (col == 7) { // Status column with enhanced styling
                Label statusLabel = new Label(rowData[col]);
                statusLabel.setPadding(new Insets(6, 10, 6, 10));
                statusLabel.setStyle(
                        "-fx-font-family: 'Segoe UI', 'Arial';" +
                                "-fx-font-weight: bold;" +
                                "-fx-font-size: 10px;" +
                                "-fx-background-radius: 12;" +
                                "-fx-border-radius: 12;" +
                                "-fx-text-fill: " + TEXT_WHITE + ";" +
                                "-fx-alignment: center;" +
                                getStatusColor(status.toLowerCase()));

                VBox statusContainer = createAlignedCell(statusLabel, backgroundColor, Pos.CENTER);
                grid.add(statusContainer, col, rowIndex);
            } else {
                String textColor = TEXT_WHITE;
                String fontWeight = "normal";
                Pos alignment = Pos.CENTER_LEFT;

                // Enhanced styling for different columns
                if (col == 0) { // Order ID - red theme, center aligned
                    textColor = BRIGHT_RED;
                    fontWeight = "bold";
                    alignment = Pos.CENTER;
                } else if (col == 6) { // Amount - green theme, center aligned
                    textColor = "#10B981";
                    fontWeight = "bold";
                    alignment = Pos.CENTER;
                } else if (col == 3) { // Customer Name - white and bold
                    fontWeight = "bold";
                }

                Label cell = new Label(rowData[col]);
                cell.setStyle(
                        "-fx-text-fill: " + textColor + ";" +
                                "-fx-font-family: 'Segoe UI', 'Arial';" +
                                "-fx-font-weight: " + fontWeight + ";" +
                                "-fx-font-size: 11px;" +
                                "-fx-max-width: infinity;" +
                                "-fx-wrap-text: true;");

                VBox cellContainer = createAlignedCell(cell, backgroundColor, alignment);
                grid.add(cellContainer, col, rowIndex);
            }
        }

        // Enhanced hover animations for each row
        addEnhancedGridRowAnimation(grid, rowIndex);
    }

    // Helper method for creating aligned cells
    private VBox createAlignedCell(javafx.scene.Node content, String backgroundColor, Pos alignment) {
        VBox container = new VBox(content);
        container.setAlignment(alignment);
        container.setPadding(new Insets(10, 8, 10, 8));
        container.setMaxWidth(Double.MAX_VALUE);
        container.setPrefHeight(40);
        container.setStyle(
                "-fx-background-color: " + backgroundColor + ";" +
                        "-fx-background-radius: 8;" +
                        "-fx-border-radius: 8;");
        return container;
    }

    private String getStatusColor(String status) {
        return switch (status) {
            case "completed" -> "-fx-background-color: #10B981;"; // Green
            case "processed" -> "-fx-background-color: #3B82F6;"; // Blue
            case "pending" -> "-fx-background-color: #F59E0B;"; // Yellow
            case "processing" -> "-fx-background-color: #EF4444;"; // Red
            default -> "-fx-background-color: " + LIGHT_GRAY + ";"; // Gray fallback
        };
    }

    private HBox createEnhancedSummarySection() {
        HBox summaryBox = new HBox(25);
        summaryBox.setPadding(new Insets(20, 0, 0, 0));
        summaryBox.setAlignment(Pos.CENTER);
        summaryBox.setMaxWidth(Region.USE_PREF_SIZE);

        // Enhanced Summary Cards with dark theme
        // VBox salesCard = createEnhancedSummaryCard("💰 Total Sales", "$89,765",
        // "+12.5%", ACCENT_RED, "📈");
        // VBox revenueCard = createEnhancedSummaryCard("💵 Net Revenue", "$78,500",
        // "+9.8%", "#10B981", "💹");
        // VBox payoutCard = createEnhancedSummaryCard("⏳ Pending", "$3,120",
        // "Awaiting", "#F59E0B", "⏰");

        Label totalSalesLabel = new Label("Loading...");
        Label netRevenueLabel = new Label("Loading...");
        Label pendingPayoutLabel = new Label("Loading...");

        String vendorName = LoginSession.getLoggedInVendorCompanyName();

        Database.getVendorPaymentSummary(vendorName, totalSalesLabel, netRevenueLabel, pendingPayoutLabel);

        VBox salesCard = createEnhancedSummaryCard("💰 Total Sales", totalSalesLabel, "+12.5%", ACCENT_RED, "📈");
        VBox revenueCard = createEnhancedSummaryCard("💵 Net Revenue", netRevenueLabel, "+9.8%", "#10B981", "💹");
        VBox payoutCard = createEnhancedSummaryCard("⏳ Pending", pendingPayoutLabel, "Awaiting", "#F59E0B", "⏰");

        summaryBox.getChildren().addAll(salesCard, revenueCard, payoutCard);
        return summaryBox;
    }

    // private VBox createEnhancedSummaryCard(String titleText, String amount,
    // String subText, String accentColor,
    // String icon) {
    // VBox card = new VBox(15);
    // card.setPadding(new Insets(25));
    // card.setAlignment(Pos.CENTER_LEFT);
    // card.setPrefWidth(300);
    // card.setStyle(
    // "-fx-background-color: " + CARD_BACKGROUND + ";" +
    // "-fx-background-radius: 12;" +
    // "-fx-border-radius: 12;" +
    // "-fx-border-color: " + BORDER_GRAY + ";" +
    // "-fx-border-width: 1;" +
    // "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.6), 10, 0, 0, 2);");

    // HBox headerBox = new HBox(10);
    // headerBox.setAlignment(Pos.CENTER_LEFT);

    // Label iconLabel = new Label(icon);
    // iconLabel.setStyle("-fx-font-size: 20px;");

    // Label title = new Label(titleText);
    // title.setStyle(
    // "-fx-text-fill: " + TEXT_LIGHT_GRAY + ";" +
    // "-fx-font-family: 'Segoe UI', 'Arial';" +
    // "-fx-font-weight: normal;" +
    // "-fx-font-size: 14px;");

    // headerBox.getChildren().addAll(iconLabel, title);

    // Label value = new Label(amount);
    // value.setStyle(
    // "-fx-text-fill: " + accentColor + ";" +
    // "-fx-font-family: 'Segoe UI', 'Arial';" +
    // "-fx-font-weight: bold;" +
    // "-fx-font-size: 24px;");

    // Label subtitle = new Label(subText);
    // subtitle.setStyle(
    // "-fx-text-fill: " + TEXT_MEDIUM_GRAY + ";" +
    // "-fx-font-family: 'Segoe UI', 'Arial';" +
    // "-fx-font-weight: normal;" +
    // "-fx-font-size: 12px;");

    // // Enhanced accent line with theme color
    // Region accentLine = new Region();
    // accentLine.setPrefHeight(3);
    // accentLine.setStyle(
    // "-fx-background-color: " + accentColor + ";" +
    // "-fx-background-radius: 2;");

    // card.getChildren().addAll(headerBox, value, subtitle, accentLine);

    // // Enhanced hover animation
    // addEnhancedSummaryCardAnimation(card);

    // return card;
    // }

    private VBox createEnhancedSummaryCard(String title, Label valueLabel, String subtext, String color, String icon) {
        Label iconLabel = new Label(icon);
        iconLabel.setStyle("-fx-font-size: 28px;");

        Label titleLabel = new Label(title);
        titleLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: White;");

        valueLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: " + color + ";");

        Label subtextLabel = new Label(subtext);
        subtextLabel.setStyle("-fx-font-size: 12px; -fx-text-fill: White;");

        VBox box = new VBox(5, iconLabel, titleLabel, valueLabel, subtextLabel);
        box.setPadding(new Insets(15));
        box.setStyle(
                "-fx-background-color: #404040; -fx-border-radius: 8px; -fx-background-radius: 8px; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.05), 5, 0, 0, 1);");
        box.setPrefWidth(200);
        addEnhancedSummaryCardAnimation(box);
        return box;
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

    private void addEnhancedSummaryCardAnimation(VBox card) {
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

    private void addEnhancedGridRowAnimation(GridPane grid, int row) {
        for (int col = 0; col < grid.getColumnConstraints().size(); col++) {
            int cellIndex = row * grid.getColumnConstraints().size() + col;
            if (cellIndex < grid.getChildren().size()) {
                javafx.scene.Node cell = grid.getChildren().get(cellIndex);
                if (cell instanceof VBox) {
                    VBox cellContainer = (VBox) cell;
                    ScaleTransition cellScale = new ScaleTransition(Duration.millis(150), cellContainer);

                    cellContainer.setOnMouseEntered(e -> {
                        // Highlight entire row
                        for (int c = 0; c < grid.getColumnConstraints().size(); c++) {
                            int index = row * grid.getColumnConstraints().size() + c;
                            if (index < grid.getChildren().size()) {
                                javafx.scene.Node rowCell = grid.getChildren().get(index);
                                if (rowCell instanceof VBox) {
                                    VBox rowCellContainer = (VBox) rowCell;
                                    rowCellContainer.setStyle(rowCellContainer.getStyle() +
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

                    cellContainer.setOnMouseExited(e -> {
                        // Remove highlight from entire row
                        for (int c = 0; c < grid.getColumnConstraints().size(); c++) {
                            int index = row * grid.getColumnConstraints().size() + c;
                            if (index < grid.getChildren().size()) {
                                javafx.scene.Node rowCell = grid.getChildren().get(index);
                                if (rowCell instanceof VBox) {
                                    VBox rowCellContainer = (VBox) rowCell;
                                    rowCellContainer.setStyle(rowCellContainer.getStyle()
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

    private void createNavTransition(Runnable action) {
        Timeline transition = new Timeline(
                new KeyFrame(Duration.millis(200), e -> action.run()));
        transition.play();
    }

    // Navigation methods (preserved from original)
    void initializeDashboard() {
        VendorDashboard vd = new VendorDashboard();
        vd.setVdStage(phStage);
        vdScene = new Scene(vd.createVendorPage(), 1500, 800);
        vd.setVdScene(vdScene);
    }

    void initializeProductsPage() {
        ProductManagement pm = new ProductManagement();
        pm.setPmStage(phStage);
        pmScene = new Scene(pm.createProductmanagementPage(), 1500, 800);
        pm.setPmScene(pmScene);
    }

    void initializeOrdersPage() {
        OrderManagement om = new OrderManagement();
        om.setOmStage(phStage);
        omScene = new Scene(om.createOrderManagementPage(), 1500, 800);
        om.setOmScene(omScene);
    }

    void initializeInventory() {
        InventoryDashboard id = new InventoryDashboard();
        id.setIdStage(phStage);
        idScene = new Scene(id.createInventoryPage(), 1500, 800);
        id.setIdScene(idScene);
    }

    void initializeStoreProfile() {
        StoreProfileUI sp = new StoreProfileUI();
        sp.setSpStage(phStage);
        spScene = new Scene(sp.createStoreProfileUI(this::backbtn), 1500, 800);
        sp.setSpScene(spScene);
    }

    void backbtn() {
        phStage.setScene(phScene);
    }
}

// package com.hardify.View.Vendor;

// import java.util.List;
// import java.util.Map;

// import com.hardify.Model.LoginSession;
// import com.hardify.controller.Database;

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

// public class PaymentHistoryDashboard {
// Scene phScene, vdScene, pmScene, omScene, idScene, spScene;
// Stage phStage;

// public Scene getPhScene() {
// return phScene;
// }

// public void setPhScene(Scene phScene) {
// this.phScene = phScene;
// }

// public Stage getPhStage() {
// return phStage;
// }

// public void setPhStage(Stage phStage) {
// this.phStage = phStage;
// }

// public BorderPane createPaymentHistoryPage() {
// BorderPane root = new BorderPane();
// root.setStyle("-fx-background-color: black;");

// // Top Navbar
// HBox headerBox = createTopNavigation();
// root.setTop(headerBox);

// // Main Content inside ScrollPane
// VBox mainContent = new VBox(20);
// mainContent.setPadding(new Insets(20));
// VBox paymentHistorySection = createPaymentHistorySection();
// // HBox summaryBox = createSummarySection();
// mainContent.getChildren().addAll(paymentHistorySection);

// ScrollPane scrollPane = new ScrollPane(mainContent);
// scrollPane.setFitToWidth(true);
// scrollPane.setStyle("-fx-background: black;");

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
// initializeDashboard();
// phStage.setScene(vdScene);
// });
// Label products = createNavLabel("Products");
// products.setTextFill(Color.WHITE);
// products.setFont(Font.font(14));
// products.setStyle("-fx-font-weight : bold;");
// products.setOnMouseClicked(e -> {
// initializeProductsPage();
// phStage.setScene(pmScene);
// });

// Label orders = createNavLabel("Orders");
// orders.setTextFill(Color.WHITE);
// orders.setFont(Font.font(14));
// orders.setStyle("-fx-font-weight : bold;");
// orders.setOnMouseClicked(e -> {
// initializeOrdersPage();
// phStage.setScene(omScene);
// });

// Label inventory = createNavLabel("Inventory");
// inventory.setTextFill(Color.WHITE);
// inventory.setFont(Font.font(14));
// inventory.setStyle("-fx-font-weight : bold;");
// inventory.setOnMouseClicked(e -> {
// initializeInventory();
// phStage.setScene(idScene);
// });

// Label payments = createNavLabel("Payments");
// payments.setTextFill(Color.WHITE);
// payments.setFont(Font.font(14));
// payments.setStyle("-fx-font-weight : bold;");

// /*
// * TextField search = new TextField();
// * search.setPromptText("Search...");
// * search.setPrefWidth(200);
// * Button addBtn = new Button("Search");
// * addBtn.setStyle("-fx-background-color: #ff3c1f; -fx-text-fill: white;");
// */

// ImageView profileIcon = new ImageView(new
// Image("Assets\\Images\\profile.jpg"));
// profileIcon.setFitWidth(32);
// profileIcon.setFitHeight(32);
// profileIcon.setClip(new Circle(16, 16, 16));
// profileIcon.setOnMouseClicked(e -> {
// initializeStoreProfile();
// phStage.setScene(spScene);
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

// // private VBox createPaymentHistorySection() {
// // VBox box = new VBox(10);

// // Label title = new Label("Payment Transaction History");
// // title.setTextFill(Color.WHITE);
// // title.setFont(new Font(25));
// // title.setPadding(new Insets(20));
// // HBox hb = new HBox(title);

// // GridPane grid = new GridPane();
// // grid.setHgap(10);
// // grid.setVgap(5);
// // grid.setMaxWidth(1400);
// // grid.setPadding(new Insets(10));
// // grid.setStyle("-fx-background-color: #1a1a1a; -fx-background-radius:
// 10;");
// // grid.setAlignment(Pos.CENTER);

// // String[] headers = {
// // "Order ID", "Transaction ID", "Type", "Customer Name", "Phone",
// // "Address", "Amount", "Status", "Date", "Method", "Description"
// // };

// // for (int i = 0; i < headers.length; i++) {
// // Label label = new Label(headers[i]);
// // label.setTextFill(Color.GRAY);
// // label.setFont(new Font(12));
// // grid.add(label, i, 0);
// // }

// // String[][] payments = {
// // { "ORD001", "TXN001", "Sale", "Ishwar", "9876543210", "Pune", "$1180.00",
// // "Completed", "2024-07-30",
// // "Cash", "10 items sold" },
// // { "ORD002", "TXN002", "Payout", "Vendor", "N/A", "N/A", "$1500.00",
// // "Completed", "2024-07-29",
// // "Bank Transfer", "Weekly Payout" },
// // { "ORD003", "TXN003", "Refund", "Ishwar", "9876543210", "Pune", "$25.00",
// // "Processed", "2024-07-28",
// // "Store Credit", "Refund for Item C" },
// // { "ORD004", "TXN004", "Sale", "Ravi", "9000000000", "Mumbai", "$120.00",
// // "Pending", "2024-07-27",
// // "PayPal", "5 items billed" },
// // { "ORD005", "TXN005", "Payout", "Vendor", "N/A", "N/A", "$1000.00",
// // "Processing", "2024-07-26",
// // "Bank Transfer", "Bi-weekly Payout" }
// // };

// // for (int row = 0; row < payments.length; row++) {
// // for (int col = 0; col < payments[row].length; col++) {
// // if (col == 7) { // Status column
// // Label statusLabel = new Label(payments[row][col]);
// // String style = switch (payments[row][col]) {
// // case "Completed" -> "-fx-background-color: #2E7D32;";
// // case "Processed" -> "-fx-background-color: #1565C0;";
// // case "Pending" -> "-fx-background-color: #F9A825;";
// // case "Processing" -> "-fx-background-color: #EF6C00;";
// // default -> "-fx-background-color: gray;";
// // };
// // statusLabel.setStyle(style + "-fx-text-fill: white; -fx-padding: 4 10;
// // -fx-background-radius: 5;");
// // grid.add(statusLabel, col, row + 1);
// // } else {
// // Label cell = new Label(payments[row][col]);
// // cell.setTextFill(Color.WHITE);
// // cell.setStyle("-fx-padding: 4 10;");
// // grid.add(cell, col, row + 1);
// // }
// // }
// // }

// // box.getChildren().addAll(hb, grid);
// // box.setAlignment(Pos.CENTER);
// // return box;
// // }

// private VBox createPaymentHistorySection() {
// VBox box = new VBox(10);

// Label title = new Label("Payment Transaction History");
// title.setTextFill(Color.WHITE);
// title.setFont(new Font(25));
// title.setPadding(new Insets(20));
// HBox hb = new HBox(title);

// GridPane grid = new GridPane();
// grid.setHgap(10);
// grid.setVgap(5);
// grid.setMaxWidth(1400);
// grid.setPadding(new Insets(10));
// grid.setStyle("-fx-background-color: #1a1a1a; -fx-background-radius: 10;");
// grid.setAlignment(Pos.CENTER);

// String[] headers = {
// "Order ID", "Transaction ID", "Type", "Customer Name", "Phone",
// "Address", "Amount", "Status", "Date", "Method", "Description"
// };

// for (int i = 0; i < headers.length; i++) {
// Label label = new Label(headers[i]);
// label.setTextFill(Color.GRAY);
// label.setFont(new Font(12));
// grid.add(label, i, 0);
// }

// // 🔥 Fetch dynamic vendor orders
// String vendorEmail = LoginSession.getLoggedInEmail(); // Ensure this returns
// logged-in vendor's email
// String vendorName = Database.getCompanyNameByEmail(vendorEmail);

// System.out.println("📩 Logged-in email: " + vendorEmail);
// System.out.println("🏪 Vendor name: " + vendorName);

// List<Map<String, Object>> orders1 = Database.getOrdersByVendor(vendorName);
// System.out.println("🧾 Orders fetched: " + orders1.size());
// for (Map<String, Object> order : orders1) {
// System.out.println("➡️ Order: " + order);
// }

// List<Map<String, Object>> orders = Database.getOrdersByVendor(vendorName);
// int row = 1;
// for (Map<String, Object> order : orders) {
// String orderId = (String) order.get("orderId");
// String txnId = (String) order.getOrDefault("transactionId", "N/A");
// String customerName = (String) order.getOrDefault("customerName", "N/A");
// String phone = (String) order.getOrDefault("customerPhone", "N/A");
// String address = (String) order.getOrDefault("customerAddress", "N/A");
// String date = (String) order.getOrDefault("date", "N/A");
// String method = (String) order.getOrDefault("paymentMethod", "N/A");
// String status = (String) order.getOrDefault("status", "Pending");
// double total = (order.get("total") instanceof Number)
// ? ((Number) order.get("total")).doubleValue()
// : 0.0;
// // String description = order.get("itemCount") + " items sold";
// List<Map<String, Object>> items = (List<Map<String, Object>>)
// order.get("items");
// String description = (items != null ? items.size() : 0) + " items sold";

// String[] rowData = {
// orderId, txnId, "Sale", customerName, phone,
// address, "₹" + total, status, date, method, description
// };

// for (int col = 0; col < rowData.length; col++) {
// if (col == 7) { // Status column
// Label statusLabel = new Label(rowData[col]);
// String style = switch (status.toLowerCase()) {
// case "completed" -> "-fx-background-color: #2E7D32;";
// case "processed" -> "-fx-background-color: #1565C0;";
// case "pending" -> "-fx-background-color: #F9A825;";
// case "processing" -> "-fx-background-color: #EF6C00;";
// default -> "-fx-background-color: gray;";
// };
// statusLabel.setStyle(style + "-fx-text-fill: white; -fx-padding: 4 10;
// -fx-background-radius: 5;");
// grid.add(statusLabel, col, row);
// } else {
// Label cell = new Label(rowData[col]);
// cell.setTextFill(Color.WHITE);
// cell.setStyle("-fx-padding: 4 10;");
// grid.add(cell, col, row);
// }
// }

// row++;
// }

// box.getChildren().addAll(hb, grid);
// box.setAlignment(Pos.CENTER);
// return box;
// }

// // private HBox createSummarySection() {
// // HBox summaryBox = new HBox(20);
// // summaryBox.setPadding(new Insets(20, 0, 0, 0));
// // summaryBox.setAlignment(Pos.CENTER);

// // VBox salesCard = createSummaryCard("Total Processed Sales", "$89,765.20",
// "+12.5% from last month", "#FFFFFF");
// // VBox revenueCard = createSummaryCard("Net Revenue", "$78,500.80", "+9.8%
// from last month", "#FF6F00");
// // VBox payoutCard = createSummaryCard("Pending Payouts", "$3,120.00",
// "Awaiting next cycle", "#FF6F00");

// // summaryBox.getChildren().addAll(salesCard, revenueCard, payoutCard);
// // return summaryBox;
// // }

// // private VBox createSummaryCard(String titleText, String amount, String
// subText, String amountColor) {
// // VBox card = new VBox(5);
// // card.setPadding(new Insets(15));
// // card.setSpacing(5);
// // card.setStyle("-fx-background-color: #474747ff; -fx-border-radius: 10;
// -fx-border-color : lightblue;");
// // card.setPrefWidth(280);

// // Label title = new Label(titleText);
// // title.setTextFill(Color.LIGHTGRAY);
// // title.setFont(new Font(14));

// // Label value = new Label(amount);
// // value.setTextFill(Color.web(amountColor));
// // value.setFont(new Font(24));

// // Label subtitle = new Label(subText);
// // subtitle.setTextFill(Color.GRAY);
// // subtitle.setFont(new Font(12));

// // card.getChildren().addAll(title, value, subtitle);
// // return card;
// // }

// void initializeDashboard() {
// VendorDashboard vd = new VendorDashboard();
// vd.setVdStage(phStage);
// vdScene = new Scene(vd.createVendorPage(), 1000, 800);
// vd.setVdScene(vdScene);
// }

// void initializeProductsPage() {
// ProductManagement pm = new ProductManagement();
// pm.setPmStage(phStage);
// pmScene = new Scene(pm.createProductmanagementPage(), 1000, 800);
// pm.setPmScene(pmScene);
// }

// void initializeOrdersPage() {
// OrderManagement om = new OrderManagement();
// om.setOmStage(phStage);
// omScene = new Scene(om.createOrderManagementPage(), 1000, 800);
// om.setOmScene(omScene);
// }

// void initializeInventory() {
// InventoryDashboard id = new InventoryDashboard();
// id.setIdStage(phStage);
// idScene = new Scene(id.createInventoryPage(), 1000, 800);
// id.setIdScene(idScene);

// }

// void initializeStoreProfile() {
// StoreProfileUI sp = new StoreProfileUI();
// sp.setSpStage(phStage);
// spScene = new Scene(sp.createStoreProfileUI(this::backbtn), 1000, 800);
// sp.setSpScene(spScene);

// }

// void backbtn() {
// phStage.setScene(phScene);
// }
// }
