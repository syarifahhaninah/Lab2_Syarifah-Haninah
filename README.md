# Circle Animation Studio

A comprehensive JavaFX desktop application demonstrating lambda expressions, anonymous inner classes, event handling, and animation programming with interactive circle manipulation controls.

## Project Information

**Application Name:** Circle Animation Studio  
**JavaFX Version:** 21.0.2  
**JDK Version:** Java 21+  
**Build System:** Maven  
**Main Class:** `com.circle.CircleAnimationApp`

## Build and Run Instructions

### Prerequisites
- Java 21 or higher installed
- Maven 3.9+ installed
- JavaFX 21+ (automatically managed by Maven dependencies)

### Using VS Code 
1. Navigate to the EXPLORER → JAVA PROJECT → fx-mini-studio → Debug (Play Button)

### Using Maven (Recommended)

1. Clean and compile the project:
   ```bash
   mvn clean compile
   ```

2. Run the application:
   ```bash
   mvn exec:java -Dexec.mainClass="com.circle.CircleAnimationApp"
   ```

3. Package the application:
   ```bash
   mvn clean package
   ```

### Using the Quick Run Script

```bash
./run-circle-animation.sh
```

### Using IDE (IntelliJ IDEA / Eclipse)

1. Import the project as a Maven project
2. Ensure JavaFX modules are configured 
3. Run the main class: `com.circle.CircleAnimationApp`
   ```
   --module-path /path/to/javafx/lib --add-modules javafx.controls,javafx.graphics,javafx.base
   ```

### Manual Compilation and Execution

1. Compile with module path:
   ```bash
   javac --module-path /path/to/javafx/lib --add-modules javafx.controls,javafx.base,javafx.graphics -d target/classes src/main/java/module-info.java src/main/java/com/circle/*.java src/main/java/com/circle/*/*.java
   ```

2. Run with module path:
   ```bash
   java --module-path /path/to/javafx/lib --add-modules javafx.controls,javafx.base,javafx.graphics -cp target/classes com.circle.CircleAnimationApp
   ```

## Features

### Core Features Implemented

1. **Circle with Grow/Shrink Buttons**
   - Interactive circle displayed on screen with two control buttons

2. **Lambda Expression Implementation**
   - Grow button uses lambda: `growButton.setOnAction(e -> growCircle());`

3. **Anonymous Inner Class Implementation**
   - Shrink button uses anonymous inner class with `EventHandler<ActionEvent>`

4. **Keyboard Event Handling**
   - Up Arrow: Grow circle
   - Down Arrow: Shrink circle
   - Additional shortcuts for enhanced functionality

5. **Mouse Event Handling**
   - Double-click anywhere: Toggle fade animation
   - Mouse hover effects on circle

6. **FadeTransition Animation**
   - Smooth fade in/out effect with infinite cycle
   - Play/pause toggle functionality via double-click

7. **Safety Limits**
   - Minimum radius: 10 pixels
   - Maximum radius: 100 pixels
   - Boundary validation with user feedback

8. **Status Display**
   - Real-time status messages for all interactions
   - Limit reached notifications with cute emoji styling

### Other Features

- **Menu System**: File, View, Animation, Tools, Help menus
- **Theme Switching**: Light, Dark, and Cute themes with CSS
- **Dialog System**: Calculator, About, Preferences, Help dialogs
- **Keyboard Shortcuts**: F1 (Help), F11 (Fullscreen), Ctrl combinations
- **Circle Calculator**: Calculate area and circumference
- **Color Cycling**: Dynamic circle color changes
- **Responsive Design**: Professional UI with cute emoji styling

## Project Structure

```
src/
├── main/
│   ├── java/
│   │   ├── module-info.java                    # Java module configuration
│   │   └── com/circle/
│   │       ├── CircleAnimationApp.java        # Main application class
│   │       └── controller/                     # MVC Controllers
│   │           ├── BaseController.java
│   │           └── CircleAnimationController.java
│   └── resources/
│       ├── styles.css                          # Light and cute theme
│       └── styles-dark.css                     # Dark theme
```

## Controls Reference

### Mouse Controls
- **Double-click**: Toggle animation play/pause
- **Menu Navigation**: Click menu items for additional features

### Keyboard Controls
- **Up Arrow**: Grow circle
- **Down Arrow**: Shrink circle  
- **F1**: Show controls help dialog
- **F11**: Toggle fullscreen
- **Ctrl+T**: Toggle themes
- **Ctrl+N**: Reset circle
- **Ctrl+C**: Change circle color
- **Ctrl+P**: Toggle animation
- **Ctrl+Q**: Quit application

### Button Controls
- **Grow**: Increase circle size (lambda implementation)
- **Shrink**: Decrease circle size (anonymous class implementation)

## Technical Implementation

### Lambda Expression
```java
growButton.setOnAction(e -> growCircle());
```

### Anonymous Inner Class
```java
shrinkButton.setOnAction(new EventHandler<ActionEvent>() {
    @Override
    public void handle(ActionEvent event) {
        shrinkCircle();
    }
});
```

### FadeTransition Animation
```java
fadeTransition = new FadeTransition(Duration.seconds(1.0), circle);
fadeTransition.setCycleCount(FadeTransition.INDEFINITE);
fadeTransition.setAutoReverse(true);
```

### Safety Limits Implementation
```java
private static final double MIN_RADIUS = 10.0;
private static final double MAX_RADIUS = 100.0;
```

## Themes

The application supports multiple visual themes:
- **Light Theme**: Clean and minimal design
- **Dark Theme**: Easy on the eyes for low-light environments
- **Cute Theme**: Pink styling with rounded corners and emoji integration

Switch themes via View menu or use Ctrl+T shortcut.

## Architecture

- **Design Pattern**: Model-View-Controller (MVC)
- **Programming Paradigms**: Object-Oriented Programming with functional elements
- **Event Handling**: JavaFX event system with lambda expressions and anonymous classes
- **Animation**: JavaFX Timeline and Transition API
- **Styling**: CSS-based theming system

## Author

**Syarifah Haninah**  
ITEC627 - Advanced Programming  
Lab 2 - Circle Animation Application

---

