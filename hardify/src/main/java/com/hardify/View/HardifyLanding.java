package com.hardify.View;

import com.hardify.controller.Database;
import javafx.animation.*;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;

public class HardifyLanding extends Application {

        // Professional Black, Gray, Red Color Palette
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
        private static final String CARD_HOVER = "#2A2A2A";

        Stage landingStage;
        Scene landingScene, signUpScene, loginScene;

        @Override
        public void start(Stage myStage) {
                Database.initializeFireBase();

                // Enhanced Top bar with animations
                HBox topBar = createEnhancedTopBar();

                // Enhanced Header Section with animations
                VBox headerSection = createEnhancedHeaderSection();

                // Enhanced Features Section with animations
                HBox features = createEnhancedFeaturesSection();

                // Enhanced Footer Section with animations
                VBox footerSection = createFooterSection();

                VBox root = new VBox(topBar, headerSection, features, footerSection);
                root.setStyle(
                                "-fx-background-color: linear-gradient(to bottom, " + PRIMARY_BLACK + " 0%, " +
                                                SECONDARY_BLACK + " 50%, " + PRIMARY_BLACK + " 100%);");
                root.setSpacing(0);

                // Add ScrollPane to handle content overflow
                ScrollPane scrollPane = new ScrollPane(root);
                scrollPane.setFitToWidth(true);
                scrollPane.setFitToHeight(true);
                scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
                scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
                scrollPane.setStyle(
                                "-fx-background: " + PRIMARY_BLACK + ";" +
                                                "-fx-background-color: " + PRIMARY_BLACK + ";");

                Scene scene = new Scene(scrollPane, 1500, 800);
                landingStage = myStage;
                landingScene = scene;
                myStage.setTitle("Hardify");
                myStage.getIcons().add(new Image("Assets\\Images\\Logo.jpg"));
                myStage.setScene(scene);
                myStage.show();

                // Enhanced page entrance animation
                FadeTransition fadeIn = new FadeTransition(Duration.millis(1200), root);
                fadeIn.setFromValue(0.0);
                fadeIn.setToValue(1.0);

                ScaleTransition scaleIn = new ScaleTransition(Duration.millis(1200), root);
                scaleIn.setFromX(0.95);
                scaleIn.setFromY(0.95);
                scaleIn.setToX(1.0);
                scaleIn.setToY(1.0);

                ParallelTransition entrance = new ParallelTransition(fadeIn, scaleIn);
                entrance.play();
        }

