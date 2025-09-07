package com.hardify.View.UserSide;

import java.io.File;
import com.hardify.Model.LoginModelUser;
import com.hardify.Model.LoginSession;
import com.hardify.View.LoginPage;
import com.hardify.controller.Database;
import javafx.animation.*;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Separator;
import javafx.scene.image.Image;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import javafx.scene.text.Text;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.util.Duration;

public class ProfilPage {

    // Professional Black, Gray, Red Color Palette (matching previous pages)
    private static final String PRIMARY_BLACK = "#0D0D0D";
    private static final String SECONDARY_BLACK = "#1A1A1A";
    private static final String MEDIUM_GRAY = "#404040";
    private static final String LIGHT_GRAY = "#6B6B6B";
    private static final String ACCENT_RED = "#DC2626";
    private static final String BRIGHT_RED = "#EF4444";
    private static final String DARK_RED = "#B91C1C";
    private static final String TEXT_WHITE = "#FFFFFF";
    private static final String TEXT_MEDIUM_GRAY = "#9CA3AF";
    private static final String BORDER_GRAY = "#374151";
    private static final String CARD_BACKGROUND = "#1F1F1F";

    String imgUrl;
    StackPane profileBox = new StackPane();
    Stage pfStage;
    Scene pfScene, yoScene, fvScene, odScene, abScene, fbScene, loginScene;

    public Stage getPfStage() {
        return pfStage;
    }

    public void setPfStage(Stage pfStage) {
        this.pfStage = pfStage;
    }

    public Scene getPfScene() {
        return pfScene;
    }

    public void setPfScene(Scene pfScene) {
        this.pfScene = pfScene;
    }

    public VBox createProfilePage(Runnable rn) {
        VBox root = new VBox();
        root.setStyle(
            "-fx-background-color: linear-gradient(to bottom, " + PRIMARY_BLACK + " 0%, " + 
            SECONDARY_BLACK + " 50%, " + PRIMARY_BLACK + " 100%);"
        );

        // Enhanced Header Section with dark theme
        VBox headerSection = createEnhancedHeader(rn);
        
        // Enhanced Profile Section with dark theme
        VBox profileSection = createEnhancedProfileSection();
        
        // Enhanced Menu Sections with dark theme
        ScrollPane menuScrollPane = createEnhancedMenuSections();

        root.getChildren().addAll(headerSection, profileSection, menuScrollPane);

        // Simple page fade-in animation
        FadeTransition fadeIn = new FadeTransition(Duration.millis(800), root);
        fadeIn.setFromValue(0.0);
        fadeIn.setToValue(1.0);
        fadeIn.play();

        return root;
    }

    private VBox createEnhancedHeader(Runnable rn) {
        VBox headerSection = new VBox(15);
        headerSection.setPadding(new Insets(25, 40, 20, 40));

        // Enhanced Back Button Row with dark theme
        HBox backRow = new HBox();
        backRow.setAlignment(Pos.CENTER_LEFT);

        Button back = createEnhancedButton("← BACK", ACCENT_RED);
        back.setOnAction(e -> rn.run());

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        // Enhanced Status Badge with red accent
        Label statusBadge = new Label("✓ Verified User");
        statusBadge.setStyle(
            "-fx-background-color: " + ACCENT_RED + ";" +
            "-fx-text-fill: " + TEXT_WHITE + ";" +
            "-fx-padding: 8 16 8 16;" +
            "-fx-background-radius: 15;" +
            "-fx-font-size: 12px;" +
            "-fx-font-weight: bold;" +
            "-fx-font-family: 'Segoe UI', 'Arial';" +
            "-fx-effect: dropshadow(gaussian, " + DARK_RED + ", 5, 0.3, 0, 2);"
        );

        backRow.getChildren().addAll(back, spacer, statusBadge);

        // Enhanced Title with dark theme
        Text title = new Text("My Profile");
        title.setStyle(
            "-fx-font-family: 'Segoe UI', 'Arial';" +
            "-fx-font-weight: bold;" +
            "-fx-font-size: 32px;" +
            "-fx-fill: " + TEXT_WHITE + ";" +
            "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 5, 0.5, 2, 2);"
        );

        // Enhanced underline with red gradient
        Region underline = new Region();
        underline.setPrefHeight(3);
        underline.setPrefWidth(120);
        underline.setStyle(
            "-fx-background-color: linear-gradient(to right, " + ACCENT_RED + ", " + BRIGHT_RED + ");" +
            "-fx-background-radius: 2;"
        );

        // Simple underline animation
        ScaleTransition underlineScale = new ScaleTransition(Duration.millis(800), underline);
        underlineScale.setFromX(0.0);
        underlineScale.setToX(1.0);
        underlineScale.setDelay(Duration.millis(300));
        underlineScale.play();

        VBox titleSection = new VBox(10, title, underline);
        titleSection.setAlignment(Pos.CENTER_LEFT);

        headerSection.getChildren().addAll(backRow, titleSection);
        return headerSection;
    }

