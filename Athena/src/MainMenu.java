import javafx.application.Application;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.geometry.Pos;



public class MainMenu extends Application {

    private SuburbApp2 searchsuburb = new SuburbApp2();
    private LoadingScreen loadingScreen = new LoadingScreen();
    private MedicationView medicationView = new MedicationView();
    private OnCallRoster oncallrosterView = new OnCallRoster();

    private int selectedIndex = 0; // To track which button is selected

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
     
        
        loadingScreen.show(primaryStage);
        
    }

 
    public void showMainMenu(Stage primaryStage) {
        primaryStage.setTitle("Main Menu");

        // Create buttons
        Button SuburbsearchButton = new Button("Search Suburbs");
        SuburbsearchButton.setOnAction(e -> searchsuburb.showSuburbsearch());
        
        Button medicationButton = new Button("Medicare Guidlines");
        medicationButton.setOnAction(e -> medicationView.showMedicationDialog());
        
        Button oncallrosterButton = new Button("On Call Roster");
        oncallrosterButton.setOnAction(e -> oncallrosterView.showOnCallRoster());

        // Add button classes for CSS styling
        SuburbsearchButton.getStyleClass().add("menu-button");
        medicationButton.getStyleClass().add("menu-button");
        oncallrosterButton.getStyleClass().add("menu-button");

        // Create a VBox to hold buttons, center-align, and space them out
        VBox vbox = new VBox(20); // 20 is the spacing between buttons
        vbox.setAlignment(Pos.CENTER);
        vbox.getChildren().addAll(SuburbsearchButton, medicationButton, oncallrosterButton);

        // Create the scene, load the CSS file
        Scene scene = new Scene(vbox, 400, 400);
        scene.getStylesheets().add(getClass().getResource("mainmenu.css").toExternalForm());

        scene.setOnKeyPressed(event -> handleKeyPress(event, vbox.getChildren()));

        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void handleKeyPress(javafx.scene.input.KeyEvent event, java.util.List<javafx.scene.Node> buttons) {
        switch (event.getCode()) {
            case UP:
                selectButton(-1, buttons);
                break;
            case DOWN:
                selectButton(1, buttons);
                break;
            case ENTER:
                ((Button) buttons.get(selectedIndex)).fire(); // Trigger the action for the selected button
                break;
            default:
                break;
        }
    }

    private void selectButton(int direction, java.util.List<javafx.scene.Node> buttons) {
        // Unselect the current button
        if (selectedIndex >= 0 && selectedIndex < buttons.size()) {
            buttons.get(selectedIndex).setStyle(""); // Reset button style
        }

        // Update the selected index
        selectedIndex = (selectedIndex + direction + buttons.size()) % buttons.size();

        // Select the new button
        buttons.get(selectedIndex).setStyle("-fx-background-color: darkblue;"); // Highlight selected button
        buttons.get(selectedIndex).requestFocus(); // Request focus on the selected button
    }

   
}
 
