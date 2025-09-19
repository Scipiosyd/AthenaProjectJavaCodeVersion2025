import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class OnCallRoster {
    private TableView<RegionData> tableView;
    private ObservableList<RegionData> data;
    private Button loadButton, saveButton, editButton, editCellButton;

   
        public void showOnCallRoster() {
            Stage rosterStage = new Stage();
            rosterStage.setTitle("On Call Roster");
        
            // Initialize the data
            data = FXCollections.observableArrayList();
        
            // Create the TableView
            tableView = new TableView<>();
            createTable();
        
            // Set fixed cell size for row height
            tableView.setFixedCellSize(40); // Adjust height as needed
            tableView.prefHeightProperty().bind(tableView.fixedCellSizeProperty().multiply(data.size() + 1)); // +1 for the header
        
            // Load, Save, and Edit Buttons
            loadButton = new Button("Load Data");
            loadButton.setOnAction(e -> loadData());
        
            saveButton = new Button("Save Data");
            saveButton.setOnAction(e -> saveData());
        
            editButton = new Button("Edit Selected Row");
            editButton.setOnAction(e -> editSelectedRow());
            
            editCellButton = new Button("Edit Selected Cell");
            editCellButton.setOnAction(e -> editSelectedCell());
        
            // Layout
            VBox buttonLayout = new VBox(10, loadButton, saveButton, editButton, editCellButton);
            buttonLayout.setPadding(new Insets(10));
        
            BorderPane root = new BorderPane();
            root.setCenter(tableView);
            root.setRight(buttonLayout);


             tableView.setOnMouseClicked(event -> {
            if (event.getClickCount() == 2) {
                editSelectedCell();
            }
        });

            tableView.setOnKeyPressed(event -> {
                if (event.getCode() == KeyCode.ESCAPE) {
                    rosterStage.close();
                }
            });
        
            // Create the scene
            Scene scene = new Scene(root, 1000, 800);
            scene.getStylesheets().add(getClass().getResource("styles.css").toExternalForm()); // Load CSS
            scene.setOnKeyPressed(event -> {
                
                if(event.getCode() == KeyCode.ESCAPE){
                  
                    rosterStage.close();
                }
            });
            rosterStage.setScene(scene);
            rosterStage.show();
        }
    
        private void createTable() {
            // Create columns for the table
            TableColumn<RegionData, String> regionColumn = new TableColumn<>("Region");
            regionColumn.setCellValueFactory(cellData -> cellData.getValue().regionProperty());
            regionColumn.setMinWidth(100);
            regionColumn.setStyle("-fx-background-color: yellow;");
    
            // Create day columns for Monday to Sunday
            for (int i = 0; i < 7; i++) {
                String dayName = new String[]{"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"}[i];
                TableColumn<RegionData, String> dayColumn = new TableColumn<>(dayName);
                final int index = i; // Need to make index effectively final for lambda
                dayColumn.setCellValueFactory(cellData -> cellData.getValue().dayDataProperty(index)); // Use index here
                dayColumn.setMinWidth(100);
                dayColumn.setStyle("-fx-background-color: white;");
                tableView.getColumns().add(dayColumn);
            }
    
            // Add the region column first
            tableView.getColumns().add(0, regionColumn);
    
            // Add initial placeholder data
            for (int i = 1; i <= 19; i++) {
                data.add(new RegionData("Region " + i, "Info", "Info", "Info", "Info", "Info", "Info", "Info"));
            }
    
            tableView.setItems(data);
        }
    


    // private void createTable() {
    //     // Create columns for the table
    //     TableColumn<RegionData, String> regionColumn = new TableColumn<>("Region");
    //     regionColumn.setCellValueFactory(cellData -> cellData.getValue().regionProperty());
    //     regionColumn.setMinWidth(100);
    //     regionColumn.setStyle("-fx-background-color: yellow;");
    
    //     // Create day columns for Monday to Sunday
    //     for (int i = 0; i < 7; i++) {
    //         String dayName = new String[]{"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"}[i];
    //         TableColumn<RegionData, String> dayColumn = new TableColumn<>(dayName);
    //         final int index = i; // Need to make index effectively final for lambda
    //         dayColumn.setCellValueFactory(cellData -> cellData.getValue().dayDataProperty(index)); // Use index here
    //         dayColumn.setMinWidth(100);
    //         dayColumn.setStyle("-fx-background-color: white;");
    //         tableView.getColumns().add(dayColumn);
    //     }
    
    //     // Add the region column first
    //     tableView.getColumns().add(0, regionColumn);
    
    //     // Add initial placeholder data
    //     for (int i = 1; i <= 19; i++) {
    //         data.add(new RegionData("Region " + i, "Info", "Info", "Info", "Info", "Info", "Info", "Info"));
    //     }
    
    //     tableView.setItems(data);
    // }

    private void loadData() {

        String filePath = "W:\\Housecalls\\Athena\\resources\\Roster.csv"; // Use double backslashes for Windows paths
        File file = new File(filePath);

        //METHOD TO SELECT WHERE TO LOAD FROM
        
        //FileChooser fileChooser = new FileChooser();  


    //     fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("CSV Files", "*.csv"));
    //     File file = fileChooser.showOpenDialog(null);
    
    //     if (file != null) {
    //         try (BufferedReader br = new BufferedReader(new FileReader(file))) {
    //             data.clear();
    //             String line;
    //             while ((line = br.readLine()) != null) {
    //                 System.out.println("Loaded line: " + line); // Log the loaded line
    //                 String[] parts = line.split(",");
    //                 if (parts.length >= 8) {
    //                     data.add(new RegionData(parts[0], parts[1], parts[2], parts[3], parts[4], parts[5], parts[6], parts[7]));
    //                     System.out.println("Number of regions loaded: " + data.size());
    //                 } else {
    //                     System.out.println("Skipping line due to insufficient data: " + line);
    //                 }
    //             }
    //             tableView.setItems(data); // Set the items for the TableView
    //         } catch (IOException e) {
    //             e.printStackTrace();
    //         }
    //     }
    // }

        //LOAD FROM SPECIFIC LOCATION
    if (file.exists()) { // Check if the file exists
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            data.clear();
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println("Loaded line: " + line); // Log the loaded line
                String[] parts = line.split(",");
                if (parts.length >= 8) {
                    data.add(new RegionData(parts[0], parts[1], parts[2], parts[3], parts[4], parts[5], parts[6], parts[7]));
                } else {
                    System.out.println("Skipping line due to insufficient data: " + line);
                }
            }
            tableView.setItems(data); // Set the items for the TableView
            System.out.println("Number of regions loaded: " + data.size()); // Log the number of regions loaded
        } catch (IOException e) {
            e.printStackTrace();
        }
    } else {
        System.out.println("File does not exist: " + filePath);
        Alert alert = new Alert(Alert.AlertType.ERROR, "File not found: " + filePath);
        alert.show();
    }
}

        
    private void saveData() {
        
           // Specify the path directly
    String filePath = "W:\\Housecalls\\Athena\\resources\\Roster.csv"; // Use double backslashes for Windows paths
    File file = new File(filePath);

    try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
        for (RegionData regionData : data) {
            bw.write(regionData.toCSV());
            bw.newLine();
        }
        System.out.println("Data saved successfully to: " + filePath);
        Alert alert = new Alert(Alert.AlertType.INFORMATION, "Data saved successfully.");
        alert.show();
    } catch (IOException e) {
        e.printStackTrace();
        Alert alert = new Alert(Alert.AlertType.ERROR, "Could not save data.");
        alert.show();
    }
}
        
        
        //TO CHOOSE WHERE TO SAVE TO
   /*     FileChooser fileChooser = new FileChooser();
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("CSV Files", "*.csv"));
        File file = fileChooser.showSaveDialog(null);

        if (file != null) {
            try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
                for (RegionData regionData : data) {
                    bw.write(regionData.toCSV());
                    bw.newLine();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }  */


    private void editSelectedRow() {
        RegionData selectedRegion = tableView.getSelectionModel().getSelectedItem();
        if (selectedRegion != null) {
            // Here you can create a dialog to edit the selected row
            TextInputDialog dialog = new TextInputDialog(selectedRegion.getRegion());
            dialog.setTitle("Edit Region");
            dialog.setHeaderText("Edit the region name");
            dialog.setContentText("Region:");

            dialog.showAndWait().ifPresent(response -> {
                selectedRegion.setRegion(response);
                tableView.refresh(); // Refresh the table
            });
        } else {
            Alert alert = new Alert(Alert.AlertType.WARNING, "No region selected.");
            alert.show();
        }
    }


   private void editSelectedCell() {
    RegionData selectedRegion = tableView.getSelectionModel().getSelectedItem();
    if (selectedRegion != null) {
        // Get selected column index
        int selectedColumnIndex = tableView.getFocusModel().getFocusedCell().getColumn();

        // Check if the selected column is valid (not the region column)
        if (selectedColumnIndex > 0) {
            // Use the selected column index to get the day data
            StringProperty selectedDayData = selectedRegion.dayDataProperty(selectedColumnIndex - 1); // Subtract 1 for the region column
            
            TextInputDialog dialog = new TextInputDialog(selectedDayData.get());
            dialog.setTitle("Edit Selected Cell");
            dialog.setHeaderText("Edit the value for " + tableView.getColumns().get(selectedColumnIndex).getText());
            dialog.setContentText("Value:");

            dialog.showAndWait().ifPresent(response -> {
                selectedDayData.set(response);
                tableView.refresh(); // Refresh the table
            });
        } else {
            Alert alert = new Alert(Alert.AlertType.WARNING, "You cannot edit the Region column.");
            alert.show();
        }
    } else {
        Alert alert = new Alert(Alert.AlertType.WARNING, "No region selected.");
        alert.show();
    }

}

}