    private VBox createEnhancedProfileSection() {
        VBox profileSection = new VBox(25);
        profileSection.setPadding(new Insets(20, 40, 30, 40));
        profileSection.setAlignment(Pos.CENTER);

        // Enhanced Profile Card with dark theme
        VBox profileCard = new VBox(20);
        profileCard.setAlignment(Pos.CENTER);
        profileCard.setPadding(new Insets(30));
        profileCard.setStyle(
            "-fx-background-color: " + CARD_BACKGROUND + ";" +
            "-fx-border-color: " + BORDER_GRAY + ";" +
            "-fx-border-width: 1;" +
            "-fx-background-radius: 25;" +
            "-fx-border-radius: 25;" +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.6), 25, 0, 0, 10);"
        );
        profileCard.setMaxWidth(400);

        // Enhanced Profile Image Section
        VBox imageSection = createEnhancedProfileImageSection();

        // Enhanced Username with white text
        Label username = new Label(LoginModelUser.getUsername());
        username.setStyle(
            "-fx-font-family: 'Segoe UI', 'Arial';" +
            "-fx-font-weight: bold;" +
            "-fx-font-size: 24px;" +
            "-fx-text-fill: " + TEXT_WHITE + ";"
        );

        // Enhanced User Info Row with dark theme
        HBox userInfoRow = new HBox(20);
        userInfoRow.setAlignment(Pos.CENTER);

        Label memberSince = new Label("Member since 2024");
        memberSince.setStyle(
            "-fx-text-fill: " + TEXT_MEDIUM_GRAY + ";" +
            "-fx-font-size: 14px;" +
            "-fx-font-family: 'Segoe UI', 'Arial';"
        );

        Label orderCount = new Label("12 Orders");
        orderCount.setStyle(
            "-fx-background-color: " + ACCENT_RED + ";" +
            "-fx-text-fill: " + TEXT_WHITE + ";" +
            "-fx-padding: 5 12 5 12;" +
            "-fx-background-radius: 12;" +
            "-fx-font-size: 12px;" +
            "-fx-font-weight: bold;" +
            "-fx-font-family: 'Segoe UI', 'Arial';" +
            "-fx-effect: dropshadow(gaussian, " + DARK_RED + ", 3, 0.3, 0, 1);"
        );

        userInfoRow.getChildren().addAll(memberSince, orderCount);
        profileCard.getChildren().addAll(imageSection, username, userInfoRow);

        // Simple profile card entrance animation
        FadeTransition profileFade = new FadeTransition(Duration.millis(800), profileCard);
        profileFade.setFromValue(0.0);
        profileFade.setToValue(1.0);
        profileFade.setDelay(Duration.millis(400));
        profileFade.play();

        profileSection.getChildren().add(profileCard);
        return profileSection;
    }

    private VBox createEnhancedProfileImageSection() {
        VBox imageSection = new VBox(15);
        imageSection.setAlignment(Pos.CENTER);

        // Enhanced Profile Box with dark theme
        profileBox.setPrefSize(140, 140);
        profileBox.setStyle(
            "-fx-background-color: linear-gradient(45deg, " + MEDIUM_GRAY + ", " + LIGHT_GRAY + ");" +
            "-fx-background-radius: 70;" +
            "-fx-border-radius: 70;" +
            "-fx-border-color: " + ACCENT_RED + ";" +
            "-fx-border-width: 4;" +
            "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 15, 0.3, 0, 5);"
        );

        // Enhanced Rating Badge with red theme
        Label rating = new Label("⭐ Rating");
        rating.setStyle(
            "-fx-background-color: " + BRIGHT_RED + ";" +
            "-fx-text-fill: " + TEXT_WHITE + ";" +
            "-fx-padding: 6 12 6 12;" +
            "-fx-background-radius: 15;" +
            "-fx-font-size: 12px;" +
            "-fx-font-weight: bold;" +
            "-fx-font-family: 'Segoe UI', 'Arial';" +
            "-fx-effect: dropshadow(gaussian, " + DARK_RED + ", 8, 0.3, 0, 3);"
        );

        StackPane.setAlignment(rating, Pos.BOTTOM_RIGHT);
        StackPane.setMargin(rating, new Insets(0, -5, -5, 0));

        // Add default profile icon if no image
        if (profileBox.getChildren().isEmpty() || profileBox.getChildren().size() == 1) {
            Text profileIcon = new Text("👤");
            profileIcon.setStyle("-fx-font-size: 48px;");
            profileBox.getChildren().add(0, profileIcon);
        }

        profileBox.getChildren().add(rating);

        // Enhanced Add Profile Button
        Button addprofile = createEnhancedButton("📷 Add Profile", ACCENT_RED);
        addprofile.setOnAction(e -> {
            FileChooser fileChooser = new FileChooser();
            fileChooser.setTitle("Select Profile Image");
            File file = fileChooser.showOpenDialog(pfStage);
            if (file != null) {
                try {
                    Image image = new Image(file.toURI().toString());
                    if (image.isError()) {
                        System.out.println("Image loading failed: " + image.getException().getMessage());
                    } else {
                        Circle profilePic = new Circle(65);
                        profilePic.setFill(new ImagePattern(image));
                        profilePic.setStyle(
                            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.5), 10, 0, 0, 3);"
                        );
                        imgUrl = file.toURI().toString();

                        // Clear existing content and add new image
                        profileBox.getChildren().clear();
                        profileBox.getChildren().addAll(profilePic, rating);

                        Database.addUserProfileImg(LoginModelUser.getUsername(), imgUrl);

                        // Simple success animation
                        ScaleTransition successScale = new ScaleTransition(Duration.millis(300), profilePic);
                        successScale.setFromX(0.8);
                        successScale.setFromY(0.8);
                        successScale.setToX(1.0);
                        successScale.setToY(1.0);
                        successScale.play();
                    }
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            } else {
                System.out.println("No file selected.");
            }
        });

        imageSection.getChildren().addAll(profileBox, addprofile);
        return imageSection;
    }

    private ScrollPane createEnhancedMenuSections() {
        VBox menuContainer = new VBox(25);
        menuContainer.setPadding(new Insets(20, 40, 40, 40));

        // Enhanced Order Section with dark theme
        VBox orderSection = createEnhancedOrderSection();
        
        // Enhanced Other Options Section with dark theme
        VBox otherSection = createEnhancedOtherSection();

        menuContainer.getChildren().addAll(orderSection, otherSection);

        ScrollPane scrollPane = new ScrollPane(menuContainer);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle(
            "-fx-background-color: transparent;" +
            "-fx-background: transparent;"
        );
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);

        return scrollPane;
    }

    private VBox createEnhancedOrderSection() {
        VBox orderSection = new VBox(20);
        orderSection.setAlignment(Pos.CENTER);

        // Section Title with white text
        Text orderTitle = new Text("Order Management");
        orderTitle.setStyle(
            "-fx-font-family: 'Segoe UI', 'Arial';" +
            "-fx-font-weight: bold;" +
            "-fx-font-size: 20px;" +
            "-fx-fill: " + TEXT_WHITE + ";" +
            "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 3, 0.3, 1, 1);"
        );

        // Enhanced Order Box with dark theme
        VBox orderBox = new VBox(0);
        orderBox.setStyle(
            "-fx-background-color: " + CARD_BACKGROUND + ";" +
            "-fx-border-color: " + BORDER_GRAY + ";" +
            "-fx-border-width: 1;" +
            "-fx-background-radius: 20;" +
            "-fx-border-radius: 20;" +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 20, 0, 0, 8);"
        );
        orderBox.setMaxWidth(500);

        // Order Menu Items with dark theme
        VBox yourOrderItem = createEnhancedMenuItem("📦", "Your Order", "View all your recent orders", () -> {
            initializeYpurOrderPage();
            pfStage.setScene(yoScene);
        });

        VBox favoriteItem = createEnhancedMenuItem("❤", "Favorite Order", "Your most loved purchases", () -> {
            initializeFavouriteOrderPage();
            pfStage.setScene(fvScene);
        });

        VBox historyItem = createEnhancedMenuItem("📋", "Order History", "Complete purchase history", () -> {
            initializeOrderHistoryPage();
            pfStage.setScene(odScene);
        });

        orderBox.getChildren().addAll(yourOrderItem, createEnhancedSeparator(), favoriteItem, createEnhancedSeparator(), historyItem);

        // Simple staggered entrance animations
        animateMenuItemEntrance(yourOrderItem, 600);
        animateMenuItemEntrance(favoriteItem, 800);
        animateMenuItemEntrance(historyItem, 1000);

        orderSection.getChildren().addAll(orderTitle, orderBox);
        return orderSection;
    }

    private VBox createEnhancedOtherSection() {
        VBox otherSection = new VBox(20);
        otherSection.setAlignment(Pos.CENTER);

        // Section Title with white text
        Text otherTitle = new Text("More Options");
        otherTitle.setStyle(
            "-fx-font-family: 'Segoe UI', 'Arial';" +
            "-fx-font-weight: bold;" +
            "-fx-font-size: 20px;" +
            "-fx-fill: " + TEXT_WHITE + ";" +
            "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 3, 0.3, 1, 1);"
        );

        // Enhanced Other Box with dark theme
        VBox otherBox = new VBox(0);
        otherBox.setStyle(
            "-fx-background-color: " + CARD_BACKGROUND + ";" +
            "-fx-border-color: " + BORDER_GRAY + ";" +
            "-fx-border-width: 1;" +
            "-fx-background-radius: 20;" +
            "-fx-border-radius: 20;" +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 20, 0, 0, 8);"
        );
        otherBox.setMaxWidth(500);

        // Other Menu Items with dark theme
        VBox aboutItem = createEnhancedMenuItem("ℹ", "About Us", "Learn more about Hardify", () -> {
            initializeAboutUsPage();
            pfStage.setScene(abScene);
        });

        VBox feedbackItem = createEnhancedMenuItem("💬", "FeedBack", "Share your experience with us", () -> {
            initializeFeedBackPage();
            pfStage.setScene(fbScene);
        });

        VBox logoutItem = createEnhancedMenuItem("🚪", "Logout", "Sign out of your account", () -> {
            initializeLogIn();
            pfStage.setScene(loginScene);
        });

        // Special styling for logout with red hover
        logoutItem.setOnMouseEntered(e -> {
            logoutItem.setStyle(
                "-fx-background-color: " + DARK_RED + ";" +
                "-fx-cursor: hand;" +
                "-fx-background-radius: 0 0 20 20;"
            );
        });

        logoutItem.setOnMouseExited(e -> {
            logoutItem.setStyle(
                "-fx-background-color: " + CARD_BACKGROUND + ";" +
                "-fx-cursor: hand;" +
                "-fx-background-radius: 0 0 20 20;"
            );
        });

        otherBox.getChildren().addAll(aboutItem, createEnhancedSeparator(), feedbackItem, createEnhancedSeparator(), logoutItem);

        // Simple staggered entrance animations
        animateMenuItemEntrance(aboutItem, 1200);
        animateMenuItemEntrance(feedbackItem, 1400);
        animateMenuItemEntrance(logoutItem, 1600);

        otherSection.getChildren().addAll(otherTitle, otherBox);
        return otherSection;
    }

    private VBox createEnhancedMenuItem(String icon, String title, String description, Runnable action) {
        VBox menuItem = new VBox(8);
        menuItem.setPadding(new Insets(20, 25, 20, 25));
        menuItem.setStyle(
            "-fx-background-color: " + CARD_BACKGROUND + ";" +
            "-fx-cursor: hand;"
        );

        HBox contentRow = new HBox(15);
        contentRow.setAlignment(Pos.CENTER_LEFT);

        // Icon
        Text iconText = new Text(icon);
        iconText.setStyle("-fx-font-size: 24px;");

        // Text Content with white text
        VBox textContent = new VBox(3);

        Text titleText = new Text(title);
        titleText.setStyle(
            "-fx-font-family: 'Segoe UI', 'Arial';" +
            "-fx-font-weight: bold;" +
            "-fx-font-size: 16px;" +
            "-fx-fill: " + TEXT_WHITE + ";"
        );

        Text descText = new Text(description);
        descText.setStyle(
            "-fx-font-family: 'Segoe UI', 'Arial';" +
            "-fx-font-size: 13px;" +
            "-fx-fill: " + TEXT_MEDIUM_GRAY + ";"
        );

        textContent.getChildren().addAll(titleText, descText);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        // Arrow with red accent
        Text arrow = new Text("→");
        arrow.setStyle(
            "-fx-font-size: 18px;" +
            "-fx-fill: " + TEXT_MEDIUM_GRAY + ";"
        );

        contentRow.getChildren().addAll(iconText, textContent, spacer, arrow);
        menuItem.getChildren().add(contentRow);

        // Enhanced hover animations
        ScaleTransition itemScale = new ScaleTransition(Duration.millis(150), menuItem);

        menuItem.setOnMouseEntered(e -> {
            menuItem.setStyle(
                "-fx-background-color: " + MEDIUM_GRAY + ";" +
                "-fx-cursor: hand;"
            );
            arrow.setStyle(
                "-fx-font-size: 18px;" +
                "-fx-fill: " + ACCENT_RED + ";"
            );
            itemScale.setToX(1.02);
            itemScale.setToY(1.02);
            itemScale.play();
        });

        menuItem.setOnMouseExited(e -> {
            menuItem.setStyle(
                "-fx-background-color: " + CARD_BACKGROUND + ";" +
                "-fx-cursor: hand;"
            );
            arrow.setStyle(
                "-fx-font-size: 18px;" +
                "-fx-fill: " + TEXT_MEDIUM_GRAY + ";"
            );
            itemScale.setToX(1.0);
            itemScale.setToY(1.0);
            itemScale.play();
        });

        menuItem.setOnMouseClicked(e -> action.run());
        return menuItem;
    }

    private Separator createEnhancedSeparator() {
        Separator separator = new Separator();
        separator.setStyle(
            "-fx-background-color: " + BORDER_GRAY + ";" +
            "-fx-border-color: " + BORDER_GRAY + ";"
        );
        return separator;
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
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.5), 8, 0, 0, 3);"
        );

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
                "-fx-effect: dropshadow(gaussian, " + DARK_RED + ", 12, 0.4, 0, 4);"
            );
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
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.5), 8, 0, 0, 3);"
            );
            buttonScale.setToX(1.0);
            buttonScale.setToY(1.0);
            buttonFloat.setToY(0);
            buttonScale.play();
            buttonFloat.play();
        });

        return button;
    }

    // Simple animation helper method
    private void animateMenuItemEntrance(VBox menuItem, int delay) {
        menuItem.setOpacity(0.0);
        menuItem.setTranslateY(10);
        
        FadeTransition fade = new FadeTransition(Duration.millis(600), menuItem);
        fade.setFromValue(0.0);
        fade.setToValue(1.0);
        fade.setDelay(Duration.millis(delay));
        
        TranslateTransition slide = new TranslateTransition(Duration.millis(600), menuItem);
        slide.setFromY(10);
        slide.setToY(0);
        slide.setDelay(Duration.millis(delay));
        
        ParallelTransition entrance = new ParallelTransition(fade, slide);
        entrance.play();
    }

    // Original methods preserved exactly for functionality
    void initializeYpurOrderPage() {
        YourOrdersPage yo = new YourOrdersPage();
        yo.setYoStage(pfStage);
        yoScene = new Scene(yo.createYourOrderPage(this::backbt), 1500, 800);
        yo.setYoScene(yoScene);
    }

    void initializeFavouriteOrderPage() {
        FavouriteOrderPage fv = new FavouriteOrderPage();
        fv.setFvStage(pfStage);
        fvScene = new Scene(fv.createFavouriteOrderPage(LoginModelUser.getUsername(),this::backbt), 1500, 800);
        fv.setFvScene(fvScene);
    }

    void initializeOrderHistoryPage() {
        OrderHistoryPage od = new OrderHistoryPage();
        od.setOhStage(pfStage);
        odScene = new Scene(od.createOrderHistoryPage(this::backbt), 1500, 800);
        od.setOhScene(odScene);
    }

    void initializeAboutUsPage() {
        AboutUs ab = new AboutUs();
        ab.setAboutUsStage(pfStage);
        abScene = new Scene(ab.createAboutUsPage(this::backbt), 1500, 800);
        ab.setAboutUsScene(abScene);
    }

    void initializeFeedBackPage() {
        FeedBackPage fb = new FeedBackPage();
        fb.setFbStage(pfStage);
        fbScene = new Scene(fb.createFeedBackPage(this::backbt), 1500, 800);
        fb.setFbScene(fbScene);
    }

    void initializeLogIn() {
        LoginPage lg = new LoginPage();
        lg.setLoginStage(pfStage);
        loginScene = new Scene(lg.createLoginPage(), 1500, 800);
        lg.setLoginScene(loginScene);
    }

    void backbt() {
        pfStage.setScene(pfScene);
    }
}



