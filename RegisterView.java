package application.view;

import application.controller.LoginController;
import application.util.StyleHelper;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

import application.Database;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class RegisterView {

    private final Stage stage;
    private TextField fullNameField;
    private TextField usernameField;
    private PasswordField passwordField;
    private PasswordField confirmField;

    public RegisterView(Stage stage) {
        this.stage = stage;
    }

    public Scene createScene() {
        HBox header = StyleHelper.createHeaderBar("Online Course Feedback System");
        header.setAlignment(Pos.CENTER);

        Label title = new Label("Register");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        title.setPadding(new Insets(10, 0, 6, 0));

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(12);
        grid.setAlignment(Pos.CENTER_LEFT);
        grid.setPadding(new Insets(0, 20, 0, 20));

        fullNameField = StyleHelper.createTextField("Enter full name");
        usernameField = StyleHelper.createTextField("Choose a username");
        passwordField = StyleHelper.createPasswordField("Choose a password");
        confirmField = StyleHelper.createPasswordField("Re-enter password");

        grid.add(new Label("Full Name:"), 0, 0);
        grid.add(fullNameField, 1, 0);
        grid.add(new Label("Username:"), 0, 1);
        grid.add(usernameField, 1, 1);
        grid.add(new Label("Password:"), 0, 2);
        grid.add(passwordField, 1, 2);
        grid.add(new Label("Confirm Password:"), 0, 3);
        grid.add(confirmField, 1, 3);

        Button signUpBtn = StyleHelper.createButton("Sign Up", "");
        Button backBtn = StyleHelper.createButton("Back", "");

        signUpBtn.setOnAction(e -> handleSignUp());
        backBtn.setOnAction(e -> goBack());

        HBox btnBox = new HBox(12, signUpBtn, backBtn);
        btnBox.setAlignment(Pos.CENTER);
        btnBox.setPadding(new Insets(14, 0, 0, 0));

        VBox panel = StyleHelper.createPanel();
        panel.setAlignment(Pos.CENTER);
        panel.getChildren().addAll(header, title, grid, btnBox);

        StackPane root = new StackPane(panel);
        root.setPadding(new Insets(40));

        return new Scene(root, 500, 360);
    }

    private void handleSignUp() {
        String fullName = fullNameField.getText().trim();
        String username = usernameField.getText().trim();
        String password = passwordField.getText();
        String confirm = confirmField.getText();

        if (fullName.isEmpty() || username.isEmpty() || password.isEmpty() || confirm.isEmpty()) {
            StyleHelper.showError("Validation Error", "All fields are required.");
            return;
        }

        if (!password.equals(confirm)) {
            StyleHelper.showError("Validation Error", "Passwords do not match.");
            confirmField.clear();
            return;
        }

        if (password.length() < 6) {
            StyleHelper.showError("Validation Error", "Password must be at least 6 characters.");
            return;
        }

        try (Connection conn = Database.getConnection()) {
            if (conn == null) {
                StyleHelper.showError("Database Error", "Cannot connect to database.");
                return;
            }

            String checkQuery = "SELECT * FROM users WHERE username = ?";
            try (PreparedStatement checkStmt = conn.prepareStatement(checkQuery)) {
                checkStmt.setString(1, username);
                try (ResultSet rs = checkStmt.executeQuery()) {
                    if (rs.next()) {
                        StyleHelper.showError("Error", "Username already exists!");
                        return;
                    }
                }
            }

            String insertQuery = "INSERT INTO users (full_name, username, password, role) VALUES (?, ?, ?, ?)";
            try (PreparedStatement ps = conn.prepareStatement(insertQuery)) {
                ps.setString(1, fullName);
                ps.setString(2, username);
                ps.setString(3, password);
                ps.setString(4, "student");

                int rows = ps.executeUpdate();
                if (rows > 0) {
                    StyleHelper.showInfo("Success", "Account created successfully!");
                    goBack();
                } else {
                    StyleHelper.showError("Error", "Registration failed!");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
            StyleHelper.showError("Database Error", e.getMessage());
        }
    }

    private void goBack() {
        LoginController lc = new LoginController(stage);
        stage.setScene(lc.createScene());
        stage.setTitle("Online Course Feedback System – Login");
    }
}