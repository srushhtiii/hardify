package com.hardify.View.UserSide;

import javafx.animation.*;
import javafx.application.Platform;
import javafx.concurrent.Task;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;
import javafx.util.Duration;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;

public class AssistantModePage {

    // Professional Black, Gray, Red Color Palette (matching previous pages)
    private static final String PRIMARY_BLACK = "#0D0D0D";
    private static final String SECONDARY_BLACK = "#1A1A1A";
    private static final String DARK_GRAY = "#2D2D2D";
    private static final String MEDIUM_GRAY = "#404040";
    private static final String ACCENT_RED = "#DC2626";
    private static final String BRIGHT_RED = "#EF4444";
    private static final String DARK_RED = "#B91C1C";
    private static final String TEXT_WHITE = "#FFFFFF";
    private static final String TEXT_LIGHT_GRAY = "#D1D5DB";
    private static final String TEXT_MEDIUM_GRAY = "#9CA3AF";
    private static final String BORDER_GRAY = "#374151";
    private static final String CARD_BACKGROUND = "#1F1F1F";
    private static final String INPUT_BACKGROUND = "#2A2A2A";

    private final String API_KEY = "AIzaSyAWpLYcObzUSN8xGo0mcpsp4bbIawGD7Zk"; // Replace with your real Gemini API key

    Stage asStage;
    Scene asScene;

    public Stage getAsStage() {
        return asStage;
    }

    public void setAsStage(Stage asStage) {
        this.asStage = asStage;
    }

    public Scene getAsScene() {
        return asScene;
    }

    public void setAsScene(Scene asScene) {
        this.asScene = asScene;
    }

