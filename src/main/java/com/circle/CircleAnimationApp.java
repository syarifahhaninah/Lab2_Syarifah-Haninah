package com.circle;

import com.circle.controller.CircleAnimationController;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.SeparatorMenuItem;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCombination;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

/**
 * Circle Animation Application
 * 
 * @author Syarifah Haninah
 */
public class CircleAnimationApp extends Application {

    private static final String CSS_FILE = "/styles.css";
    private static final String CSS_DARK_FILE = "/styles-dark.css";
    private static final String WINDOW_TITLE = "Circle Animation Studio";
    private static final int WINDOW_WIDTH = 800;
    private static final int WINDOW_HEIGHT = 600;

    private CircleAnimationController controller;
    private boolean isDarkTheme = false;
    private Scene mainScene;

    @Override
    public void start(Stage primaryStage) {
        try {
            initializeController();
            mainScene = createMainScene();
            setupStage(primaryStage, mainScene);
            primaryStage.show();
        } catch (Exception e) {
            System.err.println("Error starting application: " + e.getMessage());
        }
    }

    /**
     * Initialize the circle animation controller
     */
    private void initializeController() {
        controller = new CircleAnimationController();
        controller.initialize();
    }

    /**
     * Create the main scene with menu bar and circle animation view
     */
    private Scene createMainScene() {
        // Create main layout with menu bar
        BorderPane root = new BorderPane();
        
        // Create and setup menu bar
        MenuBar menuBar = createMenuBar();
        root.setTop(menuBar);
        
        // Add the circle animation controller view
        root.setCenter(controller.getView());
        
        Scene scene = new Scene(root, WINDOW_WIDTH, WINDOW_HEIGHT);
        
        // Apply CSS styling
        String cssResource = getClass().getResource(CSS_FILE).toExternalForm();
        scene.getStylesheets().add(cssResource);
        
        // Set up keyboard event handling for scene-level shortcuts
        setupSceneKeyboardHandling(scene);
        
        // Set up circle-specific keyboard handling
        controller.setupKeyboardHandling(scene);
        
        return scene;
    }

    /**
     * Setup scene level keyboard handling for menu shortcuts
     */
    private void setupSceneKeyboardHandling(Scene scene) {
        scene.setOnKeyPressed(event -> {
            boolean handled = false;
            
            // Function keys and menu shortcuts
            if (event.getCode() == KeyCode.F1) {
                showControlsDialog();
                handled = true;
            } else if (event.getCode() == KeyCode.F11) {
                primaryStage.setFullScreen(!primaryStage.isFullScreen());
                handled = true;
            } else if (event.isControlDown()) {
                switch (event.getCode()) {
                    case T -> {
                        toggleTheme();
                        handled = true;
                    }
                    case N -> {
                        controller.resetCircle();
                        handled = true;
                    }
                    case S -> {
                        saveSettings();
                        handled = true;
                    }
                    case O -> {
                        loadSettings();
                        handled = true;
                    }
                    case Q -> {
                        primaryStage.close();
                        handled = true;
                    }
                    case C -> {
                        controller.changeCircleColor();
                        handled = true;
                    }
                    case COMMA -> {
                        showPreferencesDialog();
                        handled = true;
                    }
                    default -> {
                        // Do nothing for other key combinations
                    }
                }
            }
            
            if (handled) {
                event.consume();
            }
        });
    }

