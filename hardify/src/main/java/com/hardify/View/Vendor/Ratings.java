package com.hardify.View.Vendor;

import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;
import javafx.stage.Stage;

public class Ratings  {
    Scene rtScene,spScene;
    Stage rtStage;

    public Scene getRtScene() {
        return rtScene;
    }

    public void setRtScene(Scene rtScene) {
        this.rtScene = rtScene;
    }

    public Stage getRtStage() {
        return rtStage;
    }

    public void setRtStage(Stage rtStage) {
        this.rtStage = rtStage;
    }

    public BorderPane createRatingPage() {
        // Root layout
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: #1E1E1E;");

        // Header
        Button backButton = new Button("Back");
        backButton.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        backButton.setStyle("-fx-background-color : transparent, -fx-text-fill : white");
        backButton.setOnAction(e ->{
            initializeStoreProfile();
            rtStage.setScene(spScene);

        });

        Label title = new Label("Ratings & Reviews");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 28));
        title.setTextFill(Color.WHITE);
        HBox header = new HBox(15, backButton, title);
        header.setPadding(new Insets(20, 30, 10, 30));
        root.setTop(header);

        // Left: Ratings Overview & Filters
        VBox leftPanel = new VBox(20);
        leftPanel.setPadding(new Insets(10));
        leftPanel.setPrefWidth(280);

        VBox ratingCard = createCardBox();
        Label ratingLabel = new Label("Overall Rating");
        ratingLabel.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        ratingLabel.setTextFill(Color.WHITE);

        Label avgRating = new Label("4.2");
        avgRating.setFont(Font.font("Arial", FontWeight.EXTRA_BOLD, 42));
        avgRating.setTextFill(Color.ORANGE);

        Label stars = new Label("★★★★☆");
        stars.setTextFill(Color.ORANGE);
        stars.setFont(Font.font("Arial", FontWeight.BOLD, 18));

        Label reviewsCount = new Label("(10 reviews)");
        reviewsCount.setTextFill(Color.LIGHTGRAY);

        VBox ratingSection = new VBox(5, ratingLabel, avgRating, stars, reviewsCount);
        ratingSection.setAlignment(Pos.CENTER);
        ratingCard.getChildren().add(ratingSection);

        VBox filterCard = createCardBox();
        Label filterTitle = new Label("Filter Reviews");
        filterTitle.setTextFill(Color.WHITE);

        /* TextField searchField = new TextField();
        searchField.setPromptText("Search...");
        searchField.setStyle("-fx-background-color: #2A2A2A; -fx-text-fill: white;"); */

        HBox ratingFilter = new HBox(5);
        for (int i = 5; i >= 1; i--) {
            Button b = new Button(i + "★");
            b.setStyle("-fx-background-color: #2A2A2A; -fx-text-fill: white;");
            ratingFilter.getChildren().add(b);
        }

        filterCard.getChildren().addAll(filterTitle,ratingFilter);

        VBox helpCard = createCardBox();
        Label helpText = new Label("Need Help?\nAccess support resources or report an issue.");
        helpText.setWrapText(true);
        helpText.setTextFill(Color.WHITE);
        Button helpBtn = new Button("Contact Support");
        helpBtn.setStyle("-fx-background-color: #F97316; -fx-text-fill: white;");
        helpCard.getChildren().addAll(helpText, helpBtn);

        leftPanel.getChildren().addAll(ratingCard, filterCard, helpCard);
        root.setLeft(leftPanel);

        // Center: Reviews List
        TilePane reviewsPane = new TilePane();
        reviewsPane.setPadding(new Insets(20));
        reviewsPane.setHgap(20);
        reviewsPane.setVgap(20);
        reviewsPane.setPrefColumns(2);
        reviewsPane.setStyle("-fx-background-color : black");

        for (int i = 0; i < 10; i++) {
            VBox review = createReviewCard(
                "Reviewer " + (i + 1),
                "March " + (10 + i) + ", 2024",
                "Product: Example Product",
                "This is a sample review text. The user is generally happy with the service. Rating: " + ((5 - i % 5)) + " stars.",
                (5 - i % 5)
            );
            reviewsPane.getChildren().add(review);
        }

        ScrollPane centerScroll = new ScrollPane(reviewsPane);
        centerScroll.setFitToWidth(true);
        centerScroll.setStyle("-fx-background-color: #1E1E1E;");
        root.setCenter(centerScroll);

        // Scene and Stage
        return root;
    }

    private VBox createReviewCard(String name, String date, String product, String reviewText, int rating) {
        VBox box = createCardBox();
        Label reviewer = new Label(name + " • " + date);
        reviewer.setTextFill(Color.WHITE);
        reviewer.setFont(Font.font("Arial", FontWeight.BOLD, 14));

        Label productLabel = new Label(product);
        productLabel.setTextFill(Color.LIGHTGRAY);
        productLabel.setFont(Font.font(13));

        Label review = new Label(reviewText);
        review.setWrapText(true);
        review.setTextFill(Color.WHITE);
        review.setFont(Font.font(13));

        Label ratingBadge = new Label(String.valueOf(rating) + ".0");
        ratingBadge.setStyle("-fx-background-color: #2A2A2A; -fx-text-fill: orange; -fx-padding: 4 8 4 8;");
        ratingBadge.setFont(Font.font("Arial", FontWeight.BOLD, 12));

        Button respondBtn = new Button("Respond to Review");
        Button viewBtn = new Button("View Details");
        respondBtn.setStyle("-fx-background-color: transparent; -fx-text-fill: #F97316;");
        viewBtn.setStyle("-fx-background-color: #2A2A2A; -fx-text-fill: white;");

        HBox buttons = new HBox(10, respondBtn, viewBtn);
        buttons.setAlignment(Pos.CENTER_LEFT);
        VBox.setMargin(buttons, new Insets(10, 0, 0, 0));

        box.getChildren().addAll(reviewer, productLabel, review, ratingBadge, buttons);
        return box;
    }

    private VBox createCardBox() {
        VBox card = new VBox(10);
        card.setPadding(new Insets(15));
        card.setStyle("-fx-background-color: #2A2A2A; -fx-background-radius: 10;");
        return card;
    }
    void initializeStoreProfile(){
        StoreProfileUI sp = new StoreProfileUI();
        sp.setSpStage(rtStage);
        spScene = new Scene(sp.createStoreProfileUI(this::backbtn),1000,800);
        sp.setSpScene(spScene);
    }

    void backbtn(){
        rtStage.setScene(rtScene);
    }
}