        private HBox createEnhancedTopBar() {
                HBox topBar = new HBox();
                topBar.setPadding(new Insets(20, 30, 20, 30));
                topBar.setSpacing(15);
                topBar.setStyle(
                                "-fx-background-color: linear-gradient(to right, " + SECONDARY_BLACK + ", " +
                                                DARK_GRAY + ", " + SECONDARY_BLACK + ");" +
                                                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.8), 12, 0, 0, 4);" +
                                                "-fx-border-color: " + BORDER_GRAY + ";" +
                                                "-fx-border-width: 0 0 1 0;");
                topBar.setAlignment(Pos.CENTER_LEFT);

                // Enhanced Logo with red glow
                ImageView logoImgV = new ImageView(new Image("Assets\\Images\\Logo.jpg"));
                logoImgV.setFitHeight(50);
                logoImgV.setFitWidth(50);
                logoImgV.setStyle(
                                "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 12, 0.6, 0, 0);");

                // Logo animations
                RotateTransition logoRotate = new RotateTransition(Duration.millis(600), logoImgV);
                logoRotate.setByAngle(360);

                ScaleTransition logoScale = new ScaleTransition(Duration.millis(200), logoImgV);

                logoImgV.setOnMouseEntered(e -> {
                        logoRotate.play();
                        logoScale.setToX(1.1);
                        logoScale.setToY(1.1);
                        logoScale.play();
                });

                logoImgV.setOnMouseExited(e -> {
                        logoScale.setToX(1.0);
                        logoScale.setToY(1.0);
                        logoScale.play();
                });

                // Brand name with red accent
                Text brandName = new Text("HARDIFY");
                brandName.setStyle(
                                "-fx-font-family: 'Segoe UI', 'Arial';" +
                                                "-fx-font-size: 26px;" +
                                                "-fx-font-weight: bold;" +
                                                "-fx-fill: " + TEXT_WHITE + ";" +
                                                "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 3, 0.5, 1, 1);");

                // Brand name entrance animation
                TranslateTransition brandSlide = new TranslateTransition(Duration.millis(800), brandName);
                brandSlide.setFromX(-50);
                brandSlide.setToX(0);
                brandSlide.setDelay(Duration.millis(300));
                brandSlide.play();

                HBox logoSection = new HBox(12, logoImgV, brandName);
                logoSection.setAlignment(Pos.CENTER_LEFT);

                Region spacer = new Region();
                HBox.setHgrow(spacer, Priority.ALWAYS);

                // Enhanced Login Button
                Button loginButton = createEnhancedButton("LOGIN", MEDIUM_GRAY);
                loginButton.setOnAction(e -> {
                        createButtonClickAnimation(loginButton, () -> {
                                initializeLogIn();
                                landingStage.setScene(loginScene);
                        });
                });

                // Enhanced Sign Up Button with red accent
                Button signUpButton = createEnhancedButton("SIGN UP", ACCENT_RED);
                signUpButton.setOnAction(e -> {
                        createButtonClickAnimation(signUpButton, () -> {
                                initializeSignUp();
                                landingStage.setScene(signUpScene);
                        });
                });

                // Buttons entrance animation
                TranslateTransition loginSlide = new TranslateTransition(Duration.millis(600), loginButton);
                loginSlide.setFromX(50);
                loginSlide.setToX(0);
                loginSlide.setDelay(Duration.millis(500));

                TranslateTransition signUpSlide = new TranslateTransition(Duration.millis(600), signUpButton);
                signUpSlide.setFromX(50);
                signUpSlide.setToX(0);
                signUpSlide.setDelay(Duration.millis(600));

                loginSlide.play();
                signUpSlide.play();

                topBar.getChildren().addAll(logoSection, spacer, loginButton, signUpButton);
                return topBar;
        }

        private VBox createEnhancedHeaderSection() {
                VBox headerSection = new VBox();
                headerSection.setAlignment(Pos.CENTER);
                headerSection.setSpacing(30);
                headerSection.setPadding(new Insets(70, 50, 40, 50));

                // Enhanced Main Heading
                Text heading = new Text("Professional Hardware Solutions");
                heading.setStyle(
                                "-fx-font-family: 'Segoe UI', 'Arial';" +
                                                "-fx-font-size: 44px;" +
                                                "-fx-font-weight: bold;" +
                                                "-fx-fill: " + TEXT_WHITE + ";" +
                                                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.8), 4, 0, 2, 2);");

                Text subHeading = new Text("Delivered with Excellence");
                subHeading.setStyle(
                                "-fx-font-family: 'Segoe UI', 'Arial';" +
                                                "-fx-font-size: 44px;" +
                                                "-fx-font-weight: bold;" +
                                                "-fx-fill: linear-gradient(to right, " + ACCENT_RED + ", " + BRIGHT_RED
                                                + ");" +
                                                "-fx-effect: dropshadow(gaussian, " + DARK_RED + ", 6, 0.4, 2, 2);");

                VBox titleBox = new VBox(8, heading, subHeading);
                titleBox.setAlignment(Pos.CENTER);

                // Title animations
                ScaleTransition headingScale = new ScaleTransition(Duration.millis(1000), heading);
                headingScale.setFromX(0.8);
                headingScale.setFromY(0.8);
                headingScale.setToX(1.0);
                headingScale.setToY(1.0);

                FadeTransition headingFade = new FadeTransition(Duration.millis(1000), heading);
                headingFade.setFromValue(0.0);
                headingFade.setToValue(1.0);

                ParallelTransition headingAnimation = new ParallelTransition(headingScale, headingFade);
                headingAnimation.setDelay(Duration.millis(200));
                headingAnimation.play();

                // Subheading animation
                TranslateTransition subHeadingSlide = new TranslateTransition(Duration.millis(800), subHeading);
                subHeadingSlide.setFromY(30);
                subHeadingSlide.setToY(0);
                subHeadingSlide.setDelay(Duration.millis(600));

                FadeTransition subHeadingFade = new FadeTransition(Duration.millis(800), subHeading);
                subHeadingFade.setFromValue(0.0);
                subHeadingFade.setToValue(1.0);
                subHeadingFade.setDelay(Duration.millis(600));

                ParallelTransition subHeadingAnimation = new ParallelTransition(subHeadingSlide, subHeadingFade);
                subHeadingAnimation.play();

                // Animated underline with red gradient
                Region underline = new Region();
                underline.setPrefHeight(3);
                underline.setPrefWidth(350);
                underline.setStyle(
                                "-fx-background-color: linear-gradient(to right, " + ACCENT_RED + ", " + BRIGHT_RED
                                                + ", " + DARK_RED
                                                + ");" +
                                                "-fx-background-radius: 1.5;");

                // Wave animation for underline
                ScaleTransition underlineScale = new ScaleTransition(Duration.millis(1500), underline);
                underlineScale.setFromX(0.0);
                underlineScale.setToX(1.0);
                underlineScale.setDelay(Duration.millis(800));

                // Pulsing effect with red glow
                Timeline underlinePulse = new Timeline(
                                new KeyFrame(Duration.ZERO, new KeyValue(underline.scaleYProperty(), 1.0)),
                                new KeyFrame(Duration.millis(1000), new KeyValue(underline.scaleYProperty(), 1.5)),
                                new KeyFrame(Duration.millis(2000), new KeyValue(underline.scaleYProperty(), 1.0)));
                underlinePulse.setCycleCount(Timeline.INDEFINITE);
                underlinePulse.setDelay(Duration.millis(2000));

                underlineScale.play();
                underlinePulse.play();

                // Enhanced Description
                Text description = new Text(
                                "Connect with trusted hardware suppliers, streamline your procurement process,\nand manage your projects with professional-grade tools and materials.");
                description.setStyle(
                                "-fx-font-family: 'Segoe UI', 'Arial';" +
                                                "-fx-font-size: 18px;" +
                                                "-fx-fill: " + TEXT_LIGHT_GRAY + ";" +
                                                "-fx-text-alignment: center;" +
                                                "-fx-line-spacing: 2px;");

                // Description fade-in animation
                FadeTransition descFade = new FadeTransition(Duration.millis(1000), description);
                descFade.setFromValue(0.0);
                descFade.setToValue(1.0);
                descFade.setDelay(Duration.millis(1200));
                descFade.play();

                // Call-to-action section
                HBox ctaSection = new HBox(25);
                ctaSection.setAlignment(Pos.CENTER);

                Button getStartedBtn = createEnhancedButton("Get Started Today", ACCENT_RED);
                getStartedBtn.setStyle(
                                getStartedBtn.getStyle() +
                                                "-fx-font-size: 16px;" +
                                                "-fx-padding: 18 40 18 40;");
                getStartedBtn.setOnAction(e -> {
                        createButtonClickAnimation(getStartedBtn, () -> {
                                initializeSignUp();
                                landingStage.setScene(signUpScene);
                        });
                });

                Button learnMoreBtn = createOutlineButton("Learn More", LIGHT_GRAY);
                learnMoreBtn.setOnAction(e -> {
                        createButtonClickAnimation(learnMoreBtn, () -> {
                                // Could add a learn more page or scroll to features
                        });
                });

                // CTA buttons bounce animation
                TranslateTransition getStartedBounce = new TranslateTransition(Duration.millis(600), getStartedBtn);
                getStartedBounce.setFromY(50);
                getStartedBounce.setToY(0);
                getStartedBounce.setDelay(Duration.millis(1600));

                ScaleTransition getStartedScale = new ScaleTransition(Duration.millis(600), getStartedBtn);
                getStartedScale.setFromX(0.8);
                getStartedScale.setFromY(0.8);
                getStartedScale.setToX(1.0);
                getStartedScale.setToY(1.0);
                getStartedScale.setDelay(Duration.millis(1600));

                TranslateTransition learnMoreBounce = new TranslateTransition(Duration.millis(600), learnMoreBtn);
                learnMoreBounce.setFromY(50);
                learnMoreBounce.setToY(0);
                learnMoreBounce.setDelay(Duration.millis(1800));

                ScaleTransition learnMoreScale = new ScaleTransition(Duration.millis(600), learnMoreBtn);
                learnMoreScale.setFromX(0.8);
                learnMoreScale.setFromY(0.8);
                learnMoreScale.setToX(1.0);
                learnMoreScale.setToY(1.0);
                learnMoreScale.setDelay(Duration.millis(1800));

                ParallelTransition getStartedAnimation = new ParallelTransition(getStartedBounce, getStartedScale);
                ParallelTransition learnMoreAnimation = new ParallelTransition(learnMoreBounce, learnMoreScale);

                getStartedAnimation.play();
                learnMoreAnimation.play();

                ctaSection.getChildren().addAll(getStartedBtn, learnMoreBtn);
                headerSection.getChildren().addAll(titleBox, underline, description, ctaSection);

                return headerSection;
        }

        private HBox createEnhancedFeaturesSection() {
                HBox features = new HBox(30);
                features.setSpacing(30);
                features.setAlignment(Pos.CENTER);
                features.setPadding(new Insets(20, 50, 70, 50));

                VBox[] cards = {
                                createEnhancedCard("Smart Search",
                                                "Advanced search algorithms to find the right tools and materials from verified suppliers",
                                                "🔍", ACCENT_RED, false),
                                createEnhancedCard("Express Delivery",
                                                "Professional logistics network ensuring timely delivery to your project site",
                                                "🚚",
                                                BRIGHT_RED, false),
                                createEnhancedCard("Trusted Partners",
                                                "Collaborate with certified local hardware businesses and suppliers",
                                                "🏪", DARK_RED, false),
                                createEnhancedCard("Project Management",
                                                "Comprehensive project tracking with cost analysis and inventory management",
                                                "📊", MEDIUM_GRAY,
                                                true)
                };

                // Enhanced staggered animations for cards
                for (int i = 0; i < cards.length; i++) {
                        VBox card = cards[i];

                        // Initial position for animation
                        card.setTranslateY(100);
                        card.setOpacity(0);
                        card.setScaleX(0.8);
                        card.setScaleY(0.8);

                        // Multiple animation effects
                        TranslateTransition cardSlide = new TranslateTransition(Duration.millis(800), card);
                        cardSlide.setFromY(100);
                        cardSlide.setToY(0);

                        FadeTransition cardFade = new FadeTransition(Duration.millis(800), card);
                        cardFade.setFromValue(0.0);
                        cardFade.setToValue(1.0);

                        ScaleTransition cardScale = new ScaleTransition(Duration.millis(800), card);
                        cardScale.setFromX(0.8);
                        cardScale.setFromY(0.8);
                        cardScale.setToX(1.0);
                        cardScale.setToY(1.0);

                        // Rotation effect
                        RotateTransition cardRotate = new RotateTransition(Duration.millis(800), card);
                        cardRotate.setFromAngle(-10);
                        cardRotate.setToAngle(0);

                        ParallelTransition cardAnimation = new ParallelTransition(cardSlide, cardFade, cardScale,
                                        cardRotate);
                        cardAnimation.setDelay(Duration.millis(1200 + (200 * i)));
                        cardAnimation.play();

                        // Continuous floating animation
                        Timeline floatingAnimation = new Timeline(
                                        new KeyFrame(Duration.ZERO, new KeyValue(card.translateYProperty(), 0)),
                                        new KeyFrame(Duration.millis(2000),
                                                        new KeyValue(card.translateYProperty(), -10)),
                                        new KeyFrame(Duration.millis(4000),
                                                        new KeyValue(card.translateYProperty(), 0)));
                        floatingAnimation.setCycleCount(Timeline.INDEFINITE);
                        floatingAnimation.setDelay(Duration.millis(2000 + (300 * i)));
                        floatingAnimation.play();

                        features.getChildren().add(card);
                }

                return features;
        }

        private VBox createFooterSection() {
                VBox footerSection = new VBox(18);
                footerSection.setAlignment(Pos.CENTER);
                footerSection.setPadding(new Insets(45, 50, 35, 50));
                footerSection.setStyle(
                                "-fx-background-color: linear-gradient(to right, " + PRIMARY_BLACK + ", "
                                                + SECONDARY_BLACK + ");" +
                                                "-fx-border-color: " + BORDER_GRAY + ";" +
                                                "-fx-border-width: 1 0 0 0;");

                Text tagline = new Text("Engineering Excellence in Hardware Solutions");
                tagline.setStyle(
                                "-fx-font-family: 'Segoe UI', 'Arial';" +
                                                "-fx-font-size: 18px;" +
                                                "-fx-fill: " + ACCENT_RED + ";" +
                                                "-fx-font-weight: bold;" +
                                                "-fx-effect: dropshadow(gaussian, " + DARK_RED + ", 4, 0.3, 1, 1);");

                Text footerText = new Text(
                                "© 2025 Hardify. Professional hardware procurement and project management solutions.");
                footerText.setStyle(
                                "-fx-font-family: 'Segoe UI', 'Arial';" +
                                                "-fx-font-size: 14px;" +
                                                "-fx-fill: " + TEXT_MEDIUM_GRAY + ";");

                // Footer entrance animations
                FadeTransition taglineFade = new FadeTransition(Duration.millis(1000), tagline);
                taglineFade.setFromValue(0.0);
                taglineFade.setToValue(1.0);
                taglineFade.setDelay(Duration.millis(2000));

                TranslateTransition footerSlide = new TranslateTransition(Duration.millis(800), footerText);
                footerSlide.setFromY(20);
                footerSlide.setToY(0);
                footerSlide.setDelay(Duration.millis(2200));

                FadeTransition footerFade = new FadeTransition(Duration.millis(800), footerText);
                footerFade.setFromValue(0.0);
                footerFade.setToValue(1.0);
                footerFade.setDelay(Duration.millis(2200));

                taglineFade.play();
                ParallelTransition footerAnimation = new ParallelTransition(footerSlide, footerFade);
                footerAnimation.play();

                footerSection.getChildren().addAll(tagline, footerText);
                return footerSection;
        }

        private Button createEnhancedButton(String text, String color) {
                Button button = new Button(text);
                button.setStyle(
                                "-fx-background-color: " + color + ";" +
                                                "-fx-text-fill: " + TEXT_WHITE + ";" +
                                                "-fx-font-family: 'Segoe UI', 'Arial';" +
                                                "-fx-font-weight: bold;" +
                                                "-fx-font-size: 14px;" +
                                                "-fx-padding: 14 28 14 28;" +
                                                "-fx-background-radius: 8;" +
                                                "-fx-border-radius: 8;" +
                                                "-fx-cursor: hand;" +
                                                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.6), 6, 0, 0, 3);");

                // Enhanced hover animations
                ScaleTransition buttonScale = new ScaleTransition(Duration.millis(150), button);
                TranslateTransition buttonFloat = new TranslateTransition(Duration.millis(150), button);

                button.setOnMouseEntered(e -> {
                        String hoverColor = color.equals(ACCENT_RED) ? BRIGHT_RED
                                        : color.equals(MEDIUM_GRAY) ? LIGHT_GRAY : "derive(" + color + ", 15%)";

                        button.setStyle(
                                        "-fx-background-color: " + hoverColor + ";" +
                                                        "-fx-text-fill: " + TEXT_WHITE + ";" +
                                                        "-fx-font-family: 'Segoe UI', 'Arial';" +
                                                        "-fx-font-weight: bold;" +
                                                        "-fx-font-size: 14px;" +
                                                        "-fx-padding: 14 28 14 28;" +
                                                        "-fx-background-radius: 8;" +
                                                        "-fx-border-radius: 8;" +
                                                        "-fx-cursor: hand;" +
                                                        "-fx-effect: dropshadow(gaussian, "
                                                        + (color.equals(ACCENT_RED) ? DARK_RED : "rgba(0,0,0,0.8)")
                                                        + ", 10, 0, 0, 5);");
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
                                                        "-fx-font-family: 'Segoe UI', 'Arial';" +
                                                        "-fx-font-weight: bold;" +
                                                        "-fx-font-size: 14px;" +
                                                        "-fx-padding: 14 28 14 28;" +
                                                        "-fx-background-radius: 8;" +
                                                        "-fx-border-radius: 8;" +
                                                        "-fx-cursor: hand;" +
                                                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.6), 6, 0, 0, 3);");
                        buttonScale.setToX(1.0);
                        buttonScale.setToY(1.0);
                        buttonFloat.setToY(0);
                        buttonScale.play();
                        buttonFloat.play();
                });

                return button;
        }

        private Button createOutlineButton(String text, String color) {
                Button button = new Button(text);
                button.setStyle(
                                "-fx-background-color: transparent;" +
                                                "-fx-text-fill: " + color + ";" +
                                                "-fx-font-family: 'Segoe UI', 'Arial';" +
                                                "-fx-font-weight: bold;" +
                                                "-fx-font-size: 14px;" +
                                                "-fx-padding: 14 28 14 28;" +
                                                "-fx-border-color: " + color + ";" +
                                                "-fx-border-width: 2;" +
                                                "-fx-background-radius: 8;" +
                                                "-fx-border-radius: 8;" +
                                                "-fx-cursor: hand;");

                // Enhanced hover animations
                ScaleTransition buttonScale = new ScaleTransition(Duration.millis(150), button);
                TranslateTransition buttonFloat = new TranslateTransition(Duration.millis(150), button);

                button.setOnMouseEntered(e -> {
                        button.setStyle(
                                        "-fx-background-color: " + color + ";" +
                                                        "-fx-text-fill: " + TEXT_WHITE + ";" +
                                                        "-fx-font-family: 'Segoe UI', 'Arial';" +
                                                        "-fx-font-weight: bold;" +
                                                        "-fx-font-size: 14px;" +
                                                        "-fx-padding: 14 28 14 28;" +
                                                        "-fx-border-color: " + color + ";" +
                                                        "-fx-border-width: 2;" +
                                                        "-fx-background-radius: 8;" +
                                                        "-fx-border-radius: 8;" +
                                                        "-fx-cursor: hand;" +
                                                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.6), 6, 0, 0, 3);");
                        buttonScale.setToX(1.05);
                        buttonScale.setToY(1.05);
                        buttonFloat.setToY(-2);
                        buttonScale.play();
                        buttonFloat.play();
                });

                button.setOnMouseExited(e -> {
                        button.setStyle(
                                        "-fx-background-color: transparent;" +
                                                        "-fx-text-fill: " + color + ";" +
                                                        "-fx-font-family: 'Segoe UI', 'Arial';" +
                                                        "-fx-font-weight: bold;" +
                                                        "-fx-font-size: 14px;" +
                                                        "-fx-padding: 14 28 14 28;" +
                                                        "-fx-border-color: " + color + ";" +
                                                        "-fx-border-width: 2;" +
                                                        "-fx-background-radius: 8;" +
                                                        "-fx-border-radius: 8;" +
                                                        "-fx-cursor: hand;");
                        buttonScale.setToX(1.0);
                        buttonScale.setToY(1.0);
                        buttonFloat.setToY(0);
                        buttonScale.play();
                        buttonFloat.play();
                });

                return button;
        }

        private VBox createEnhancedCard(String title, String desc, String icon, String accentColor,
                        boolean hasIconBackground) {
                VBox card = new VBox(18);
                card.setSpacing(18);
                card.setAlignment(Pos.CENTER);
                card.setPadding(new Insets(35, 25, 35, 25));
                card.setStyle(
                                "-fx-background-color: " + CARD_BACKGROUND + ";" +
                                                "-fx-background-radius: 15;" +
                                                "-fx-border-radius: 15;" +
                                                "-fx-border-color: " + BORDER_GRAY + ";" +
                                                "-fx-border-width: 1;" +
                                                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.5), 12, 0, 0, 6);" +
                                                "-fx-cursor: hand;");
                card.setPrefWidth(220);
                card.setPrefHeight(240);

                // Enhanced Icon with conditional background for fourth card
                Label iconLabel = new Label(icon);
                if (hasIconBackground) {
                        // Fourth card with background
                        iconLabel.setStyle(
                                        "-fx-font-size: 32px;" +
                                                        "-fx-background-color: " + accentColor + ";" +
                                                        "-fx-background-radius: 25;" +
                                                        "-fx-padding: 15;" +
                                                        "-fx-text-fill: " + TEXT_WHITE + ";" +
                                                        "-fx-effect: dropshadow(gaussian, " + accentColor
                                                        + ", 10, 0.4, 0, 0);");
                } else {
                        // First three cards without background
                        iconLabel.setStyle(
                                        "-fx-font-size: 42px;" +
                                                        "-fx-effect: dropshadow(gaussian, " + accentColor
                                                        + ", 10, 0.4, 0, 0);");
                }

                // Enhanced Title
                Text titleLabel = new Text(title);
                titleLabel.setStyle(
                                "-fx-font-family: 'Segoe UI', 'Arial';" +
                                                "-fx-font-size: 20px;" +
                                                "-fx-font-weight: bold;" +
                                                "-fx-fill: " + TEXT_WHITE + ";" +
                                                "-fx-text-alignment: center;");

                // Enhanced Description
                Text descLabel = new Text(desc);
                descLabel.setStyle(
                                "-fx-font-family: 'Segoe UI', 'Arial';" +
                                                "-fx-font-size: 13px;" +
                                                "-fx-fill: " + TEXT_LIGHT_GRAY + ";" +
                                                "-fx-text-alignment: center;" +
                                                "-fx-line-spacing: 1px;");
                descLabel.setWrappingWidth(180);

                card.getChildren().addAll(iconLabel, titleLabel, descLabel);

                // Enhanced hover animations
                ScaleTransition cardScale = new ScaleTransition(Duration.millis(200), card);
                TranslateTransition cardFloat = new TranslateTransition(Duration.millis(200), card);
                /*
                 * RotateTransition iconRotate = new RotateTransition(Duration.millis(300),
                 * iconLabel);
                 * ScaleTransition iconScale = new ScaleTransition(Duration.millis(200),
                 * iconLabel);
                 */

                card.setOnMouseEntered(e -> {
                        card.setStyle(
                                        "-fx-background-color: " + CARD_HOVER + ";" +
                                                        "-fx-background-radius: 15;" +
                                                        "-fx-border-radius: 15;" +
                                                        "-fx-border-color: " + accentColor + ";" +
                                                        "-fx-border-width: 2;" +
                                                        "-fx-effect: dropshadow(gaussian, " + accentColor
                                                        + ", 20, 0.3, 0, 10);" +
                                                        "-fx-cursor: hand;");
                        cardScale.setToX(1.03);
                        cardScale.setToY(1.03);
                        cardFloat.setToY(-8);
                        /*
                         * iconRotate.setByAngle(15);
                         * iconScale.setToX(1.1);
                         * iconScale.setToY(1.1);
                         */

                        cardScale.play();
                        cardFloat.play();
                        /*
                         * iconRotate.play();
                         * iconScale.play();
                         */
                });

                card.setOnMouseExited(e -> {
                        card.setStyle(
                                        "-fx-background-color: " + CARD_BACKGROUND + ";" +
                                                        "-fx-background-radius: 15;" +
                                                        "-fx-border-radius: 15;" +
                                                        "-fx-border-color: " + BORDER_GRAY + ";" +
                                                        "-fx-border-width: 1;" +
                                                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.5), 12, 0, 0, 6);"
                                                        +
                                                        "-fx-cursor: hand;");
                        cardScale.setToX(1.0);
                        cardScale.setToY(1.0);
                        cardFloat.setToY(0);
                        /*
                         * iconRotate.setByAngle(-15);
                         * iconScale.setToX(1.0);
                         * iconScale.setToY(1.0);
                         */

                        cardScale.play();
                        cardFloat.play();
                        /*
                         * iconRotate.play();
                         * iconScale.play();
                         */
                });

                return card;
        }

        // Enhanced button click animation
        private void createButtonClickAnimation(Button button, Runnable action) {
                ScaleTransition clickScale = new ScaleTransition(Duration.millis(100), button);
                clickScale.setToX(0.95);
                clickScale.setToY(0.95);

                clickScale.setOnFinished(e -> {
                        ScaleTransition returnScale = new ScaleTransition(Duration.millis(100), button);
                        returnScale.setToX(1.0);
                        returnScale.setToY(1.0);
                        returnScale.setOnFinished(ev -> action.run());
                        returnScale.play();
                });

                clickScale.play();
        }

        // Original createCard method preserved for compatibility
        private VBox createCard(String title, String desc, String icon) {
                Label iconLabel = new Label(icon);
                iconLabel.setFont(Font.font(30));
                iconLabel.setTextFill(Color.web(ACCENT_RED));

                Label titleLabel = new Label(title);
                titleLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 14));
                titleLabel.setTextFill(Color.web(TEXT_WHITE));

                Label descLabel = new Label(desc);
                descLabel.setFont(Font.font("Segoe UI", 12));
                descLabel.setTextFill(Color.web(TEXT_LIGHT_GRAY));
                descLabel.setWrapText(true);

                VBox box = new VBox(iconLabel, titleLabel, descLabel);
                box.setSpacing(8);
                box.setAlignment(Pos.CENTER);
                box.setPadding(new Insets(20));
                box.setStyle("-fx-background-color: " + CARD_BACKGROUND
                                + "; -fx-background-radius: 10; -fx-border-color: "
                                + BORDER_GRAY + "; -fx-border-width: 1;");
                box.setPrefWidth(200);

                return box;
        }

        // Original methods preserved exactly
        void initializeSignUp() {
                SignUpPage sg = new SignUpPage();
                sg.setSignStage(landingStage);
                signUpScene = new Scene(sg.createSignUp(), 1500, 800);
                sg.setSignScene(signUpScene);
        }

        void initializeLogIn() {
                LoginPage lg = new LoginPage();
                lg.setLoginStage(landingStage);
                loginScene = new Scene(lg.createLoginPage(), 1500, 800);
                lg.setLoginScene(loginScene);
        }

        void backbt() {
        }
}
// package com.hardify.View;

