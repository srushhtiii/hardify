package com.hardify.View.UserSide;

import java.util.List;
import java.util.Map;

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
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;

public class OrderHistoryPage {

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
        private static final String TEXT_MEDIUM_GRAY = "#9CA3AF";
        private static final String BORDER_GRAY = "#374151";
        private static final String CARD_BACKGROUND = "#1F1F1F";

        Stage ohStage;
        Scene ohScene;

        public Stage getOhStage() {
                return ohStage;
        }

        public void setOhStage(Stage ohStage) {
                this.ohStage = ohStage;
        }

        public Scene getOhScene() {
                return ohScene;
        }

        public void setOhScene(Scene ohScene) {
                this.ohScene = ohScene;
        }

        VBox createOrderHistoryPage(Runnable rn) {
                VBox root = new VBox();
                root.setStyle(
                                "-fx-background-color: linear-gradient(to bottom, " + PRIMARY_BLACK + " 0%, " +
                                                SECONDARY_BLACK + " 50%, " + PRIMARY_BLACK + " 100%);");

                // Enhanced Header Section with dark theme
                VBox headerSection = createEnhancedHeader(rn);

                // Enhanced Orders Section with dark theme
                ScrollPane ordersScrollPane = createEnhancedOrdersSection();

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
                Label statusBadge = new Label("📋 Complete History");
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
                Text title = new Text("Order History");
                title.setStyle(
                                "-fx-font-family: 'Segoe UI', 'Arial';" +
                                                "-fx-font-weight: bold;" +
                                                "-fx-font-size: 32px;" +
                                                "-fx-fill: " + TEXT_WHITE + ";" +
                                                "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 5, 0.5, 2, 2);");

                // Subtitle with light gray text
                Text subtitle = new Text("View all your past purchases and order details");
                subtitle.setStyle(
                                "-fx-font-family: 'Segoe UI', 'Arial';" +
                                                "-fx-font-size: 16px;" +
                                                "-fx-fill: " + TEXT_LIGHT_GRAY + ";");

                // Enhanced underline with red gradient
                Region underline = new Region();
                underline.setPrefHeight(3);
                underline.setPrefWidth(180);
                underline.setStyle(
                                "-fx-background-color: linear-gradient(to right, " + ACCENT_RED + ", " + BRIGHT_RED
                                                + ");" +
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
                orderContainer.setPadding(new Insets(20, 40, 40, 40));

                // Enhanced Orders Box with dark theme
                VBox ordersBox = new VBox(20);
                ordersBox.setPadding(new Insets(30));
                ordersBox.setStyle(
                                "-fx-background-color: " + CARD_BACKGROUND + ";" +
                                                "-fx-border-color: " + BORDER_GRAY + ";" +
                                                "-fx-border-width: 1;" +
                                                "-fx-background-radius: 20;" +
                                                "-fx-border-radius: 20;" +
                                                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.6), 20, 0, 0, 8);");

                // Enhanced Summary UI with dark theme
                HBox summaryBox = new HBox(30);
                summaryBox.setAlignment(Pos.CENTER);
                summaryBox.setPadding(new Insets(20));
                summaryBox.setStyle(
                                "-fx-background-color: " + MEDIUM_GRAY + ";" +
                                                "-fx-background-radius: 15;" +
                                                "-fx-border-radius: 15;" +
                                                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 8, 0, 0, 3);");

                ordersBox.getChildren().add(summaryBox);

                // Enhanced Section Header with dark theme
                HBox sectionHeader = new HBox(15);
                sectionHeader.setAlignment(Pos.CENTER_LEFT);
                sectionHeader.setPadding(new Insets(20, 0, 15, 0));

                Text sectionTitle = new Text("📦 Past Orders");
                sectionTitle.setStyle(
                                "-fx-font-family: 'Segoe UI', 'Arial';" +
                                                "-fx-font-weight: bold;" +
                                                "-fx-font-size: 20px;" +
                                                "-fx-fill: " + TEXT_WHITE + ";" +
                                                "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 3, 0.3, 1, 1);");

                //String email = LoginSession.getLoggedInEmail();

                List<Map<String, Object>> orderList = Database.getUserOrderHistoryByEmail(LoginModelUser.getUsername());

                // Label orderCount = new Label("4 Orders");
                Label orderCount = new Label(orderList.size() + " Orders");
                orderCount.setStyle(
                                "-fx-background-color: " + ACCENT_RED + ";" +
                                                "-fx-text-fill: " + TEXT_WHITE + ";" +
                                                "-fx-padding: 6 12 6 12;" +
                                                "-fx-background-radius: 12;" +
                                                "-fx-font-size: 12px;" +
                                                "-fx-font-weight: bold;" +
                                                "-fx-font-family: 'Segoe UI', 'Arial';" +
                                                "-fx-effect: dropshadow(gaussian, " + DARK_RED + ", 5, 0.3, 0, 2);");

                sectionHeader.getChildren().addAll(sectionTitle, orderCount);

                for (Map<String, Object> order : orderList) {
                        List<Map<String, Object>> items = (List<Map<String, Object>>) order.get("items");

                        if (items != null) {
                                for (Map<String, Object> item : items) {
                                        String name = (String) item.getOrDefault("name", "Unknown");
                                        String price = String.valueOf(item.getOrDefault("price", 0));
                                        String quantity = String.valueOf(item.getOrDefault("quantity", 1));
                                        String vendor = (String) item.getOrDefault("vendor", "N/A");

                                        HBox itemBox = createEnhancedOrderItem(name, "Qty: " + quantity,
                                                        "Vendor: " + vendor, price);
                                        ordersBox.getChildren().add(itemBox);
                                }
                        }
                }

                ordersBox.getChildren().add(sectionHeader);

                int delay = 200;
                for (Map<String, Object> order : orderList) {
                        List<Map<String, Object>> items = (List<Map<String, Object>>) order.get("items");

                        if (items != null) {
                                for (Map<String, Object> item : items) {
                                        Object rawName = item.get("name");
                                        String name = (rawName instanceof String) ? (String) rawName : "Unknown";

                                        Object rawPrice = item.get("price");
                                        String price = (rawPrice instanceof Number)
                                                        ? String.valueOf(((Number) rawPrice).doubleValue())
                                                        : "0";

                                        Object rawQuantity = item.get("quantity");
                                        String quantity = (rawQuantity instanceof Number)
                                                        ? String.valueOf(((Number) rawQuantity).intValue())
                                                        : "1";

                                        Object rawVendor = item.get("vendor");
                                        String vendor = (rawVendor instanceof String) ? (String) rawVendor : "N/A";

                                        HBox itemBox = createEnhancedOrderItem(name, "Qty: " + quantity,
                                                        "Vendor: " + vendor, price);
                                        itemBox.setOpacity(0);
                                        itemBox.setTranslateX(-30);

                                        createOrderItemAnimation(itemBox, delay);
                                        delay += 100;

                                        ordersBox.getChildren().add(itemBox);
                                }
                        }
                }

                // Enhanced Subtotal Section with dark theme
                HBox subtotalSection = new HBox();
                subtotalSection.setAlignment(Pos.CENTER_RIGHT);
                subtotalSection.setPadding(new Insets(20, 0, 0, 0));
                subtotalSection.setStyle(
                                "-fx-border-color: " + BORDER_GRAY + ";" +
                                                "-fx-border-width: 2 0 0 0;");

                Text subtotalLabel = new Text("Total Order History: ");
                subtotalLabel.setStyle(
                                "-fx-font-family: 'Segoe UI', 'Arial';" +
                                                "-fx-font-size: 18px;" +
                                                "-fx-fill: " + TEXT_WHITE + ";");

                Text subtotalAmount = new Text("₹000/-");
                subtotalAmount.setStyle(
                                "-fx-font-family: 'Segoe UI', 'Arial';" +
                                                "-fx-font-weight: bold;" +
                                                "-fx-font-size: 20px;" +
                                                "-fx-fill: " + BRIGHT_RED + ";" +
                                                "-fx-effect: dropshadow(gaussian, " + DARK_RED + ", 5, 0.3, 1, 1);");

                subtotalSection.getChildren().addAll(subtotalLabel, subtotalAmount);

                // ordersBox.getChildren().addAll(sectionHeader, orderItem1, orderItem2,
                // orderItem3, orderItem4,
                // subtotalSection);
                orderContainer.getChildren().add(ordersBox);

                ScrollPane scrollPane = new ScrollPane(orderContainer);
                scrollPane.setFitToWidth(true);
                scrollPane.setPrefHeight(500);
                scrollPane.setStyle(
                                "-fx-background-color: transparent;" +
                                                "-fx-background: transparent;");
                scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
                scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);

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