// package com.hardify.View.UserSide;

// import java.io.File;
// import com.hardify.Model.LoginModelUser;
// import com.hardify.View.LoginPage;
// import com.hardify.controller.Database;
// import javafx.animation.*;
// import javafx.geometry.Insets;
// import javafx.geometry.Pos;
// import javafx.scene.Scene;
// import javafx.scene.control.Button;
// import javafx.scene.control.Label;
// import javafx.scene.control.ScrollPane;
// import javafx.scene.control.Separator;
// import javafx.scene.image.Image;
// import javafx.scene.image.ImageView;
// import javafx.scene.layout.HBox;
// import javafx.scene.layout.Priority;
// import javafx.scene.layout.Region;
// import javafx.scene.layout.StackPane;
// import javafx.scene.layout.VBox;
// import javafx.scene.paint.Color;
// import javafx.scene.paint.ImagePattern;
// import javafx.scene.shape.Circle;
// import javafx.scene.text.Font;
// import javafx.scene.text.FontWeight;
// import javafx.scene.text.Text;
// import javafx.stage.FileChooser;
// import javafx.stage.Stage;
// import javafx.util.Duration;

// public class ProfilPage {
//     String imgUrl;
//     StackPane profileBox = new StackPane();
//     Stage pfStage;
//     Scene pfScene, yoScene, fvScene, odScene, abScene, fbScene, loginScene;