// import com.hardify.controller.Database;
// import javafx.animation.*;
// import javafx.application.Application;
// import javafx.geometry.Insets;
// import javafx.geometry.Pos;
// import javafx.scene.Scene;
// import javafx.scene.control.Button;
// import javafx.scene.control.Label;
// import javafx.scene.image.Image;
// import javafx.scene.image.ImageView;
// import javafx.scene.layout.*;
// import javafx.scene.paint.Color;
// import javafx.scene.text.Font;
// import javafx.scene.text.FontWeight;
// import javafx.scene.text.Text;
// import javafx.stage.Stage;
// import javafx.util.Duration;

// public class HardifyLanding extends Application {
// Stage landingStage;
// Scene landingScene, signUpScene, loginScene;

// @Override
// public void start(Stage myStage) {
// Database.initializeFireBase();

// // Enhanced Top bar
// HBox topBar = createEnhancedTopBar();

// // Enhanced Header Section
// VBox headerSection = createEnhancedHeaderSection();

// // Enhanced Features Section
// HBox features = createEnhancedFeaturesSection();

// // Enhanced Footer Section
// VBox footerSection = createFooterSection();

// VBox root = new VBox(topBar, headerSection, features, footerSection);
// root.setStyle(
// "-fx-background-color: linear-gradient(to bottom, #0f0f0f 0%, #1a1a1a 50%,
// #0f0f0f 100%);"
// );
// root.setSpacing(0);

