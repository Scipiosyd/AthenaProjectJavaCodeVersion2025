
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.RowConstraints;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;

import javafx.stage.Stage;

import java.util.LinkedList;
import java.util.Optional;

import javax.swing.JOptionPane;

public class SuburbApp2{
    private ObservableList<String> observableSuburbs;

    private ObservableList<Suburb> suburbList = FXCollections.observableArrayList();
    private FilteredList<Suburb> filteredList;
    private TableView<Suburb> suburbTable;
    private Stage primaryStage;
    private DetailScreen ds;

    // UI Components
    private TextField searchField;
    private Label suburbLabel, branchCodeLabel, speedDialLabel, regionLabel, phone1Label, emailLabel;

    public void showSuburbsearch() {
        if (primaryStage != null && primaryStage.isShowing()) {
            primaryStage.toFront(); // Bring the stage to front if it's already showing
            return;
        }

        primaryStage = new Stage(); // Create a new stage
        primaryStage.setTitle("Suburb Manager");

        // Initialize the suburbTable and FilteredList only once
        if (suburbTable == null) {
            filteredList = new FilteredList<>(suburbList, p -> true);
            suburbTable = new TableView<>();
            suburbTable.setPrefWidth(410);
            suburbTable.setItems(filteredList);
            initializeTableColumns();
            loadFromCSV("W:\\Housecalls\\Athena\\resources\\suburbs.csv"); // Load suburbs from CSV file
        }

        // Create new FilteredList each time the window is opened
        filteredList = new FilteredList<>(suburbList, p -> true);
        suburbTable.setItems(filteredList);

        // Create labels to show suburb details on the right side
        initializeDetailLabels();

        // Search bar to filter by Suburb, Branch Code, or Region
        initializeSearchField();

        // Action buttons
        HBox buttons = createActionButtons();




        // Add keyboard navigation functionality
        suburbTable.setOnMouseClicked(event -> {
            //Suburb selectedsuburb = suburbTable.getSelectionModel().getSelectedItem();
           // ds = new DetailScreen(selectedsuburb);

           initiateSuburbdetails();
            if (event.getButton() == MouseButton.PRIMARY && event.getClickCount() == 2) {
                if (ds != null) {
                    ds.showViewScreen(); // Call this only if ds is initialized
                } else {
                    System.out.println("DetailScreen (ds) is not initialized.");
                }
            }
        });
        // Add keyboard navigation functionality
        suburbTable.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.ENTER) {
                ds.showViewScreen(); // Open the edit dialog when Enter is pressed
            } else if (event.getCode() == KeyCode.UP && suburbTable.getSelectionModel().getSelectedIndex() == 0) {
                // Move focus back to the search bar when Up is pressed on the first item
                searchField.requestFocus();
            }
        });

        Label userinstructionsLabel1 = new Label("  Save: F7  Add: F8  Email: F6  Notes: F10  ");
        Label userinstructionsLabel2 = new Label("  F11 to return to search  ESC to Exit  ");


        // // Layout with TableView on the left and details on the right
        // HBox layout = new HBox(10);
        // VBox leftPane = new VBox(10);
        // leftPane.getChildren().addAll(searchField, suburbTable, buttons, userinstructionsLabel1, userinstructionsLabel2);
        // leftPane.setPrefWidth(450);
        // layout.getChildren().addAll(leftPane, createDetailVBox());
        // layout.setPadding(new Insets(10));

        // setupStageEventFilters();

        // primaryStage.setScene(new Scene(layout, 900, 600));
        // primaryStage.show();


    //       VBox leftPane = new VBox(10);
    // leftPane.getChildren().addAll(searchField, suburbTable, buttons, userinstructionsLabel1, userinstructionsLabel2);
    // leftPane.setPrefWidth(450);

    // // Enable vertical and horizontal growth for the left pane and suburbTable
    // VBox.setVgrow(suburbTable, Priority.ALWAYS);
    // HBox.setHgrow(leftPane, Priority.ALWAYS);
    // suburbTable.prefWidthProperty().bind(leftPane.widthProperty());
    // suburbTable.prefHeightProperty().bind(leftPane.heightProperty().subtract(150));

    // // Right Pane setup with dynamic resizing
    // VBox rightPane = createDetailVBox();
    // rightPane.setPrefWidth(200);
    // HBox.setHgrow(rightPane, Priority.ALWAYS); // Allow right pane to grow

    // // Main layout setup
    // HBox layout = new HBox(10);
    // layout.getChildren().addAll(leftPane, rightPane);
    // layout.setPadding(new Insets(10));
    // HBox.setHgrow(layout, Priority.ALWAYS);

    // setupStageEventFilters();

    // primaryStage.setScene(new Scene(layout, 900, 600));
    // primaryStage.show();
   // Left Pane setup
    // Left Pane setup - Make TableView diagonally resizable
    VBox leftPane = new VBox(10);
    Pane tableContainer = new Pane(); // Container for making TableView resizable
    tableContainer.getChildren().add(suburbTable);
    leftPane.getChildren().addAll(searchField, tableContainer, buttons, userinstructionsLabel1, userinstructionsLabel2);
    leftPane.setPrefWidth(400);

    // Bind TableView size to container (Pane) size for diagonal resizing
    suburbTable.prefWidthProperty().bind(tableContainer.widthProperty());
    suburbTable.prefHeightProperty().bind(tableContainer.heightProperty());

   
    // Right Pane setup
    VBox rightPane = createDetailVBox();
    rightPane.setPrefWidth(800);

    // Use SplitPane for adjustable divider
    SplitPane splitPane = new SplitPane();
    splitPane.getItems().addAll(leftPane, rightPane);
    splitPane.setDividerPositions(0.5); // Initial divider position, 60% width for the left pane

    // Set up main layout with SplitPane
    setupStageEventFilters();
    Scene scene = new Scene(splitPane, 1100, 600);
    scene.getStylesheets().add("/suburbapp.css");
    primaryStage.setScene(scene);
    primaryStage.show();

    // Bind the container height to adjust with the window
    tableContainer.prefHeightProperty().bind(splitPane.heightProperty().subtract(200));
    tableContainer.prefWidthProperty().bind(leftPane.widthProperty());
  

  
    }

    private void initializeTableColumns() {
        // Define columns for the suburbTable
        TableColumn<Suburb, String> suburbCol = new TableColumn<>("Suburb");
        suburbCol.setCellValueFactory(data -> data.getValue().suburbProperty());
        suburbCol.setPrefWidth(130);

        TableColumn<Suburb, String> branchCodeCol = new TableColumn<>("Branch Code");
        branchCodeCol.setCellValueFactory(data -> data.getValue().branchCodeProperty());
        branchCodeCol.setPrefWidth(80);

        TableColumn<Suburb, String> speedDialCol = new TableColumn<>("Speed Dial");
        speedDialCol.setCellValueFactory(data -> data.getValue().speedDialProperty());
        speedDialCol.setPrefWidth(150);

        TableColumn<Suburb, String> regionCol = new TableColumn<>("Region");
        regionCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getRegion()));
        regionCol.setPrefWidth(132);

        suburbCol.setStyle("-fx-alignment: CENTER;");
        branchCodeCol.setStyle("-fx-alignment: CENTER;");
        speedDialCol.setStyle("-fx-alignment: CENTER;");
        regionCol.setStyle("-fx-alignment: CENTER;");

        suburbTable.getColumns().addAll(suburbCol, branchCodeCol, speedDialCol, regionCol);
    }

    private void initializeDetailLabels() {
        suburbLabel = new Label("Suburb: ");
        branchCodeLabel = new Label("Branch Code: ");
        speedDialLabel = new Label("Speed Dial: ");
        regionLabel = new Label("Region: ");
        phone1Label = new Label("Phone 1: ");
        emailLabel = new Label("Email: ");

        // Update the details whenever a suburb is selected in the table
        suburbTable.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                displaySuburbDetails(newValue);
            }
        });
    }

    private void initializeSearchField() {
        searchField = new TextField();
        searchField.setPromptText("Search by Suburb, Branch Code, or Region");
        searchField.textProperty().addListener((observable, oldValue, newValue) -> {
            filteredList.setPredicate(suburb -> {
                if (newValue == null || newValue.isEmpty()) {
                    return true;
                }

                String lowerCaseFilter = newValue.toLowerCase();

                if (suburb.getSuburb().toLowerCase().contains(lowerCaseFilter)) {
                    return true; // Matches suburb
                } else if (suburb.getBranchCode().toLowerCase().contains(lowerCaseFilter)) {
                    return true; // Matches branch code
                } else if (suburb.getRegion().toLowerCase().contains(lowerCaseFilter)) {
                    return true; // Matches region
                }
                return false; // Does not match
            });
        });
    }

    private HBox createActionButtons() {
       Suburb selectedSuburb = suburbTable.getSelectionModel().getSelectedItem();

       ds = new DetailScreen(selectedSuburb, primaryStage);

        Button addButton = new Button("Add");
        addButton.setOnAction(e -> showAddSuburbDialog());

        Button editButton = new Button("Edit");
        editButton.setOnAction(e -> showEditSuburbDialog());

        Button deleteButton = new Button("Delete");
        deleteButton.setOnAction(e -> deleteSuburb());

        Button saveButton = new Button("Save");
        saveButton.setOnAction(e -> saveToCSV("W:\\Housecalls\\Athena\\resources\\suburbs.csv"));

        Button emailButton = new Button("Email");
        emailButton.setOnAction(e -> ds.autoEmail());

        Button viewButton = new Button("View");
        viewButton.setOnAction(e -> ds.showViewScreen());

        Button openTextInputButton = new Button("Notes");
        openTextInputButton.setOnAction(e -> {
        TextInputWindow textInputWindow = new TextInputWindow();
        textInputWindow.display();
        });



        HBox buttons = new HBox(10);
        buttons.getChildren().addAll(addButton, editButton, deleteButton, saveButton, emailButton, viewButton, openTextInputButton);
        return buttons;
    }

    private VBox createDetailVBox() {
        VBox suburbDetailsBox = new VBox(10);
        suburbDetailsBox.setPrefWidth(200);
        suburbDetailsBox.setPadding(new Insets(10));
        GridPane suburbDetailsLabels = new GridPane();

        suburbDetailsLabels.setVgap(10); // Vertical gap between rows
        suburbDetailsLabels.setHgap(10); // Horizontal gap between columns

        // Set row constraints for specific row heights
        for (int i = 0; i < 3; i++) {
            RowConstraints rowConstraints = new RowConstraints();
            rowConstraints.setMinHeight(30);
            suburbDetailsLabels.getRowConstraints().add(rowConstraints);
        }

        for (int i = 0; i < 2; i++) {
            ColumnConstraints colConstraints = new ColumnConstraints();
            colConstraints.setMinWidth(200);
            suburbDetailsLabels.getColumnConstraints().add(colConstraints);
        }

        suburbDetailsLabels.add(suburbLabel, 0, 0);
        suburbDetailsLabels.add(branchCodeLabel, 1, 0);
        suburbDetailsLabels.add(speedDialLabel, 0, 1);
        suburbDetailsLabels.add(regionLabel, 1, 1);
        suburbDetailsLabels.add(phone1Label, 0, 2);
        suburbDetailsLabels.add(emailLabel, 0, 3);

        suburbDetailsBox.getChildren().addAll(suburbDetailsLabels);
        return suburbDetailsBox;
    }

    private void setupStageEventFilters() {
        primaryStage.addEventFilter(KeyEvent.KEY_PRESSED, event -> {
            switch (event.getCode()) {
                case F11:
                    searchField.requestFocus();
                    break;
                case DELETE:
                    searchField.clear();
                    break;
                case F8:
                    showAddSuburbDialog();
                    break;
                case F7:
                    saveToCSV("W:\\Housecalls\\Athena\\resources\\suburbs.csv");
                    break;

                case F6:
                if(suburbTable.isFocused()){
                    initiateSuburbdetails();
                    ds.autoEmail();
                }
                    break;
                
                case F10:
                    TextInputWindow textInputWindow = new TextInputWindow();
                    textInputWindow.display();


                case ENTER:
                    initiateSuburbdetails();
                    if(suburbTable.isFocused()){
                        if(suburbTable.getSelectionModel().getSelectedIndex() == 0){
                            initiateSuburbdetails();
                            ds.showViewScreen();
                        }
                    }
                case UP:
                    if (suburbTable.isFocused()) {
                        // If UP key is pressed in the table, go to the search field if first row is selected
                        if (suburbTable.getSelectionModel().getSelectedIndex() == 0) {
                            searchField.requestFocus();
                        }
                    } else if (ds != null && !searchField.isFocused()) {
                        // If focused in the details section, go back to the table
                        suburbTable.requestFocus();
                    }
                    break;
                case DOWN:
                    if (searchField.isFocused()) {
                        // Move from search field to table
                        suburbTable.requestFocus();
                        suburbTable.getSelectionModel().selectFirst();
                    } else if (suburbTable.isFocused()) {
                        
                    }
                    break;
                case RIGHT:
                    if (suburbTable.isFocused()) {
                        // Navigate from table to the details section on the Right
                        if (ds != null) {
                            initiateSuburbdetails();
                            ds.showViewScreen(); // Optional: show detailed view when pressing Right
                        }
                    }
                    break;
                case LEFT:
                    if (!suburbTable.isFocused() && ds != null) {
                        // Navigate from details section back to the table
                        suburbTable.requestFocus();
                    }
                    break;

                case ESCAPE:
                    primaryStage.close();

                    break;
                default:
                    handleOtherKeyPresses(event);
                    break;
            }
        });
    }

   
    



   private void displaySuburbDetails(Suburb suburb) {
        suburbLabel.setText("Suburb: " + suburb.getSuburb());
        branchCodeLabel.setText("Branch Code: " + suburb.getBranchCode());
        speedDialLabel.setText("Speed Dial: " + suburb.getSpeedDial());
        regionLabel.setText("Region: " + suburb.getRegion());
        phone1Label.setText("Phone 1: " + suburb.getPhone1());
        emailLabel.setText("Email: " + suburb.getEmail());
    }


    private void handleOtherKeyPresses(KeyEvent event) {
        if (!searchField.isFocused() && event.getText().length() > 0 && Character.isLetter(event.getText().charAt(0))) {
            String text = event.getText();
           if (!text.isEmpty() && Character.isLetter(text.charAt(0))) {
                    searchField.requestFocus(); // Return focus to the search field
                }   // Return focus to the search field
        }
    }

    private void initiateSuburbdetails(){
        Suburb selectedsuburb = suburbTable.getSelectionModel().getSelectedItem();
            ds = new DetailScreen(selectedsuburb, primaryStage);
    }



    private String getSuburbDetails(Suburb suburb) {
        return String.format(
                "Suburb: %s\nBranch Code: %s\nSpeed Dial: %s\nRegion: %s\nPhone1: %s\nPhone2: %s\nFax: %s\nEmail: %s\nManager: %s\nManager Phone: %s\nSupervisor: %s\nSupervisor Phone: %s\nDays Home Visit: %s\nHours Open: %s\nSaturday Hours Open: %s\n Dom 1: %s\n Dom 2: %s\n Dom 3: %s\n Dom 4: %s",
                suburb.getSuburb(),
                suburb.getBranchCode(),
                suburb.getSpeedDial(),
                suburb.getRegion(),
                suburb.getPhone1(),
                suburb.getPhone2(),
                suburb.getFax(),
                suburb.getEmail(),
                suburb.getManager(),
                suburb.getManagerPhone(),
                suburb.getSupervisor(),
                suburb.getSupervisorPhone(),
                suburb.getDaysHomeVisit(),
                suburb.getHoursOpen(),
                suburb.getSaturdayHoursOpen(),
                suburb.getdom1(),
                suburb.getdom2(),
                suburb.getdom3(),
                suburb.getdom4()
        );
    }


    private void showAddSuburbDialog() {
        SuburbDialog suburbDialog = new SuburbDialog(suburbList, null);  // Pass null for new suburb
        Optional<Suburb> result = suburbDialog.showAndWait();

        result.ifPresent(suburb -> suburbList.add(suburb));  // Add new suburb if entered
    }

    public void showEditSuburbDialog() {
        Suburb selectedSuburb = suburbTable.getSelectionModel().getSelectedItem();
        if (selectedSuburb != null) {
            SuburbDialog suburbDialog = new SuburbDialog(suburbList, selectedSuburb);  // Pass the selected suburb for editing
            Optional<Suburb> result = suburbDialog.showAndWait();

            result.ifPresent(editedSuburb -> {
                // Update the selected suburb in the table
                int index = suburbList.indexOf(selectedSuburb);
                suburbList.set(index, editedSuburb);
            });
        }
    }

    private void deleteSuburb() {
       Suburb selected = suburbTable.getSelectionModel().getSelectedItem();

    // Check if a suburb is selected
    if (selected != null) {
        // Create a confirmation dialog
        Alert confirmationAlert = new Alert(AlertType.CONFIRMATION);
        confirmationAlert.setTitle("Delete Suburb");
        confirmationAlert.setHeaderText("Are you sure you want to delete the suburb?");
        confirmationAlert.setContentText("You are about to delete: " + selected.getSuburb());

        // Show the alert and wait for user response
        confirmationAlert.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                // User confirmed deletion
                suburbList.remove(selected);
                // Optionally, refresh the TableView or perform any other action
                suburbTable.refresh();
            } else {
                // User canceled the deletion
                // You can add any additional behavior here if needed
            }
        });
    } else {
        // No suburb selected, show an info alert
        Alert infoAlert = new Alert(AlertType.INFORMATION);
        infoAlert.setTitle("No Selection");
        infoAlert.setHeaderText("No Suburb Selected");
        infoAlert.setContentText("Please select a suburb to delete.");
        infoAlert.showAndWait();
    }
}