//     public Stage getPfStage() {
//         return pfStage;
//     }

//     public void setPfStage(Stage pfStage) {
//         this.pfStage = pfStage;
//     }

//     public Scene getPfScene() {
//         return pfScene;
//     }

//     public void setPfScene(Scene pfScene) {
//         this.pfScene = pfScene;
//     }

//     public VBox createProfilePage(Runnable rn) {
//         VBox root = new VBox();
//         root.setStyle(
//             "-fx-background-color: linear-gradient(to bottom, #0f0f0f 0%, #1a1a1a 50%, #0f0f0f 100%);"
//         );

//         // Enhanced Header Section
//         VBox headerSection = createEnhancedHeader(rn);
        
//         // Enhanced Profile Section
//         VBox profileSection = createEnhancedProfileSection();
        
//         // Enhanced Menu Sections
//         ScrollPane menuScrollPane = createEnhancedMenuSections();

//         root.getChildren().addAll(headerSection, profileSection, menuScrollPane);
        
//         // Add page fade-in animation
//         FadeTransition fadeIn = new FadeTransition(Duration.millis(1000), root);
//         fadeIn.setFromValue(0.0);
//         fadeIn.setToValue(1.0);
//         fadeIn.play();

//         return root;
//     }

//     private VBox createEnhancedHeader(Runnable rn) {
//         VBox headerSection = new VBox(15);
//         headerSection.setPadding(new Insets(25, 40, 20, 40));