// Scene scene = new Scene(root, 1000, 800);
// landingStage = myStage;
// landingScene = scene;

// myStage.setTitle("Hardify");
// myStage.getIcons().add(new Image("Assets\\\\Images\\\\Logo.jpg"));
// myStage.setScene(scene);
// myStage.show();

// // Add page fade-in animation
// FadeTransition fadeIn = new FadeTransition(Duration.millis(1000), root);
// fadeIn.setFromValue(0.0);
// fadeIn.setToValue(1.0);
// fadeIn.play();
// }

// private HBox createEnhancedTopBar() {
// HBox topBar = new HBox();
// topBar.setPadding(new Insets(20, 30, 20, 30));
// topBar.setSpacing(15);
// topBar.setStyle(
// "-fx-background-color: linear-gradient(to right, #1e1e1e, #2d2d2d, #1e1e1e);"
// +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.5), 10, 0, 0, 5);"
// );
// topBar.setAlignment(Pos.CENTER_LEFT);

// // Enhanced Logo
// ImageView logoImgV = new ImageView(new Image("Assets\\Images\\Logo.jpg"));
// logoImgV.setFitHeight(50);
// logoImgV.setFitWidth(50);
// logoImgV.setStyle(
// "-fx-effect: dropshadow(gaussian, #ff4757, 15, 0.7, 0, 0);"
// );