private void loadFromCSV(String filepath) {
    File file = new File(filepath);

    // Check if the file exists at the provided path
    if (!file.exists()) {
        // If the file doesn't exist, open a FileChooser to let the user select a file
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select Suburbs CSV File");
        fileChooser.getExtensionFilters().addAll(
            new FileChooser.ExtensionFilter("CSV Files", "*.csv")
        );
        file = fileChooser.showOpenDialog(null);

        if (file == null) {
            System.out.println("No file selected, loading cancelled.");
            return; // Exit if no file is selected
        }
    }

    // Now attempt to load from the selected or provided file
    try (BufferedReader br = new BufferedReader(new FileReader(file))) {
        String line;
        suburbList.clear();  // Clear the current list before loading new data
        while ((line = br.readLine()) != null) {
            String[] data = line.split(",");
            
            // Handling missing fields by checking array length
            String suburb = data.length > 0 ? data[0] : "";
            String branchCode = data.length > 1 ? data[1] : "";
            String speedDial = data.length > 2 ? data[2] : "";
            String region = data.length > 3 ? data[3] : "";
            String phone1 = data.length > 4 ? data[4] : "";
            String phone2 = data.length > 5 ? data[5] : "";
            String fax = data.length > 6 ? data[6] : "";
            String email = data.length > 7 ? data[7] : "";
            String manager = data.length > 8 ? data[8] : "";
            String managerPhone = data.length > 9 ? data[9] : "";
            String supervisor = data.length > 10 ? data[10] : "";
            String supervisorPhone = data.length > 11 ? data[11] : "";
            String supervisor2 = data.length > 12 ? data[12] : "";
            String supervisor2Phone = data.length > 13 ? data[13] : "";
            String daysHomeVisit = data.length > 14 ? data[14] : "";
            String hoursOpen = data.length > 15 ? data[15] : "";
            String saturdayHoursOpen = data.length > 16 ? data[16] : "";
            String dom1 = data.length > 17 ? data[17] : "";
            String dom2 = data.length > 18 ? data[18] : "";
            String dom3 = data.length > 19 ? data[19] : "";
            String dom4 = data.length > 20 ? data[20] : "";

            suburbList.add(new Suburb(suburb, branchCode, speedDial, region, phone1, phone2, fax, email, manager,
                    managerPhone, supervisor, supervisorPhone, supervisor2, supervisor2Phone, daysHomeVisit,
                    hoursOpen, saturdayHoursOpen, dom1, dom2, dom3, dom4));
        }
    } catch (IOException e) {
        e.printStackTrace();
    }
}


