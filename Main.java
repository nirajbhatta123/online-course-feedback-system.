package application;

import application.controller.LoginController;

import javafx.application.Application;

import javafx.stage.Stage;

/**
 * Entry point for the Online Course Feedback System.
 *
 * Default test account: username = admin, password = admin123
 *
 * OOP (Object-Oriented Programming):
 * - This class follows OOP principles by organizing the program into objects (Main, LoginController, Stage).
 * - It acts as the main object that controls application startup.
 *
 * Inheritance:
 * - The Main class extends the Application class from JavaFX.
 * - This means Main inherits properties and methods (like start() and launch()) from Application.
 *
 * Encapsulation:
 * - The functionality of launching the application is encapsulated within this class.
 * - Internal logic (like creating scenes and controllers) is hidden from the user and managed inside methods.
 */

public class Main extends Application {

    /**
     * Inheritance:
     * - This start() method is inherited from the Application class and overridden here.
     *
     * OOP:
     * - Method overriding is an example of polymorphism in OOP.
     *
     * Encapsulation:
     * - All UI setup logic (stage title, scene creation, showing stage) is encapsulated inside this method.
     */
    @Override
    public void start(Stage primaryStage) {

        primaryStage.setTitle("Online Course Feedback System – Login");

        primaryStage.setResizable(false);

        // OOP:
        // - Creating an object of LoginController to handle login UI logic separately.
        // - Demonstrates separation of concerns.

        // Encapsulation:
        // - LoginController encapsulates all login-related functionality and UI logic.
        LoginController loginController = new LoginController(primaryStage);

        // Encapsulation:
        // - Scene creation is handled inside LoginController, hiding implementation details.
        primaryStage.setScene(loginController.createScene());

        // OOP:
        // - Using object (primaryStage) methods to control application window.
        primaryStage.show();
    }

    /**
     * OOP:
     * - Entry point of the program where execution begins.
     *
     * Encapsulation:
     * - launch() method hides the complexity of initializing the JavaFX runtime.
     *
     * Inheritance:
     * - launch() is a static method provided by the parent Application class.
     */
    public static void main(String[] args) {

        launch(args);
    }
}