// // Logo rotation animation on hover
// RotateTransition logoRotate = new RotateTransition(Duration.millis(500),
// logoImgV);
// logoRotate.setByAngle(360);
// logoImgV.setOnMouseEntered(e -> logoRotate.play());

// // Brand name
// Text brandName = new Text("HARDIFY");
// brandName.setStyle(
// "-fx-font-family: 'Arial Black';" +
// "-fx-font-size: 24px;" +
// "-fx-fill: white;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.8), 3, 0, 1, 1);"
// );

// HBox logoSection = new HBox(10, logoImgV, brandName);
// logoSection.setAlignment(Pos.CENTER_LEFT);

// Region spacer = new Region();
// HBox.setHgrow(spacer, Priority.ALWAYS);

// // Enhanced Login Button
// Button loginButton = createEnhancedButton("LOGIN", "#ff4757");
// loginButton.setOnAction(e -> {
// initializeLogIn();
// landingStage.setScene(loginScene);
// });

// // Enhanced Sign Up Button
// Button signUpButton = createEnhancedButton("SIGN UP", "#2ed573");
// signUpButton.setOnAction(e -> {
// initializeSignUp();
// landingStage.setScene(signUpScene);
// });

// topBar.getChildren().addAll(logoSection, spacer, loginButton, signUpButton);
// return topBar;
// }