//         // Enhanced Back Button Row
//         HBox backRow = new HBox();
//         backRow.setAlignment(Pos.CENTER_LEFT);

//         Button back = createEnhancedButton("← BACK", "#667eea");
//         back.setOnAction(e -> rn.run());

//         Region spacer = new Region();
//         HBox.setHgrow(spacer, Priority.ALWAYS);

//         // Profile Status Badge
//         Label statusBadge = new Label("✓ Verified User");
//         statusBadge.setStyle(
//             "-fx-background-color: #2ed573;" +
//             "-fx-text-fill: white;" +
//             "-fx-padding: 8 16 8 16;" +
//             "-fx-background-radius: 15;" +
//             "-fx-font-size: 12px;" +
//             "-fx-font-weight: bold;"
//         );

//         backRow.getChildren().addAll(back, spacer, statusBadge);

//         // Enhanced Title
//         Text title = new Text("My Profile");
//         title.setStyle(
//             "-fx-font-family: 'Arial Black';" +
//             "-fx-font-size: 32px;" +
//             "-fx-fill: white;" +
//             "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.8), 5, 0, 2, 2);"
//         );

//         // Animated underline
//         Region underline = new Region();
//         underline.setPrefHeight(3);
//         underline.setPrefWidth(120);
//         underline.setStyle(
//             "-fx-background-color: linear-gradient(to right, #667eea, #764ba2);" +
//             "-fx-background-radius: 2;"
//         );

//         // Animate underline
//         ScaleTransition underlineScale = new ScaleTransition(Duration.millis(1000), underline);
//         underlineScale.setFromX(0.0);
//         underlineScale.setToX(1.0);
//         underlineScale.setDelay(Duration.millis(300));
//         underlineScale.play();

//         VBox titleSection = new VBox(10, title, underline);
//         titleSection.setAlignment(Pos.CENTER_LEFT);

//         headerSection.getChildren().addAll(backRow, titleSection);
//         return headerSection;
//     }

//     private VBox createEnhancedProfileSection() {
//         VBox profileSection = new VBox(25);
//         profileSection.setPadding(new Insets(20, 40, 30, 40));
//         profileSection.setAlignment(Pos.CENTER);

//         // Enhanced Profile Card
//         VBox profileCard = new VBox(20);
//         profileCard.setAlignment(Pos.CENTER);
//         profileCard.setPadding(new Insets(30));
//         profileCard.setStyle(
//             "-fx-background-color: white;" +
//             "-fx-background-radius: 25;" +
//             "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 25, 0, 0, 10);"
//         );
//         profileCard.setMaxWidth(400);

//         // Enhanced Profile Image Section
//         VBox imageSection = createEnhancedProfileImageSection();
        
//         // Enhanced Username
//         Label username = new Label(LoginModelUser.getUsername());
//         username.setStyle(
//             "-fx-font-family: 'Arial Black';" +
//             "-fx-font-size: 24px;" +
//             "-fx-text-fill: #2c3e50;"
//         );

//         // User Info Row
//         HBox userInfoRow = new HBox(20);
//         userInfoRow.setAlignment(Pos.CENTER);

//         Label memberSince = new Label("Member since 2024");
//         memberSince.setStyle(
//             "-fx-text-fill: #7f8c8d;" +
//             "-fx-font-size: 14px;"
//         );

//         Label orderCount = new Label("12 Orders");
//         orderCount.setStyle(
//             "-fx-background-color: #3498db;" +
//             "-fx-text-fill: white;" +
//             "-fx-padding: 5 12 5 12;" +
//             "-fx-background-radius: 12;" +
//             "-fx-font-size: 12px;" +
//             "-fx-font-weight: bold;"
//         );

