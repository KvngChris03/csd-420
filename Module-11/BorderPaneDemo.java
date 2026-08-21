import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TextArea;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

/**
 * BorderPaneDemo
 *
 * Demonstrates the JavaFX {@link javafx.scene.layout.BorderPane} layout by
 * building a small application shell: a menu bar on top, a navigation list
 * on the left, a resizable text area in the center, and a status label on
 * the bottom. The right region is intentionally left unassigned to show
 * that BorderPane allocates no space for a region that is never set.
 *
 * Key BorderPane features shown here:
 * - setTop() / setLeft() / setCenter() / setBottom() to fill each region
 * - the center region growing to fill leftover space as the window resizes
 * - grouping several controls into one container before placing it in a
 *   single region (the menu bar and navigation list here occupy one
 *   region each on their own, but the same technique applies whenever a
 *   region needs more than one control)
 *
 * References:
 * - Oracle, "BorderPane (JavaFX 8)" API documentation:
 *   https://docs.oracle.com/javase/8/javafx/api/javafx/scene/layout/BorderPane.html
 * - CodersLegacy, "JavaFX BorderPane Layout":
 *   https://coderslegacy.com/java/javafx-borderpane-layout/
 *
 * @author Christopher Craig
 */
public class BorderPaneDemo extends Application {

    /**
     * Builds the scene graph and shows the primary stage.
     *
     * @param primaryStage the primary window supplied by the JavaFX runtime
     */
    @Override
    public void start(Stage primaryStage) {
        BorderPane root = new BorderPane();

        root.setTop(buildMenuBar());
        root.setLeft(buildNavigationList());
        root.setCenter(buildContentArea());
        root.setBottom(buildStatusBar());

        Scene scene = new Scene(root, 480, 320);
        primaryStage.setTitle("BorderPane Demo - Application Shell");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    /**
     * Creates a simple menu bar for the top region.
     *
     * @return a MenuBar containing a File menu with one item
     */
    private MenuBar buildMenuBar() {
        Menu fileMenu = new Menu("File");
        fileMenu.getItems().add(new MenuItem("Exit"));
        MenuBar menuBar = new MenuBar();
        menuBar.getMenus().add(fileMenu);
        return menuBar;
    }

    /**
     * Creates a navigation list for the left region.
     *
     * @return a ListView of sample section names
     */
    private ListView<String> buildNavigationList() {
        ListView<String> navigationList = new ListView<>();
        navigationList.getItems().addAll("Home", "Reports", "Settings");
        navigationList.setPrefWidth(120);
        return navigationList;
    }

    /**
     * Creates the main working area for the center region.
     *
     * @return a TextArea that expands to fill available space
     */
    private TextArea buildContentArea() {
        TextArea contentArea = new TextArea();
        contentArea.setPromptText("Main content area (center region)");
        return contentArea;
    }

    /**
     * Creates a status label for the bottom region.
     *
     * @return a Label padded for use as a status bar
     */
    private Label buildStatusBar() {
        Label statusLabel = new Label("Ready");
        statusLabel.setPadding(new Insets(5, 10, 5, 10));
        return statusLabel;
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