// private VBox createEnhancedHeaderSection() {
// VBox headerSection = new VBox();
// headerSection.setAlignment(Pos.CENTER);
// headerSection.setSpacing(25);
// headerSection.setPadding(new Insets(60, 50, 60, 50));

// // Enhanced Main Heading
// Text heading = new Text("Hardware Tools & Materials");
// heading.setStyle(
// "-fx-font-family: 'Arial Black';" +
// "-fx-font-size: 42px;" +
// "-fx-fill: white;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.8), 5, 0, 2, 2);"
// );

// Text subHeading = new Text("Delivered Fast");
// subHeading.setStyle(
// "-fx-font-family: 'Arial Black';" +
// "-fx-font-size: 42px;" +
// "-fx-fill: linear-gradient(to right, #ff4757, #ff6b6b);" +
// "-fx-effect: dropshadow(gaussian, rgba(255,71,87,0.5), 8, 0, 2, 2);"
// );

// VBox titleBox = new VBox(5, heading, subHeading);
// titleBox.setAlignment(Pos.CENTER);

// // Animated underline
// Region underline = new Region();
// underline.setPrefHeight(4);
// underline.setPrefWidth(300);
// underline.setStyle(
// "-fx-background-color: linear-gradient(to right, #ff4757, #2ed573);" +
// "-fx-background-radius: 2;"
// );

