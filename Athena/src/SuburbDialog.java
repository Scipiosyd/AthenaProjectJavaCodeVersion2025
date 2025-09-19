import javafx.collections.ObservableList;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import javafx.util.Callback;

import java.util.Optional;

public class SuburbDialog extends Dialog<Suburb> {

    private TextField suburbField;
    private TextField branchCodeField;
    private TextField regionField;
    private TextField speedDialField;
    private TextField phone1Field;
    private TextField phone2Field;
    private TextField faxField;
    private TextField emailField;
    private TextField managerField;
    private TextField managerPhoneField;
    private TextField supervisorField;
    private TextField supervisorPhoneField;
    private TextField supervisor2Field;
    private TextField supervisor2PhoneField;
    private TextField daysHomeVisitField;
    private TextField hoursOpenField;
    private TextField saturdayHoursOpenField;
    private TextField dom1OpenField;
    private TextField dom2OpenField;
    private TextField dom3OpenField;
    private TextField dom4OpenField;



    private ObservableList<Suburb> suburbList;

    public SuburbDialog(ObservableList<Suburb> suburbList, Suburb existingSuburb) {
        this.suburbList = suburbList;
        setTitle(existingSuburb == null ? "Add Suburb" : "Edit Suburb");

        GridPane grid = new GridPane();

        suburbField = new TextField();
        branchCodeField = new TextField();
        regionField = new TextField();
        speedDialField = new TextField();
        phone1Field = new TextField();
        phone2Field = new TextField();
        faxField = new TextField();
        emailField = new TextField();
        managerField = new TextField();
        managerPhoneField = new TextField();
        supervisorField = new TextField();
        supervisorPhoneField = new TextField();
        supervisor2Field = new TextField();
        supervisor2PhoneField = new TextField();
        daysHomeVisitField = new TextField();
        hoursOpenField = new TextField();
        saturdayHoursOpenField = new TextField();
        dom1OpenField = new TextField();
        dom2OpenField = new TextField();
        dom3OpenField = new TextField();
        dom4OpenField = new TextField();


        // Layout
        grid.add(new Label("Suburb: "), 0, 0);
        grid.add(suburbField, 1, 0);

        grid.add(new Label("Branch Code: "), 0, 1);
        grid.add(branchCodeField, 1, 1);

        // Autofill based on branch code input
        branchCodeField.setOnKeyReleased(e -> autoFillDetails());

        grid.add(new Label("Region: "), 0, 2);
        grid.add(regionField, 1, 2);

        grid.add(new Label("Speed Dial: "), 0, 3);
        grid.add(speedDialField, 1, 3);

        grid.add(new Label("Phone 1: "), 0, 4);
        grid.add(phone1Field, 1, 4);

        grid.add(new Label("Phone 2: "), 0, 5);
        grid.add(phone2Field, 1, 5);

        grid.add(new Label("Fax: "), 0, 6);
        grid.add(faxField, 1, 6);

        grid.add(new Label("Email: "), 0, 7);
        grid.add(emailField, 1, 7);

        grid.add(new Label("Manager: "), 0, 8);
        grid.add(managerField, 1, 8);

        grid.add(new Label("Manager Phone: "), 0, 9);
        grid.add(managerPhoneField, 1, 9);

        grid.add(new Label("Supervisor: "), 0, 10);
        grid.add(supervisorField, 1, 10);

        grid.add(new Label("Supervisor Phone: "), 0, 11);
        grid.add(supervisorPhoneField, 1, 11);

        grid.add(new Label("Supervisor 2: "), 0, 12);
        grid.add(supervisor2Field, 1, 12);

        grid.add(new Label("Supervisor 2 Phone: "), 0, 13);
        grid.add(supervisor2PhoneField, 1, 13);

        grid.add(new Label("Days Home Visit: "), 0, 14);
        grid.add(daysHomeVisitField, 1, 14);

        grid.add(new Label("Hours Open: "), 0, 15);
        grid.add(hoursOpenField, 1, 15);

        grid.add(new Label("Saturday Hours Open: "), 0, 16);
        grid.add(saturdayHoursOpenField, 1, 16);

        grid.add(new Label("DOM 1 MOB: "), 0, 17);
        grid.add(dom1OpenField, 1, 17);

        grid.add(new Label("DOM 2 MOB "), 0, 18);
        grid.add(dom2OpenField, 1, 18);

        grid.add(new Label("DOM 3 MOB: "), 0, 19);
        grid.add(dom3OpenField, 1, 19);

        grid.add(new Label("DOM 4 MOB "), 0, 20);
        grid.add(dom4OpenField, 1, 20);
        

        getDialogPane().setContent(grid);

        // Save button
        ButtonType saveButtonType = new ButtonType("Save", ButtonBar.ButtonData.OK_DONE);
        getDialogPane().getButtonTypes().addAll(saveButtonType, ButtonType.CANCEL);

        if (existingSuburb != null) {
            fillFieldsWithExistingData(existingSuburb);
        }

        setResultConverter(new Callback<ButtonType, Suburb>() {
            @Override
            public Suburb call(ButtonType buttonType) {
                if (buttonType == saveButtonType) {
                    if (isDuplicateSuburb(suburbField.getText())) {
                        showDuplicateWarning();
                        return null; // Prevents the dialog from closing
                    }
                    return new Suburb(suburbField.getText(), branchCodeField.getText(), regionField.getText(),
                            speedDialField.getText(), phone1Field.getText(), phone2Field.getText(), faxField.getText(),
                            emailField.getText(), managerField.getText(), managerPhoneField.getText(), supervisorField.getText(),
                            supervisorPhoneField.getText(), supervisor2Field.getText(), supervisor2PhoneField.getText(),
                            daysHomeVisitField.getText(), hoursOpenField.getText(), saturdayHoursOpenField.getText(), dom1OpenField.getText(), dom2OpenField.getText(), dom3OpenField.getText(), dom4OpenField.getText());
                }
                return null;
            }
        });
    }


