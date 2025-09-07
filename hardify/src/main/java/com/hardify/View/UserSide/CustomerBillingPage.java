package com.hardify.View.UserSide;

// import java.util.ArrayList;
// import java.util.HashMap;
// import java.util.List;
// import java.util.Map;
// import java.util.UUID;

// import org.w3c.dom.Document;

// import com.hardify.Model.BillingModel;
// import com.hardify.Model.CartManager;
// import com.hardify.Model.LoginModelUser;
// import com.hardify.controller.Database;
// import javafx.animation.*;
// import javafx.geometry.Insets;
// import javafx.geometry.Pos;
// import javafx.scene.Node;
// import javafx.scene.Scene;
// import javafx.scene.control.*;
// import javafx.scene.layout.*;
// import javafx.scene.text.Text;
// import javafx.stage.Stage;
// import javafx.util.Duration;

// public class CustomerBillingPage {

//     // Professional Black, Gray, Red Color Palette (matching previous pages)
//     private static final String PRIMARY_BLACK = "#0D0D0D";
//     private static final String SECONDARY_BLACK = "#1A1A1A";
//     private static final String DARK_GRAY = "#2D2D2D";
//     private static final String MEDIUM_GRAY = "#404040";
//     private static final String LIGHT_GRAY = "#6B6B6B";
//     private static final String ACCENT_RED = "#DC2626";
//     private static final String BRIGHT_RED = "#EF4444";
//     private static final String DARK_RED = "#B91C1C";
//     private static final String TEXT_WHITE = "#FFFFFF";
//     private static final String TEXT_LIGHT_GRAY = "#D1D5DB";
//     private static final String TEXT_MEDIUM_GRAY = "#9CA3AF";
//     private static final String BORDER_GRAY = "#374151";
//     private static final String CARD_BACKGROUND = "#1F1F1F";
//     private static final String INPUT_BACKGROUND = "#2A2A2A";

//     Stage cbStage;
//     Scene cbScene;

//     public Stage getCbStage() {
//         return cbStage;
//     }

//     public void setCbStage(Stage cbStage) {
//         this.cbStage = cbStage;
//     }

//     public Scene getCbScene() {
//         return cbScene;
//     }

//     public void setCbScene(Scene cbScene) {
//         this.cbScene = cbScene;
//     }

//     Label subtotal;
//     Label tax;
//     Label total;

//     VBox createCustomerBillingPage(Runnable rn, List<Map<String, Object>> selectedProducts) {
//         // Initialize the class fields
//         subtotal = new Label();
//         tax = new Label();
//         total = new Label();

//         // Enhanced Back Button with red theme
//         Button back = createEnhancedButton("← BACK", ACCENT_RED);
//         back.setOnAction(e -> rn.run());

//         // Enhanced Top Bar with dark theme
//         VBox topBarSection = createEnhancedTopBar(back);

//         // Enhanced Customer Information Section with dark theme
//         VBox customerSection = createEnhancedCustomerInfoSection();

//         // Enhanced Product List Section with dark theme
//         VBox productSection = createEnhancedProductListSection(selectedProducts);

//         // Enhanced Billing Summary Section with dark theme
//         VBox billingSummarySection = createEnhancedBillingSummarySection();

//         // Enhanced Action Buttons with red theme
//         HBox actionButtons = createEnhancedActionButtons(selectedProducts);

//         // Main Content Container with dark theme
//         VBox contentContainer = new VBox(30);
//         contentContainer.getChildren().addAll(
//                 customerSection,
//                 productSection,
//                 billingSummarySection,
//                 actionButtons);
//         contentContainer.setPadding(new Insets(30));
//         contentContainer.setAlignment(Pos.CENTER);

//         // Enhanced Scroll Container with dark theme
//         ScrollPane mainScroll = new ScrollPane(contentContainer);
//         mainScroll.setFitToWidth(true);
//         mainScroll.setStyle(
//                 "-fx-background-color: transparent;" +
//                         "-fx-background: transparent;");
//         mainScroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);

//         // Enhanced Root Container with dark theme
//         VBox root = new VBox();
//         root.setStyle(
//                 "-fx-background-color: linear-gradient(to bottom, " + PRIMARY_BLACK + " 0%, " +
//                         SECONDARY_BLACK + " 50%, " + PRIMARY_BLACK + " 100%);");

//         root.getChildren().addAll(topBarSection, mainScroll);

//         // Simple page fade-in animation
//         FadeTransition fadeIn = new FadeTransition(Duration.millis(800), root);
//         fadeIn.setFromValue(0.0);
//         fadeIn.setToValue(1.0);
//         fadeIn.play();

//         return root;
//     }

//     private VBox createEnhancedTopBar(Button back) {
//         VBox topBarSection = new VBox(20);
//         topBarSection.setPadding(new Insets(30, 40, 20, 40));

//         // Enhanced Back Button Row with dark theme
//         HBox backRow = new HBox();
//         backRow.setAlignment(Pos.CENTER_LEFT);

//         Region spacer = new Region();
//         HBox.setHgrow(spacer, Priority.ALWAYS);

//         // Enhanced Billing Status Badge with red theme
//         Label statusBadge = new Label("💳 Billing Active");
//         statusBadge.setStyle(
//                 "-fx-background-color: " + ACCENT_RED + ";" +
//                         "-fx-text-fill: " + TEXT_WHITE + ";" +
//                         "-fx-padding: 8 16 8 16;" +
//                         "-fx-background-radius: 15;" +
//                         "-fx-font-size: 12px;" +
//                         "-fx-font-weight: bold;" +
//                         "-fx-font-family: 'Segoe UI', 'Arial';" +
//                         "-fx-effect: dropshadow(gaussian, " + DARK_RED + ", 5, 0.3, 0, 2);");

//         backRow.getChildren().addAll(back, spacer, statusBadge);

//         // Enhanced Title Section with dark theme
//         VBox titleSection = new VBox(15);
//         titleSection.setAlignment(Pos.CENTER);

//         // Enhanced Billing Icon with red glow
//         Text billingIcon = new Text("💳");
//         billingIcon.setStyle(
//                 "-fx-font-size: 40px;" +
//                         "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 8, 0.3, 0, 0);");

//         // Simple icon hover animation
//         ScaleTransition iconScale = new ScaleTransition(Duration.millis(200), billingIcon);
//         billingIcon.setOnMouseEntered(e -> {
//             iconScale.setToX(1.1);
//             iconScale.setToY(1.1);
//             iconScale.play();
//         });
//         billingIcon.setOnMouseExited(e -> {
//             iconScale.setToX(1.0);
//             iconScale.setToY(1.0);
//             iconScale.play();
//         });

//         // Enhanced Title with white text
//         Text title = new Text("Customer Billing");
//         title.setStyle(
//                 "-fx-font-family: 'Segoe UI', 'Arial';" +
//                         "-fx-font-weight: bold;" +
//                         "-fx-font-size: 32px;" +
//                         "-fx-fill: " + TEXT_WHITE + ";" +
//                         "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 5, 0.5, 2, 2);");

//         // Enhanced Subtitle with light gray text
//         Text subtitle = new Text("Complete your order with secure billing");
//         subtitle.setStyle(
//                 "-fx-font-family: 'Segoe UI', 'Arial';" +
//                         "-fx-font-size: 16px;" +
//                         "-fx-fill: " + TEXT_LIGHT_GRAY + ";");

//         // Enhanced underline with red gradient
//         Region underline = new Region();
//         underline.setPrefHeight(3);
//         underline.setPrefWidth(200);
//         underline.setStyle(
//                 "-fx-background-color: linear-gradient(to right, " + ACCENT_RED + ", " + BRIGHT_RED + ");" +
//                         "-fx-background-radius: 2;");

//         // Simple underline animation
//         ScaleTransition underlineScale = new ScaleTransition(Duration.millis(800), underline);
//         underlineScale.setFromX(0.0);
//         underlineScale.setToX(1.0);
//         underlineScale.setDelay(Duration.millis(300));
//         underlineScale.play();

//         titleSection.getChildren().addAll(billingIcon, title, underline, subtitle);
//         topBarSection.getChildren().addAll(backRow, titleSection);

//         return topBarSection;
//     }

//     private VBox createEnhancedCustomerInfoSection() {
//         Label sectionTitle = new Label("👤 Customer Information");
//         sectionTitle.setStyle(
//                 "-fx-font-size: 20px;" +
//                         "-fx-font-weight: bold;" +
//                         "-fx-text-fill: " + TEXT_WHITE + ";" +
//                         "-fx-padding: 0 0 15 0;" +
//                         "-fx-font-family: 'Segoe UI', 'Arial';");

//         // Enhanced Customer Name with dark theme
//         Label customerName = new Label("Full Name");
//         customerName.setStyle(getEnhancedFieldLabelStyle());
//         // TextField customerNameField = createEnhancedTextField("Enter customer name");
//         TextField customerNameField = createEnhancedTextField("Enter Customer name : "+LoginModelUser.getUsername());

//         // Enhanced Customer Phone with dark theme
//         Label customerPhn = new Label("Phone Number");
//         customerPhn.setStyle(getEnhancedFieldLabelStyle());
//         TextField customerPhnField = createEnhancedTextField("Enter phone number");

//         // Enhanced Customer Address with dark theme
//         Label addressN = new Label("Address");
//         addressN.setStyle(getEnhancedFieldLabelStyle());
//         TextField customeraddressField = createEnhancedTextField("Enter complete address");

