package com.hardify.View.Vendor;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import java.io.File;
import java.util.UUID;
import com.hardify.Model.AddProductModel;
import com.hardify.Model.SignUpModel;
import com.hardify.controller.Database;

public class AddProductPage {
        String imgUrl;
        Scene apScene;
        Stage apStage;

        public Scene getApScene() {
                return apScene;
        }

        public void setApScene(Scene apScene) {
                this.apScene = apScene;
        }

        public Stage getApStage() {
                return apStage;
        }

        public void setApStage(Stage apStage) {
                this.apStage = apStage;
        }

        public ScrollPane createAddProductPage(Runnable rn) {
                // Professional styling constants
                String cardStyle = "-fx-background-color: rgba(40, 40, 40, 0.95); " +
                                "-fx-background-radius: 12; " +
                                "-fx-border-radius: 12; " +
                                "-fx-border-color: rgba(220, 20, 60, 0.3); " +
                                "-fx-border-width: 1; " +
                                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 10, 0, 0, 2);";

                String inputStyle = "-fx-background-color: rgba(60, 60, 60, 0.8); " +
                                "-fx-text-fill: white; " +
                                "-fx-prompt-text-fill: rgba(233, 12, 12, 0.6); " +
                                "-fx-background-radius: 8; " +
                                "-fx-border-radius: 8; " +
                                "-fx-border-color: rgba(100, 100, 100, 0.5); " +
                                "-fx-border-width: 1; " +
                                "-fx-padding: 12; " +
                                "-fx-font-size: 14px;";