    public VBox createAssistantModePage(Runnable onClose) {
        VBox root = new VBox(20);
        root.setPadding(new Insets(20));
        root.setStyle(
            "-fx-background-color: linear-gradient(to bottom, " + PRIMARY_BLACK + " 0%, " + 
            SECONDARY_BLACK + " 50%, " + PRIMARY_BLACK + " 100%);"
        );

        // Enhanced Header with dark theme
        HBox header = createEnhancedHeader(onClose);

        // Enhanced Message area with dark theme
        VBox messageArea = new VBox(15);
        messageArea.setPadding(new Insets(20));
        messageArea.setPrefWidth(600);

        ScrollPane scrollPane = new ScrollPane(messageArea);
        scrollPane.setFitToWidth(true);
        scrollPane.setPrefHeight(600);
        scrollPane.setStyle(
            "-fx-background-color: " + CARD_BACKGROUND + ";" +
            "-fx-border-color: " + BORDER_GRAY + ";" +
            "-fx-border-width: 1;" +
            "-fx-background-radius: 15;" +
            "-fx-border-radius: 15;" +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.6), 15, 0, 0, 5);"
        );
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scrollPane.vvalueProperty().bind(messageArea.heightProperty());

        // Enhanced initial bot message with dark theme
        HBox botMsgBox = createEnhancedBotMessage("Hello! How may I help you today?");
        messageArea.getChildren().add(botMsgBox);

        // Simple fade-in animation for initial message
        FadeTransition fadeIn = new FadeTransition(Duration.millis(800), botMsgBox);
        fadeIn.setFromValue(0.0);
        fadeIn.setToValue(1.0);
        fadeIn.play();

        // Enhanced Input area with dark theme
        HBox inputArea = createEnhancedInputArea(messageArea);

        root.getChildren().addAll(header, scrollPane, inputArea);

        // Simple page fade-in animation
        FadeTransition pageFadeIn = new FadeTransition(Duration.millis(800), root);
        pageFadeIn.setFromValue(0.0);
        pageFadeIn.setToValue(1.0);
        pageFadeIn.play();

        return root;
    }

    private HBox createEnhancedHeader(Runnable onClose) {
        HBox header = new HBox();
        header.setPadding(new Insets(20, 30, 20, 30));
        header.setStyle(
            "-fx-background-color: linear-gradient(135deg, " + DARK_GRAY + " 0%, " + SECONDARY_BLACK + " 50%, " + MEDIUM_GRAY + " 100%);" +
            "-fx-border-color: " + BORDER_GRAY + ";" +
            "-fx-border-width: 0 0 2 0;" +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.8), 10, 0, 0, 5);"
        );

        Label helpIcon = new Label("🤖");
        helpIcon.setTextFill(Color.WHITE);
        helpIcon.setStyle(
            "-fx-font-size: 24px;" +
            "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 8, 0.7, 0, 0);"
        );

        // Simple icon hover animation (no infinite rotation)
        ScaleTransition iconScale = new ScaleTransition(Duration.millis(200), helpIcon);
        helpIcon.setOnMouseEntered(e -> {
            iconScale.setToX(1.1);
            iconScale.setToY(1.1);
            iconScale.play();
        });
        helpIcon.setOnMouseExited(e -> {
            iconScale.setToX(1.0);
            iconScale.setToY(1.0);
            iconScale.play();
        });

        Label title = new Label("AI Assistant");
        title.setTextFill(Color.WHITE);
        title.setStyle(
            "-fx-font-family: 'Segoe UI', 'Arial';" +
            "-fx-font-size: 20px;" +
            "-fx-font-weight: bold;" +
            "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 3, 0.3, 1, 1);"
        );

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label closeIcon = new Label("✕");
        closeIcon.setOnMouseClicked(e -> onClose.run());
        closeIcon.setTextFill(Color.WHITE);
        closeIcon.setStyle(
            "-fx-font-size: 20px;" +
            "-fx-padding: 8 12 8 12;" +
            "-fx-background-color: " + MEDIUM_GRAY + ";" +
            "-fx-background-radius: 15;" +
            "-fx-cursor: hand;" +
            "-fx-font-family: 'Segoe UI', 'Arial';"
        );

        // Enhanced close button hover effects
        ScaleTransition closeScale = new ScaleTransition(Duration.millis(150), closeIcon);

        closeIcon.setOnMouseEntered(e -> {
            closeIcon.setStyle(
                "-fx-font-size: 20px;" +
                "-fx-padding: 8 12 8 12;" +
                "-fx-background-color: " + BRIGHT_RED + ";" +
                "-fx-background-radius: 15;" +
                "-fx-cursor: hand;" +
                "-fx-font-family: 'Segoe UI', 'Arial';" +
                "-fx-effect: dropshadow(gaussian, " + DARK_RED + ", 10, 0.3, 0, 3);"
            );
            closeScale.setToX(1.1);
            closeScale.setToY(1.1);
            closeScale.play();
        });

        closeIcon.setOnMouseExited(e -> {
            closeIcon.setStyle(
                "-fx-font-size: 20px;" +
                "-fx-padding: 8 12 8 12;" +
                "-fx-background-color: " + MEDIUM_GRAY + ";" +
                "-fx-background-radius: 15;" +
                "-fx-cursor: hand;" +
                "-fx-font-family: 'Segoe UI', 'Arial';"
            );
            closeScale.setToX(1.0);
            closeScale.setToY(1.0);
            closeScale.play();
        });

        header.getChildren().addAll(helpIcon, new Label("   "), title, spacer, closeIcon);
        return header;
    }

    private HBox createEnhancedBotMessage(String message) {
        HBox botMsgBox = new HBox(10);
        
        Label botIcon = new Label("🤖");
        botIcon.setStyle(
            "-fx-font-size: 20px;" +
            "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 5, 0.3, 0, 0);"
        );

        Label botMsgLabel = new Label(message);
        botMsgLabel.setWrapText(true);
        botMsgLabel.setMaxWidth(500);
        botMsgLabel.setStyle(
            "-fx-background-color: " + MEDIUM_GRAY + ";" +
            "-fx-text-fill: " + TEXT_WHITE + ";" +
            "-fx-padding: 15 20 15 20;" +
            "-fx-background-radius: 20 20 20 5;" +
            "-fx-font-size: 14px;" +
            "-fx-font-family: 'Segoe UI', 'Arial';" +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 8, 0, 0, 3);"
        );

        botMsgBox.getChildren().addAll(botIcon, new Label("  "), botMsgLabel);
        botMsgBox.setAlignment(Pos.CENTER_LEFT);
        
        return botMsgBox;
    }

    private HBox createEnhancedUserMessage(String message) {
        HBox userMsgBox = new HBox(10);
        
        Label userIcon = new Label("👤");
        userIcon.setStyle("-fx-font-size: 20px;");

        Label userMsg = new Label(message);
        userMsg.setWrapText(true);
        userMsg.setMaxWidth(500);
        userMsg.setStyle(
            "-fx-background-color: " + ACCENT_RED + ";" +
            "-fx-text-fill: " + TEXT_WHITE + ";" +
            "-fx-padding: 15 20 15 20;" +
            "-fx-background-radius: 20 20 5 20;" +
            "-fx-font-size: 14px;" +
            "-fx-font-family: 'Segoe UI', 'Arial';" +
            "-fx-effect: dropshadow(gaussian, " + DARK_RED + ", 8, 0.3, 0, 3);"
        );

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        userMsgBox.getChildren().addAll(spacer, userMsg, new Label("  "), userIcon);
        userMsgBox.setAlignment(Pos.CENTER_RIGHT);
        
        return userMsgBox;
    }

    private HBox createEnhancedInputArea(VBox messageArea) {
        HBox inputArea = new HBox(15);
        inputArea.setPadding(new Insets(20, 30, 30, 30));
        inputArea.setStyle(
            "-fx-background-color: linear-gradient(135deg, " + DARK_GRAY + " 0%, " + CARD_BACKGROUND + " 50%, " + MEDIUM_GRAY + " 100%);" +
            "-fx-border-color: " + BORDER_GRAY + ";" +
            "-fx-border-width: 2 0 0 0;" +
            "-fx-background-radius: 15;" +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.6), 10, 0, 0, -3);"
        );
        inputArea.setAlignment(Pos.CENTER);

        // Enhanced user icon with dark theme
        Circle userIcon = new Circle(15);
        userIcon.setStyle(
            "-fx-fill: linear-gradient(to bottom, " + ACCENT_RED + ", " + BRIGHT_RED + ");" +
            "-fx-effect: dropshadow(gaussian, " + DARK_RED + ", 8, 0.3, 0, 3);"
        );

        // Enhanced message input with dark theme
        TextField messageInput = new TextField();
        messageInput.setPromptText("💬  Type your message here...");
        messageInput.setPrefWidth(600);
        messageInput.setStyle(
            "-fx-background-color: " + INPUT_BACKGROUND + ";" +
            "-fx-border-color: " + BORDER_GRAY + ";" +
            "-fx-border-width: 2;" +
            "-fx-background-radius: 25;" +
            "-fx-border-radius: 25;" +
            "-fx-padding: 15 25 15 25;" +
            "-fx-font-size: 14px;" +
            "-fx-text-fill: " + TEXT_WHITE + ";" +
            "-fx-prompt-text-fill: " + TEXT_MEDIUM_GRAY + ";" +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 8, 0, 0, 3);"
        );

        ScaleTransition inputScale = new ScaleTransition(Duration.millis(150), messageInput);

        messageInput.setOnMouseEntered(e -> {
            if (!messageInput.isFocused()) {
                messageInput.setStyle(
                    "-fx-background-color: " + MEDIUM_GRAY + ";" +
                    "-fx-border-color: " + ACCENT_RED + ";" +
                    "-fx-border-width: 2;" +
                    "-fx-background-radius: 25;" +
                    "-fx-border-radius: 25;" +
                    "-fx-padding: 15 25 15 25;" +
                    "-fx-font-size: 14px;" +
                    "-fx-text-fill: " + TEXT_WHITE + ";" +
                    "-fx-prompt-text-fill: " + TEXT_LIGHT_GRAY + ";" +
                    "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 12, 0.3, 0, 3);"
                );
                inputScale.setToX(1.02);
                inputScale.setToY(1.02);
                inputScale.play();
            }
        });

        messageInput.setOnMouseExited(e -> {
            if (!messageInput.isFocused()) {
                messageInput.setStyle(
                    "-fx-background-color: " + INPUT_BACKGROUND + ";" +
                    "-fx-border-color: " + BORDER_GRAY + ";" +
                    "-fx-border-width: 2;" +
                    "-fx-background-radius: 25;" +
                    "-fx-border-radius: 25;" +
                    "-fx-padding: 15 25 15 25;" +
                    "-fx-font-size: 14px;" +
                    "-fx-text-fill: " + TEXT_WHITE + ";" +
                    "-fx-prompt-text-fill: " + TEXT_MEDIUM_GRAY + ";" +
                    "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 8, 0, 0, 3);"
                );
                inputScale.setToX(1.0);
                inputScale.setToY(1.0);
                inputScale.play();
            }
        });

        messageInput.focusedProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal) {
                messageInput.setStyle(
                    "-fx-background-color: " + MEDIUM_GRAY + ";" +
                    "-fx-border-color: " + BRIGHT_RED + ";" +
                    "-fx-border-width: 2;" +
                    "-fx-background-radius: 25;" +
                    "-fx-border-radius: 25;" +
                    "-fx-padding: 15 25 15 25;" +
                    "-fx-font-size: 14px;" +
                    "-fx-text-fill: " + TEXT_WHITE + ";" +
                    "-fx-prompt-text-fill: " + TEXT_LIGHT_GRAY + ";" +
                    "-fx-effect: dropshadow(gaussian, " + BRIGHT_RED + ", 15, 0.4, 0, 3);"
                );
            }
        });

        // Enhanced send button with dark theme
        Button sendButton = new Button("🚀 Send");
        sendButton.setStyle(
            "-fx-background-color: " + ACCENT_RED + ";" +
            "-fx-text-fill: " + TEXT_WHITE + ";" +
            "-fx-font-weight: bold;" +
            "-fx-font-size: 14px;" +
            "-fx-font-family: 'Segoe UI', 'Arial';" +
            "-fx-padding: 15 30 15 30;" +
            "-fx-background-radius: 25;" +
            "-fx-border-radius: 25;" +
            "-fx-cursor: hand;" +
            "-fx-effect: dropshadow(gaussian, " + DARK_RED + ", 8, 0.3, 0, 3);"
        );

        ScaleTransition buttonScale = new ScaleTransition(Duration.millis(150), sendButton);
        TranslateTransition buttonFloat = new TranslateTransition(Duration.millis(150), sendButton);

        sendButton.setOnMouseEntered(e -> {
            sendButton.setStyle(
                "-fx-background-color: " + BRIGHT_RED + ";" +
                "-fx-text-fill: " + TEXT_WHITE + ";" +
                "-fx-font-weight: bold;" +
                "-fx-font-size: 14px;" +
                "-fx-font-family: 'Segoe UI', 'Arial';" +
                "-fx-padding: 15 30 15 30;" +
                "-fx-background-radius: 25;" +
                "-fx-border-radius: 25;" +
                "-fx-cursor: hand;" +
                "-fx-effect: dropshadow(gaussian, " + DARK_RED + ", 12, 0.4, 0, 4);"
            );
            buttonScale.setToX(1.05);
            buttonScale.setToY(1.05);
            buttonFloat.setToY(-2);
            buttonScale.play();
            buttonFloat.play();
        });

        sendButton.setOnMouseExited(e -> {
            sendButton.setStyle(
                "-fx-background-color: " + ACCENT_RED + ";" +
                "-fx-text-fill: " + TEXT_WHITE + ";" +
                "-fx-font-weight: bold;" +
                "-fx-font-size: 14px;" +
                "-fx-font-family: 'Segoe UI', 'Arial';" +
                "-fx-padding: 15 30 15 30;" +
                "-fx-background-radius: 25;" +
                "-fx-border-radius: 25;" +
                "-fx-cursor: hand;" +
                "-fx-effect: dropshadow(gaussian, " + DARK_RED + ", 8, 0.3, 0, 3);"
            );
            buttonScale.setToX(1.0);
            buttonScale.setToY(1.0);
            buttonFloat.setToY(0);
            buttonScale.play();
            buttonFloat.play();
        });

        // Original functionality preserved exactly
        sendButton.setOnAction(e -> {
            String userText = messageInput.getText().trim();
            if (!userText.isEmpty()) {
                // Enhanced user message with dark theme
                HBox userMsgBox = createEnhancedUserMessage(userText);
                messageArea.getChildren().add(userMsgBox);

                // Simple slide-in animation for user message
                userMsgBox.setOpacity(0.0);
                userMsgBox.setTranslateX(50);
                
                FadeTransition userFade = new FadeTransition(Duration.millis(300), userMsgBox);
                userFade.setFromValue(0.0);
                userFade.setToValue(1.0);
                
                TranslateTransition userSlide = new TranslateTransition(Duration.millis(300), userMsgBox);
                userSlide.setFromX(50);
                userSlide.setToX(0);
                
                ParallelTransition userAnimation = new ParallelTransition(userFade, userSlide);
                userAnimation.play();

                // Clear input
                messageInput.clear();

                // Show typing indicator
                HBox typingBox = createTypingIndicator();
                messageArea.getChildren().add(typingBox);

                // Call Gemini API in background thread
                Task<String> apiTask = new Task<String>() {
                    @Override
                    protected String call() throws Exception {
                        return callGeminiAPI(userText);
                    }
                };

                apiTask.setOnSucceeded(event -> {
                    Platform.runLater(() -> {
                        // Remove typing indicator
                        messageArea.getChildren().remove(typingBox);

                        // Enhanced Gemini response with dark theme
                        String reply = apiTask.getValue();
                        HBox geminiBox = createEnhancedBotMessage(reply);
                        messageArea.getChildren().add(geminiBox);

                        // Simple slide-in animation for bot response
                        geminiBox.setOpacity(0.0);
                        geminiBox.setTranslateX(-50);
                        
                        FadeTransition botFade = new FadeTransition(Duration.millis(300), geminiBox);
                        botFade.setFromValue(0.0);
                        botFade.setToValue(1.0);
                        
                        TranslateTransition botSlide = new TranslateTransition(Duration.millis(300), geminiBox);
                        botSlide.setFromX(-50);
                        botSlide.setToX(0);
                        
                        ParallelTransition botAnimation = new ParallelTransition(botFade, botSlide);
                        botAnimation.play();
                    });
                });

                apiTask.setOnFailed(event -> {
                    Platform.runLater(() -> {
                        // Remove typing indicator
                        messageArea.getChildren().remove(typingBox);

                        // Show error message
                        HBox errorBox = createEnhancedBotMessage("Sorry, I encountered an error. Please try again.");
                        messageArea.getChildren().add(errorBox);
                    });
                });

                // Run API call in background
                Thread apiThread = new Thread(apiTask);
                apiThread.setDaemon(true);
                apiThread.start();
            }
        });

        // Allow Enter key to send message
        messageInput.setOnAction(e -> sendButton.fire());

        inputArea.getChildren().addAll(userIcon, messageInput, sendButton);
        return inputArea;
    }

    private HBox createTypingIndicator() {
        HBox typingBox = new HBox(10);
        
        Label botIcon = new Label("🤖");
        botIcon.setStyle(
            "-fx-font-size: 20px;" +
            "-fx-effect: dropshadow(gaussian, " + ACCENT_RED + ", 5, 0.3, 0, 0);"
        );

        Label typingLabel = new Label("AI is thinking...");
        typingLabel.setStyle(
            "-fx-background-color: " + MEDIUM_GRAY + ";" +
            "-fx-text-fill: " + TEXT_MEDIUM_GRAY + ";" +
            "-fx-padding: 15 20 15 20;" +
            "-fx-background-radius: 20 20 20 5;" +
            "-fx-font-size: 14px;" +
            "-fx-font-style: italic;" +
            "-fx-font-family: 'Segoe UI', 'Arial';" +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 8, 0, 0, 3);"
        );

        // Simple pulsing animation for typing indicator
        FadeTransition pulse = new FadeTransition(Duration.millis(800), typingLabel);
        pulse.setFromValue(0.5);
        pulse.setToValue(1.0);
        pulse.setCycleCount(Timeline.INDEFINITE);
        pulse.setAutoReverse(true);
        pulse.play();

        typingBox.getChildren().addAll(botIcon, new Label("  "), typingLabel);
        typingBox.setAlignment(Pos.CENTER_LEFT);
        
        return typingBox;
    }

    // Original API call method preserved exactly
    private String callGeminiAPI(String userText) {
        try {
            URL url = new URL(
                    "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.0-flash:generateContent?key="
                            + API_KEY);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setDoOutput(true);

            String requestJson = "{ \"contents\": [ { \"parts\": [ { \"text\": \"" + userText + "\" } ] } ] }";

            try (OutputStream os = conn.getOutputStream()) {
                byte[] input = requestJson.getBytes("utf-8");
                os.write(input, 0, input.length);
            }

            // Read response
            BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream(), "utf-8"));
            StringBuilder responseBuilder = new StringBuilder();
            String responseLine;
            while ((responseLine = br.readLine()) != null) {
                responseBuilder.append(responseLine.trim());
            }

            // Parse response JSON
            JSONObject json = new JSONObject(responseBuilder.toString());
            JSONArray candidates = json.getJSONArray("candidates");
            JSONObject firstCandidate = candidates.getJSONObject(0);
            JSONArray parts = firstCandidate.getJSONObject("content").getJSONArray("parts");
            return parts.getJSONObject(0).getString("text");

        } catch (Exception ex) {
            ex.printStackTrace();
            return "Error: " + ex.getMessage();
        }
    }
}


