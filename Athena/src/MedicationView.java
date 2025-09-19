
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public class MedicationView{

    private ListView<String> medicationListView;
    private TextField searchBar;
    private ObservableList<String> allMedications;

  
    public void showMedicationDialog() {
        Stage dialog = new Stage();
        dialog.setTitle("Medication Search");

        // Initialize the ObservableList
        allMedications = FXCollections.observableArrayList();

        // Load medications from CSV
        loadMedicationsFromCSV("W:\\Housecalls\\Athena\\resources\\medications.csv");

        // Search Bar
        searchBar = new TextField();
        searchBar.setPromptText("Search for medications...");
        searchBar.textProperty().addListener((observable, oldValue, newValue) -> filterMedications(newValue));

        // Medication List
        medicationListView = new ListView<>(allMedications);
        medicationListView.setPrefHeight(400);

        // Add Button
        Button addButton = new Button("Add Medication");
        addButton.setOnAction(e -> openAddMedicationDialog());

        // Delete Button
        Button deleteButton = new Button("Delete Selected Medication");
        deleteButton.setOnAction(e -> deleteSelectedMedication());

        // Edit Button
        Button editButton = new Button("Edit Selected Medication");
        editButton.setOnAction(e -> openEditMedicationDialog());

        // Save Button
        Button saveButton = new Button("Save Medications");
        saveButton.setOnAction(e -> saveMedicationsToCSV("medications.csv"));

        // Layout
        VBox layout = new VBox(10);
        layout.getChildren().addAll(searchBar, medicationListView, addButton, editButton, deleteButton, saveButton);
        

           dialog.addEventFilter(KeyEvent.KEY_PRESSED, event -> {
            switch (event.getCode()) {
                case F11:
                    searchBar.requestFocus();
                    break;
                case DELETE:
                    searchBar.clear();
                    break;
                case F8:
                    openAddMedicationDialog();
                    break;
                case F7:
                    saveMedicationsToCSV("W:\\Housecalls\\Athena\\resources\\medications.csv");
                    break;
            
                case UP:
                    if (medicationListView.isFocused()) {
                        // If UP key is pressed in the table, go to the search field if first row is selected
                        if (medicationListView.getSelectionModel().getSelectedIndex() == 0) {
                            searchBar.requestFocus();
                        }
                    } else if (!searchBar.isFocused()) {
                        // If focused in the details section, go back to the table
                        medicationListView.requestFocus();
                    }
                    break;
                case DOWN:
                    if (searchBar.isFocused()) {
                        // Move from search field to table
                        medicationListView.requestFocus();
                        medicationListView.getSelectionModel().selectFirst();
                    } else if (medicationListView.isFocused()) {
                        // Move down inside the table if more rows exist
                        medicationListView.getSelectionModel().selectNext();
                    }
                    break;
          
            

                case ESCAPE:
                    dialog.close();

                    break;
                default:
                    handleOtherKeyPresses(event);
                    break;
            }
        });




        // Scene
        Scene scene = new Scene(layout, 300, 450);
        dialog.setScene(scene);
        dialog.show();
    }

    private void loadMedicationsFromCSV(String filePath) {
    try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
        String line;
        while ((line = br.readLine()) != null) {
            allMedications.add(line.trim());
        }
    } catch (IOException e) {
        e.printStackTrace();
        Alert alert = new Alert(Alert.AlertType.ERROR, "Could not load medications from the default file. Please choose a file.");
        alert.showAndWait();

        // If the default file load fails, open a FileChooser dialog
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select Medication CSV File");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("CSV Files", "*.csv"));
        
        // Optional: Start file chooser from a default directory (optional)
        fileChooser.setInitialDirectory(new File("W:\\Housecalls\\Athena\\resources"));

        // Show the file chooser dialog
        File selectedFile = fileChooser.showOpenDialog(null);  // Replace null with the parent window if available

        if (selectedFile != null) {
            try (BufferedReader br = new BufferedReader(new FileReader(selectedFile))) {
                String line;
                while ((line = br.readLine()) != null) {
                    allMedications.add(line.trim());
                }
            } catch (IOException ioException) {
                ioException.printStackTrace();
                Alert errorAlert = new Alert(Alert.AlertType.ERROR, "Could not load medications from the selected file.");
                errorAlert.show();
            }
        }
    }
}

    private void handleOtherKeyPresses(KeyEvent event) {
        if (!searchBar.isFocused() && event.getText().length() > 0 && Character.isLetter(event.getText().charAt(0))) {
            String text = event.getText();
           if (!text.isEmpty() && Character.isLetter(text.charAt(0))) {
                    searchBar.requestFocus(); // Return focus to the search field
                }   // Return focus to the search field
        }
    }

    private void filterMedications(String searchText) {
        ObservableList<String> filteredList = FXCollections.observableArrayList();
        
        for (String medication : allMedications) {
            if (medication.toLowerCase().contains(searchText.toLowerCase())) {
                filteredList.add(medication);
            }
        }
        
        medicationListView.setItems(filteredList);
    }

    private void openAddMedicationDialog() {
        Stage dialog = new Stage();
        dialog.initModality(Modality.APPLICATION_MODAL);
        dialog.setTitle("Add Medication");

        dialog.addEventFilter(KeyEvent.KEY_PRESSED, event ->{
            if(event.getCode() == KeyCode.ESCAPE){
                dialog.close();
            }
        });

        // Input Field
        TextField medicationInput = new TextField();
        medicationInput.setPromptText("Enter medication name");

        // Add Button
        Button addMedicationButton = new Button("Add");
        addMedicationButton.setOnAction(e -> {
            String newMedication = medicationInput.getText().trim();
            if (!newMedication.isEmpty() && !allMedications.contains(newMedication)) {
                allMedications.add(newMedication);
                medicationInput.clear();
                dialog.close();
            } else {
                Alert alert = new Alert(Alert.AlertType.WARNING, "Medication cannot be empty or already exists.");
                alert.show();
            }
        });

        // Layout for dialog
        VBox dialogLayout = new VBox(10);
        dialogLayout.getChildren().addAll(medicationInput, addMedicationButton);
        Scene dialogScene = new Scene(dialogLayout, 250, 150);
        dialog.setScene(dialogScene);
        dialog.showAndWait();
    }

    private void openEditMedicationDialog() {
        String selectedMedication = medicationListView.getSelectionModel().getSelectedItem();
        if (selectedMedication == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING, "No medication selected.");
            alert.show();
            return;
        }

        Stage dialog = new Stage();
        dialog.initModality(Modality.APPLICATION_MODAL);
        dialog.setTitle("Edit Medication");

        // Input Field
        TextField medicationInput = new TextField(selectedMedication);
        medicationInput.setPromptText("Edit medication name");

        // Save Button
        Button saveMedicationButton = new Button("Save");
        saveMedicationButton.setOnAction(e -> {
            String updatedMedication = medicationInput.getText().trim();
            if (!updatedMedication.isEmpty() && !allMedications.contains(updatedMedication)) {
                allMedications.set(allMedications.indexOf(selectedMedication), updatedMedication);
                dialog.close();
            } else {
                Alert alert = new Alert(Alert.AlertType.WARNING, "Medication cannot be empty or already exists.");
                alert.show();
            }
        });

        // Layout for dialog
        VBox dialogLayout = new VBox(10);
        dialogLayout.getChildren().addAll(medicationInput, saveMedicationButton);
        Scene dialogScene = new Scene(dialogLayout, 250, 150);
        dialog.setScene(dialogScene);
        dialog.showAndWait();
    }

    private void deleteSelectedMedication() {
        String selectedMedication = medicationListView.getSelectionModel().getSelectedItem();
        if (selectedMedication != null) {
            allMedications.remove(selectedMedication);
        } else {
            Alert alert = new Alert(Alert.AlertType.WARNING, "No medication selected.");
            alert.show();
        }
    }

    private void saveMedicationsToCSV(String filePath) {
        // Ask the user if they want to save to the default file or choose a file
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
    
        // Proceed with saving to the chosen or default file path
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {
            for (String medication : allMedications) {
                bw.write(medication);
                bw.newLine();
            }
            Alert alert = new Alert(Alert.AlertType.INFORMATION, "Medications saved successfully to:\n" + filePath);
            alert.show();
        } catch (IOException e) {
            e.printStackTrace();
            Alert alert = new Alert(Alert.AlertType.ERROR, "Could not save medications to file.");
            alert.show();
        }
    }

}