//         // Enhanced Payment Method with dark theme
//         Label payLabel = new Label("Payment Method");
//         payLabel.setStyle(getEnhancedFieldLabelStyle());
//         ComboBox<String> paymentMethod = createEnhancedComboBox();
//         paymentMethod.getItems().addAll("Cash", "Credit Card", "UPI", "Net Banking");
//         paymentMethod.setValue("Cash");
//         paymentMethod.setOnAction(e -> {
//             String selected = paymentMethod.getValue();
//             System.out.println("Selected: " + selected);
//         });

//         // Enhanced Form Layout with dark theme
//         GridPane formGrid = new GridPane();
//         formGrid.setHgap(20);
//         formGrid.setVgap(15);
//         formGrid.setPadding(new Insets(20));

//         formGrid.add(customerName, 0, 0);
//         formGrid.add(customerNameField, 1, 0);
//         formGrid.add(customerPhn, 0, 1);
//         formGrid.add(customerPhnField, 1, 1);
//         formGrid.add(addressN, 0, 2);
//         formGrid.add(customeraddressField, 1, 2);
//         formGrid.add(payLabel, 0, 3);
//         formGrid.add(paymentMethod, 1, 3);

//         // Make text fields expand
//         ColumnConstraints col1 = new ColumnConstraints();
//         col1.setMinWidth(150);
//         ColumnConstraints col2 = new ColumnConstraints();
//         col2.setHgrow(Priority.ALWAYS);
//         formGrid.getColumnConstraints().addAll(col1, col2);

//         VBox customerSection = new VBox(sectionTitle, formGrid);
//         customerSection.setStyle(
//                 "-fx-background-color: " + CARD_BACKGROUND + ";" +
//                         "-fx-border-color: " + BORDER_GRAY + ";" +
//                         "-fx-border-width: 1;" +
//                         "-fx-background-radius: 15;" +
//                         "-fx-border-radius: 15;" +
//                         "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.6), 15, 0, 0, 5);" +
//                         "-fx-padding: 25;");

//         return customerSection;
//     }

//     private VBox createEnhancedProductListSection(List<Map<String, Object>> selectedProducts) {
//         Label sectionTitle = new Label("🛍 Order Items");
//         sectionTitle.setStyle(
//                 "-fx-font-size: 20px;" +
//                         "-fx-font-weight: bold;" +
//                         "-fx-text-fill: " + TEXT_WHITE + ";" +
//                         "-fx-padding: 0 0 15 0;" +
//                         "-fx-font-family: 'Segoe UI', 'Arial';");

//         VBox productList = new VBox(15);
//         productList.setPadding(new Insets(20));

//         if (selectedProducts != null) {
//             for (int index = 0; index < selectedProducts.size(); index++) {
//                 Map<String, Object> selectedProduct = selectedProducts.get(index);
//                 String name = selectedProduct.get("Name").toString();
//                 double price = Double.parseDouble(selectedProduct.get("Price").toString());

//                 HBox productItem = createEnhancedProductItem(name, price, productList);

//                 // Simple staggered animation for product items
//                 productItem.setOpacity(0.0);
//                 productItem.setTranslateX(-30);

//                 FadeTransition itemFade = new FadeTransition(Duration.millis(400), productItem);
//                 itemFade.setFromValue(0.0);
//                 itemFade.setToValue(1.0);
//                 itemFade.setDelay(Duration.millis(100 * index));

//                 TranslateTransition itemSlide = new TranslateTransition(Duration.millis(400), productItem);
//                 itemSlide.setFromX(-30);
//                 itemSlide.setToX(0);
//                 itemSlide.setDelay(Duration.millis(100 * index));

//                 ParallelTransition itemAnimation = new ParallelTransition(itemFade, itemSlide);
//                 itemAnimation.play();

//                 productList.getChildren().add(productItem);
//             }
//             updateTotals(productList, subtotal, tax, total);
//         }

//         ScrollPane productScroll = new ScrollPane(productList);
//         productScroll.setFitToWidth(true);
//         productScroll.setPrefHeight(300);
//         productScroll.setStyle(
//                 "-fx-background: transparent;" +
//                         "-fx-background-color: transparent;");

//         VBox productSection = new VBox(sectionTitle, productScroll);
//         productSection.setStyle(
//                 "-fx-background-color: " + CARD_BACKGROUND + ";" +
//                         "-fx-border-color: " + BORDER_GRAY + ";" +
//                         "-fx-border-width: 1;" +
//                         "-fx-background-radius: 15;" +
//                         "-fx-border-radius: 15;" +
//                         "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.6), 15, 0, 0, 5);" +
//                         "-fx-padding: 25;");

//         return productSection;
//     }

//     private HBox createEnhancedProductItem(String name, double price, VBox productList) {
//         // Enhanced Product Name with white text
//         Label nameLabel = new Label(name);
//         nameLabel.setStyle(
//                 "-fx-font-size: 16px;" +
//                         "-fx-font-weight: bold;" +
//                         "-fx-text-fill: " + TEXT_WHITE + ";" +
//                         "-fx-min-width: 200;" +
//                         "-fx-font-family: 'Segoe UI', 'Arial';");

//         // Enhanced Quantity Spinner with dark theme
//         Spinner<Integer> qtySpinner = new Spinner<>(1, 50, 1);
//         qtySpinner.setEditable(true);
//         qtySpinner.setPrefWidth(80);
//         qtySpinner.setStyle(
//                 "-fx-background-color: " + INPUT_BACKGROUND + ";" +
//                         "-fx-border-color: " + BORDER_GRAY + ";" +
//                         "-fx-border-radius: 8;" +
//                         "-fx-background-radius: 8;" +
//                         "-fx-text-fill: " + TEXT_WHITE + ";");

//         qtySpinner.valueProperty().addListener((obs, oldVal, newVal) -> {
//             updateTotals(productList, subtotal, tax, total);
//         });

//         // Enhanced Price Label with red theme
//         Label priceLabel = new Label("Price: ₹" + price);
//         priceLabel.setStyle(
//                 "-fx-font-size: 16px;" +
//                         "-fx-font-weight: bold;" +
//                         "-fx-text-fill: " + BRIGHT_RED + ";" +
//                         "-fx-font-family: 'Segoe UI', 'Arial';");

//         // Enhanced Quantity Label with light gray text
//         Label qtyLabel = new Label("Qty:");
//         qtyLabel.setStyle(
//                 "-fx-font-size: 14px;" +
//                         "-fx-text-fill: " + TEXT_LIGHT_GRAY + ";" +
//                         "-fx-font-weight: bold;" +
//                         "-fx-font-family: 'Segoe UI', 'Arial';");

//         HBox qtyBox = new HBox(5, qtyLabel, qtySpinner);
//         qtyBox.setAlignment(Pos.CENTER_LEFT);

//         Region spacer = new Region();
//         HBox.setHgrow(spacer, Priority.ALWAYS);

//         HBox itemRow = new HBox(20, nameLabel, qtyBox, spacer, priceLabel);
//         itemRow.setAlignment(Pos.CENTER_LEFT);
//         itemRow.setPadding(new Insets(15));
//         itemRow.setStyle(
//                 "-fx-background-color: " + MEDIUM_GRAY + ";" +
//                         "-fx-background-radius: 10;" +
//                         "-fx-border-color: " + BORDER_GRAY + ";" +
//                         "-fx-border-radius: 10;" +
//                         "-fx-border-width: 1;" +
//                         "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 5, 0, 0, 2);");

//         // Enhanced hover effect
//         ScaleTransition itemScale = new ScaleTransition(Duration.millis(150), itemRow);

//         itemRow.setOnMouseEntered(e -> {
//             itemRow.setStyle(
//                     "-fx-background-color: " + LIGHT_GRAY + ";" +
//                             "-fx-background-radius: 10;" +
//                             "-fx-border-color: " + ACCENT_RED + ";" +
//                             "-fx-border-radius: 10;" +
//                             "-fx-border-width: 2;" +
//                             "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 8, 0.3, 0, 3);");
//             itemScale.setToX(1.02);
//             itemScale.setToY(1.02);
//             itemScale.play();
//         });

//         itemRow.setOnMouseExited(e -> {
//             itemRow.setStyle(
//                     "-fx-background-color: " + MEDIUM_GRAY + ";" +
//                             "-fx-background-radius: 10;" +
//                             "-fx-border-color: " + BORDER_GRAY + ";" +
//                             "-fx-border-radius: 10;" +
//                             "-fx-border-width: 1;" +
//                             "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 5, 0, 0, 2);");
//             itemScale.setToX(1.0);
//             itemScale.setToY(1.0);
//             itemScale.play();
//         });

//         return itemRow;
//     }

//     private VBox createEnhancedBillingSummarySection() {
//         Label sectionTitle = new Label("💰 Billing Summary");
//         sectionTitle.setStyle(
//                 "-fx-font-size: 20px;" +
//                         "-fx-font-weight: bold;" +
//                         "-fx-text-fill: " + TEXT_WHITE + ";" +
//                         "-fx-padding: 0 0 15 0;" +
//                         "-fx-font-family: 'Segoe UI', 'Arial';");

//         // Enhanced summary labels with dark theme
//         subtotal.setStyle(
//                 "-fx-font-size: 16px;" +
//                         "-fx-text-fill: " + TEXT_LIGHT_GRAY + ";" +
//                         "-fx-padding: 8;" +
//                         "-fx-font-family: 'Segoe UI', 'Arial';");