    /**
     * Create the application menu bar with Lab 1 features
     */
    private MenuBar createMenuBar() {
        MenuBar menuBar = new MenuBar();
        
        // File Menu
        Menu fileMenu = new Menu("File");
        MenuItem newItem = new MenuItem("New Animation");
        newItem.setAccelerator(KeyCombination.keyCombination("Ctrl+N"));
        newItem.setOnAction(e -> controller.resetCircle());
        
        MenuItem saveItem = new MenuItem("Save Settings");
        saveItem.setAccelerator(KeyCombination.keyCombination("Ctrl+S"));
        saveItem.setOnAction(e -> saveSettings());
        
        MenuItem loadItem = new MenuItem("Load Settings");
        loadItem.setAccelerator(KeyCombination.keyCombination("Ctrl+O"));
        loadItem.setOnAction(e -> loadSettings());
        
        MenuItem exitItem = new MenuItem("Exit");
        exitItem.setAccelerator(KeyCombination.keyCombination("Ctrl+Q"));
        exitItem.setOnAction(e -> primaryStage.close());
        
        fileMenu.getItems().addAll(newItem, new SeparatorMenuItem(), saveItem, loadItem, new SeparatorMenuItem(), exitItem);
        
        // View Menu
        Menu viewMenu = new Menu("View");
        MenuItem lightThemeItem = new MenuItem("Light Theme");
        lightThemeItem.setOnAction(e -> setLightTheme());
        
        MenuItem darkThemeItem = new MenuItem("Dark Theme");
        darkThemeItem.setOnAction(e -> setDarkTheme());
        
        MenuItem cuteThemeItem = new MenuItem("Cute Theme");
        cuteThemeItem.setOnAction(e -> setCuteTheme());
        
        MenuItem toggleThemeItem = new MenuItem("Toggle Theme");
        toggleThemeItem.setAccelerator(KeyCombination.keyCombination("Ctrl+T"));
        toggleThemeItem.setOnAction(e -> toggleTheme());
        
        MenuItem fullscreenItem = new MenuItem("Toggle Fullscreen");
        fullscreenItem.setAccelerator(KeyCombination.keyCombination("F11"));
        fullscreenItem.setOnAction(e -> primaryStage.setFullScreen(!primaryStage.isFullScreen()));
        
        viewMenu.getItems().addAll(lightThemeItem, darkThemeItem, cuteThemeItem, new SeparatorMenuItem(), 
                                  toggleThemeItem, fullscreenItem);
        
        // Animation Menu
        Menu animationMenu = new Menu("Animation");
        MenuItem startAnimationItem = new MenuItem("Start Animation");
        startAnimationItem.setAccelerator(KeyCombination.keyCombination("Ctrl+Space"));
        startAnimationItem.setOnAction(e -> controller.startAnimation());
        
        MenuItem stopAnimationItem = new MenuItem("Stop Animation");
        stopAnimationItem.setOnAction(e -> controller.stopAnimation());
        
        MenuItem resetSizeItem = new MenuItem("Reset Size");
        resetSizeItem.setAccelerator(KeyCombination.keyCombination("Ctrl+R"));
        resetSizeItem.setOnAction(e -> controller.resetSize());
        
        MenuItem circleColorItem = new MenuItem("Change Circle Color");
        circleColorItem.setAccelerator(KeyCombination.keyCombination("Ctrl+C"));
        circleColorItem.setOnAction(e -> controller.changeCircleColor());
        
        animationMenu.getItems().addAll(startAnimationItem, stopAnimationItem, new SeparatorMenuItem(), 
                                       resetSizeItem, circleColorItem);
        
        // Tools Menu (Lab 1 feature)
        Menu toolsMenu = new Menu("Tools");
        MenuItem calculatorItem = new MenuItem("Circle Calculator");
        calculatorItem.setOnAction(e -> showCalculatorDialog());
        
        MenuItem preferencesItem = new MenuItem("Preferences");
        preferencesItem.setAccelerator(KeyCombination.keyCombination("Ctrl+Comma"));
        preferencesItem.setOnAction(e -> showPreferencesDialog());
        
        toolsMenu.getItems().addAll(calculatorItem, preferencesItem);
        
        // Help Menu
        Menu helpMenu = new Menu("Help");
        MenuItem controlsItem = new MenuItem("Controls");
        controlsItem.setAccelerator(KeyCombination.keyCombination("F1"));
        controlsItem.setOnAction(e -> showControlsDialog());
        
        MenuItem tutorialItem = new MenuItem("Tutorial");
        tutorialItem.setOnAction(e -> showTutorialDialog());
        
        MenuItem aboutItem = new MenuItem("About");
        aboutItem.setOnAction(e -> showAboutDialog());
        
        helpMenu.getItems().addAll(controlsItem, tutorialItem, new SeparatorMenuItem(), aboutItem);
        
        menuBar.getMenus().addAll(fileMenu, viewMenu, animationMenu, toolsMenu, helpMenu);
        return menuBar;
    }

    private Stage primaryStage;