private void saveToCSV(String filePath) {
    Alert confirmationAlert = new Alert(Alert.AlertType.CONFIRMATION, 
    "Do you want to save to the default file?\n" + filePath, ButtonType.YES, ButtonType.NO);
confirmationAlert.setTitle("Save File");

ButtonType result = confirmationAlert.showAndWait().orElse(ButtonType.NO);

// If user chooses NO, open the FileChooser
if (result == ButtonType.NO) {
FileChooser fileChooser = new FileChooser();
fileChooser.setTitle("Save Medications CSV File");
fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("CSV Files", "*.csv"));

// Set an initial directory and default file name (optional)
fileChooser.setInitialDirectory(new File("W:\\Housecalls\\Athena\\resources"));
fileChooser.setInitialFileName("medications.csv");

File selectedFile = fileChooser.showSaveDialog(null);  // Replace null with the parent window if available

if (selectedFile != null) {
    filePath = selectedFile.getAbsolutePath();  // Use the selected file path
} else {
    // If the user cancels the save dialog, return without saving
    return;
}
}

    // Now attempt to save to the selected or provided file
    try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {
        for (Suburb suburb : suburbList) {
            bw.write(String.join(",", suburb.getSuburb(), suburb.getBranchCode(), suburb.getSpeedDial(), suburb.getRegion(),
                    suburb.getPhone1(), suburb.getPhone2(), suburb.getFax(), suburb.getEmail(), suburb.getManager(),
                    suburb.getManagerPhone(), suburb.getSupervisor(), suburb.getSupervisorPhone(), suburb.getSupervisor2(),
                    suburb.getSupervisor2Phone(), suburb.getDaysHomeVisit(), suburb.getHoursOpen(), suburb.getSaturdayHoursOpen(),
                    suburb.getdom1(), suburb.getdom2(), suburb.getdom3(), suburb.getdom4()));
            bw.newLine();
        }
    } catch (IOException e) {
        e.printStackTrace();
    }
}

// A sample method to check if the user wants to save to a different location
private boolean userWantsDifferentLocation() {
    // Implement a dialog or some other condition to ask the user
    // For now, we return true for simplicity, but you can adapt it as per your GUI needs
    return true;
}

    private void openDetailScreen(Suburb suburb) {
        DetailScreen detailScreen = new DetailScreen(suburb,primaryStage);
        Stage detailStage = new Stage();
        detailScreen.showViewScreen();
    }

    private void filterSuburbs(String input) {
        observableSuburbs.clear();
        for (Suburb suburb : suburbList) {
            if (suburb.getSuburb().toLowerCase().contains(input.toLowerCase())) {
                observableSuburbs.add(suburb.getSuburb());
            }
        }
    }


    public Stage getPrimaryStage(){
        return primaryStage;
    }
}

   
    


   
    
   

   


    

   

   


    




