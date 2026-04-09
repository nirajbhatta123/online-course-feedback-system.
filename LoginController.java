package application.controller;

import application.view.RegisterView;
import application.view.DashboardView;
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

public class LoginController {

    private final Stage stage;
    private TextField usernameField;
    private PasswordField passwordField;

    public LoginController(Stage stage) {
        this.stage = stage;
    }

    public Scene createScene() {

        HBox header = StyleHelper.createHeaderBar("Online Course Feedback System");
        header.setAlignment(Pos.CENTER);

        Label title = new Label("Login");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        title.setPadding(new Insets(10, 0, 6, 0));

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(12);
        grid.setAlignment(Pos.CENTER_LEFT);
        grid.setPadding(new Insets(0, 20, 0, 20));

        usernameField = StyleHelper.createTextField("Enter username");
        passwordField = StyleHelper.createPasswordField("Enter password");

        grid.add(new Label("Username:"), 0, 0);
        grid.add(usernameField, 1, 0);
        grid.add(new Label("Password:"), 0, 1);
        grid.add(passwordField, 1, 1);

        Button loginBtn = StyleHelper.createButton("Login", "");
        Button registerBtn = StyleHelper.createButton("Register", "");

        loginBtn.setOnAction(e -> handleLogin());
        registerBtn.setOnAction(e -> goRegister());

        HBox btnBox = new HBox(12, loginBtn, registerBtn);
        btnBox.setAlignment(Pos.CENTER);
        btnBox.setPadding(new Insets(14, 0, 0, 0));

        VBox panel = StyleHelper.createPanel();
        panel.setAlignment(Pos.CENTER);
        panel.getChildren().addAll(header, title, grid, btnBox);

        StackPane root = new StackPane(panel);
        root.setPadding(new Insets(40));

        return new Scene(root, 500, 300);
    }

    private void handleLogin() {
        String username = usernameField.getText().trim();
        String password = passwordField.getText();

        if (username.isEmpty() || password.isEmpty()) {
            StyleHelper.showError("Validation Error", "Username and password are required.");
            return;
        }

        try (Connection conn = Database.getConnection()) {
            if (conn == null) {
                StyleHelper.showError("Database Error", "Cannot connect to database.");
                return;
            }

            // Query using only columns that exist in your table
            String query = "SELECT full_name, username, role FROM users WHERE username = ? AND password = ?";
            try (PreparedStatement ps = conn.prepareStatement(query)) {
                ps.setString(1, username);
                ps.setString(2, password);

                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        String fullName = rs.getString("full_name");
                        String studentId = rs.getString("username"); // use username as student ID
                        String role = rs.getString("role");

                        StyleHelper.showInfo("Success", "Login successful! Welcome, " + fullName);

                        // Open dashboard and pass student name and username as ID
                        DashboardView dashboard = new DashboardView(stage, fullName, studentId);
                        stage.setScene(dashboard.createScene());
                        stage.setTitle("Online Course Feedback System – Dashboard");
                    } else {
                        StyleHelper.showError("Login Failed", "Invalid username or password!");
                    }
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
            StyleHelper.showError("Database Error", e.getMessage());
        }
    }

    private void goRegister() {
        RegisterView rv = new RegisterView(stage);
        stage.setScene(rv.createScene());
        stage.setTitle("Online Course Feedback System – Register");
    }
}