    /**
     * Setup the primary stage with title, scene, and properties
     */
    private void setupStage(Stage primaryStage, Scene scene) {
        this.primaryStage = primaryStage; // Store reference
        primaryStage.setTitle(WINDOW_TITLE);
        primaryStage.setScene(scene);
        primaryStage.setResizable(true);
        primaryStage.setMinWidth(600);
        primaryStage.setMinHeight(400);
        
        // Center the window on screen
        primaryStage.centerOnScreen();
    }

    /**
     * Set light theme
     */
    private void setLightTheme() {
        mainScene.getStylesheets().clear();
        String cssResource = getClass().getResource(CSS_FILE).toExternalForm();
        mainScene.getStylesheets().add(cssResource);
        isDarkTheme = false;
    }

    /**
     * Set cute theme
     */
    private void setCuteTheme() {
        mainScene.getStylesheets().clear();
        String cssResource = getClass().getResource(CSS_FILE).toExternalForm();
        mainScene.getStylesheets().add(cssResource);
        // Add cute theme class to root
        mainScene.getRoot().getStyleClass().removeAll("dark-theme", "cute-theme");
        mainScene.getRoot().getStyleClass().add("cute-theme");
        isDarkTheme = false;
    }

    /**
     * Set dark theme
     */
    private void setDarkTheme() {
        mainScene.getStylesheets().clear();
        String cssResource = getClass().getResource(CSS_DARK_FILE).toExternalForm();
        mainScene.getStylesheets().add(cssResource);
        mainScene.getRoot().getStyleClass().removeAll("cute-theme");
        mainScene.getRoot().getStyleClass().add("dark-theme");
        isDarkTheme = true;
    }

    /**
     * Save current settings (placeholder for Lab 1 feature)
     */
    private void saveSettings() {
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle("💾 Save Settings");
        alert.setHeaderText("Settings Saved! 🌟");
        alert.setContentText("Your cute circle settings have been saved! 💖✨");
        alert.initOwner(primaryStage);
        alert.showAndWait();
    }

    /**
     * Load settings (placeholder for Lab 1 feature)
     */
    private void loadSettings() {
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle("📂 Load Settings");
        alert.setHeaderText("Settings Loaded! 🎉");
        alert.setContentText("Your previous cute settings have been restored! 🌈💫");
        alert.initOwner(primaryStage);
        alert.showAndWait();
    }

    /**
     * Show calculator dialog (Lab 1 feature)
     */
    private void showCalculatorDialog() {
        Stage calculatorStage = new Stage();
        calculatorStage.setTitle("Circle Calculator");
        calculatorStage.initModality(Modality.APPLICATION_MODAL);
        calculatorStage.initOwner(primaryStage);
        calculatorStage.setResizable(true);
        calculatorStage.setMinWidth(400);
        calculatorStage.setMinHeight(350);

        VBox content = new VBox(20);
        content.setPadding(new Insets(30));
        content.setAlignment(Pos.CENTER);

        Label titleLabel = new Label("🧮 Circle Calculator");
        titleLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        Label infoLabel = new Label("Calculate circle properties:");
        infoLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: #34495e;");
        
        // Input for radius
        Label radiusLabel = new Label("Radius:");
        radiusLabel.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");
        javafx.scene.control.TextField radiusField = new javafx.scene.control.TextField("50");
        radiusField.setPrefWidth(200);
        radiusField.setStyle("-fx-font-size: 14px; -fx-padding: 8px;");
        
        // Results
        Label areaLabel = new Label("Area: ");
        areaLabel.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: #27ae60;");
        Label circumferenceLabel = new Label("Circumference: ");
        circumferenceLabel.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: #3498db;");
        
        Button calculateButton = new Button("Calculate");
        calculateButton.setStyle("-fx-font-size: 14px; -fx-padding: 10px 20px; -fx-background-color: #e74c3c; -fx-text-fill: white; -fx-background-radius: 20px;");
        calculateButton.setOnAction(e -> {
            try {
                double radius = Double.parseDouble(radiusField.getText());
                double area = Math.PI * radius * radius;
                double circumference = 2 * Math.PI * radius;
                areaLabel.setText(String.format("Area: %.2f square units", area));
                circumferenceLabel.setText(String.format("Circumference: %.2f units", circumference));
            } catch (NumberFormatException ex) {
                areaLabel.setText("Area: Invalid input ❌");
                circumferenceLabel.setText("Circumference: Invalid input ❌");
            }
        });

        Button closeButton = new Button("Close");
        closeButton.setStyle("-fx-font-size: 14px; -fx-padding: 8px 16px; -fx-background-color: #95a5a6; -fx-text-fill: white; -fx-background-radius: 15px;");
        closeButton.setOnAction(e -> calculatorStage.close());

        content.getChildren().addAll(titleLabel, infoLabel, radiusLabel, radiusField, 
                                    calculateButton, areaLabel, circumferenceLabel, closeButton);

        Scene calculatorScene = new Scene(content, 450, 400);
        calculatorStage.setScene(calculatorScene);
        calculatorStage.centerOnScreen();
        calculatorStage.showAndWait();
    }