// package com.hardify.View.UserSide;

// import javafx.animation.*;
// import javafx.application.Platform;
// import javafx.concurrent.Task;
// import javafx.geometry.Insets;
// import javafx.geometry.Pos;
// import javafx.scene.Scene;
// import javafx.scene.control.*;
// import javafx.scene.layout.*;
// import javafx.scene.paint.Color;
// import javafx.scene.shape.Circle;
// import javafx.scene.text.Text;
// import javafx.stage.Stage;
// import javafx.util.Duration;
// import org.json.JSONArray;
// import org.json.JSONObject;

// import java.io.*;
// import java.net.HttpURLConnection;
// import java.net.URL;

// public class AssistantModePage {
//     private final String API_KEY = "AIzaSyAWpLYcObzUSN8xGo0mcpsp4bbIawGD7Zk"; // Replace with your real Gemini API key
    
//     Stage asStage;
//     Scene asScene;

//     public Stage getAsStage() {
//         return asStage;
//     }

//     public void setAsStage(Stage asStage) {
//         this.asStage = asStage;
//     }

//     public Scene getAsScene() {
//         return asScene;
//     }

//     public void setAsScene(Scene asScene) {
//         this.asScene = asScene;
//     }

//     public VBox createAssistantModePage(Runnable onClose) {
//         VBox root = new VBox(20);
//         root.setPadding(new Insets(20));
//         root.setStyle(
//             "-fx-background-color: linear-gradient(to bottom, #1a1a1a 0%, #2d2d2d 50%, #1a1a1a 100%);"
//         );

