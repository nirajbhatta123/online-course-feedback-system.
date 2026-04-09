package application.util;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

/**
 * Utility class providing factory methods for common UI components
 * used throughout the Online Course Feedback System.
 * All methods are static — no instantiation is required.
 * Uses the default JavaFX system look with no custom colours.
 */
public class StyleHelper {

    // Header label

    /**
     * Creates a bold Label suitable for use inside a header bar.
     *
     * @param text the text to display in the header
     * @return a styled Label with bold text
     */
    public static Label createHeader(String text) {
        Label lbl = new Label(text);
        lbl.setFont(Font.font("Arial", FontWeight.BOLD, 14)); // bold, readable size
        lbl.setPadding(new Insets(8, 0, 8, 0));               // top/bottom breathing room
        return lbl;
    }

    //  Standard button

    /**
     * Creates a plain default-styled button with the given label.
     * No custom colours — uses the standard JavaFX system button look.
     * The hexColor parameter is accepted for signature compatibility
     * but is intentionally unused.
     *
     * @param text     the button label text
     * @param hexColor unused – retained so call sites need no changes
     * @return a standard Button ready to be added to the scene
     */
    public static Button createButton(String text, String hexColor) {
        Button btn = new Button(text);
        btn.setPrefWidth(120); // consistent width across all buttons
        return btn;
    }

    //  Standard text field

    /**
     * Creates a standard TextField with a placeholder prompt and fixed width.
     *
     * @param prompt the grey placeholder text shown when the field is empty
     * @return a configured TextField
     */
    public static TextField createTextField(String prompt) {
        TextField tf = new TextField();
        tf.setPromptText(prompt); // placeholder hint shown before user types
        tf.setPrefWidth(220);     // fixed width to align with password field
        return tf;
    }

    // Password field

    /**
     * Creates a PasswordField with a placeholder prompt and fixed width.
     * Input characters are masked automatically by JavaFX.
     *
     * @param prompt the grey placeholder text shown when the field is empty
     * @return a configured PasswordField
     */
    public static PasswordField createPasswordField(String prompt) {
        PasswordField pf = new PasswordField();
        pf.setPromptText(prompt); // placeholder hint shown before user types
        pf.setPrefWidth(220);     // matches text field width for visual alignment
        return pf;
    }

    // Panel wrapper 

    /**
     * Creates a plain VBox panel with a light grey border.
     * Serves as the main content container on every screen.
     * No background colour is applied — the system default is used.
     *
     * @return a VBox ready to receive child controls
     */
    public static VBox createPanel() {
        VBox panel = new VBox(12); // 12px vertical spacing between children
        panel.setPadding(new Insets(0, 20, 20, 20));

        // Light grey border with rounded corners — no fill colour
        panel.setStyle(
            "-fx-border-color:#cccccc;" + // subtle grey outline
            "-fx-border-width:1;"       + // single-pixel border
            "-fx-border-radius:4;"      + // slightly rounded corners
            "-fx-background-radius:4;"    // match background clip to border
        );

        return panel;
    }

    //  Header bar

    /**
     * Creates a full-width header bar containing a bold title label.
     * No background colour is applied — a thin bottom border visually
     * separates the header from the content below.
     *
     * @param title the text to display in the header bar
     * @return a styled HBox acting as the screen header
     */
    public static HBox createHeaderBar(String title) {
        HBox bar = new HBox();
        bar.setPadding(new Insets(8, 16, 8, 16)); // comfortable padding around the title

        // Only a bottom border — keeps the header clean without a fill colour
        bar.setStyle(
            "-fx-border-color:transparent transparent #cccccc transparent;" +
            "-fx-border-width:1;"
        );

        bar.getChildren().add(createHeader(title)); // embed the bold title label
        return bar;
    }

    // Alert helpers

    /**
     * Displays a modal information alert and waits for the user to dismiss it.
     * The default JavaFX header text is suppressed for a cleaner appearance.
     *
     * @param title the alert window title
     * @param msg   the message body to display
     */
    public static void showInfo(String title, String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION, msg, ButtonType.OK);
        a.setTitle(title);
        a.setHeaderText(null); // suppress the default bold header text
        a.showAndWait();       // block until the user clicks OK
    }

    /**
     * Displays a modal error alert and waits for the user to dismiss it.
     * The default JavaFX header text is suppressed for a cleaner appearance.
     *
     * @param title the alert window title
     * @param msg   the error message body to display
     */
    public static void showError(String title, String msg) {
        Alert a = new Alert(Alert.AlertType.ERROR, msg, ButtonType.OK);
        a.setTitle(title);
        a.setHeaderText(null); // suppress the default bold header text
        a.showAndWait();       // block until the user clicks OK
    }
}