     // Check if the suburb name already exists in the suburbList
     private boolean isDuplicateSuburb(String suburbName) {
        for (Suburb suburb : suburbList) {
            if (suburb.getSuburb().equalsIgnoreCase(suburbName)) {
                return true;
            }
        }
        return false;
    }

    // Display a warning alert if the suburb name is a duplicate
    private void showDuplicateWarning() {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Duplicate Suburb Name");
        alert.setHeaderText("Duplicate Suburb Found");
        alert.setContentText("The suburb name you entered already exists");
        alert.showAndWait();
    }


    // Auto-fill details based on branch code if it exists
    private void autoFillDetails() {
        String branchCode = branchCodeField.getText();
        for (Suburb suburb : suburbList) {
            if (suburb.getBranchCode().equals(branchCode)) {
                
                regionField.setText(suburb.getRegion());
                speedDialField.setText(suburb.getSpeedDial());
                phone1Field.setText(suburb.getPhone1());
                phone2Field.setText(suburb.getPhone2());
                faxField.setText(suburb.getFax());
                emailField.setText(suburb.getEmail());
                managerField.setText(suburb.getManager());
                managerPhoneField.setText(suburb.getManagerPhone());
                supervisorField.setText(suburb.getSupervisor());
                supervisorPhoneField.setText(suburb.getSupervisorPhone());
                supervisor2Field.setText(suburb.getSupervisor2());
                supervisor2PhoneField.setText(suburb.getSupervisor2Phone());
                hoursOpenField.setText(suburb.getHoursOpen());
                saturdayHoursOpenField.setText(suburb.getSaturdayHoursOpen());
                dom1OpenField.setText(suburb.getdom1());
                dom2OpenField.setText(suburb.getdom2());
                dom3OpenField.setText(suburb.getdom3());
                dom4OpenField.setText(suburb.getdom4());
                break;
            }
        }
    }

    // Fill fields with existing suburb data for editing
    private void fillFieldsWithExistingData(Suburb existingSuburb) {
        suburbField.setText(existingSuburb.getSuburb());
        branchCodeField.setText(existingSuburb.getBranchCode());
        regionField.setText(existingSuburb.getRegion());
        speedDialField.setText(existingSuburb.getSpeedDial());
        phone1Field.setText(existingSuburb.getPhone1());
        phone2Field.setText(existingSuburb.getPhone2());
        faxField.setText(existingSuburb.getFax());
        emailField.setText(existingSuburb.getEmail());
        managerField.setText(existingSuburb.getManager());
        managerPhoneField.setText(existingSuburb.getManagerPhone());
        supervisorField.setText(existingSuburb.getSupervisor());
        supervisorPhoneField.setText(existingSuburb.getSupervisorPhone());
        supervisor2Field.setText(existingSuburb.getSupervisor2());
        supervisor2PhoneField.setText(existingSuburb.getSupervisor2Phone());
        hoursOpenField.setText(existingSuburb.getHoursOpen());
        saturdayHoursOpenField.setText(existingSuburb.getSaturdayHoursOpen());
        dom1OpenField.setText(existingSuburb.getdom1());
        dom2OpenField.setText(existingSuburb.getdom2());
        dom3OpenField.setText(existingSuburb.getdom3());
        dom4OpenField.setText(existingSuburb.getdom4());
    }
}