//         // Enhanced Header
//         HBox header = new HBox();
//         header.setPadding(new Insets(20, 30, 20, 30));
//         header.setStyle(
//             "-fx-background-color: linear-gradient(to right, #D32F2F, #B71C1C);" +
//             "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 10, 0, 0, 5);"
//         );
        
//         Label helpIcon = new Label("📥");
//         helpIcon.setTextFill(Color.WHITE);
//         helpIcon.setStyle(
//             "-fx-font-size: 24px;" +
//             "-fx-effect: dropshadow(gaussian, rgba(255,255,255,0.5), 8, 0.7, 0, 0);"
//         );
        
//         // Add rotation animation to help icon
//         RotateTransition iconRotate = new RotateTransition(Duration.millis(2000), helpIcon);
//         iconRotate.setByAngle(360);
//         iconRotate.setCycleCount(Timeline.INDEFINITE);
//         iconRotate.play();
        
//         Label title = new Label("Need Help?");
//         title.setTextFill(Color.WHITE);
//         title.setStyle(
//             "-fx-font-size: 20px;" +
//             "-fx-font-weight: bold;" +
//             "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.8), 3, 0, 1, 1);"
//         );
        
//         Region spacer = new Region();
//         HBox.setHgrow(spacer, Priority.ALWAYS);
        
