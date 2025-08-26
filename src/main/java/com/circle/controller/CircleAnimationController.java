package com.circle.controller;

import javafx.animation.FadeTransition;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.KeyCode;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.util.Duration;

/**
 * Controller for Circle Animation functionality
 * 
 * @author Syarifah Haninah
 */
public class CircleAnimationController extends BaseController {
    
    // Constants for circle size limits
    private static final double MIN_RADIUS = 10.0;
    private static final double MAX_RADIUS = 100.0;
    private static final double RADIUS_STEP = 5.0;
    private static final double INITIAL_RADIUS = 50.0;
    
    // UI Components
    private BorderPane mainPane;
    private Circle circle;
    private Button growButton;
    private Button shrinkButton;
    private Label statusLabel;
    private VBox centerPane;
    
    // Animation
    private FadeTransition fadeTransition;
    private boolean isAnimationPlaying = false;
    
    // Current circle state
    private double currentRadius = INITIAL_RADIUS;

    @Override
    public void initialize() {
        setupUI();
        setupCircle();
        setupButtons();
        setupAnimation();
        setupMouseHandling();
        updateStatusLabel("Welcome to Circle Animation Studio! 🎨✨");
    }
    
    /**
     * Get the main view for this controller
     * @return BorderPane containing all UI elements
     */
    public BorderPane getView() {
        return mainPane;
    }
    
    /**
     * Setup the main UI layout
     */
    private void setupUI() {
        mainPane = new BorderPane();
        mainPane.getStyleClass().add("circle-animation-pane");
        
        // Create status label at top
        statusLabel = new Label();
        statusLabel.getStyleClass().add("status-label");
        statusLabel.setPadding(new Insets(10));
        mainPane.setTop(statusLabel);
        
        // Create center pane for circle
        centerPane = new VBox();
        centerPane.setAlignment(Pos.CENTER);
        centerPane.setPadding(new Insets(20));
        centerPane.setSpacing(20);
        mainPane.setCenter(centerPane);
        
        // Create button controls at bottom
        HBox buttonBox = new HBox();
        buttonBox.setAlignment(Pos.CENTER);
        buttonBox.setSpacing(20);
        buttonBox.setPadding(new Insets(20));
        
        growButton = new Button("🌟 Grow 📈");
        shrinkButton = new Button("🔍 Shrink 📉");
        
        growButton.getStyleClass().add("control-button");
        shrinkButton.getStyleClass().add("control-button");
        
        buttonBox.getChildren().addAll(growButton, shrinkButton);
        mainPane.setBottom(buttonBox);
    }
    
    /**
     * Setup the circle with initial properties
     */
    private void setupCircle() {
        circle = new Circle(currentRadius);
        circle.setFill(Color.HOTPINK);
        circle.setStroke(Color.DEEPPINK);
        circle.setStrokeWidth(3.0);
        circle.getStyleClass().add("animated-circle");
        
        // Add cute hover effect
        circle.setOnMouseEntered(e -> {
            circle.setStrokeWidth(5.0);
            updateStatusLabel("Circle says: Hello! 🌟");
        });
        
        circle.setOnMouseExited(e -> {
            circle.setStrokeWidth(3.0);
            updateStatusLabel("Ready - Use buttons, arrow keys, or double-click! 💖");
        });
        
        centerPane.getChildren().add(circle);
    }
    