//         userInfoRow.getChildren().addAll(memberSince, orderCount);

//         profileCard.getChildren().addAll(imageSection, username, userInfoRow);

//         // Add profile card animation
//         ScaleTransition profileScale = new ScaleTransition(Duration.millis(800), profileCard);
//         profileScale.setFromX(0.8);
//         profileScale.setFromY(0.8);
//         profileScale.setToX(1.0);
//         profileScale.setToY(1.0);
//         profileScale.setDelay(Duration.millis(400));
//         profileScale.play();

//         profileSection.getChildren().add(profileCard);
//         return profileSection;
//     }

//     private VBox createEnhancedProfileImageSection() {
//         VBox imageSection = new VBox(15);
//         imageSection.setAlignment(Pos.CENTER);

//         // Enhanced Profile Box
//         profileBox.setPrefSize(140, 140);
//         profileBox.setStyle(
//             "-fx-background-color: linear-gradient(45deg, #f1f2f6, #ddd);" +
//             "-fx-background-radius: 70;" +
//             "-fx-border-radius: 70;" +
//             "-fx-border-color: #667eea;" +
//             "-fx-border-width: 4;" +
//             "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 15, 0, 0, 5);"
//         );

//         // Enhanced Rating Badge
//         Label rating = new Label("⭐ Rating");
//         rating.setStyle(
//             "-fx-background-color: #D32F2F;" +
//             "-fx-text-fill: white;" +
//             "-fx-padding: 6 12 6 12;" +
//             "-fx-background-radius: 15;" +
//             "-fx-font-size: 12px;" +
//             "-fx-font-weight: bold;" +
//             "-fx-effect: dropshadow(gaussian, rgba(211,47,47,0.3), 8, 0, 0, 3);"
//         );
//         StackPane.setAlignment(rating, Pos.BOTTOM_RIGHT);
//         StackPane.setMargin(rating, new Insets(0, -5, -5, 0));

//         // Add default profile icon if no image
//         if (profileBox.getChildren().isEmpty() || profileBox.getChildren().size() == 1) {
//             Text profileIcon = new Text("👤");
//             profileIcon.setStyle("-fx-font-size: 48px;");
//             profileBox.getChildren().add(0, profileIcon);
//         }

//         profileBox.getChildren().add(rating);

//         // Enhanced Add Profile Button
//         Button addprofile = createEnhancedButton("📷 Add Profile", "#667eea");
//         addprofile.setOnAction(e -> {
//             FileChooser fileChooser = new FileChooser();
//             fileChooser.setTitle("Select Profile Image");
//             File file = fileChooser.showOpenDialog(pfStage);

//             if (file != null) {
//                 try {
//                     Image image = new Image(file.toURI().toString());
//                     if (image.isError()) {
//                         System.out.println("Image loading failed: " + image.getException().getMessage());
//                     } else {
//                         Circle profilePic = new Circle(65);
//                         profilePic.setFill(new ImagePattern(image));
//                         profilePic.setStyle(
//                             "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 10, 0, 0, 3);"
//                         );
//                         imgUrl = file.toURI().toString();
                    
//                         // Clear existing content and add new image
//                         profileBox.getChildren().clear();
//                         profileBox.getChildren().addAll(profilePic, rating);
                    
//                         Database.addUserProfileImg(LoginModelUser.getUsername(), imgUrl);
                    
//                         // Add success animation
//                         ScaleTransition successScale = new ScaleTransition(Duration.millis(300), profilePic);
//                         successScale.setFromX(0.5);
//                         successScale.setFromY(0.5);
//                         successScale.setToX(1.0);
//                         successScale.setToY(1.0);
//                         successScale.play();
//                     }
//                 } catch (Exception ex) {
//                     ex.printStackTrace();
//                 }
//             } else {
//                 System.out.println("No file selected.");
//             }
//         });

//         imageSection.getChildren().addAll(profileBox, addprofile);
//         return imageSection;
//     }

//     private ScrollPane createEnhancedMenuSections() {
//         VBox menuContainer = new VBox(25);
//         menuContainer.setPadding(new Insets(20, 40, 40, 40));

//         // Enhanced Order Section
//         VBox orderSection = createEnhancedOrderSection();
        
//         // Enhanced Other Options Section
//         VBox otherSection = createEnhancedOtherSection();

//         menuContainer.getChildren().addAll(orderSection, otherSection);

//         ScrollPane scrollPane = new ScrollPane(menuContainer);
//         scrollPane.setFitToWidth(true);
//         scrollPane.setStyle(
//             "-fx-background-color: transparent;" +
//             "-fx-background: transparent;"
//         );
//         scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
//         scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);

//         return scrollPane;
//     }

//     private VBox createEnhancedOrderSection() {
//         VBox orderSection = new VBox(20);
//         orderSection.setAlignment(Pos.CENTER);

//         // Section Title
//         Text orderTitle = new Text("Order Management");
//         orderTitle.setStyle(
//             "-fx-font-family: 'Arial Black';" +
//             "-fx-font-size: 20px;" +
//             "-fx-fill: white;" +
//             "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.8), 3, 0, 1, 1);"
//         );

//         // Enhanced Order Box
//         VBox orderBox = new VBox(0);
//         orderBox.setStyle(
//             "-fx-background-color: white;" +
//             "-fx-background-radius: 20;" +
//             "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 20, 0, 0, 8);"
//         );
//         orderBox.setMaxWidth(500);

//         // Order Menu Items
//         VBox yourOrderItem = createEnhancedMenuItem("📦", "Your Order", "View all your recent orders", () -> {
//             initializeYpurOrderPage();
//             pfStage.setScene(yoScene);
//         });