//         Label closeIcon = new Label("✕");
//         closeIcon.setOnMouseClicked(e -> onClose.run());
//         closeIcon.setTextFill(Color.WHITE);
//         closeIcon.setStyle(
//             "-fx-font-size: 20px;" +
//             "-fx-padding: 8 12 8 12;" +
//             "-fx-background-color: rgba(255,255,255,0.2);" +
//             "-fx-background-radius: 15;" +
//             "-fx-cursor: hand;"
//         );
        
//         // Enhanced close button hover effects
//         closeIcon.setOnMouseEntered(e -> {
//             closeIcon.setStyle(
//                 "-fx-font-size: 20px;" +
//                 "-fx-padding: 8 12 8 12;" +
//                 "-fx-background-color: #ff4757;" +
//                 "-fx-background-radius: 15;" +
//                 "-fx-cursor: hand;" +
//                 "-fx-effect: dropshadow(gaussian, rgba(255,71,87,0.5), 10, 0, 0, 3);"
//             );
//             ScaleTransition scale = new ScaleTransition(Duration.millis(100), closeIcon);
//             scale.setToX(1.1);
//             scale.setToY(1.1);
//             scale.play();
//         });
        
//         closeIcon.setOnMouseExited(e -> {
//             closeIcon.setStyle(
//                 "-fx-font-size: 20px;" +
//                 "-fx-padding: 8 12 8 12;" +
//                 "-fx-background-color: rgba(255,255,255,0.2);" +
//                 "-fx-background-radius: 15;" +
//                 "-fx-cursor: hand;"
//             );
//             ScaleTransition scale = new ScaleTransition(Duration.millis(100), closeIcon);
//             scale.setToX(1.0);
//             scale.setToY(1.0);
//             scale.play();
//         });
        