// // Animate underline
// ScaleTransition underlineScale = new ScaleTransition(Duration.millis(1500),
// underline);
// underlineScale.setFromX(0.0);
// underlineScale.setToX(1.0);
// underlineScale.setDelay(Duration.millis(500));
// underlineScale.play();

// // Enhanced Description
// Text description = new Text("Connect with local hardware stores, get your
// tools and materials delivered\nquickly, and manage your projects
// efficiently.");
// description.setStyle(
// "-fx-font-family: 'Arial';" +
// "-fx-font-size: 18px;" +
// "-fx-fill: #bdc3c7;" +
// "-fx-text-alignment: center;"
// );

// // Call-to-action section
// HBox ctaSection = new HBox(20);
// ctaSection.setAlignment(Pos.CENTER);

// Button getStartedBtn = createEnhancedButton("Get Started Today", "#ff4757");
// getStartedBtn.setStyle(
// getStartedBtn.getStyle() +
// "-fx-font-size: 16px;" +
// "-fx-padding: 18 35 18 35;"
// );
// getStartedBtn.setOnAction(e -> {
// initializeSignUp();
// landingStage.setScene(signUpScene);
// });

// Button learnMoreBtn = createOutlineButton("Learn More", "#2ed573");
// learnMoreBtn.setOnAction(e -> {
// // Could add a learn more page or scroll to features
// });

// ctaSection.getChildren().addAll(getStartedBtn, learnMoreBtn);

// headerSection.getChildren().addAll(titleBox, underline, description,
// ctaSection);

// // Add staggered animations
// Timeline headerAnimation = new Timeline(
// new KeyFrame(Duration.millis(0), new KeyValue(titleBox.opacityProperty(),
// 0)),
// new KeyFrame(Duration.millis(800), new KeyValue(titleBox.opacityProperty(),
// 1)),
// new KeyFrame(Duration.millis(200), new
// KeyValue(description.opacityProperty(), 0)),
// new KeyFrame(Duration.millis(1200), new
// KeyValue(description.opacityProperty(), 1)),
// new KeyFrame(Duration.millis(400), new KeyValue(ctaSection.opacityProperty(),
// 0)),
// new KeyFrame(Duration.millis(1600), new
// KeyValue(ctaSection.opacityProperty(), 1))
// );
// headerAnimation.play();

// return headerSection;
// }

// private HBox createEnhancedFeaturesSection() {
// HBox features = new HBox(25);
// features.setSpacing(25);
// features.setAlignment(Pos.CENTER);
// features.setPadding(new Insets(40, 50, 60, 50));

// VBox[] cards = {
// createEnhancedCard("Smart Search", "Find tools and materials from nearby
// stores", "🔍", "#3742fa"),
// createEnhancedCard("Fast Delivery", "Quick delivery to your doorstep or
// pickup", "🚚", "#2ed573"),
// createEnhancedCard("Local Stores", "Support local hardware businesses", "🏪",
// "#ff6348"),
// createEnhancedCard("Project Mode", "Bundle items and track project expenses",
// "📊", "#ffa502")
// };

// // Add staggered animations for cards
// for (int i = 0; i < cards.length; i++) {
// VBox card = cards[i];

// Timeline cardAnimation = new Timeline(
// new KeyFrame(Duration.millis(200 * i),
// new KeyValue(card.translateYProperty(), 50),
// new KeyValue(card.opacityProperty(), 0)
// ),
// new KeyFrame(Duration.millis(200 * i + 800),
// new KeyValue(card.translateYProperty(), 0),
// new KeyValue(card.opacityProperty(), 1)
// )
// );
// cardAnimation.setDelay(Duration.millis(1000));
// cardAnimation.play();

// features.getChildren().add(card);
// }

// return features;
// }

// private VBox createFooterSection() {
// VBox footerSection = new VBox(15);
// footerSection.setAlignment(Pos.CENTER);
// footerSection.setPadding(new Insets(40, 50, 30, 50));
// footerSection.setStyle(
// "-fx-background-color: linear-gradient(to right, #1e1e1e, #2d2d2d);" +
// "-fx-border-color: #333333;" +
// "-fx-border-width: 1 0 0 0;"
// );

// Text footerText = new Text("© 2024 Hardify. Connecting you with local
// hardware stores.");
// footerText.setStyle(
// "-fx-font-family: 'Arial';" +
// "-fx-font-size: 14px;" +
// "-fx-fill: #7f8c8d;"
// );

// Text tagline = new Text("Building Tomorrow, Delivering Today");
// tagline.setStyle(
// "-fx-font-family: 'Arial';" +
// "-fx-font-size: 16px;" +
// "-fx-fill: #ff4757;" +
// "-fx-font-weight: bold;"
// );

// footerSection.getChildren().addAll(tagline, footerText);
// return footerSection;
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
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 8, 0, 0, 3);"
// );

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
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 12, 0, 0, 4);"
// );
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
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 8, 0, 0, 3);"
// );
// buttonScale.setToX(1.0);
// buttonScale.setToY(1.0);
// buttonScale.play();
// });

// return button;
// }