//         tax.setStyle(
//                 "-fx-font-size: 16px;" +
//                         "-fx-text-fill: " + TEXT_LIGHT_GRAY + ";" +
//                         "-fx-padding: 8;" +
//                         "-fx-font-family: 'Segoe UI', 'Arial';");

//         total.setStyle(
//                 "-fx-font-size: 20px;" +
//                         "-fx-font-weight: bold;" +
//                         "-fx-text-fill: " + BRIGHT_RED + ";" +
//                         "-fx-padding: 8;" +
//                         "-fx-background-color: " + MEDIUM_GRAY + ";" +
//                         "-fx-background-radius: 8;" +
//                         "-fx-font-family: 'Segoe UI', 'Arial';");

//         // Enhanced separator with dark theme
//         Separator separator = new Separator();
//         separator.setStyle("-fx-background-color: " + BORDER_GRAY + ";");

//         VBox summaryContent = new VBox(10, subtotal, tax, separator, total);
//         summaryContent.setPadding(new Insets(20));
//         summaryContent.setAlignment(Pos.CENTER_RIGHT);

//         VBox billingSummarySection = new VBox(sectionTitle, summaryContent);
//         billingSummarySection.setStyle(
//                 "-fx-background-color: " + CARD_BACKGROUND + ";" +
//                         "-fx-border-color: " + BORDER_GRAY + ";" +
//                         "-fx-border-width: 1;" +
//                         "-fx-background-radius: 15;" +
//                         "-fx-border-radius: 15;" +
//                         "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.6), 15, 0, 0, 5);" +
//                         "-fx-padding: 25;");

//         return billingSummarySection;
//     }

//     private HBox createEnhancedActionButtons(List<Map<String, Object>> selectedProducts) {
//         Button printBtn = createEnhancedButton("🖨 Print Invoice", MEDIUM_GRAY);
//         Button confirmBtn = createEnhancedButton("✅ Confirm Order", ACCENT_RED);

//         // Preserving original confirm button functionality
//         confirmBtn.setOnAction(e -> {
//             // Get all form fields from the customer section
//             VBox root = (VBox) confirmBtn.getScene().getRoot();
//             ScrollPane mainScroll = (ScrollPane) root.getChildren().get(1);
//             VBox contentContainer = (VBox) mainScroll.getContent();
//             VBox customerSection = (VBox) contentContainer.getChildren().get(0);
//             GridPane formGrid = (GridPane) customerSection.getChildren().get(1);

//             TextField customerNameField = (TextField) formGrid.getChildren().get(1);
//             TextField customerPhnField = (TextField) formGrid.getChildren().get(3);
//             TextField customeraddressField = (TextField) formGrid.getChildren().get(5);
//             ComboBox<String> paymentMethod = (ComboBox<String>) formGrid.getChildren().get(7);

//             // Step 1: Fetch Customer Info
//             BillingModel bm = new BillingModel();
//             bm.setName(customerNameField.getText());
//             bm.setAddress(customeraddressField.getText());
//             bm.setMethod(paymentMethod.getValue());
//             bm.setPhone(customerPhnField.getText());

//             // Step 2: Prepare Product Items List and Totals
//             VBox productSection = (VBox) contentContainer.getChildren().get(1);
//             ScrollPane productScroll = (ScrollPane) productSection.getChildren().get(1);
//             VBox productList = (VBox) productScroll.getContent();

//             List<Map<String, Object>> items = new ArrayList<>();
//             double subtotalVal = 0.0;

//             for (int i = 0; i < productList.getChildren().size(); i++) {
//                 HBox row = (HBox) productList.getChildren().get(i);
//                 Label nameLabel = (Label) row.getChildren().get(0);
//                 HBox qtyBox = (HBox) row.getChildren().get(1);
//                 Spinner<Integer> qtySpinner = (Spinner<Integer>) qtyBox.getChildren().get(1);
//                 Label priceLabel = (Label) row.getChildren().get(3);

//                 String itemName = nameLabel.getText();
//                 int qty = qtySpinner.getValue();
//                 double price = Double.parseDouble(priceLabel.getText().replace("Price: ₹", ""));

//                 // Get corresponding product map from CartManager
//                 Map<String, Object> selected = null;
//                 for (Map<String, Object> product : CartManager.getCartItems()) {
//                     if (product.get("Name").toString().equals(itemName)) {
//                         selected = product;
//                         break;
//                     }
//                 }

//                 // Dynamically fetch vendor from product map
//                 String vendor = selected != null && selected.get("Vendor") != null
//                         ? selected.get("Vendor").toString()
//                         : "Unknown";

//                 Map<String, Object> item = new HashMap<>();
//                 item.put("name", itemName);
//                 item.put("quantity", qty);
//                 item.put("price", price);
//                 item.put("vendor", vendor);
//                 items.add(item);

//                 subtotalVal += qty * price;
//             }

//             // Step 3: Tax & Total
//             double taxVal = subtotalVal * 0.18;
//             double totalVal = subtotalVal + taxVal;

//             // Step 4: Generate Unique IDs
//             String orderId = "ORD" + System.currentTimeMillis();
//             String txnId = "TXN" + UUID.randomUUID().toString().substring(0, 6).toUpperCase();
//             String date = java.time.LocalDate.now().toString();

//             // Step 4.5: Get vendor/company name from first item (assumes all items from one
//             // vendor)
//             String companyName = "Unknown";
//             if (!items.isEmpty() && selectedProducts != null && !selectedProducts.isEmpty()) {
//                 Object vendorValue = selectedProducts.get(0).get("CompanyName");
//                 if (vendorValue != null) {
//                     companyName = vendorValue.toString();
//                 }
//             }

//             // Step 5: Upload to Firestore
//             Database.addOrder(orderId, txnId, bm.getName(), bm.getPhone(), bm.getAddress(), bm.getMethod(),
//                     subtotalVal, taxVal, totalVal, date, items, companyName, LoginModelUser.getEmail());

//             Map<String, Object> log = new HashMap<>();
//             log.put("timestamp", System.currentTimeMillis());
//             log.put("type", "order");
//             log.put("description", "Order placed: " + orderId);
//             log.put("company", companyName);

//             Database.addInventoryLog(companyName, log);

//         });

//         HBox buttons = new HBox(20, printBtn, confirmBtn);
//         buttons.setAlignment(Pos.CENTER);
//         buttons.setPadding(new Insets(20));

//         return buttons;
//     }

//     // Enhanced Helper Methods with dark theme
//     private String getEnhancedFieldLabelStyle() {
//         return "-fx-font-size: 14px;" +
//                 "-fx-font-weight: bold;" +
//                 "-fx-text-fill: " + TEXT_WHITE + ";" +
//                 "-fx-font-family: 'Segoe UI', 'Arial';";
//     }

//     private TextField createEnhancedTextField(String promptText) {
//         TextField textField = new TextField();
//         textField.setPromptText(promptText);
//         textField.setStyle(
//                 "-fx-background-color: " + INPUT_BACKGROUND + ";" +
//                         "-fx-border-color: " + BORDER_GRAY + ";" +
//                         "-fx-border-radius: 8;" +
//                         "-fx-background-radius: 8;" +
//                         "-fx-padding: 12;" +
//                         "-fx-font-size: 14px;" +
//                         "-fx-text-fill: " + TEXT_WHITE + ";" +
//                         "-fx-prompt-text-fill: " + TEXT_MEDIUM_GRAY + ";" +
//                         "-fx-pref-width: 300;" +
//                         "-fx-font-family: 'Segoe UI', 'Arial';");

//         ScaleTransition fieldScale = new ScaleTransition(Duration.millis(150), textField);

//         textField.focusedProperty().addListener((obs, oldVal, newVal) -> {
//             if (newVal) {
//                 textField.setStyle(
//                         "-fx-background-color: " + MEDIUM_GRAY + ";" +
//                                 "-fx-border-color: " + ACCENT_RED + ";" +
//                                 "-fx-border-radius: 8;" +
//                                 "-fx-background-radius: 8;" +
//                                 "-fx-padding: 12;" +
//                                 "-fx-font-size: 14px;" +
//                                 "-fx-text-fill: " + TEXT_WHITE + ";" +
//                                 "-fx-prompt-text-fill: " + TEXT_LIGHT_GRAY + ";" +
//                                 "-fx-pref-width: 300;" +
//                                 "-fx-border-width: 2;" +
//                                 "-fx-font-family: 'Segoe UI', 'Arial';" +
//                                 "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 5, 0.3, 0, 2);");
//                 fieldScale.setToX(1.02);
//                 fieldScale.setToY(1.02);
//                 fieldScale.play();
//             } else {
//                 textField.setStyle(
//                         "-fx-background-color: " + INPUT_BACKGROUND + ";" +
//                                 "-fx-border-color: " + BORDER_GRAY + ";" +
//                                 "-fx-border-radius: 8;" +
//                                 "-fx-background-radius: 8;" +
//                                 "-fx-padding: 12;" +
//                                 "-fx-font-size: 14px;" +
//                                 "-fx-text-fill: " + TEXT_WHITE + ";" +
//                                 "-fx-prompt-text-fill: " + TEXT_MEDIUM_GRAY + ";" +
//                                 "-fx-pref-width: 300;" +
//                                 "-fx-font-family: 'Segoe UI', 'Arial';");
//                 fieldScale.setToX(1.0);
//                 fieldScale.setToY(1.0);
//                 fieldScale.play();
//             }
//         });

//         return textField;
//     }