//         header.getChildren().addAll(helpIcon, new Label(" "), title, spacer, closeIcon);

//         // Enhanced Message area
//         VBox messageArea = new VBox(15);
//         messageArea.setPadding(new Insets(20));
//         messageArea.setPrefWidth(600);
        
//         ScrollPane scrollPane = new ScrollPane(messageArea);
//         scrollPane.setFitToWidth(true);
//         scrollPane.setPrefHeight(600);
//         scrollPane.setStyle(
//             "-fx-background-color: rgba(0,0,0,0.8);" +
//             "-fx-background-radius: 15;" +
//             "-fx-border-radius: 15;" +
//             "-fx-effect: innershadow(gaussian, rgba(0,0,0,0.5), 15, 0, 0, 0);"
//         );
//         scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
//         scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
//         scrollPane.vvalueProperty().bind(messageArea.heightProperty());

//         // Enhanced initial bot message
//         HBox botMsgBox = new HBox(10);
//         Label botIcon = new Label("📥");
//         botIcon.setStyle("-fx-font-size: 20px;");
        
//         Text botMsg = new Text("Hello, How may I help you?");
//         Label botMsgLabel = new Label(botMsg.getText());
//         botMsgLabel.setWrapText(true);
//         botMsgLabel.setMaxWidth(500);
//         botMsgLabel.setStyle(
//             "-fx-background-color: rgba(255,255,255,0.9);" +
//             "-fx-text-fill: #2c3e50;" +
//             "-fx-padding: 15 20 15 20;" +
//             "-fx-background-radius: 20 20 20 5;" +
//             "-fx-font-size: 14px;" +
//             "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 8, 0, 0, 3);"
//         );
        
//         botMsgBox.getChildren().addAll(botIcon, new Label(" "), botMsgLabel);
//         botMsgBox.setAlignment(Pos.CENTER_LEFT);
//         messageArea.getChildren().add(botMsgBox);
        