// private Button createOutlineButton(String text, String color) {
// Button button = new Button(text);
// button.setStyle(
// "-fx-background-color: transparent;" +
// "-fx-text-fill: " + color + ";" +
// "-fx-font-weight: bold;" +
// "-fx-font-size: 14px;" +
// "-fx-padding: 12 25 12 25;" +
// "-fx-border-color: " + color + ";" +
// "-fx-border-width: 2;" +
// "-fx-background-radius: 25;" +
// "-fx-border-radius: 25;" +
// "-fx-cursor: hand;"
// );

// ScaleTransition buttonScale = new ScaleTransition(Duration.millis(100),
// button);

// button.setOnMouseEntered(e -> {
// button.setStyle(
// "-fx-background-color: " + color + ";" +
// "-fx-text-fill: white;" +
// "-fx-font-weight: bold;" +
// "-fx-font-size: 14px;" +
// "-fx-padding: 12 25 12 25;" +
// "-fx-border-color: " + color + ";" +
// "-fx-border-width: 2;" +
// "-fx-background-radius: 25;" +
// "-fx-border-radius: 25;" +
// "-fx-cursor: hand;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 8, 0, 0, 3);"
// );
// buttonScale.setToX(1.05);
// buttonScale.setToY(1.05);
// buttonScale.play();
// });

// button.setOnMouseExited(e -> {
// button.setStyle(
// "-fx-background-color: transparent;" +
// "-fx-text-fill: " + color + ";" +
// "-fx-font-weight: bold;" +
// "-fx-font-size: 14px;" +
// "-fx-padding: 12 25 12 25;" +
// "-fx-border-color: " + color + ";" +
// "-fx-border-width: 2;" +
// "-fx-background-radius: 25;" +
// "-fx-border-radius: 25;" +
// "-fx-cursor: hand;"
// );
// buttonScale.setToX(1.0);
// buttonScale.setToY(1.0);
// buttonScale.play();
// });

// return button;
// }

// private VBox createEnhancedCard(String title, String desc, String icon,
// String accentColor) {
// VBox card = new VBox(15);
// card.setSpacing(15);
// card.setAlignment(Pos.CENTER);
// card.setPadding(new Insets(30, 20, 30, 20));
// card.setStyle(
// "-fx-background-color: rgba(255,255,255,0.05);" +
// "-fx-background-radius: 20;" +
// "-fx-border-radius: 20;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 15, 0, 0, 8);" +
// "-fx-cursor: hand;"
// );
// card.setPrefWidth(200);
// card.setPrefHeight(220);

// // Enhanced Icon
// Label iconLabel = new Label(icon);
// iconLabel.setStyle(
// "-fx-font-size: 40px;" +
// "-fx-effect: dropshadow(gaussian, " + accentColor + ", 15, 0.7, 0, 0);"
// );

// // Enhanced Title
// Text titleLabel = new Text(title);
// titleLabel.setStyle(
// "-fx-font-family: 'Arial Black';" +
// "-fx-font-size: 18px;" +
// "-fx-fill: white;" +
// "-fx-text-alignment: center;"
// );

// // Enhanced Description
// Text descLabel = new Text(desc);
// descLabel.setStyle(
// "-fx-font-family: 'Arial';" +
// "-fx-font-size: 13px;" +
// "-fx-fill: #bdc3c7;" +
// "-fx-text-alignment: center;"
// );
// descLabel.setWrappingWidth(160);

// card.getChildren().addAll(iconLabel, titleLabel, descLabel);

// // Enhanced hover animations
// ScaleTransition cardScale = new ScaleTransition(Duration.millis(200), card);
// TranslateTransition cardFloat = new TranslateTransition(Duration.millis(200),
// card);

// card.setOnMouseEntered(e -> {
// card.setStyle(
// "-fx-background-color: rgba(255,255,255,0.1);" +
// "-fx-background-radius: 20;" +
// "-fx-border-radius: 20;" +
// "-fx-border-color: " + accentColor + ";" +
// "-fx-border-width: 2;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 25, 0, 0, 15);" +
// "-fx-cursor: hand;"
// );
// cardScale.setToX(1.05);
// cardScale.setToY(1.05);
// cardFloat.setToY(-10);
// cardScale.play();
// cardFloat.play();
// });

// card.setOnMouseExited(e -> {
// card.setStyle(
// "-fx-background-color: rgba(255,255,255,0.05);" +
// "-fx-background-radius: 20;" +
// "-fx-border-radius: 20;" +
// "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 15, 0, 0, 8);" +
// "-fx-cursor: hand;"
// );
// cardScale.setToX(1.0);
// cardScale.setToY(1.0);
// cardFloat.setToY(0);
// cardScale.play();
// cardFloat.play();
// });

// return card;
// }

// // Original createCard method preserved for compatibility
// private VBox createCard(String title, String desc, String icon) {
// Label iconLabel = new Label(icon);
// iconLabel.setFont(Font.font(30));
// iconLabel.setTextFill(Color.RED);

// Label titleLabel = new Label(title);
// titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));
// titleLabel.setTextFill(Color.WHITE);

// Label descLabel = new Label(desc);
// descLabel.setFont(Font.font("Arial", 12));
// descLabel.setTextFill(Color.LIGHTGRAY);
// descLabel.setWrapText(true);

// VBox box = new VBox(iconLabel, titleLabel, descLabel);
// box.setSpacing(5);
// box.setAlignment(Pos.CENTER);
// box.setPadding(new Insets(15));
// box.setStyle("-fx-background-color: #2b2b2b; -fx-background-radius: 10;");
// box.setPrefWidth(180);
// return box;
// }

// // Original methods preserved exactly
// void initializeSignUp() {
// SignUpPage sg = new SignUpPage();
// sg.setSignStage(landingStage);
// signUpScene = new Scene(sg.createSignUp(), 1000, 800);
// sg.setSignScene(signUpScene);
// }

// void initializeLogIn() {
// LoginPage lg = new LoginPage();
// lg.setLoginStage(landingStage);
// loginScene = new Scene(lg.createLoginPage(), 1000, 800);
// lg.setLoginScene(loginScene);
// }

// void backbt() {
// }
// }
