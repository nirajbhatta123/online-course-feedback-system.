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

public class DashboardView {

    private final Stage stage;
    private final String studentName;
    private final String studentId;

    private TextField courseIdField;
    private RadioButton rating1, rating2, rating3, rating4, rating5;
    private TextArea feedbackArea;
    private ToggleGroup ratingGroup;

    public DashboardView(Stage stage, String studentName, String studentId) {
        this.stage = stage;
        this.studentName = studentName;
        this.studentId = studentId;
    }

    public Scene createScene() {

        // Header
        HBox header = StyleHelper.createHeaderBar("Online Course Feedback System");
        header.setAlignment(Pos.CENTER);

        Label title = new Label("Welcome, " + studentName + " (ID: " + studentId + ")");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        title.setPadding(new Insets(10, 0, 20, 0));

        // GridPane for student info, course and rating
        GridPane grid = new GridPane();
        grid.setHgap(15);
        grid.setVgap(12);
        grid.setAlignment(Pos.TOP_LEFT);
        grid.setPadding(new Insets(10, 20, 10, 20));

        // Student Name (display only)
        Label nameLabel = new Label("Student Name:");
        TextField nameField = new TextField(studentName);
        nameField.setEditable(false);
        grid.add(nameLabel, 0, 0);
        grid.add(nameField, 1, 0);

        // Student ID (display only)
        Label idLabel = new Label("Student ID:");
        TextField idField = new TextField(studentId);
        idField.setEditable(false);
        grid.add(idLabel, 0, 1);
        grid.add(idField, 1, 1);

        // Course ID input
        Label courseLabel = new Label("Course ID:");
        courseIdField = new TextField();
        courseIdField.setPromptText("Enter Course ID");
        grid.add(courseLabel, 0, 2);
        grid.add(courseIdField, 1, 2);

        // Rating via radio buttons
        Label ratingLabel = new Label("Rating:");
        HBox ratingBox = new HBox(10);
        ratingGroup = new ToggleGroup();
        rating1 = new RadioButton("1");
        rating2 = new RadioButton("2");
        rating3 = new RadioButton("3");
        rating4 = new RadioButton("4");
        rating5 = new RadioButton("5");

        rating1.setToggleGroup(ratingGroup);
        rating2.setToggleGroup(ratingGroup);
        rating3.setToggleGroup(ratingGroup);
        rating4.setToggleGroup(ratingGroup);
        rating5.setToggleGroup(ratingGroup);

        ratingBox.getChildren().addAll(rating1, rating2, rating3, rating4, rating5);
        grid.add(ratingLabel, 0, 3);
        grid.add(ratingBox, 1, 3);

        // Feedback textarea
        Label feedbackLabel = new Label("Feedback:");
        feedbackArea = new TextArea();
        feedbackArea.setPromptText("Write your feedback here...");
        feedbackArea.setPrefRowCount(5);
        feedbackArea.setWrapText(true);
        grid.add(feedbackLabel, 0, 4);
        grid.add(feedbackArea, 1, 4);

        // Bottom buttons
        HBox buttonBox = new HBox(15);
        buttonBox.setAlignment(Pos.CENTER);
        buttonBox.setPadding(new Insets(20, 0, 0, 0));

        Button submitBtn = StyleHelper.createButton("Submit Feedback", "");
        Button searchBtn = StyleHelper.createButton("Search", "");
        Button averageBtn = StyleHelper.createButton("Average Rating", "");
        Button exitBtn = StyleHelper.createButton("Exit", "");

        submitBtn.setOnAction(e -> handleSubmit());
        searchBtn.setOnAction(e -> handleSearch());
        averageBtn.setOnAction(e -> handleAverage());
        exitBtn.setOnAction(e -> handleExit());

        buttonBox.getChildren().addAll(submitBtn, searchBtn, averageBtn, exitBtn);

        // Panel
        VBox panel = StyleHelper.createPanel();
        panel.setAlignment(Pos.TOP_CENTER);
        panel.getChildren().addAll(header, title, grid, buttonBox);

        StackPane root = new StackPane(panel);
        root.setPadding(new Insets(20));

        return new Scene(root, 750, 550);
    }

    // Handlers (can later connect to MySQL)
    private void handleSubmit() {
        String courseId = courseIdField.getText().trim();
        Toggle selected = ratingGroup.getSelectedToggle();
        String feedback = feedbackArea.getText().trim();

        if (courseId.isEmpty() || selected == null || feedback.isEmpty()) {
            StyleHelper.showError("Validation Error", "All fields are required!");
            return;
        }

        String rating = ((RadioButton) selected).getText();
        StyleHelper.showInfo("Feedback Submitted",
                "Student: " + studentName + "\nID: " + studentId +
                        "\nCourse ID: " + courseId + "\nRating: " + rating +
                        "\nFeedback: " + feedback);

        // Clear fields after submit
        courseIdField.clear();
        ratingGroup.selectToggle(null);
        feedbackArea.clear();
    }

    private void handleSearch() {
        StyleHelper.showInfo("Search", "Search feature not implemented yet.");
    }

    private void handleAverage() {
        StyleHelper.showInfo("Average Rating", "Average rating feature not implemented yet.");
    }

    private void handleExit() {
        LoginController lc = new LoginController(stage);
        stage.setScene(lc.createScene());
        stage.setTitle("Online Course Feedback System – Login");
    }
}