//         // Add fade-in animation to initial message
//         FadeTransition fadeIn = new FadeTransition(Duration.millis(1000), botMsgBox);
//         fadeIn.setFromValue(0.0);
//         fadeIn.setToValue(1.0);
//         fadeIn.play();

//         // Enhanced Input area
//         HBox inputArea = new HBox(15);
//         inputArea.setPadding(new Insets(20, 30, 30, 30));
//         inputArea.setStyle(
//             "-fx-background-color: linear-gradient(to right, #D32F2F, #B71C1C);" +
//             "-fx-background-radius: 15;" +
//             "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 10, 0, 0, -3);"
//         );
//         inputArea.setAlignment(Pos.CENTER);

//         // Enhanced user icon
//         Circle userIcon = new Circle(15, Color.LIGHTGRAY);
//         userIcon.setStyle(
//             "-fx-fill: linear-gradient(to bottom, #4ecdc4, #44a08d);" +
//             "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 8, 0, 0, 3);"
//         );
        
//         // Enhanced message input
//         TextField messageInput = new TextField();
//         messageInput.setPromptText("Type a message...");
//         messageInput.setPrefWidth(600);
//         messageInput.setStyle(
//             "-fx-background-color: white;" +
//             "-fx-background-radius: 25;" +
//             "-fx-border-radius: 25;" +
//             "-fx-border-color: #ddd;" +
//             "-fx-border-width: 2;" +
//             "-fx-padding: 15 25 15 25;" +
//             "-fx-font-size: 14px;" +
//             "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 8, 0, 0, 3);"
//         );
        
//         messageInput.setOnMouseEntered(e -> {
//             messageInput.setStyle(
//                 "-fx-background-color: white;" +
//                 "-fx-background-radius: 25;" +
//                 "-fx-border-radius: 25;" +
//                 "-fx-border-color: #D32F2F;" +
//                 "-fx-border-width: 2;" +
//                 "-fx-padding: 15 25 15 25;" +
//                 "-fx-font-size: 14px;" +
//                 "-fx-effect: dropshadow(gaussian, rgba(211,47,47,0.3), 12, 0, 0, 3);"
//             );
//         });
        
//         messageInput.setOnMouseExited(e -> {
//             if (!messageInput.isFocused()) {
//                 messageInput.setStyle(
//                     "-fx-background-color: white;" +
//                     "-fx-background-radius: 25;" +
//                     "-fx-border-radius: 25;" +
//                     "-fx-border-color: #ddd;" +
//                     "-fx-border-width: 2;" +
//                     "-fx-padding: 15 25 15 25;" +
//                     "-fx-font-size: 14px;" +
//                     "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 8, 0, 0, 3);"
//                 );
//             }
//         });
        
//         // Enhanced send button
//         Button sendButton = new Button("Search");
//         sendButton.setStyle(
//             "-fx-background-color: white;" +
//             "-fx-text-fill: #D32F2F;" +
//             "-fx-font-weight: bold;" +
//             "-fx-font-size: 14px;" +
//             "-fx-padding: 15 30 15 30;" +
//             "-fx-background-radius: 25;" +
//             "-fx-border-radius: 25;" +
//             "-fx-cursor: hand;" +
//             "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 8, 0, 0, 3);"
//         );
        
//         sendButton.setOnMouseEntered(e -> {
//             sendButton.setStyle(
//                 "-fx-background-color: #f5f5f5;" +
//                 "-fx-text-fill: #D32F2F;" +
//                 "-fx-font-weight: bold;" +
//                 "-fx-font-size: 14px;" +
//                 "-fx-padding: 15 30 15 30;" +
//                 "-fx-background-radius: 25;" +
//                 "-fx-border-radius: 25;" +
//                 "-fx-cursor: hand;" +
//                 "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 12, 0, 0, 4);"
//             );
//             ScaleTransition scale = new ScaleTransition(Duration.millis(100), sendButton);
//             scale.setToX(1.05);
//             scale.setToY(1.05);
//             scale.play();
//         });
        
//         sendButton.setOnMouseExited(e -> {
//             sendButton.setStyle(
//                 "-fx-background-color: white;" +
//                 "-fx-text-fill: #D32F2F;" +
//                 "-fx-font-weight: bold;" +
//                 "-fx-font-size: 14px;" +
//                 "-fx-padding: 15 30 15 30;" +
//                 "-fx-background-radius: 25;" +
//                 "-fx-border-radius: 25;" +
//                 "-fx-cursor: hand;" +
//                 "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 8, 0, 0, 3);"
//             );
//             ScaleTransition scale = new ScaleTransition(Duration.millis(100), sendButton);
//             scale.setToX(1.0);
//             scale.setToY(1.0);
//             scale.play();
//         });
        