    /**
     * Show preferences dialog (Lab 1 feature)
     */
    private void showPreferencesDialog() {
        Stage prefsStage = new Stage();
        prefsStage.setTitle("Preferences");
        prefsStage.initModality(Modality.APPLICATION_MODAL);
        prefsStage.initOwner(primaryStage);
        prefsStage.setResizable(false);

        VBox content = new VBox(15);
        content.setPadding(new Insets(20));
        content.setAlignment(Pos.CENTER);

        Label titleLabel = new Label("⚙️ Preferences");
        titleLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        javafx.scene.control.CheckBox soundCheckBox = new javafx.scene.control.CheckBox("Enable Sound Effects");
        javafx.scene.control.CheckBox autoSaveCheckBox = new javafx.scene.control.CheckBox("Auto-save Settings");
        
        javafx.scene.control.Label animSpeedLabel = new javafx.scene.control.Label("Animation Speed:");
        javafx.scene.control.Slider speedSlider = new javafx.scene.control.Slider(0.5, 3.0, 1.0);
        speedSlider.setShowTickLabels(true);
        speedSlider.setShowTickMarks(true);

        Button applyButton = new Button("Apply");
        applyButton.setOnAction(e -> {
            // Apply preferences
            Alert alert = new Alert(AlertType.INFORMATION);
            alert.setTitle("Applied");
            alert.setHeaderText("Preferences Applied");
            alert.setContentText("Preferences have been applied!");
            alert.initOwner(prefsStage);
            alert.showAndWait();
        });

        Button closeButton = new Button("Close");
        closeButton.setOnAction(e -> prefsStage.close());

        HBox buttonBox = new HBox(10);
        buttonBox.setAlignment(Pos.CENTER);
        buttonBox.getChildren().addAll(applyButton, closeButton);

        content.getChildren().addAll(titleLabel, soundCheckBox, autoSaveCheckBox, 
                                    animSpeedLabel, speedSlider, buttonBox);

        Scene prefsScene = new Scene(content, 350, 280);
        prefsStage.setScene(prefsScene);
        prefsStage.centerOnScreen();
        prefsStage.showAndWait();
    }

    /**
     * Show tutorial dialog
     */
    private void showTutorialDialog() {
        Stage tutorialStage = new Stage();
        tutorialStage.setTitle("Tutorial");
        tutorialStage.initModality(Modality.APPLICATION_MODAL);
        tutorialStage.initOwner(primaryStage);
        tutorialStage.setResizable(true);

        VBox content = new VBox(15);
        content.setPadding(new Insets(20));

        Label titleLabel = new Label("📚 Quick Tutorial");
        titleLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        javafx.scene.control.TextArea tutorialText = new javafx.scene.control.TextArea();
        tutorialText.setEditable(false);
        tutorialText.setPrefRowCount(12);
        tutorialText.setText("""
            Welcome to Circle Animation Studio! 🎨
            
            Basic Controls:
            • Click Grow/Shrink buttons to resize the circle
            • Use Up/Down arrow keys for keyboard control
            • Double-click anywhere to toggle the cute animation
            
            Menu Features:
            • File → Save/Load your favorite settings
            • View → Switch between themes (try the Cute theme!)
            • Animation → Control animation and circle properties
            • Tools → Use the Circle Calculator
            
            Keyboard Shortcuts:
            • Ctrl+Space: Start/Stop animation
            • Ctrl+R: Reset circle size
            • Ctrl+T: Toggle themes
            • Ctrl+C: Change circle color
            • F1: Show help
            • F11: Toggle fullscreen
            
            Have fun exploring! 🌟
            """);

        Button closeButton = new Button("Got it! 😊");
        closeButton.setOnAction(e -> tutorialStage.close());
        closeButton.setStyle("-fx-font-size: 14px;");

        content.getChildren().addAll(titleLabel, tutorialText, closeButton);

        Scene tutorialScene = new Scene(content, 500, 400);
        tutorialStage.setScene(tutorialScene);
        tutorialStage.centerOnScreen();
        tutorialStage.showAndWait();
    }