    /**
     * Setup button event handlers
     * Grow button uses lambda expression
     * Shrink button uses anonymous inner class
     */
    private void setupButtons() {
        // Lambda expression for Grow button (as required)
        growButton.setOnAction(e -> growCircle());
        
        // Anonymous inner class for Shrink button (as required by Lab 2 - do not convert to lambda!)
        shrinkButton.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                shrinkCircle();
            }
        });
    }
    
    /**
     * Setup the fade animation
     */
    private void setupAnimation() {
        fadeTransition = new FadeTransition(Duration.seconds(1.0), circle);
        fadeTransition.setFromValue(1.0);
        fadeTransition.setToValue(0.3);
        fadeTransition.setCycleCount(FadeTransition.INDEFINITE);
        fadeTransition.setAutoReverse(true);
    }
    
    /**
     * Setup mouse event handling for double-click toggle
     */
    private void setupMouseHandling() {
        centerPane.setOnMouseClicked(event -> {
            if (event.getButton() == MouseButton.PRIMARY && event.getClickCount() == 2) {
                toggleAnimation();
            }
        });
    }
    
    /**
     * Setup keyboard event handling at scene level
     * @param scene The scene to attach keyboard handling to
     */
    public void setupKeyboardHandling(Scene scene) {
        // Make main pane focusable to receive keyboard events
        mainPane.setFocusTraversable(true);
        mainPane.requestFocus();
        
        // Handle keyboard events on both scene and main pane
        scene.setOnKeyPressed(event -> handleKeyPress(event));
        mainPane.setOnKeyPressed(event -> handleKeyPress(event));
        
        // Also handle on center pane for better focus handling
        centerPane.setFocusTraversable(true);
        centerPane.setOnKeyPressed(event -> handleKeyPress(event));
        
        // Request focus when mouse enters
        mainPane.setOnMouseEntered(e -> mainPane.requestFocus());
        centerPane.setOnMouseEntered(e -> centerPane.requestFocus());
    }
    
    /**
     * Handle key press events
     */
    private void handleKeyPress(javafx.scene.input.KeyEvent event) {
        boolean handled = false;
        
        if (event.getCode() == KeyCode.UP) {
            growCircle();
            handled = true;
        } else if (event.getCode() == KeyCode.DOWN) {
            shrinkCircle();
            handled = true;
        } else if (event.getCode() == KeyCode.SPACE && event.isControlDown()) {
            toggleAnimation();
            handled = true;
        } else if (event.getCode() == KeyCode.R && event.isControlDown()) {
            resetSize();
            handled = true;
        }
        
        if (handled) {
            event.consume();
        }
    }
    
    /**
     * Increase circle radius with boundary checking
     */
    private void growCircle() {
        if (currentRadius < MAX_RADIUS) {
            currentRadius = Math.min(currentRadius + RADIUS_STEP, MAX_RADIUS);
            circle.setRadius(currentRadius);
            
            if (currentRadius >= MAX_RADIUS) {
                updateStatusLabel("Wow! Maximum size reached! 🚀✨");
            } else {
                updateStatusLabel("Growing bigger! 📈 Radius: " + String.format("%.1f", currentRadius) + " 🌟");
            }
        } else {
            updateStatusLabel("Oops! Can't grow anymore - already super big! 💫");
        }
    }
    
    /**
     * Decrease circle radius with boundary checking
     */
    private void shrinkCircle() {
        if (currentRadius > MIN_RADIUS) {
            currentRadius = Math.max(currentRadius - RADIUS_STEP, MIN_RADIUS);
            circle.setRadius(currentRadius);
            
            if (currentRadius <= MIN_RADIUS) {
                updateStatusLabel("Aww! Minimum size reached! 🥺💝");
            } else {
                updateStatusLabel("Getting smaller! 📉 Radius: " + String.format("%.1f", currentRadius) + " ✨");
            }
        } else {
            updateStatusLabel("Too small already! Can't shrink anymore! 🔍💖");
        }
    }
    
    /**
     * Toggle the fade animation on/off
     */
    private void toggleAnimation() {
        if (isAnimationPlaying) {
            fadeTransition.pause();
            isAnimationPlaying = false;
            updateStatusLabel("Animation paused! Double-click to resume! ⏸️💫");
        } else {
            fadeTransition.play();
            isAnimationPlaying = true;
            updateStatusLabel("Animation playing! So pretty! ✨🎭 Double-click to pause!");
        }
    }
    
    /**
     * Start the animation (public method for menu)
     */
    public void startAnimation() {
        if (!isAnimationPlaying) {
            fadeTransition.play();
            isAnimationPlaying = true;
            updateStatusLabel("Animation started from menu! 🎬✨");
        }
    }
    
    /**
     * Stop the animation (public method for menu)
     */
    public void stopAnimation() {
        if (isAnimationPlaying) {
            fadeTransition.pause();
            isAnimationPlaying = false;
            updateStatusLabel("Animation stopped from menu! 🛑💖");
        }
    }
    
    /**
     * Reset circle to initial size (public method for menu)
     */
    public void resetSize() {
        currentRadius = INITIAL_RADIUS;
        circle.setRadius(currentRadius);
        updateStatusLabel("Circle size reset! Fresh start! 🔄✨ Radius: " + String.format("%.1f", currentRadius));
    }
    
    /**
     * Reset circle completely (public method for menu)
     */
    public void resetCircle() {
        // Stop animation if running
        if (isAnimationPlaying) {
            fadeTransition.stop();
            isAnimationPlaying = false;
        }
        
        // Reset size and opacity
        currentRadius = INITIAL_RADIUS;
        circle.setRadius(currentRadius);
        circle.setOpacity(1.0);
        
        updateStatusLabel("Complete reset! Ready for new adventures! 🌟🎨");
    }
    
    /**
     * Change circle color (public method for menu)
     */
    public void changeCircleColor() {
        // Cycle through different cute colors
        Color[] colors = {Color.HOTPINK, Color.LIGHTGREEN, Color.GOLD, Color.MEDIUMPURPLE, Color.CORAL, Color.LIGHTBLUE};
        String[] colorNames = {"Hot Pink 💖", "Light Green 💚", "Gold ✨", "Purple 💜", "Coral 🧡", "Light Blue 💙"};
        
        Color currentColor = (Color) circle.getFill();
        
        int currentIndex = 0;
        for (int i = 0; i < colors.length; i++) {
            if (colors[i].equals(currentColor)) {
                currentIndex = i;
                break;
            }
        }
        
        int nextIndex = (currentIndex + 1) % colors.length;
        circle.setFill(colors[nextIndex]);
        updateStatusLabel("New color! " + colorNames[nextIndex] + " So cute! 🎨");
    }
    
    /**
     * Update the status label with a message
     * @param message The message to display
     */
    private void updateStatusLabel(String message) {
        statusLabel.setText("Status: " + message);
    }
    
    @Override
    public void cleanup() {
        if (fadeTransition != null) {
            fadeTransition.stop();
        }
        super.cleanup();
    }
}