//         // Original functionality preserved exactly
//         sendButton.setOnAction(e -> {
//             String userText = messageInput.getText().trim();
//             if (!userText.isEmpty()) {
//                 // Enhanced user message
//                 HBox userMsgBox = new HBox(10);
//                 Label userLabel = new Label("🧑");
//                 userLabel.setStyle("-fx-font-size: 20px;");
                
//                 Label userMsg = new Label(userText);
//                 userMsg.setWrapText(true);
//                 userMsg.setMaxWidth(500);
//                 userMsg.setStyle(
//                     "-fx-background-color: linear-gradient(to right, #4ecdc4, #44a08d);" +
//                     "-fx-text-fill: white;" +
//                     "-fx-padding: 15 20 15 20;" +
//                     "-fx-background-radius: 20 20 5 20;" +
//                     "-fx-font-size: 14px;" +
//                     "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 8, 0, 0, 3);"
//                 );
                
//                 userMsgBox.getChildren().addAll(userLabel, new Label(" "), userMsg);
//                 userMsgBox.setAlignment(Pos.CENTER_RIGHT);
//                 messageArea.getChildren().add(userMsgBox);
                
//                 // Add slide-in animation for user message
//                 TranslateTransition slideIn = new TranslateTransition(Duration.millis(300), userMsgBox);
//                 slideIn.setFromX(100);
//                 slideIn.setToX(0);
//                 slideIn.play();

//                 // Clear input
//                 messageInput.clear();

//                 // Call Gemini API (original functionality preserved)
//                 String reply = callGeminiAPI(userText);

//                 // Enhanced Gemini response
//                 HBox geminiBox = new HBox(10);
//                 Label geminiIcon = new Label("🤖");
//                 geminiIcon.setStyle("-fx-font-size: 20px;");
                
//                 Label geminiMsg = new Label(reply);
//                 geminiMsg.setWrapText(true);
//                 geminiMsg.setMaxWidth(500);
//                 geminiMsg.setStyle(
//                     "-fx-background-color: rgba(255,255,255,0.9);" +
//                     "-fx-text-fill: #2c3e50;" +
//                     "-fx-padding: 15 20 15 20;" +
//                     "-fx-background-radius: 20 20 20 5;" +
//                     "-fx-font-size: 14px;" +
//                     "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 8, 0, 0, 3);"
//                 );
                
//                 geminiBox.getChildren().addAll(geminiIcon, new Label(" "), geminiMsg);
//                 geminiBox.setAlignment(Pos.CENTER_LEFT);
//                 messageArea.getChildren().add(geminiBox);
                
//                 // Add slide-in animation for bot response
//                 TranslateTransition slideInBot = new TranslateTransition(Duration.millis(300), geminiBox);
//                 slideInBot.setFromX(-100);
//                 slideInBot.setToX(0);
//                 slideInBot.play();
//             }
//         });

//         inputArea.getChildren().addAll(userIcon, messageInput, sendButton);

//         root.getChildren().addAll(header, scrollPane, inputArea);
        
//         // Add page fade-in animation
//         FadeTransition pageFadeIn = new FadeTransition(Duration.millis(800), root);
//         pageFadeIn.setFromValue(0.0);
//         pageFadeIn.setToValue(1.0);
//         pageFadeIn.play();

//         return root;
//     }

//     // Original API call method preserved exactly
//     private String callGeminiAPI(String userText) {
//         try {
//             URL url = new URL(
//                     "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.0-flash:generateContent?key="
//                             + API_KEY);
//             HttpURLConnection conn = (HttpURLConnection) url.openConnection();
//             conn.setRequestMethod("POST");
//             conn.setRequestProperty("Content-Type", "application/json");
//             conn.setDoOutput(true);

//             String requestJson = "{ \"contents\": [ { \"parts\": [ { \"text\": \"" + userText + "\" } ] } ] }";
//             try (OutputStream os = conn.getOutputStream()) {
//                 byte[] input = requestJson.getBytes("utf-8");
//                 os.write(input, 0, input.length);
//             }

//             // Read response
//             BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream(), "utf-8"));
//             StringBuilder responseBuilder = new StringBuilder();
//             String responseLine;
//             while ((responseLine = br.readLine()) != null) {
//                 responseBuilder.append(responseLine.trim());
//             }

//             // Parse response JSON
//             JSONObject json = new JSONObject(responseBuilder.toString());
//             JSONArray candidates = json.getJSONArray("candidates");
//             JSONObject firstCandidate = candidates.getJSONObject(0);
//             JSONArray parts = firstCandidate.getJSONObject("content").getJSONArray("parts");
//             return parts.getJSONObject(0).getString("text");
//         } catch (Exception ex) {
//             ex.printStackTrace();
//             return "Error: " + ex.getMessage();
//         }
//     }
// }