//         VBox favoriteItem = createEnhancedMenuItem("❤️", "Favorite Order", "Your most loved purchases", () -> {
//             initializeFavouriteOrderPage();
//             pfStage.setScene(fvScene);
//         });

//         VBox historyItem = createEnhancedMenuItem("📋", "Order History", "Complete purchase history", () -> {
//             initializeOrderHistoryPage();
//             pfStage.setScene(odScene);
//         });

//         orderBox.getChildren().addAll(yourOrderItem, createSeparator(), favoriteItem, createSeparator(), historyItem);

//         // Add staggered animations
//         Timeline orderAnimation = new Timeline(
//             new KeyFrame(Duration.millis(0), new KeyValue(yourOrderItem.opacityProperty(), 0)),
//             new KeyFrame(Duration.millis(600), new KeyValue(yourOrderItem.opacityProperty(), 1)),
//             new KeyFrame(Duration.millis(200), new KeyValue(favoriteItem.opacityProperty(), 0)),
//             new KeyFrame(Duration.millis(800), new KeyValue(favoriteItem.opacityProperty(), 1)),
//             new KeyFrame(Duration.millis(400), new KeyValue(historyItem.opacityProperty(), 0)),
//             new KeyFrame(Duration.millis(1000), new KeyValue(historyItem.opacityProperty(), 1))
//         );
//         orderAnimation.setDelay(Duration.millis(800));
//         orderAnimation.play();

//         orderSection.getChildren().addAll(orderTitle, orderBox);
//         return orderSection;
//     }

//     private VBox createEnhancedOtherSection() {
//         VBox otherSection = new VBox(20);
//         otherSection.setAlignment(Pos.CENTER);

//         // Section Title
//         Text otherTitle = new Text("More Options");
//         otherTitle.setStyle(
//             "-fx-font-family: 'Arial Black';" +
//             "-fx-font-size: 20px;" +
//             "-fx-fill: white;" +
//             "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.8), 3, 0, 1, 1);"
//         );

//         // Enhanced Other Box
//         VBox otherBox = new VBox(0);
//         otherBox.setStyle(
//             "-fx-background-color: white;" +
//             "-fx-background-radius: 20;" +
//             "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 20, 0, 0, 8);"
//         );
//         otherBox.setMaxWidth(500);

//         // Other Menu Items
//         VBox aboutItem = createEnhancedMenuItem("ℹ️", "About Us", "Learn more about Hardify", () -> {
//             initializeAboutUsPage();
//             pfStage.setScene(abScene);
//         });

//         VBox feedbackItem = createEnhancedMenuItem("💬", "FeedBack", "Share your experience with us", () -> {
//             initializeFeedBackPage();
//             pfStage.setScene(fbScene);
//         });

//         VBox logoutItem = createEnhancedMenuItem("🚪", "Logout", "Sign out of your account", () -> {
//             initializeLogIn();
//             pfStage.setScene(loginScene);
//         });
    
//         // Special styling for logout
//         logoutItem.setOnMouseEntered(e -> {
//             logoutItem.setStyle(
//                 "-fx-background-color: #ffe6e6;" +
//                 "-fx-cursor: hand;" +
//                 "-fx-background-radius: 0 0 20 20;"
//             );
//         });

//         logoutItem.setOnMouseExited(e -> {
//             logoutItem.setStyle(
//                 "-fx-background-color: white;" +
//                 "-fx-cursor: hand;" +
//                 "-fx-background-radius: 0 0 20 20;"
//             );
//         });

//         otherBox.getChildren().addAll(aboutItem, createSeparator(), feedbackItem, createSeparator(), logoutItem);

//         // Add staggered animations
//         Timeline otherAnimation = new Timeline(
//             new KeyFrame(Duration.millis(0), new KeyValue(aboutItem.opacityProperty(), 0)),
//             new KeyFrame(Duration.millis(600), new KeyValue(aboutItem.opacityProperty(), 1)),
//             new KeyFrame(Duration.millis(200), new KeyValue(feedbackItem.opacityProperty(), 0)),
//             new KeyFrame(Duration.millis(800), new KeyValue(feedbackItem.opacityProperty(), 1)),
//             new KeyFrame(Duration.millis(400), new KeyValue(logoutItem.opacityProperty(), 0)),
//             new KeyFrame(Duration.millis(1000), new KeyValue(logoutItem.opacityProperty(), 1))
//         );
//         otherAnimation.setDelay(Duration.millis(1200));
//         otherAnimation.play();

//         otherSection.getChildren().addAll(otherTitle, otherBox);
//         return otherSection;
//     }

//     private VBox createEnhancedMenuItem(String icon, String title, String description, Runnable action) {
//         VBox menuItem = new VBox(8);
//         menuItem.setPadding(new Insets(20, 25, 20, 25));
//         menuItem.setStyle(
//             "-fx-background-color: white;" +
//             "-fx-cursor: hand;"
//         );

//         HBox contentRow = new HBox(15);
//         contentRow.setAlignment(Pos.CENTER_LEFT);

//         // Icon
//         Text iconText = new Text(icon);
//         iconText.setStyle(
//             "-fx-font-size: 24px;"
//         );

//         // Text Content
//         VBox textContent = new VBox(3);
    
//         Text titleText = new Text(title);
//         titleText.setStyle(
//             "-fx-font-family: 'Arial Black';" +
//             "-fx-font-size: 16px;" +
//             "-fx-fill: #2c3e50;"
//         );

//         Text descText = new Text(description);
//         descText.setStyle(
//             "-fx-font-family: 'Arial';" +
//             "-fx-font-size: 13px;" +
//             "-fx-fill: #7f8c8d;"
//         );