//     private ComboBox<String> createEnhancedComboBox() {
//         ComboBox<String> comboBox = new ComboBox<>();
//         comboBox.setStyle(
//                 "-fx-background-color: " + INPUT_BACKGROUND + ";" +
//                         "-fx-border-color: " + BORDER_GRAY + ";" +
//                         "-fx-border-radius: 8;" +
//                         "-fx-background-radius: 8;" +
//                         "-fx-padding: 8;" +
//                         "-fx-font-size: 14px;" +
//                         "-fx-text-fill: " + TEXT_WHITE + ";" +
//                         "-fx-pref-width: 300;" +
//                         "-fx-font-family: 'Segoe UI', 'Arial';");

//         ScaleTransition comboScale = new ScaleTransition(Duration.millis(150), comboBox);

//         comboBox.setOnMouseEntered(e -> {
//             comboBox.setStyle(
//                     "-fx-background-color: " + MEDIUM_GRAY + ";" +
//                             "-fx-border-color: " + ACCENT_RED + ";" +
//                             "-fx-border-radius: 8;" +
//                             "-fx-background-radius: 8;" +
//                             "-fx-padding: 8;" +
//                             "-fx-font-size: 14px;" +
//                             "-fx-text-fill: " + TEXT_WHITE + ";" +
//                             "-fx-pref-width: 300;" +
//                             "-fx-font-family: 'Segoe UI', 'Arial';" +
//                             "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 5, 0.3, 0, 2);");
//             comboScale.setToX(1.02);
//             comboScale.setToY(1.02);
//             comboScale.play();
//         });

//         comboBox.setOnMouseExited(e -> {
//             if (!comboBox.isFocused()) {
//                 comboBox.setStyle(
//                         "-fx-background-color: " + INPUT_BACKGROUND + ";" +
//                                 "-fx-border-color: " + BORDER_GRAY + ";" +
//                                 "-fx-border-radius: 8;" +
//                                 "-fx-background-radius: 8;" +
//                                 "-fx-padding: 8;" +
//                                 "-fx-font-size: 14px;" +
//                                 "-fx-text-fill: " + TEXT_WHITE + ";" +
//                                 "-fx-pref-width: 300;" +
//                                 "-fx-font-family: 'Segoe UI', 'Arial';");
//                 comboScale.setToX(1.0);
//                 comboScale.setToY(1.0);
//                 comboScale.play();
//             }
//         });

//         return comboBox;
//     }

//     private Button createEnhancedButton(String text, String color) {
//         Button button = new Button(text);
//         button.setStyle(
//                 "-fx-background-color: " + color + ";" +
//                         "-fx-text-fill: " + TEXT_WHITE + ";" +
//                         "-fx-font-weight: bold;" +
//                         "-fx-font-size: 14px;" +
//                         "-fx-font-family: 'Segoe UI', 'Arial';" +
//                         "-fx-padding: 15 30 15 30;" +
//                         "-fx-background-radius: 8;" +
//                         "-fx-border-radius: 8;" +
//                         "-fx-cursor: hand;" +
//                         "-fx-min-width: 150;" +
//                         "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.5), 8, 0, 0, 3);");

//         ScaleTransition buttonScale = new ScaleTransition(Duration.millis(150), button);
//         TranslateTransition buttonFloat = new TranslateTransition(Duration.millis(150), button);

//         button.setOnMouseEntered(e -> {
//             button.setStyle(
//                     "-fx-background-color: " + BRIGHT_RED + ";" +
//                             "-fx-text-fill: " + TEXT_WHITE + ";" +
//                             "-fx-font-weight: bold;" +
//                             "-fx-font-size: 14px;" +
//                             "-fx-font-family: 'Segoe UI', 'Arial';" +
//                             "-fx-padding: 15 30 15 30;" +
//                             "-fx-background-radius: 8;" +
//                             "-fx-border-radius: 8;" +
//                             "-fx-cursor: hand;" +
//                             "-fx-min-width: 150;" +
//                             "-fx-effect: dropshadow(gaussian, " + DARK_RED + ", 12, 0.4, 0, 4);");
//             buttonScale.setToX(1.05);
//             buttonScale.setToY(1.05);
//             buttonFloat.setToY(-2);
//             buttonScale.play();
//             buttonFloat.play();
//         });

//         button.setOnMouseExited(e -> {
//             button.setStyle(
//                     "-fx-background-color: " + color + ";" +
//                             "-fx-text-fill: " + TEXT_WHITE + ";" +
//                             "-fx-font-weight: bold;" +
//                             "-fx-font-size: 14px;" +
//                             "-fx-font-family: 'Segoe UI', 'Arial';" +
//                             "-fx-padding: 15 30 15 30;" +
//                             "-fx-background-radius: 8;" +
//                             "-fx-border-radius: 8;" +
//                             "-fx-cursor: hand;" +
//                             "-fx-min-width: 150;" +
//                             "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.5), 8, 0, 0, 3);");
//             buttonScale.setToX(1.0);
//             buttonScale.setToY(1.0);
//             buttonFloat.setToY(0);
//             buttonScale.play();
//             buttonFloat.play();
//         });

//         return button;
//     }

//     void updateTotals(VBox productList, Label subtotal, Label tax, Label total) {
//         double subtotalVal = 0.0;
//         for (int i = 0; i < productList.getChildren().size(); i++) {
//             HBox row = (HBox) productList.getChildren().get(i);
//             HBox qtyBox = (HBox) row.getChildren().get(1);
//             Spinner<Integer> qtySpinner = (Spinner<Integer>) qtyBox.getChildren().get(1);
//             Label priceLabel = (Label) row.getChildren().get(3);

//             int qty = qtySpinner.getValue();
//             double price = Double.parseDouble(priceLabel.getText().replace("Price: ₹", ""));
//             subtotalVal += qty * price;
//         }

//         double taxVal = subtotalVal * 0.18;
//         double totalVal = subtotalVal + taxVal;

//         subtotal.setText("Subtotal: ₹" + String.format("%.2f", subtotalVal));

//         tax.setText("Tax (18%): ₹" + String.format("%.2f", taxVal));
//         total.setText("Total: ₹" + String.format("%.2f", totalVal));
//     }
// }

import javafx.animation.*;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*; // This imports javafx.scene.control.TextField
import javafx.scene.layout.*;
import javafx.scene.text.Text;
import javafx.stage.DirectoryChooser;
import javafx.stage.Stage;
import javafx.util.Duration;

import com.hardify.Model.BillingModel;
import com.hardify.Model.CartManager;
import com.hardify.Model.LoginModelUser;
import com.hardify.controller.Database;
// iText PDF imports
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;
// import com.itextpdf.text.pdf.TextField; // REMOVED: This caused the conflict
import java.io.FileOutputStream;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.List;
import java.io.File;

public class CustomerBillingPage {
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

        Stage cbStage;
        Scene cbScene;

        // Store references to form fields for PDF generation
        private javafx.scene.control.TextField customerNameField; // Explicitly use JavaFX TextField
        private javafx.scene.control.TextField customerPhnField; // Explicitly use JavaFX TextField
        private javafx.scene.control.TextField customeraddressField; // Explicitly use JavaFX TextField
        private ComboBox<String> paymentMethod;
        private VBox productList;

        public Stage getCbStage() {
                return cbStage;
        }

        public void setCbStage(Stage cbStage) {
                this.cbStage = cbStage;
        }

        public Scene getCbScene() {
                return cbScene;
        }

        public void setCbScene(Scene cbScene) {
                this.cbScene = cbScene;
        }

        Label subtotal;
        Label tax;
        Label total;

        VBox createCustomerBillingPage(Runnable rn, List<Map<String, Object>> selectedProducts) {
                // Initialize the class fields
                subtotal = new Label();
                tax = new Label();
                total = new Label();

                // Enhanced Back Button with red theme
                Button back = createEnhancedButton("← BACK", ACCENT_RED);
                back.setOnAction(e -> rn.run());

                // Enhanced Top Bar with dark theme
                VBox topBarSection = createEnhancedTopBar(back);

                // Enhanced Customer Information Section with dark theme
                VBox customerSection = createEnhancedCustomerInfoSection();

                // Enhanced Product List Section with dark theme
                VBox productSection = createEnhancedProductListSection(selectedProducts);

                // Enhanced Billing Summary Section with dark theme
                VBox billingSummarySection = createEnhancedBillingSummarySection();

                // Enhanced Action Buttons with red theme
                HBox actionButtons = createEnhancedActionButtons(selectedProducts);

                // Main Content Container with dark theme
                VBox contentContainer = new VBox(30);
                contentContainer.getChildren().addAll(
                                customerSection,
                                productSection,
                                billingSummarySection,
                                actionButtons);
                contentContainer.setPadding(new Insets(30));
                contentContainer.setAlignment(Pos.CENTER);

                // Enhanced Scroll Container with dark theme
                ScrollPane mainScroll = new ScrollPane(contentContainer);
                mainScroll.setFitToWidth(true);
                mainScroll.setStyle(
                                "-fx-background-color: transparent;" +
                                                "-fx-background: transparent;");
                mainScroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);

                // Enhanced Root Container with dark theme
                VBox root = new VBox();
                root.setStyle(
                                "-fx-background-color: linear-gradient(to bottom, " + PRIMARY_BLACK + " 0%, " +
                                                SECONDARY_BLACK + " 50%, " + PRIMARY_BLACK + " 100%);");
                root.getChildren().addAll(topBarSection, mainScroll);