        private HBox createEnhancedOrderItem(String productName, String spec1, String spec2, String price) {
                HBox row = new HBox(20);
                row.setAlignment(Pos.CENTER_LEFT);
                row.setPadding(new Insets(15));
                row.setStyle(
                                "-fx-background-color: " + MEDIUM_GRAY + ";" +
                                                "-fx-background-radius: 15;" +
                                                "-fx-border-radius: 15;" +
                                                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 8, 0, 0, 3);");

                // Enhanced Image Box with dark theme
                VBox image = new VBox();
                image.setPrefSize(80, 80);
                image.setStyle(
                                "-fx-background-color: " + LIGHT_GRAY + ";" +
                                                "-fx-background-radius: 10;" +
                                                "-fx-border-radius: 10;" +
                                                "-fx-effect: innershadow(gaussian, rgba(0,0,0,0.3), 5, 0, 0, 2);");
                image.setAlignment(Pos.CENTER);

                Text imageIcon = new Text("📦");
                imageIcon.setStyle(
                                "-fx-font-size: 24px;" +
                                                "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 3, 0.3, 0, 0);");

                Text imageText = new Text("Product\nImage");
                imageText.setStyle(
                                "-fx-font-size: 10px;" +
                                                "-fx-fill: " + TEXT_MEDIUM_GRAY + ";" +
                                                "-fx-text-alignment: center;");

                image.getChildren().addAll(imageIcon, imageText);

                // Enhanced Info Section with white text
                VBox infoBox = new VBox(8);
                infoBox.setAlignment(Pos.CENTER_LEFT);

                Text name = new Text(productName);
                name.setStyle(
                                "-fx-font-family: 'Segoe UI', 'Arial';" +
                                                "-fx-font-weight: bold;" +
                                                "-fx-font-size: 16px;" +
                                                "-fx-fill: " + TEXT_WHITE + ";");

                Text specs = new Text(spec1 + " • " + spec2);
                specs.setStyle(
                                "-fx-font-family: 'Segoe UI', 'Arial';" +
                                                "-fx-font-size: 13px;" +
                                                "-fx-fill: " + TEXT_LIGHT_GRAY + ";");

                // Order Status with green theme
                Label statusLabel = new Label("✓ Delivered");
                statusLabel.setStyle(
                                "-fx-background-color: #10B981;" +
                                                "-fx-text-fill: " + TEXT_WHITE + ";" +
                                                "-fx-padding: 4 8 4 8;" +
                                                "-fx-background-radius: 10;" +
                                                "-fx-font-size: 11px;" +
                                                "-fx-font-weight: bold;" +
                                                "-fx-font-family: 'Segoe UI', 'Arial';");

                infoBox.getChildren().addAll(name, specs, statusLabel);

                // Spacer
                Region spacer = new Region();
                HBox.setHgrow(spacer, Priority.ALWAYS);

                // Enhanced Price Section with red theme
                VBox priceSection = new VBox(5);
                priceSection.setAlignment(Pos.CENTER_RIGHT);

                Text priceLabel = new Text("₹" + price);
                priceLabel.setStyle(
                                "-fx-font-family: 'Segoe UI', 'Arial';" +
                                                "-fx-font-weight: bold;" +
                                                "-fx-font-size: 18px;" +
                                                "-fx-fill: " + BRIGHT_RED + ";");

                Button reorderBtn = createEnhancedButton("🔄 Reorder", ACCENT_RED);
                reorderBtn.setStyle(
                                reorderBtn.getStyle() +
                                                "-fx-font-size: 12px;" +
                                                "-fx-padding: 6 12 6 12;" +
                                                "-fx-background-radius: 15;");

                priceSection.getChildren().addAll(priceLabel, reorderBtn);

                row.getChildren().addAll(image, infoBox, spacer, priceSection);

                // Enhanced hover effect for entire row
                ScaleTransition rowScale = new ScaleTransition(Duration.millis(150), row);

                row.setOnMouseEntered(e -> {
                        row.setStyle(
                                        "-fx-background-color: " + LIGHT_GRAY + ";" +
                                                        "-fx-background-radius: 15;" +
                                                        "-fx-border-radius: 15;" +
                                                        "-fx-effect: dropshadow(gaussian, " + ACCENT_RED
                                                        + ", 12, 0.3, 0, 5);");
                        rowScale.setToX(1.02);
                        rowScale.setToY(1.02);
                        rowScale.play();
                });

                row.setOnMouseExited(e -> {
                        row.setStyle(
                                        "-fx-background-color: " + MEDIUM_GRAY + ";" +
                                                        "-fx-background-radius: 15;" +
                                                        "-fx-border-radius: 15;" +
                                                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 8, 0, 0, 3);");
                        rowScale.setToX(1.0);
                        rowScale.setToY(1.0);
                        rowScale.play();
                });

                return row;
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
                                                        "-fx-effect: dropshadow(gaussian, " + DARK_RED
                                                        + ", 12, 0.4, 0, 4);");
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

// import java.util.List;
// import java.util.Map;

// import com.hardify.Model.LoginSession;
// import com.hardify.controller.Database;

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

// public class OrderHistoryPage {
// Stage ohStage;
// Scene ohScene;

// public Stage getOhStage() {
// return ohStage;
// }

// public void setOhStage(Stage ohStage) {
// this.ohStage = ohStage;
// }

// public Scene getOhScene() {
// return ohScene;
// }

// public void setOhScene(Scene ohScene) {
// this.ohScene = ohScene;
// }

// VBox createOrderHistoryPage(Runnable rn) {
// VBox root = new VBox();
// root.setStyle(
// "-fx-background-color: linear-gradient(to bottom, #0f0f0f 0%, #1a1a1a 50%,
// #0f0f0f 100%);");

// // Enhanced Header Section
// VBox headerSection = createEnhancedHeader(rn);

// // Enhanced Orders Section
// ScrollPane ordersScrollPane = createEnhancedOrdersSection();

// root.getChildren().addAll(headerSection, ordersScrollPane);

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
// Label statusBadge = new Label("📋 Complete History");
// statusBadge.setStyle(
// "-fx-background-color: #3498db;" +
// "-fx-text-fill: white;" +
// "-fx-padding: 8 16 8 16;" +
// "-fx-background-radius: 15;" +
// "-fx-font-size: 12px;" +
// "-fx-font-weight: bold;");

// topRow.getChildren().addAll(back, spacer, statusBadge);

// // Enhanced Title
// Text title = new Text("Order History");
// title.setStyle(
// "-fx-font-family: 'Arial Black';" +
// "-fx-font-size: 32px;" +
// "-fx-fill: white;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.8), 5, 0, 2, 2);");

// // Subtitle
// Text subtitle = new Text("View all your past purchases and order details");
// subtitle.setStyle(
// "-fx-font-family: 'Arial';" +
// "-fx-font-size: 16px;" +
// "-fx-fill: #bdc3c7;");

// // Animated underline
// Region underline = new Region();
// underline.setPrefHeight(3);
// underline.setPrefWidth(180);
// underline.setStyle(
// "-fx-background-color: linear-gradient(to right, #3498db, #2980b9);" +
// "-fx-background-radius: 2;");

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
// orderContainer.setPadding(new Insets(20, 40, 40, 40));

// // Enhanced Orders Box
// VBox ordersBox = new VBox(20);
// ordersBox.setPadding(new Insets(30));
// ordersBox.setStyle(
// "-fx-background-color: white;" +
// "-fx-background-radius: 20;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 20, 0, 0, 8);");

// // Map<String, Double> summary = Database.getUserOrderSummary("Ishwar"); //
// Use
// // logged-in username dynamically

// String username = LoginSession.getLoggedInUsername();
// Map<String, Double> summary = Database.getUserOrderSummary(username);
// System.out.println("------------------------------");
// System.out.println(username);
// System.out.println(summary);

// double totalProcessed = summary.getOrDefault("totalProcessed", 0.0);
// double netRevenue = summary.getOrDefault("netRevenue", 0.0);
// double pendingPayout = summary.getOrDefault("pendingPayout", 0.0);

// // Summary UI
// HBox summaryBox = new HBox(30);
// summaryBox.setAlignment(Pos.CENTER);
// summaryBox.setPadding(new Insets(10));

// Label totalProcessedLabel = new Label("Total Processed Sale: ₹" +
// totalProcessed);
// Label netRevenueLabel = new Label("Net Revenue: ₹" + netRevenue);
// Label pendingLabel = new Label("Pending Payouts: ₹" + pendingPayout);

// for (Label lbl : List.of(totalProcessedLabel, netRevenueLabel, pendingLabel))
// {
// lbl.setStyle("-fx-font-size: 14px; -fx-text-fill: #2c3e50; -fx-font-weight:
// bold;");
// }

// summaryBox.getChildren().addAll(totalProcessedLabel, netRevenueLabel,
// pendingLabel);
// ordersBox.getChildren().add(summaryBox);

// // Section Header
// HBox sectionHeader = new HBox(15);
// sectionHeader.setAlignment(Pos.CENTER_LEFT);
// sectionHeader.setPadding(new Insets(0, 0, 15, 0));

// Text sectionTitle = new Text("📦 Past Orders");
// sectionTitle.setStyle(
// "-fx-font-family: 'Arial Black';" +
// "-fx-font-size: 20px;" +
// "-fx-fill: #2c3e50;");

// Label orderCount = new Label("4 Orders");
// orderCount.setStyle(
// "-fx-background-color: #e74c3c;" +
// "-fx-text-fill: white;" +
// "-fx-padding: 6 12 6 12;" +
// "-fx-background-radius: 12;" +
// "-fx-font-size: 12px;" +
// "-fx-font-weight: bold;");

// sectionHeader.getChildren().addAll(sectionTitle, orderCount);

// // Enhanced Order Items with animations
// HBox orderItem1 = createEnhancedOrderItem("Product 1", "Size: 5 inch",
// "Material: Iron", "000/-");
// HBox orderItem2 = createEnhancedOrderItem("Product 2", "Size: 4 inch",
// "Material: Steel", "000/-");
// HBox orderItem3 = createEnhancedOrderItem("Product 3", "Size: 6 inch",
// "Material: Copper", "000/-");
// HBox orderItem4 = createEnhancedOrderItem("Product 4", "Size: 9 inch",
// "Material: Brass", "000/-");

// // Add staggered animations for order items
// Timeline orderAnimation = new Timeline(
// new KeyFrame(Duration.millis(0),
// new KeyValue(orderItem1.translateXProperty(), -50),
// new KeyValue(orderItem1.opacityProperty(), 0)),
// new KeyFrame(Duration.millis(400),
// new KeyValue(orderItem1.translateXProperty(), 0),
// new KeyValue(orderItem1.opacityProperty(), 1)),
// new KeyFrame(Duration.millis(100),
// new KeyValue(orderItem2.translateXProperty(), -50),
// new KeyValue(orderItem2.opacityProperty(), 0)),
// new KeyFrame(Duration.millis(500),
// new KeyValue(orderItem2.translateXProperty(), 0),
// new KeyValue(orderItem2.opacityProperty(), 1)),
// new KeyFrame(Duration.millis(200),
// new KeyValue(orderItem3.translateXProperty(), -50),
// new KeyValue(orderItem3.opacityProperty(), 0)),
// new KeyFrame(Duration.millis(600),
// new KeyValue(orderItem3.translateXProperty(), 0),
// new KeyValue(orderItem3.opacityProperty(), 1)),
// new KeyFrame(Duration.millis(300),
// new KeyValue(orderItem4.translateXProperty(), -50),
// new KeyValue(orderItem4.opacityProperty(), 0)),
// new KeyFrame(Duration.millis(700),
// new KeyValue(orderItem4.translateXProperty(), 0),
// new KeyValue(orderItem4.opacityProperty(), 1)));
// orderAnimation.setDelay(Duration.millis(500));
// orderAnimation.play();

// // Enhanced Subtotal Section
// HBox subtotalSection = new HBox();
// subtotalSection.setAlignment(Pos.CENTER_RIGHT);
// subtotalSection.setPadding(new Insets(20, 0, 0, 0));
// subtotalSection.setStyle(
// "-fx-border-color: #e9ecef;" +
// "-fx-border-width: 2 0 0 0;");

// Text subtotalLabel = new Text("Total Order History: ");
// subtotalLabel.setStyle(
// "-fx-font-family: 'Arial';" +
// "-fx-font-size: 18px;" +
// "-fx-fill: #2c3e50;");

// Text subtotalAmount = new Text("₹000/-");
// subtotalAmount.setStyle(
// "-fx-font-family: 'Arial Black';" +
// "-fx-font-size: 20px;" +
// "-fx-fill: #e74c3c;" +
// "-fx-effect: dropshadow(gaussian, rgba(231,76,60,0.3), 5, 0, 1, 1);");

// subtotalSection.getChildren().addAll(subtotalLabel, subtotalAmount);

// ordersBox.getChildren().addAll(sectionHeader, orderItem1, orderItem2,
// orderItem3, orderItem4,
// subtotalSection);
// orderContainer.getChildren().add(ordersBox);

// ScrollPane scrollPane = new ScrollPane(orderContainer);
// scrollPane.setFitToWidth(true);
// scrollPane.setPrefHeight(500);
// scrollPane.setStyle(
// "-fx-background-color: transparent;" +
// "-fx-background: transparent;");
// scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
// scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);

// return scrollPane;
// }

// private HBox createEnhancedOrderItem(String productName, String spec1, String
// spec2, String price) {
// HBox row = new HBox(20);
// row.setAlignment(Pos.CENTER_LEFT);
// row.setPadding(new Insets(15));
// row.setStyle(
// "-fx-background-color: #f8f9fa;" +
// "-fx-background-radius: 15;" +
// "-fx-border-radius: 15;");

// // Enhanced Image Box
// VBox image = new VBox();
// image.setPrefSize(80, 80);
// image.setStyle(
// "-fx-background-color: linear-gradient(45deg, #f1f2f6, #ddd);" +
// "-fx-background-radius: 10;" +
// "-fx-border-radius: 10;" +
// "-fx-effect: innershadow(gaussian, rgba(0,0,0,0.1), 5, 0, 0, 2);");
// image.setAlignment(Pos.CENTER);

// Text imageIcon = new Text("📦");
// imageIcon.setStyle("-fx-font-size: 24px;");

// Text imageText = new Text("Product\nImage");
// imageText.setStyle(
// "-fx-font-size: 10px;" +
// "-fx-fill: #7f8c8d;" +
// "-fx-text-alignment: center;");

// image.getChildren().addAll(imageIcon, imageText);

// // Enhanced Info Section
// VBox infoBox = new VBox(8);
// infoBox.setAlignment(Pos.CENTER_LEFT);

// Text name = new Text(productName);
// name.setStyle(
// "-fx-font-family: 'Arial Black';" +
// "-fx-font-size: 16px;" +
// "-fx-fill: #2c3e50;");

// Text specs = new Text(spec1 + " • " + spec2);
// specs.setStyle(
// "-fx-font-family: 'Arial';" +
// "-fx-font-size: 13px;" +
// "-fx-fill: #7f8c8d;");

// // Order Status
// Label statusLabel = new Label("✓ Delivered");
// statusLabel.setStyle(
// "-fx-background-color: #2ed573;" +
// "-fx-text-fill: white;" +
// "-fx-padding: 4 8 4 8;" +
// "-fx-background-radius: 10;" +
// "-fx-font-size: 11px;" +
// "-fx-font-weight: bold;");

// infoBox.getChildren().addAll(name, specs, statusLabel);

// // Spacer
// Region spacer = new Region();
// HBox.setHgrow(spacer, Priority.ALWAYS);

// // Enhanced Price Section
// VBox priceSection = new VBox(5);
// priceSection.setAlignment(Pos.CENTER_RIGHT);

// Text priceLabel = new Text("₹" + price);
// priceLabel.setStyle(
// "-fx-font-family: 'Arial Black';" +
// "-fx-font-size: 18px;" +
// "-fx-fill: #e74c3c;");

// Button reorderBtn = new Button("🔄 Reorder");
// reorderBtn.setStyle(
// "-fx-background-color: #667eea;" +
// "-fx-text-fill: white;" +
// "-fx-font-size: 12px;" +
// "-fx-padding: 6 12 6 12;" +
// "-fx-background-radius: 15;" +
// "-fx-cursor: hand;" +
// "-fx-effect: dropshadow(gaussian, rgba(102,126,234,0.3), 5, 0, 0, 2);");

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
// "-fx-cursor: hand;" +
// "-fx-effect: dropshadow(gaussian, rgba(102,126,234,0.5), 8, 0, 0, 3);");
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
// "-fx-cursor: hand;" +
// "-fx-effect: dropshadow(gaussian, rgba(102,126,234,0.3), 5, 0, 0, 2);");
// btnScale.setToX(1.0);
// btnScale.setToY(1.0);
// btnScale.play();
// });

// priceSection.getChildren().addAll(priceLabel, reorderBtn);

// row.getChildren().addAll(image, infoBox, spacer, priceSection);

// // Enhanced hover effect for entire row
// row.setOnMouseEntered(e -> {
// row.setStyle(
// "-fx-background-color: white;" +
// "-fx-background-radius: 15;" +
// "-fx-border-radius: 15;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 15, 0, 0, 8);");
// });

// row.setOnMouseExited(e -> {
// row.setStyle(
// "-fx-background-color: #f8f9fa;" +
// "-fx-background-radius: 15;" +
// "-fx-border-radius: 15;");
// });

// return row;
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

// return button;
// }
// }