                String buttonPrimaryStyle = "-fx-background-color: linear-gradient(to bottom, #DC143C, #B22222); " +
                                "-fx-text-fill: white; " +
                                "-fx-font-weight: bold; " +
                                "-fx-font-size: 14px; " +
                                "-fx-background-radius: 8; " +
                                "-fx-border-radius: 8; " +
                                "-fx-padding: 12 24; " +
                                "-fx-cursor: hand; " +
                                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 5, 0, 0, 2);";

                String buttonSecondaryStyle = "-fx-background-color: rgba(80, 80, 80, 0.8); " +
                                "-fx-text-fill: white; " +
                                "-fx-font-weight: bold; " +
                                "-fx-font-size: 14px; " +
                                "-fx-background-radius: 8; " +
                                "-fx-border-radius: 8; " +
                                "-fx-border-color: rgba(220, 20, 60, 0.5); " +
                                "-fx-border-width: 1; " +
                                "-fx-padding: 10 20; " +
                                "-fx-cursor: hand;";

                // Header Section
                Button backbtn = new Button("← BACK");
                backbtn.setStyle(buttonSecondaryStyle);
                backbtn.setOnAction(e -> rn.run());

                Label titleLabel = new Label("Add New Product");
                titleLabel.setStyle("-fx-font-size: 32px; " +
                                "-fx-font-weight: bold; " +
                                "-fx-text-fill: white; " +
                                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.5), 3, 0, 0, 1);");

                Label subtitleLabel = new Label("Fill in the details below to add a new product to your inventory");
                subtitleLabel.setStyle("-fx-font-size: 14px; " +
                                "-fx-text-fill: rgba(255, 255, 255, 0.7); " +
                                "-fx-font-style: italic;");

                HBox headerBox = new HBox();
                headerBox.setAlignment(Pos.CENTER_LEFT);
                headerBox.getChildren().add(backbtn);

                VBox titleBox = new VBox(8, titleLabel, subtitleLabel);
                titleBox.setAlignment(Pos.CENTER);

                // Form Fields with Labels
                VBox productInfoSection = createFormSection("Product Information");

                Label nameLabel = createFieldLabel("Product Name *");
                TextField nameField = new TextField();
                nameField.setPromptText("Enter product name");
                nameField.setStyle(inputStyle);
                nameField.setMaxWidth(500);

                Label companyLabel = createFieldLabel("Company Name *");
                TextField companyField = new TextField();
                companyField.setPromptText("Enter company name");
                companyField.setStyle(inputStyle);
                companyField.setMaxWidth(500);

                Label descLabel = createFieldLabel("Product Description");
                TextArea descField = new TextArea();
                descField.setPromptText("Describe your product features and specifications");
                descField.setPrefRowCount(4);
                descField.setStyle(inputStyle + "-fx-font-family: 'System'; -fx-Text-fill : BLACK");
                descField.setMaxWidth(500);

                productInfoSection.getChildren().addAll(
                                nameLabel, nameField,
                                companyLabel, companyField,
                                descLabel, descField);

                // Pricing and Inventory Section
                VBox pricingSection = createFormSection("Pricing & Inventory");

                HBox priceQtyBox = new HBox(20);
                priceQtyBox.setAlignment(Pos.CENTER_LEFT);

                VBox priceBox = new VBox(8);
                Label priceLabel = createFieldLabel("Price (₹) *");
                TextField priceField = new TextField();
                priceField.setPromptText("0.00");
                priceField.setStyle(inputStyle);
                priceField.setMaxWidth(240);
                priceBox.getChildren().addAll(priceLabel, priceField);

                VBox qtyBox = new VBox(8);
                Label qtyLabel = createFieldLabel("Available Quantity *");
                TextField qtyField = new TextField();
                qtyField.setPromptText("0");
                qtyField.setStyle(inputStyle);
                qtyField.setMaxWidth(240);
                qtyBox.getChildren().addAll(qtyLabel, qtyField);

                priceQtyBox.getChildren().addAll(priceBox, qtyBox);

                Label categoryLabel = createFieldLabel("Category *");
                ComboBox<String> categoryBox = new ComboBox<>();
                categoryBox.setCellFactory(listView -> new ListCell<>() {
                        @Override
                        protected void updateItem(String item, boolean empty) {
                                super.updateItem(item, empty);
                                setText(item);
                                if (empty || item == null) {
                                        setText(null);
                                } else {
                                        setTextFill(Color.WHITE); // Dropdown text
                                }
                                setStyle("-fx-background-color: #3c3c3c;");
                        }
                });

                categoryBox.setButtonCell(new ListCell<>() {
                        @Override
                        protected void updateItem(String item, boolean empty) {
                                super.updateItem(item, empty);
                                if (empty || item == null) {
                                        setText("Select a category");
                                        setTextFill(Color.WHITE); // Prompt text
                                } else {
                                        setText(item);
                                        setTextFill(Color.WHITE); // Selected text
                                }
                        }
                });

                categoryBox.getItems().addAll("Tools", "Plumbing", "Electrical", "Construction", "Fittings");
                categoryBox.setPromptText("Select a category");
                categoryBox.setStyle(inputStyle
                                + "-fx-background-color: rgba(60, 60, 60, 0.8);" +
                                "-fx-prompt-text-fill: white;" +
                                "-fx-text-fill: white;");
                categoryBox.setMaxWidth(500);

                pricingSection.getChildren().addAll(priceQtyBox, categoryLabel, categoryBox);

                // Image Upload Section
                VBox imageSection = createFormSection("Product Image");

                VBox imageUploadBox = new VBox(15);
                imageUploadBox.setAlignment(Pos.CENTER);
                imageUploadBox.setStyle("-fx-background-color: rgba(50, 50, 50, 0.6); " +
                                "-fx-background-radius: 8; " +
                                "-fx-border-radius: 8; " +
                                "-fx-border-color: rgba(100, 100, 100, 0.3); " +
                                "-fx-border-width: 2; " +
                                "-fx-border-style: dashed; " +
                                "-fx-padding: 30;");

                ImageView imageView = new ImageView();
                imageView.setFitHeight(150);
                imageView.setFitWidth(150);
                imageView.setPreserveRatio(true);
                imageView.setStyle("-fx-background-radius: 8;");

                Button uploadBtn = new Button("📁 Choose Image");
                uploadBtn.setStyle(buttonSecondaryStyle);

                Label imageHintLabel = new Label("Supported formats: JPG, PNG, GIF (Max 5MB)");
                imageHintLabel.setStyle("-fx-font-size: 12px; -fx-text-fill: rgba(255, 255, 255, 0.5);");

                uploadBtn.setOnAction(e -> {
                        FileChooser fileChooser = new FileChooser();
                        fileChooser.setTitle("Select Product Image");
                        fileChooser.getExtensionFilters().addAll(
                                        new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg",
                                                        ".gif"));
                        File file = fileChooser.showOpenDialog(apStage);
                        if (file != null) {
                                imageView.setImage(new Image(file.toURI().toString()));
                                imgUrl = file.toURI().toString();
                                imageHintLabel.setText("✓ Image selected: " + file.getName());
                                imageHintLabel.setStyle("-fx-font-size: 12px; -fx-text-fill: #90EE90;");
                        }
                });

                imageUploadBox.getChildren().addAll(imageView, uploadBtn, imageHintLabel);
                imageSection.getChildren().add(imageUploadBox);

                // Submit Button
                Button submitBtn = new Button("✓ Add Product");
                submitBtn.setStyle(buttonPrimaryStyle + "-fx-font-size: 16px; -fx-padding: 15 40;");
                submitBtn.setMaxWidth(200);

                submitBtn.setOnAction(e -> {
                        // Validation could be added here
                        SignUpModel sg = new SignUpModel();
                        AddProductModel adm = new AddProductModel();
                        adm.setName(nameField.getText());
                        adm.setDesc(descField.getText());
                        adm.setPrice(priceField.getText());
                        adm.setQty(qtyField.getText());
                        adm.setCategory(categoryBox.getValue());
                        adm.setImgUrl(imgUrl);
                        adm.setCompanyName(companyField.getText());
                        adm.setProductId(UUID.randomUUID().toString());

                        Database.addProduct(
                                        adm.getName(),
                                        adm.getDesc(),
                                        adm.getPrice(),
                                        adm.getQty(),
                                        adm.getCategory(),
                                        adm.getImgUrl(),
                                        adm.getProductId(),
                                        adm.getCompanyName());
                });

                // Main Form Container
                VBox formContainer = new VBox(30);
                formContainer.setAlignment(Pos.TOP_CENTER);
                formContainer.setPadding(new Insets(40));
                formContainer.setStyle(cardStyle);
                formContainer.setMaxWidth(600);

                formContainer.getChildren().addAll(
                                productInfoSection,
                                pricingSection,
                                imageSection,
                                submitBtn);

                // Main Layout
                VBox mainLayout = new VBox(30);
                mainLayout.setAlignment(Pos.TOP_CENTER);
                mainLayout.setPadding(new Insets(40));

                mainLayout.getChildren().addAll(
                                headerBox,
                                titleBox,
                                formContainer);

                // Professional gradient background
                Background gradientBackground = new Background(new BackgroundFill(
                                new LinearGradient(
                                                0, 0, 1, 1, true, CycleMethod.NO_CYCLE,
                                                new Stop(0, Color.web("#000000")),
                                                new Stop(0.5, Color.web("#1a0000")),
                                                new Stop(1, Color.web("#000000"))),
                                CornerRadii.EMPTY,
                                Insets.EMPTY));

                mainLayout.setBackground(gradientBackground);

                ScrollPane scrollPane = new ScrollPane(mainLayout);
                scrollPane.setFitToWidth(true);
                scrollPane.setStyle("-fx-background-color: transparent; -fx-background: transparent;");
                scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
                scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);

                return scrollPane;
        }

        private VBox createFormSection(String title) {
                VBox section = new VBox(15);
                section.setAlignment(Pos.CENTER_LEFT);

                Label sectionTitle = new Label(title);
                sectionTitle.setStyle("-fx-font-size: 18px; " +
                                "-fx-font-weight: bold; " +
                                "-fx-text-fill: #DC143C; " +
                                "-fx-padding: 0 0 10 0;");

                Separator separator = new Separator();
                separator.setStyle("-fx-background-color: rgba(220, 20, 60, 0.3);");
                separator.setMaxWidth(500);

                section.getChildren().addAll(sectionTitle, separator);
                return section;
        }

        private Label createFieldLabel(String text) {
                Label label = new Label(text);
                label.setStyle("-fx-font-size: 14px; " +
                                "-fx-font-weight: bold; " +
                                "-fx-text-fill: rgba(255, 255, 255, 0.9); " +
                                "-fx-padding: 5 0 5 0;");
                return label;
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
// import javafx.scene.paint.*;
// import javafx.stage.FileChooser;
// import javafx.stage.Stage;

// import java.io.File;
// import java.util.UUID;

// import com.hardify.Model.AddProductModel;
// import com.hardify.Model.SignUpModel;
// import com.hardify.controller.Database;

// public class AddProductPage {

// String imgUrl;

// Scene apScene;
// Stage apStage;

// public Scene getApScene() {
// return apScene;
// }

// public void setApScene(Scene apScene) {
// this.apScene = apScene;
// }

// public Stage getApStage() {
// return apStage;
// }

// public void setApStage(Stage apStage) {
// this.apStage = apStage;
// }

// public ScrollPane createAddProductPage(Runnable rn) {

// // back btn
// Button backbtn = new Button("BACK");
// backbtn.setOnAction(e -> {
// rn.run();
// });

// HBox hb = new HBox(backbtn);
// // --- Title Label
// Label titleLabel = new Label("Add New Product");
// titleLabel.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;
// -fx-text-fill: white;");

// // --- Product Name
// TextField nameField = new TextField();
// nameField.setPromptText("Product Name");
// nameField.setStyle("-fx-background-radius: 6; -fx-border-radius: 6;");
// nameField.setMaxWidth(400);

// //---Company Name
// TextField companyField = new TextField();
// companyField.setPromptText("Company Name");
// companyField.setStyle("-fx-background-radius: 6; -fx-border-radius: 6;");
// companyField.setMaxWidth(400);

// // --- Description
// TextArea descField = new TextArea();
// descField.setPromptText("Product Description");
// descField.setPrefRowCount(3);
// descField.setStyle("-fx-background-radius: 6; -fx-border-radius: 6;");
// descField.setMaxWidth(400);

// // --- Price Field
// TextField priceField = new TextField();
// priceField.setPromptText("Price (₹)");
// priceField.setStyle("-fx-background-radius: 6; -fx-border-radius: 6;");
// priceField.setMaxWidth(400);

// // --- Quantity
// TextField qtyField = new TextField();
// qtyField.setPromptText("Available Quantity");
// qtyField.setStyle("-fx-background-radius: 6; -fx-border-radius: 6;");
// qtyField.setMaxWidth(400);

// // --- Category
// ComboBox<String> categoryBox = new ComboBox<>();
// categoryBox.getItems().addAll("Tools", "Plumbing", "Electrical",
// "Construction", "Fittings");
// categoryBox.setPromptText("Select Category");
// categoryBox.setStyle("-fx-background-radius: 6; -fx-border-radius: 6;");
// categoryBox.setMaxWidth(400);

// // Image Upload
// Button uploadBtn = new Button("Upload Product Image");
// uploadBtn.setStyle("-fx-background-color: #444; -fx-text-fill: white;
// -fx-background-radius: 6;");

// ImageView imageView = new ImageView();
// imageView.setFitHeight(120);
// imageView.setFitWidth(120);
// imageView.setPreserveRatio(true);

// uploadBtn.setOnAction(e -> {
// FileChooser fileChooser = new FileChooser();
// fileChooser.setTitle("Select Product Image");
// File file = fileChooser.showOpenDialog(apStage);
// if (file != null) {
// imageView.setImage(new Image(file.toURI().toString()));
// imgUrl = file.toURI().toString();
// }
// });

// // --- Submit Button
// Button submitBtn = new Button("Add Product");
// submitBtn.setStyle(
// "-fx-background-color: #222; -fx-text-fill: white; -fx-font-weight: bold;
// -fx-background-radius: 6;");
// submitBtn.setOnAction(e -> {
// // String name = nameField.getText();
// SignUpModel sg = new SignUpModel();
// AddProductModel adm = new AddProductModel();
// adm.setName(nameField.getText());
// adm.setDesc(descField.getText());
// adm.setPrice(priceField.getText());
// adm.setQty(qtyField.getText());
// adm.setCategory(categoryBox.getValue());
// adm.setImgUrl(imgUrl);
// adm.setCompanyName(companyField.getText());
// adm.setProductId(UUID.randomUUID().toString());

// SignUpModel sp = new SignUpModel();
// Database.addProduct(
// adm.getName(),
// adm.getDesc(),
// adm.getPrice(),
// adm.getQty(),
// adm.getCategory(),
// adm.getImgUrl(),
// adm.getProductId()
// ,adm.getCompanyName());

// // String desc = descField.getText();
// // String price = priceField.getText();
// // String qty = qtyField.getText();
// // String category = categoryBox.getValue();

// // 🔧 Validation or upload logic goes here
// // System.out.println("Product added: " + name + ", ₹" + price + ", Qty: " +
// // qty);
// });

// // --- Form Layout
// VBox formBox = new VBox(45,
// hb,
// titleLabel,
// nameField,
// companyField,
// descField,
// priceField,
// qtyField,
// categoryBox,
// uploadBtn,
// imageView,
// submitBtn);
// formBox.setAlignment(Pos.TOP_CENTER);
// formBox.setPadding(new Insets(50));

// // Gradient Background Setup
// Background gradientBackground = new Background(new BackgroundFill(
// new LinearGradient(
// 0, 0, 1, 1, true, CycleMethod.NO_CYCLE,
// new Stop(0, Color.BLACK),
// new Stop(1, Color.DARKRED)),
// CornerRadii.EMPTY,
// Insets.EMPTY));

// formBox.setBackground(gradientBackground);

// ScrollPane scrollPane = new ScrollPane(formBox);
// scrollPane.setFitToWidth(true);
// scrollPane.setStyle("-fx-background-color: transparent;");

// return scrollPane;

// }

// /*
// * public void start(Stage stage) {
// * // --- Title Label
// * Label titleLabel = new Label("Add New Product");
// * titleLabel.
// * setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill:
// white;"
// * );
// *
// * // --- Product Name
// * TextField nameField = new TextField();
// * nameField.setPromptText("Product Name");
// * nameField.setStyle("-fx-background-radius: 6; -fx-border-radius: 6;");
// *
// * // --- Description
// * TextArea descField = new TextArea();
// * descField.setPromptText("Product Description");
// * descField.setPrefRowCount(3);
// * descField.setStyle("-fx-background-radius: 6; -fx-border-radius: 6;");
// *
// * // --- Price Field
// * TextField priceField = new TextField();
// * priceField.setPromptText("Price (₹)");
// * priceField.setStyle("-fx-background-radius: 6; -fx-border-radius: 6;");
// *
// * // --- Quantity
// * TextField qtyField = new TextField();
// * qtyField.setPromptText("Available Quantity");
// * qtyField.setStyle("-fx-background-radius: 6; -fx-border-radius: 6;");
// *
// * // --- Category
// * ComboBox<String> categoryBox = new ComboBox<>();
// * categoryBox.getItems().addAll("Tools", "Plumbing", "Electrical",
// * "Construction", "Fittings");
// * categoryBox.setPromptText("Select Category");
// * categoryBox.setStyle("-fx-background-radius: 6; -fx-border-radius: 6;");
// *
// * // Image Upload
// * Button uploadBtn = new Button("Upload Product Image");
// * uploadBtn.
// * setStyle("-fx-background-color: #444; -fx-text-fill: white;
// -fx-background-radius: 6;"
// * );
// *
// * ImageView imageView = new ImageView();
// * imageView.setFitHeight(120);
// * imageView.setFitWidth(120);
// * imageView.setPreserveRatio(true);
// *
// * uploadBtn.setOnAction(e -> {
// * FileChooser fileChooser = new FileChooser();
// * fileChooser.setTitle("Select Product Image");
// * File file = fileChooser.showOpenDialog(stage);
// * if (file != null) {
// * imageView.setImage(new Image(file.toURI().toString()));
// * }
// * });
// *
// * // --- Submit Button
// * Button submitBtn = new Button("Add Product");
// * submitBtn.
// * setStyle("-fx-background-color: #222; -fx-text-fill: white;
// -fx-font-weight: bold; -fx-background-radius: 6;"
// * );
// * submitBtn.setOnAction(e -> {
// * String name = nameField.getText();
// * String desc = descField.getText();
// * String price = priceField.getText();
// * String qty = qtyField.getText();
// * String category = categoryBox.getValue();
// *
// * // 🔧 Validation or upload logic goes here
// * System.out.println("Product added: " + name + ", ₹" + price + ", Qty: " +
// * qty);
// * });
// *
// * // --- Form Layout
// * VBox formBox = new VBox(10,
// * titleLabel,
// * nameField,
// * descField,
// * priceField,
// * qtyField,
// * categoryBox,
// * uploadBtn,
// * imageView,
// * submitBtn
// * );
// * formBox.setAlignment(Pos.TOP_CENTER);
// * formBox.setPadding(new Insets(20));
// *
// * // Gradient Background Setup
// * Background gradientBackground = new Background(new BackgroundFill(
// * new LinearGradient(
// * 0, 0, 1, 1, true, CycleMethod.NO_CYCLE,
// * new Stop(0, Color.BLACK),
// * new Stop(1, Color.DARKRED)
// * ),
// * CornerRadii.EMPTY,
// * Insets.EMPTY
// * ));
// *
// * formBox.setBackground(gradientBackground);
// *
// * ScrollPane scrollPane = new ScrollPane(formBox);
// * scrollPane.setFitToWidth(true);
// * scrollPane.setStyle("-fx-background-color: transparent;");
// *
// * Scene scene = new Scene(scrollPane, 450, 600);
// * stage.setScene(scene);
// * stage.setTitle("Hardify | Vendor - Add Product");
// * stage.show();
// * }
// */

// }