//         textContent.getChildren().addAll(titleText, descText);

//         Region spacer = new Region();
//         HBox.setHgrow(spacer, Priority.ALWAYS);

//         // Arrow
//         Text arrow = new Text("→");
//         arrow.setStyle(
//             "-fx-font-size: 18px;" +
//             "-fx-fill: #bdc3c7;"
//         );

//         contentRow.getChildren().addAll(iconText, textContent, spacer, arrow);
//         menuItem.getChildren().add(contentRow);

//         // Enhanced hover animations
//         ScaleTransition itemScale = new ScaleTransition(Duration.millis(200), menuItem);
    
//         menuItem.setOnMouseEntered(e -> {
//             menuItem.setStyle(
//                 "-fx-background-color: #f8f9fa;" +
//                 "-fx-cursor: hand;"
//             );
//             arrow.setStyle(
//                 "-fx-font-size: 18px;" +
//                 "-fx-fill: #667eea;"
//             );
//             itemScale.setToX(1.02);
//             itemScale.setToY(1.02);
//             itemScale.play();
//         });

//         menuItem.setOnMouseExited(e -> {
//             menuItem.setStyle(
//                 "-fx-background-color: white;" +
//                 "-fx-cursor: hand;"
//             );
//             arrow.setStyle(
//                 "-fx-font-size: 18px;" +
//                 "-fx-fill: #bdc3c7;"
//             );
//             itemScale.setToX(1.0);
//             itemScale.setToY(1.0);
//             itemScale.play();
//         });

//         menuItem.setOnMouseClicked(e -> action.run());

//         return menuItem;
//     }

//     private Separator createSeparator() {
//         Separator separator = new Separator();
//         separator.setStyle(
//             "-fx-background-color: #e9ecef;" +
//             "-fx-border-color: #e9ecef;"
//         );
//         return separator;
//     }

//     private Button createEnhancedButton(String text, String color) {
//         Button button = new Button(text);
//         button.setStyle(
//             "-fx-background-color: " + color + ";" +
//             "-fx-text-fill: white;" +
//             "-fx-font-weight: bold;" +
//             "-fx-font-size: 14px;" +
//             "-fx-padding: 12 25 12 25;" +
//             "-fx-background-radius: 25;" +
//             "-fx-border-radius: 25;" +
//             "-fx-cursor: hand;" +
//             "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 8, 0, 0, 3);"
//         );

//         ScaleTransition buttonScale = new ScaleTransition(Duration.millis(100), button);
    
//         button.setOnMouseEntered(e -> {
//             button.setStyle(
//                 "-fx-background-color: derive(" + color + ", 20%);" +
//                 "-fx-text-fill: white;" +
//                 "-fx-font-weight: bold;" +
//                 "-fx-font-size: 14px;" +
//                 "-fx-padding: 12 25 12 25;" +
//                 "-fx-background-radius: 25;" +
//                 "-fx-border-radius: 25;" +
//                 "-fx-cursor: hand;" +
//                 "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 12, 0, 0, 4);"
//             );
//             buttonScale.setToX(1.05);
//             buttonScale.setToY(1.05);
//             buttonScale.play();
//         });

//         button.setOnMouseExited(e -> {
//             button.setStyle(
//                 "-fx-background-color: " + color + ";" +
//                 "-fx-text-fill: white;" +
//                 "-fx-font-weight: bold;" +
//                 "-fx-font-size: 14px;" +
//                 "-fx-padding: 12 25 12 25;" +
//                 "-fx-background-radius: 25;" +
//                 "-fx-border-radius: 25;" +
//                 "-fx-cursor: hand;" +
//                 "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 8, 0, 0, 3);"
//             );
//             buttonScale.setToX(1.0);
//             buttonScale.setToY(1.0);
//             buttonScale.play();
//         });

//         return button;
//     }

//     // Original methods preserved exactly for functionality
//     void initializeYpurOrderPage() {
//         YourOrdersPage yo = new YourOrdersPage();
//         yo.setYoStage(pfStage);
//         yoScene = new Scene(yo.createYourOrderPage(this::backbt), 1000, 800);
//         yo.setYoScene(yoScene);
//     }

//     void initializeFavouriteOrderPage() {
//         FavouriteOrderPage fv = new FavouriteOrderPage();
//         fv.setFvStage(pfStage);
//         fvScene = new Scene(fv.createFavouriteOrderPage(this::backbt), 1000, 800);
//         fv.setFvScene(fvScene);
//     }

//     void initializeOrderHistoryPage() {
//         OrderHistoryPage od = new OrderHistoryPage();
//         od.setOhStage(pfStage);
//         odScene = new Scene(od.createOrderHistoryPage(this::backbt), 1000, 800);
//         od.setOhScene(odScene);
//     }

//     void initializeAboutUsPage() {
//         AboutUs ab = new AboutUs();
//         ab.setAboutUsStage(pfStage);
//         abScene = new Scene(ab.createAboutUsPage(this::backbt), 1000, 800);
//         ab.setAboutUsScene(abScene);
//     }

//     void initializeFeedBackPage() {
//         FeedBackPage fb = new FeedBackPage();
//         fb.setFbStage(pfStage);
//         fbScene = new Scene(fb.createFeedBackPage(this::backbt), 1000, 800);
//         fb.setFbScene(fbScene);
//     }

//     void initializeLogIn() {
//         LoginPage lg = new LoginPage();
//         lg.setLoginStage(pfStage);
//         loginScene = new Scene(lg.createLoginPage(), 1000, 800);
//         lg.setLoginScene(loginScene);
//     }

//     void backbt() {
//         pfStage.setScene(pfScene);
//     }
// }