    /**
     * Toggle between light and dark themes
     */
    private void toggleTheme() {
        if (isDarkTheme) {
            setLightTheme();
        } else {
            setDarkTheme();
        }
    }

    /**
     * Show controls help dialog
     */
    private void showControlsDialog() {
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle("Controls Help");
        alert.setHeaderText("Circle Animation Controls");
        alert.setContentText("""
            Button Controls:
            • Grow Button - Increase circle size
            • Shrink Button - Decrease circle size

            Keyboard Controls:
            • Up Arrow - Grow circle
            • Down Arrow - Shrink circle
            • Ctrl+Space - Start/Stop animation
            • Ctrl+R - Reset circle size
            • Ctrl+T - Toggle theme
            • F1 - Show this help

            Mouse Controls:
            • Double-click anywhere - Toggle animation

            Circle radius is limited between 10 and 100 pixels.""");
        alert.initOwner(primaryStage);
        alert.showAndWait();
    }

    /**
     * Show about dialog
     */
    private void showAboutDialog() {
        Stage aboutStage = new Stage();
        aboutStage.setTitle("💖 About Circle Animation Studio");
        aboutStage.initModality(Modality.APPLICATION_MODAL);
        aboutStage.initOwner(primaryStage);
        aboutStage.setResizable(false);

        VBox content = new VBox(15);
        content.setPadding(new Insets(20));
        content.setAlignment(Pos.CENTER);

        Label titleLabel = new Label("🌸 Circle Animation Studio 🎨");
        titleLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #ff69b4;");

        Label versionLabel = new Label("✨ Version 1.0.0 - Cute Edition ✨");
        versionLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: #ff1493;");

        Label descLabel = new Label("""
            A super cute JavaFX application! 🌟

            Features magical circles with:
            💖 Lambda expressions and anonymous classes
            🌈 Keyboard and mouse event handling
            ✨ Beautiful fade animations
            🎨 Adorable themes and colors
            🔍 Smart boundary validation
            💫 Clean OOP design patterns""");
        descLabel.setStyle("-fx-font-size: 12px; -fx-text-alignment: center;");

        Label authorLabel = new Label("👩‍💻 Created with love by: Syarifah Haninah 💝");
        authorLabel.setStyle("-fx-font-size: 12px; -fx-font-weight: bold; -fx-text-fill: #8b0066;");

        Label courseLabel = new Label("🎓 ITEC627 - Advanced Programming Lab 2 🚀");
        courseLabel.setStyle("-fx-font-size: 11px; -fx-font-style: italic; -fx-text-fill: #ff69b4;");

        Button closeButton = new Button("💖 Close 💖");
        closeButton.setOnAction(e -> aboutStage.close());
        closeButton.setStyle("-fx-min-width: 100px; -fx-background-color: #ff69b4; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 20px;");

        content.getChildren().addAll(
            titleLabel, versionLabel, descLabel, 
            authorLabel, courseLabel, closeButton
        );

        Scene aboutScene = new Scene(content, 450, 380);
        // Apply same theme as main window
        if (isDarkTheme) {
            String cssResource = getClass().getResource(CSS_DARK_FILE).toExternalForm();
            aboutScene.getStylesheets().add(cssResource);
        } else {
            String cssResource = getClass().getResource(CSS_FILE).toExternalForm();
            aboutScene.getStylesheets().add(cssResource);
        }

        aboutStage.setScene(aboutScene);
        aboutStage.centerOnScreen();
        aboutStage.showAndWait();
    }

    /**
     * Application entry point
     */
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void stop() throws Exception {
        if (controller != null) {
            controller.cleanup();
        }
        super.stop();
    }
}