                // Simple page fade-in animation
                FadeTransition fadeIn = new FadeTransition(Duration.millis(800), root);
                fadeIn.setFromValue(0.0);
                fadeIn.setToValue(1.0);
                fadeIn.play();

                return root;
        }

        private VBox createEnhancedTopBar(Button back) {
                VBox topBarSection = new VBox(20);
                topBarSection.setPadding(new Insets(30, 40, 20, 40));

                // Enhanced Back Button Row with dark theme
                HBox backRow = new HBox();
                backRow.setAlignment(Pos.CENTER_LEFT);
                Region spacer = new Region();
                HBox.setHgrow(spacer, Priority.ALWAYS);

                // Enhanced Billing Status Badge with red theme
                Label statusBadge = new Label("💳 Billing Active");
                statusBadge.setStyle(
                                "-fx-background-color: " + ACCENT_RED + ";" +
                                                "-fx-text-fill: " + TEXT_WHITE + ";" +
                                                "-fx-padding: 8 16 8 16;" +
                                                "-fx-background-radius: 15;" +
                                                "-fx-font-size: 12px;" +
                                                "-fx-font-weight: bold;" +
                                                "-fx-font-family: 'Segoe UI', 'Arial';" +
                                                "-fx-effect: dropshadow(gaussian, " + DARK_RED + ", 5, 0.3, 0, 2);");

                backRow.getChildren().addAll(back, spacer, statusBadge);

                // Enhanced Title Section with dark theme
                VBox titleSection = new VBox(15);
                titleSection.setAlignment(Pos.CENTER);

                // Enhanced Billing Icon with red glow
                Text billingIcon = new Text("💳");
                billingIcon.setStyle(
                                "-fx-font-size: 40px;" +
                                                "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 8, 0.3, 0, 0);");

                // Simple icon hover animation
                ScaleTransition iconScale = new ScaleTransition(Duration.millis(200), billingIcon);
                billingIcon.setOnMouseEntered(e -> {
                        iconScale.setToX(1.1);
                        iconScale.setToY(1.1);
                        iconScale.play();
                });
                billingIcon.setOnMouseExited(e -> {
                        iconScale.setToX(1.0);
                        iconScale.setToY(1.0);
                        iconScale.play();
                });

                // Enhanced Title with white text
                Text title = new Text("Customer Billing");
                title.setStyle(
                                "-fx-font-family: 'Segoe UI', 'Arial';" +
                                                "-fx-font-weight: bold;" +
                                                "-fx-font-size: 32px;" +
                                                "-fx-fill: " + TEXT_WHITE + ";" +
                                                "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 5, 0.5, 2, 2);");

                // Enhanced Subtitle with light gray text
                Text subtitle = new Text("Complete your order with secure billing");
                subtitle.setStyle(
                                "-fx-font-family: 'Segoe UI', 'Arial';" +
                                                "-fx-font-size: 16px;" +
                                                "-fx-fill: " + TEXT_LIGHT_GRAY + ";");

                // Enhanced underline with red gradient
                Region underline = new Region();
                underline.setPrefHeight(3);
                underline.setPrefWidth(200);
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

                titleSection.getChildren().addAll(billingIcon, title, underline, subtitle);
                topBarSection.getChildren().addAll(backRow, titleSection);

                return topBarSection;
        }

        private VBox createEnhancedCustomerInfoSection() {
                Label sectionTitle = new Label("👤 Customer Information");
                sectionTitle.setStyle(
                                "-fx-font-size: 20px;" +
                                                "-fx-font-weight: bold;" +
                                                "-fx-text-fill: " + TEXT_WHITE + ";" +
                                                "-fx-padding: 0 0 15 0;" +
                                                "-fx-font-family: 'Segoe UI', 'Arial';");

                // Enhanced Customer Name with dark theme
                Label customerName = new Label("Full Name");
                customerName.setStyle(getEnhancedFieldLabelStyle());
                // Re-added LoginModelUser.getUsername() as per your request
                customerNameField = createEnhancedTextField("Enter Customer name : " + LoginModelUser.getUsername());

                // Enhanced Customer Phone with dark theme
                Label customerPhn = new Label("Phone Number");
                customerPhn.setStyle(getEnhancedFieldLabelStyle());
                customerPhnField = createEnhancedTextField("Enter phone number");

                // Enhanced Customer Address with dark theme
                Label addressN = new Label("Address");
                addressN.setStyle(getEnhancedFieldLabelStyle());
                customeraddressField = createEnhancedTextField("Enter complete address");

                // Enhanced Payment Method with dark theme
                Label payLabel = new Label("Payment Method");
                payLabel.setStyle(getEnhancedFieldLabelStyle());
                paymentMethod = createEnhancedComboBox();
                paymentMethod.getItems().addAll("Cash", "Credit Card", "UPI", "Net Banking");
                paymentMethod.setValue("Cash");
                paymentMethod.setOnAction(e -> {
                        String selected = paymentMethod.getValue();
                        System.out.println("Selected: " + selected);
                });

                // Enhanced Form Layout with dark theme
                GridPane formGrid = new GridPane();
                formGrid.setHgap(20);
                formGrid.setVgap(15);
                formGrid.setPadding(new Insets(20));

                formGrid.add(customerName, 0, 0);
                formGrid.add(customerNameField, 1, 0);
                formGrid.add(customerPhn, 0, 1);
                formGrid.add(customerPhnField, 1, 1);
                formGrid.add(addressN, 0, 2);
                formGrid.add(customeraddressField, 1, 2);
                formGrid.add(payLabel, 0, 3);
                formGrid.add(paymentMethod, 1, 3);

                // Make text fields expand
                ColumnConstraints col1 = new ColumnConstraints();
                col1.setMinWidth(150);
                ColumnConstraints col2 = new ColumnConstraints();
                col2.setHgrow(Priority.ALWAYS);
                formGrid.getColumnConstraints().addAll(col1, col2);

                VBox customerSection = new VBox(sectionTitle, formGrid);
                customerSection.setStyle(
                                "-fx-background-color: " + CARD_BACKGROUND + ";" +
                                                "-fx-border-color: " + BORDER_GRAY + ";" +
                                                "-fx-border-width: 1;" +
                                                "-fx-background-radius: 15;" +
                                                "-fx-border-radius: 15;" +
                                                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.6), 15, 0, 0, 5);" +
                                                "-fx-padding: 25;");

                return customerSection;
        }

        private VBox createEnhancedProductListSection(List<Map<String, Object>> selectedProducts) {
                Label sectionTitle = new Label("🛍 Order Items");
                sectionTitle.setStyle(
                                "-fx-font-size: 20px;" +
                                                "-fx-font-weight: bold;" +
                                                "-fx-text-fill: " + TEXT_WHITE + ";" +
                                                "-fx-padding: 0 0 15 0;" +
                                                "-fx-font-family: 'Segoe UI', 'Arial';");

                productList = new VBox(15);
                productList.setPadding(new Insets(20));

                if (selectedProducts != null) {
                        for (int index = 0; index < selectedProducts.size(); index++) {
                                Map<String, Object> selectedProduct = selectedProducts.get(index);
                                String name = selectedProduct.get("Name").toString();
                                double price = Double.parseDouble(selectedProduct.get("Price").toString());

                                HBox productItem = createEnhancedProductItem(name, price, productList);

                                // Simple staggered animation for product items
                                productItem.setOpacity(0.0);
                                productItem.setTranslateX(-30);

                                FadeTransition itemFade = new FadeTransition(Duration.millis(400), productItem);
                                itemFade.setFromValue(0.0);
                                itemFade.setToValue(1.0);
                                itemFade.setDelay(Duration.millis(100 * index));

                                TranslateTransition itemSlide = new TranslateTransition(Duration.millis(400),
                                                productItem);
                                itemSlide.setFromX(-30);
                                itemSlide.setToX(0);
                                itemSlide.setDelay(Duration.millis(100 * index));

                                ParallelTransition itemAnimation = new ParallelTransition(itemFade, itemSlide);
                                itemAnimation.play();

                                productList.getChildren().add(productItem);
                        }
                        updateTotals(productList, subtotal, tax, total);
                }

                ScrollPane productScroll = new ScrollPane(productList);
                productScroll.setFitToWidth(true);
                productScroll.setPrefHeight(300);
                productScroll.setStyle(
                                "-fx-background: transparent;" +
                                                "-fx-background-color: transparent;");

                VBox productSection = new VBox(sectionTitle, productScroll);
                productSection.setStyle(
                                "-fx-background-color: " + CARD_BACKGROUND + ";" +
                                                "-fx-border-color: " + BORDER_GRAY + ";" +
                                                "-fx-border-width: 1;" +
                                                "-fx-background-radius: 15;" +
                                                "-fx-border-radius: 15;" +
                                                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.6), 15, 0, 0, 5);" +
                                                "-fx-padding: 25;");

                return productSection;
        }

        private HBox createEnhancedProductItem(String name, double price, VBox productList) {
                // Enhanced Product Name with white text
                Label nameLabel = new Label(name);
                nameLabel.setStyle(
                                "-fx-font-size: 16px;" +
                                                "-fx-font-weight: bold;" +
                                                "-fx-text-fill: " + TEXT_WHITE + ";" +
                                                "-fx-min-width: 200;" +
                                                "-fx-font-family: 'Segoe UI', 'Arial';");

                // Enhanced Quantity Spinner with dark theme
                Spinner<Integer> qtySpinner = new Spinner<>(1, 50, 1);
                qtySpinner.setEditable(true);
                qtySpinner.setPrefWidth(80);
                qtySpinner.setStyle(
                                "-fx-background-color: " + INPUT_BACKGROUND + ";" +
                                                "-fx-border-color: " + BORDER_GRAY + ";" +
                                                "-fx-border-radius: 8;" +
                                                "-fx-background-radius: 8;" +
                                                "-fx-text-fill: " + TEXT_WHITE + ";");

                qtySpinner.valueProperty().addListener((obs, oldVal, newVal) -> {
                        updateTotals(productList, subtotal, tax, total);
                });

                // Enhanced Price Label with red theme
                Label priceLabel = new Label("Price: ₹" + price);
                priceLabel.setStyle(
                                "-fx-font-size: 16px;" +
                                                "-fx-font-weight: bold;" +
                                                "-fx-text-fill: " + BRIGHT_RED + ";" +
                                                "-fx-font-family: 'Segoe UI', 'Arial';");

                // Enhanced Quantity Label with light gray text
                Label qtyLabel = new Label("Qty:");
                qtyLabel.setStyle(
                                "-fx-font-size: 14px;" +
                                                "-fx-text-fill: " + TEXT_LIGHT_GRAY + ";" +
                                                "-fx-font-weight: bold;" +
                                                "-fx-font-family: 'Segoe UI', 'Arial';");

                HBox qtyBox = new HBox(5, qtyLabel, qtySpinner);
                qtyBox.setAlignment(Pos.CENTER_LEFT);

                Region spacer = new Region();
                HBox.setHgrow(spacer, Priority.ALWAYS);

                HBox itemRow = new HBox(20, nameLabel, qtyBox, spacer, priceLabel);
                itemRow.setAlignment(Pos.CENTER_LEFT);
                itemRow.setPadding(new Insets(15));
                itemRow.setStyle(
                                "-fx-background-color: " + MEDIUM_GRAY + ";" +
                                                "-fx-background-radius: 10;" +
                                                "-fx-border-color: " + BORDER_GRAY + ";" +
                                                "-fx-border-radius: 10;" +
                                                "-fx-border-width: 1;" +
                                                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 5, 0, 0, 2);");

                // Enhanced hover effect
                ScaleTransition itemScale = new ScaleTransition(Duration.millis(150), itemRow);
                itemRow.setOnMouseEntered(e -> {
                        itemRow.setStyle(
                                        "-fx-background-color: " + LIGHT_GRAY + ";" +
                                                        "-fx-background-radius: 10;" +
                                                        "-fx-border-color: " + ACCENT_RED + ";" +
                                                        "-fx-border-radius: 10;" +
                                                        "-fx-border-width: 2;" +
                                                        "-fx-effect: dropshadow(gaussian, " + ACCENT_RED
                                                        + ", 8, 0.3, 0, 3);");
                        itemScale.setToX(1.02);
                        itemScale.setToY(1.02);
                        itemScale.play();
                });

                itemRow.setOnMouseExited(e -> {
                        itemRow.setStyle(
                                        "-fx-background-color: " + MEDIUM_GRAY + ";" +
                                                        "-fx-background-radius: 10;" +
                                                        "-fx-border-color: " + BORDER_GRAY + ";" +
                                                        "-fx-border-radius: 10;" +
                                                        "-fx-border-width: 1;" +
                                                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 5, 0, 0, 2);");
                        itemScale.setToX(1.0);
                        itemScale.setToY(1.0);
                        itemScale.play();
                });

                return itemRow;
        }

        private VBox createEnhancedBillingSummarySection() {
                Label sectionTitle = new Label("💰 Billing Summary");
                sectionTitle.setStyle(
                                "-fx-font-size: 20px;" +
                                                "-fx-font-weight: bold;" +
                                                "-fx-text-fill: " + TEXT_WHITE + ";" +
                                                "-fx-padding: 0 0 15 0;" +
                                                "-fx-font-family: 'Segoe UI', 'Arial';");

                // Enhanced summary labels with dark theme
                subtotal.setStyle(
                                "-fx-font-size: 16px;" +
                                                "-fx-text-fill: " + TEXT_LIGHT_GRAY + ";" +
                                                "-fx-padding: 8;" +
                                                "-fx-font-family: 'Segoe UI', 'Arial';");

                tax.setStyle(
                                "-fx-font-size: 16px;" +
                                                "-fx-text-fill: " + TEXT_LIGHT_GRAY + ";" +
                                                "-fx-padding: 8;" +
                                                "-fx-font-family: 'Segoe UI', 'Arial';");

                total.setStyle(
                                "-fx-font-size: 20px;" +
                                                "-fx-font-weight: bold;" +
                                                "-fx-text-fill: " + BRIGHT_RED + ";" +
                                                "-fx-padding: 8;" +
                                                "-fx-background-color: " + MEDIUM_GRAY + ";" +
                                                "-fx-background-radius: 8;" +
                                                "-fx-font-family: 'Segoe UI', 'Arial';");

                // Enhanced separator with dark theme
                Separator separator = new Separator();
                separator.setStyle("-fx-background-color: " + BORDER_GRAY + ";");

                VBox summaryContent = new VBox(10, subtotal, tax, separator, total);
                summaryContent.setPadding(new Insets(20));
                summaryContent.setAlignment(Pos.CENTER_RIGHT);

                VBox billingSummarySection = new VBox(sectionTitle, summaryContent);
                billingSummarySection.setStyle(
                                "-fx-background-color: " + CARD_BACKGROUND + ";" +
                                                "-fx-border-color: " + BORDER_GRAY + ";" +
                                                "-fx-border-width: 1;" +
                                                "-fx-background-radius: 15;" +
                                                "-fx-border-radius: 15;" +
                                                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.6), 15, 0, 0, 5);" +
                                                "-fx-padding: 25;");

                return billingSummarySection;
        }

        private HBox createEnhancedActionButtons(List<Map<String, Object>> selectedProducts) {
                Button printBtn = createEnhancedButton("🖨 Print Invoice", MEDIUM_GRAY);
                Button confirmBtn = createEnhancedButton("✅ Confirm Order", ACCENT_RED);

                // PDF Generation functionality for Print Invoice button
                printBtn.setOnAction(e -> {
                        generatePDFInvoice(selectedProducts);
                });

                // Preserving original confirm button functionality
                // confirmBtn.setOnAction(e -> {
                // // Original confirm button logic remains the same
                // // No need to traverse scene graph to get text fields, as they are class
                // members
                // // now

                // // Step 1: Fetch Customer Info
                // BillingModel bm = new BillingModel();
                // bm.setName(customerNameField.getText());
                // bm.setAddress(customeraddressField.getText());
                // bm.setMethod(paymentMethod.getValue());
                // bm.setPhone(customerPhnField.getText());

                // // Step 2: Prepare Product Items List and Totals
                // List<Map<String, Object>> items = new ArrayList<>();
                // double subtotalVal = 0.0;

                // for (int i = 0; i < productList.getChildren().size(); i++) {
                // HBox row = (HBox) productList.getChildren().get(i);
                // Label nameLabel = (Label) row.getChildren().get(0);
                // HBox qtyBox = (HBox) row.getChildren().get(1);
                // Spinner<Integer> qtySpinner = (Spinner<Integer>) qtyBox.getChildren().get(1);
                // Label priceLabel = (Label) row.getChildren().get(3);

                // String itemName = nameLabel.getText();
                // int qty = qtySpinner.getValue();
                // double price = Double.parseDouble(priceLabel.getText().replace("Price: ₹",
                // ""));

                // // Get corresponding product map from CartManager
                // Map<String, Object> selected = null;
                // // Assuming CartManager.getCartItems() is accessible and returns the original
                // // product list
                // // If CartManager is not available or its method is different, you might need
                // to
                // // adjust this.
                // for (Map<String, Object> product : CartManager.getCartItems()) {
                // if (product.get("Name").toString().equals(itemName)) {
                // selected = product;
                // break;
                // }
                // }

                // // Dynamically fetch vendor from product map
                // String vendor = selected != null && selected.get("Vendor") != null
                // ? selected.get("Vendor").toString()
                // : "Unknown";

                // Map<String, Object> item = new HashMap<>();
                // item.put("name", itemName);
                // item.put("quantity", qty);
                // item.put("price", price);
                // item.put("vendor", vendor);
                // items.add(item);

                // subtotalVal += qty * price;
                // }

                // // Step 3: Tax & Total
                // double taxVal = subtotalVal * 0.18;
                // double totalVal = subtotalVal + taxVal;

                // // Step 4: Generate Unique IDs
                // String orderId = "ORD" + System.currentTimeMillis();
                // String txnId = "TXN" + UUID.randomUUID().toString().substring(0,
                // 6).toUpperCase();
                // String date = java.time.LocalDate.now().toString();

                // // Step 4.5: Get vendor/company name from first item
                // String companyName = "Unknown";
                // if (!items.isEmpty() && selectedProducts != null &&
                // !selectedProducts.isEmpty()) {
                // Object vendorValue = selectedProducts.get(0).get("CompanyName");
                // if (vendorValue != null) {
                // companyName = vendorValue.toString();
                // }
                // }

                // // Step 5: Upload to Firestore
                // // Assuming Database.addOrder and Database.addInventoryLog are correctly
                // // implemented elsewhere
                // Database.addOrder(orderId, txnId, bm.getName(), bm.getPhone(),
                // bm.getAddress(), bm.getMethod(),
                // subtotalVal, taxVal, totalVal, date, items, companyName,
                // LoginModelUser.getEmail());

                // Map<String, Object> log = new HashMap<>();
                // log.put("timestamp", System.currentTimeMillis());
                // log.put("type", "order");
                // log.put("description", "Order placed: " + orderId);
                // log.put("company", companyName);
                // Database.addInventoryLog(companyName, log);
                // });

                confirmBtn.setOnAction(e -> {
                        // Step 1: Fetch Customer Info
                        BillingModel bm = new BillingModel();
                        bm.setName(customerNameField.getText());
                        bm.setAddress(customeraddressField.getText());
                        bm.setMethod(paymentMethod.getValue());
                        bm.setPhone(customerPhnField.getText());

                        // Step 2: Prepare Product Items List and Totals
                        List<Map<String, Object>> items = new ArrayList<>();
                        double subtotalVal = 0.0;

                        for (int i = 0; i < productList.getChildren().size(); i++) {
                                HBox row = (HBox) productList.getChildren().get(i);
                                Label nameLabel = (Label) row.getChildren().get(0);
                                HBox qtyBox = (HBox) row.getChildren().get(1);
                                Spinner<Integer> qtySpinner = (Spinner<Integer>) qtyBox.getChildren().get(1);
                                Label priceLabel = (Label) row.getChildren().get(3);

                                String itemName = nameLabel.getText();
                                int qty = qtySpinner.getValue();
                                double price = Double.parseDouble(priceLabel.getText().replace("Price: ₹", ""));

                                Map<String, Object> selected = null;
                                for (Map<String, Object> product : CartManager.getCartItems()) {
                                        if (product.get("Name").toString().equals(itemName)) {
                                                selected = product;
                                                break;
                                        }
                                }

                                String vendor = selected != null && selected.get("Vendor") != null
                                                ? selected.get("Vendor").toString()
                                                : "Unknown";

                                Map<String, Object> item = new HashMap<>();
                                item.put("name", itemName);
                                item.put("quantity", qty);
                                item.put("price", price);
                                item.put("vendor", vendor);
                                items.add(item);

                                subtotalVal += qty * price;
                        }

                        // Step 3: Tax & Total
                        double taxVal = subtotalVal * 0.18;
                        double totalVal = subtotalVal + taxVal;

                        // Step 4: Generate Unique IDs
                        String orderId = "ORD" + System.currentTimeMillis();
                        String txnId = "TXN" + UUID.randomUUID().toString().substring(0, 6).toUpperCase();
                        String date = java.time.LocalDate.now().toString();

                        // Step 4.5: Get vendor/company name
                        String companyName = "Unknown";
                        if (!items.isEmpty() && selectedProducts != null && !selectedProducts.isEmpty()) {
                                Object vendorValue = selectedProducts.get(0).get("CompanyName");
                                if (vendorValue != null) {
                                        companyName = vendorValue.toString();
                                }
                        }

                        // Step 5: Upload to Firestore
                        Database.addOrder(orderId, txnId, bm.getName(), bm.getPhone(), bm.getAddress(), bm.getMethod(),
                                        subtotalVal, taxVal, totalVal, date, items, companyName,
                                        LoginModelUser.getEmail());

                        Map<String, Object> log = new HashMap<>();
                        log.put("timestamp", System.currentTimeMillis());
                        log.put("type", "order");
                        log.put("description", "Order placed: " + orderId);
                        log.put("company", companyName);
                        Database.addInventoryLog(companyName, log);

                        // ✅ Step 6: Send WhatsApp message using Twilio (or other backend)
                        String customerPhone = "+919579363573";
                        String msg = "Hi " + bm.getName() + ", your order (ID: " + orderId
                                        + ") has been placed successfully.\n"
                                        + "Total: ₹" + totalVal + "\n"
                                        + "Thank you for shopping with Hardify!";

                        Database.sendWhatsAppMessage(customerPhone, msg); // You must implement this
                });

                HBox buttons = new HBox(20, printBtn, confirmBtn);
                buttons.setAlignment(Pos.CENTER);
                buttons.setPadding(new Insets(20));

                return buttons;
        }

        // PDF Generation Method
        private void generatePDFInvoice(List<Map<String, Object>> selectedProducts) {
                try {
                        // Let user choose save location
                        DirectoryChooser directoryChooser = new DirectoryChooser();
                        directoryChooser.setTitle("Choose Save Location for Invoice");
                        directoryChooser.setInitialDirectory(new File(System.getProperty("user.home")));

                        File selectedDirectory = directoryChooser.showDialog(cbStage);
                        if (selectedDirectory == null) {
                                return; // User cancelled
                        }

                        // Generate filename with timestamp
                        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
                        String filename = "Invoice_" + timestamp + ".pdf";
                        String filePath = selectedDirectory.getAbsolutePath() + File.separator + filename;

                        // Create PDF document
                        Document document = new Document(PageSize.A4);
                        PdfWriter.getInstance(document, new FileOutputStream(filePath));
                        document.open();

                        // Add company header
                        Font titleFont = new Font(Font.FontFamily.HELVETICA, 24, Font.BOLD, BaseColor.DARK_GRAY);
                        Font headerFont = new Font(Font.FontFamily.HELVETICA, 16, Font.BOLD, BaseColor.BLACK);
                        Font normalFont = new Font(Font.FontFamily.HELVETICA, 12, Font.NORMAL, BaseColor.BLACK);
                        Font boldFont = new Font(Font.FontFamily.HELVETICA, 12, Font.BOLD, BaseColor.BLACK);

                        // Company Title
                        Paragraph title = new Paragraph("INVOICE", titleFont);
                        title.setAlignment(Element.ALIGN_CENTER);
                        title.setSpacingAfter(20);
                        document.add(title);

                        // Invoice details
                        String orderId = "ORD" + System.currentTimeMillis();
                        String invoiceDate = LocalDateTime.now()
                                        .format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));

                        Paragraph invoiceInfo = new Paragraph();
                        invoiceInfo.add(new Chunk("Invoice No: " + orderId, boldFont));
                        invoiceInfo.add(Chunk.NEWLINE);
                        invoiceInfo.add(new Chunk("Date: " + invoiceDate, normalFont));
                        invoiceInfo.setSpacingAfter(20);
                        document.add(invoiceInfo);

                        // Customer Information
                        Paragraph customerHeader = new Paragraph("BILL TO:", headerFont);
                        customerHeader.setSpacingAfter(10);
                        document.add(customerHeader);

                        Paragraph customerInfo = new Paragraph();
                        customerInfo.add(new Chunk("Name: " + customerNameField.getText(), normalFont));
                        customerInfo.add(Chunk.NEWLINE);
                        customerInfo.add(new Chunk("Phone: " + customerPhnField.getText(), normalFont));
                        customerInfo.add(Chunk.NEWLINE);
                        customerInfo.add(new Chunk("Address: " + customeraddressField.getText(), normalFont));
                        customerInfo.add(Chunk.NEWLINE);
                        customerInfo.add(new Chunk("Payment Method: " + paymentMethod.getValue(), normalFont));
                        customerInfo.setSpacingAfter(20);
                        document.add(customerInfo);

                        // Product table
                        PdfPTable table = new PdfPTable(4);
                        table.setWidthPercentage(100);
                        table.setSpacingBefore(10f);
                        table.setSpacingAfter(10f);

                        // Table headers
                        PdfPCell header1 = new PdfPCell(new Phrase("Item", boldFont));
                        PdfPCell header2 = new PdfPCell(new Phrase("Quantity", boldFont));
                        PdfPCell header3 = new PdfPCell(new Phrase("Price (₹)", boldFont));
                        PdfPCell header4 = new PdfPCell(new Phrase("Total (₹)", boldFont));

                        header1.setBackgroundColor(BaseColor.LIGHT_GRAY);
                        header2.setBackgroundColor(BaseColor.LIGHT_GRAY);
                        header3.setBackgroundColor(BaseColor.LIGHT_GRAY);
                        header4.setBackgroundColor(BaseColor.LIGHT_GRAY);

                        table.addCell(header1);
                        table.addCell(header2);
                        table.addCell(header3);
                        table.addCell(header4);

                        // Add product data
                        double subtotalVal = 0.0;
                        for (int i = 0; i < productList.getChildren().size(); i++) {
                                HBox row = (HBox) productList.getChildren().get(i);
                                Label nameLabel = (Label) row.getChildren().get(0);
                                HBox qtyBox = (HBox) row.getChildren().get(1);
                                Spinner<Integer> qtySpinner = (Spinner<Integer>) qtyBox.getChildren().get(1);
                                Label priceLabel = (Label) row.getChildren().get(3);

                                String itemName = nameLabel.getText();
                                int qty = qtySpinner.getValue();
                                double price = Double.parseDouble(priceLabel.getText().replace("Price: ₹", ""));
                                double itemTotal = qty * price;
                                subtotalVal += itemTotal;

                                table.addCell(new PdfPCell(new Phrase(itemName, normalFont)));
                                table.addCell(new PdfPCell(new Phrase(String.valueOf(qty), normalFont)));
                                table.addCell(new PdfPCell(new Phrase(String.format("%.2f", price), normalFont)));
                                table.addCell(new PdfPCell(new Phrase(String.format("%.2f", itemTotal), normalFont)));
                        }

                        document.add(table);

                        // Totals
                        double taxVal = subtotalVal * 0.18;
                        double totalVal = subtotalVal + taxVal;

                        Paragraph totals = new Paragraph();
                        totals.setAlignment(Element.ALIGN_RIGHT);
                        totals.add(new Chunk("Subtotal: ₹" + String.format("%.2f", subtotalVal), normalFont));
                        totals.add(Chunk.NEWLINE);
                        totals.add(new Chunk("Tax (18%): ₹" + String.format("%.2f", taxVal), normalFont));
                        totals.add(Chunk.NEWLINE);
                        totals.add(new Chunk("TOTAL: ₹" + String.format("%.2f", totalVal), headerFont));
                        totals.setSpacingBefore(20);
                        document.add(totals);

                        // Footer
                        Paragraph footer = new Paragraph();
                        footer.setAlignment(Element.ALIGN_CENTER);
                        footer.add(new Chunk("Thank you for your business!", normalFont));
                        footer.setSpacingBefore(30);
                        document.add(footer);

                        document.close();

                        // Show success message
                        Alert alert = new Alert(Alert.AlertType.INFORMATION);
                        alert.setTitle("PDF Generated");
                        alert.setHeaderText("Invoice Generated Successfully!");
                        alert.setContentText("Invoice saved to: " + filePath);
                        alert.showAndWait();

                        System.out.println("PDF Invoice generated successfully: " + filePath);

                } catch (Exception ex) {
                        ex.printStackTrace();
                        Alert alert = new Alert(Alert.AlertType.ERROR);
                        alert.setTitle("Error");
                        alert.setHeaderText("Failed to generate PDF");
                        alert.setContentText("Error: " + ex.getMessage());
                        alert.showAndWait();
                }
        }

        // Enhanced Helper Methods with dark theme
        private String getEnhancedFieldLabelStyle() {
                return "-fx-font-size: 14px;" +
                                "-fx-font-weight: bold;" +
                                "-fx-text-fill: " + TEXT_WHITE + ";" +
                                "-fx-font-family: 'Segoe UI', 'Arial';";
        }

        private javafx.scene.control.TextField createEnhancedTextField(String promptText) {
                javafx.scene.control.TextField textField = new javafx.scene.control.TextField();
                textField.setPromptText(promptText);
                textField.setStyle(
                                "-fx-background-color: " + INPUT_BACKGROUND + ";" +
                                                "-fx-border-color: " + BORDER_GRAY + ";" +
                                                "-fx-border-radius: 8;" +
                                                "-fx-background-radius: 8;" +
                                                "-fx-padding: 12;" +
                                                "-fx-font-size: 14px;" +
                                                "-fx-text-fill: " + TEXT_WHITE + ";" +
                                                "-fx-prompt-text-fill: " + TEXT_MEDIUM_GRAY + ";" +
                                                "-fx-pref-width: 300;" +
                                                "-fx-font-family: 'Segoe UI', 'Arial';");

                ScaleTransition fieldScale = new ScaleTransition(Duration.millis(150), textField);
                textField.focusedProperty().addListener((obs, oldVal, newVal) -> {
                        if (newVal) {
                                textField.setStyle(
                                                "-fx-background-color: " + MEDIUM_GRAY + ";" +
                                                                "-fx-border-color: " + ACCENT_RED + ";" +
                                                                "-fx-border-radius: 8;" +
                                                                "-fx-background-radius: 8;" +
                                                                "-fx-padding: 12;" +
                                                                "-fx-font-size: 14px;" +
                                                                "-fx-text-fill: " + TEXT_WHITE + ";" +
                                                                "-fx-prompt-text-fill: " + TEXT_LIGHT_GRAY + ";" +
                                                                "-fx-pref-width: 300;" +
                                                                "-fx-border-width: 2;" +
                                                                "-fx-font-family: 'Segoe UI', 'Arial';" +
                                                                "-fx-effect: dropshadow(gaussian, " + ACCENT_RED
                                                                + ", 5, 0.3, 0, 2);");
                                fieldScale.setToX(1.02);
                                fieldScale.setToY(1.02);
                                fieldScale.play();
                        } else {
                                textField.setStyle(
                                                "-fx-background-color: " + INPUT_BACKGROUND + ";" +
                                                                "-fx-border-color: " + BORDER_GRAY + ";" +
                                                                "-fx-border-radius: 8;" +
                                                                "-fx-background-radius: 8;" +
                                                                "-fx-padding: 12;" +
                                                                "-fx-font-size: 14px;" +
                                                                "-fx-text-fill: " + TEXT_WHITE + ";" +
                                                                "-fx-prompt-text-fill: " + TEXT_MEDIUM_GRAY + ";" +
                                                                "-fx-pref-width: 300;" +
                                                                "-fx-font-family: 'Segoe UI', 'Arial';");
                                fieldScale.setToX(1.0);
                                fieldScale.setToY(1.0);
                                fieldScale.play();
                        }
                });

                return textField;
        }

        private ComboBox<String> createEnhancedComboBox() {
                ComboBox<String> comboBox = new ComboBox<>();
                comboBox.setStyle(
                                "-fx-background-color: " + INPUT_BACKGROUND + ";" +
                                                "-fx-border-color: " + BORDER_GRAY + ";" +
                                                "-fx-border-radius: 8;" +
                                                "-fx-background-radius: 8;" +
                                                "-fx-padding: 8;" +
                                                "-fx-font-size: 14px;" +
                                                "-fx-text-fill: " + TEXT_WHITE + ";" +
                                                "-fx-pref-width: 300;" +
                                                "-fx-font-family: 'Segoe UI', 'Arial';");

                ScaleTransition comboScale = new ScaleTransition(Duration.millis(150), comboBox);
                comboBox.setOnMouseEntered(e -> {
                        comboBox.setStyle(
                                        "-fx-background-color: " + MEDIUM_GRAY + ";" +
                                                        "-fx-border-color: " + ACCENT_RED + ";" +
                                                        "-fx-border-radius: 8;" +
                                                        "-fx-background-radius: 8;" +
                                                        "-fx-padding: 8;" +
                                                        "-fx-font-size: 14px;" +
                                                        "-fx-text-fill: " + TEXT_WHITE + ";" +
                                                        "-fx-pref-width: 300;" +
                                                        "-fx-font-family: 'Segoe UI', 'Arial';" +
                                                        "-fx-effect: dropshadow(gaussian, " + ACCENT_RED
                                                        + ", 5, 0.3, 0, 2);");
                        comboScale.setToX(1.02);
                        comboScale.setToY(1.02);
                        comboScale.play();
                });

                comboBox.setOnMouseExited(e -> {
                        if (!comboBox.isFocused()) {
                                comboBox.setStyle(
                                                "-fx-background-color: " + INPUT_BACKGROUND + ";" +
                                                                "-fx-border-color: " + BORDER_GRAY + ";" +
                                                                "-fx-border-radius: 8;" +
                                                                "-fx-background-radius: 8;" +
                                                                "-fx-padding: 8;" +
                                                                "-fx-font-size: 14px;" +
                                                                "-fx-text-fill: " + TEXT_WHITE + ";" +
                                                                "-fx-pref-width: 300;" +
                                                                "-fx-font-family: 'Segoe UI', 'Arial';");
                                comboScale.setToX(1.0);
                                comboScale.setToY(1.0);
                                comboScale.play();
                        }
                });

                return comboBox;
        }

        private Button createEnhancedButton(String text, String color) {
                Button button = new Button(text);
                button.setStyle(
                                "-fx-background-color: " + color + ";" +
                                                "-fx-text-fill: " + TEXT_WHITE + ";" +
                                                "-fx-font-weight: bold;" +
                                                "-fx-font-size: 14px;" +
                                                "-fx-font-family: 'Segoe UI', 'Arial';" +
                                                "-fx-padding: 15 30 15 30;" +
                                                "-fx-background-radius: 8;" +
                                                "-fx-border-radius: 8;" +
                                                "-fx-cursor: hand;" +
                                                "-fx-min-width: 150;" +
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
                                                        "-fx-padding: 15 30 15 30;" +
                                                        "-fx-background-radius: 8;" +
                                                        "-fx-border-radius: 8;" +
                                                        "-fx-cursor: hand;" +
                                                        "-fx-min-width: 150;" +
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
                                                        "-fx-padding: 15 30 15 30;" +
                                                        "-fx-background-radius: 8;" +
                                                        "-fx-border-radius: 8;" +
                                                        "-fx-cursor: hand;" +
                                                        "-fx-min-width: 150;" +
                                                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.5), 8, 0, 0, 3);");
                        buttonScale.setToX(1.0);
                        buttonScale.setToY(1.0);
                        buttonFloat.setToY(0);
                        buttonScale.play();
                        buttonFloat.play();
                });

                return button;
        }

        void updateTotals(VBox productList, Label subtotal, Label tax, Label total) {
                double subtotalVal = 0.0;

                for (int i = 0; i < productList.getChildren().size(); i++) {
                        HBox row = (HBox) productList.getChildren().get(i);
                        HBox qtyBox = (HBox) row.getChildren().get(1);
                        Spinner<Integer> qtySpinner = (Spinner<Integer>) qtyBox.getChildren().get(1);
                        Label priceLabel = (Label) row.getChildren().get(3);

                        int qty = qtySpinner.getValue();
                        double price = Double.parseDouble(priceLabel.getText().replace("Price: ₹", ""));
                        subtotalVal += qty * price;
                }

                double taxVal = subtotalVal * 0.18;
                double totalVal = subtotalVal + taxVal;

                subtotal.setText("Subtotal: ₹" + String.format("%.2f", subtotalVal));
                tax.setText("Tax (18%): ₹" + String.format("%.2f", taxVal));
                total.setText("Total: ₹" + String.format("%.2f", totalVal));
        }
}