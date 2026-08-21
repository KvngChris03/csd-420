import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

/**
 * GridPaneDemo
 *
 * Demonstrates the JavaFX {@link javafx.scene.layout.GridPane} layout by
 * building a simple registration form. Labels are placed in the first
 * column and their corresponding text fields in the second column, with
 * a submit button spanning the final row.
 *
 * Key GridPane features shown here:
 * - addRow(rowIndex, nodes...) to place a label/field pair in one call
 * - setHgap() / setVgap() to control spacing between cells
 * - setPadding() to control spacing around the grid's edges
 * - GridPane.setColumnSpan() to make the submit button span both columns
 *
 * References:
 * - Oracle, "Creating a Form in JavaFX":
 *   https://docs.oracle.com/javase/8/javafx/get-started-tutorial/form.htm
 * - Oracle, "GridPane (JavaFX 8)" API documentation:
 *   https://docs.oracle.com/javase/8/javafx/api/javafx/scene/layout/GridPane.html
 *
 * @author Christopher Craig
 */
public class GridPaneDemo extends Application {

    /**
     * Builds the scene graph and shows the primary stage.
     *
     * @param primaryStage the primary window supplied by the JavaFX runtime
     */
    @Override
    public void start(Stage primaryStage) {
        GridPane root = new GridPane();
        root.setHgap(10);
        root.setVgap(10);
        root.setPadding(new Insets(20, 20, 20, 20));

        Label firstNameLabel = new Label("First Name:");
        TextField firstNameField = new TextField();

        Label lastNameLabel = new Label("Last Name:");
        TextField lastNameField = new TextField();

        Label emailLabel = new Label("Email:");
        TextField emailField = new TextField();

        Button submitButton = new Button("Submit");

        // Place each label/field pair in its own row.
        root.addRow(0, firstNameLabel, firstNameField);
        root.addRow(1, lastNameLabel, lastNameField);
        root.addRow(2, emailLabel, emailField);

        // Place the submit button in row 3 and stretch it across both columns.
        root.add(submitButton, 0, 3);
        GridPane.setColumnSpan(submitButton, 2);

        Scene scene = new Scene(root, 320, 220);
        primaryStage.setTitle("GridPane Demo - Registration Form");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    /**
     * Application entry point.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        launch(args);
    }
}
