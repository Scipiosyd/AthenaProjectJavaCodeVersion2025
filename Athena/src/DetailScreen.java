import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.awt.AWTException;
import java.awt.Desktop;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;

import javax.swing.JOptionPane;

public class DetailScreen {
    private Suburb suburb;
    private SuburbApp2 suburbview;
    private Stage ownerStage;



    public DetailScreen(Suburb suburb, Stage ownerStage) {
        this.suburb = suburb;
        this.ownerStage = ownerStage;
    }

    public void showViewScreen() {
        Stage stage = new Stage();

        if(ownerStage != null){
            stage.initOwner(ownerStage);
            stage.initModality(Modality.WINDOW_MODAL);
        }

        stage.setTitle("Suburb Details");

        GridPane grid = new GridPane();

        grid.add(new Label("Suburb: "), 0, 0);
        grid.add(new Label(suburb.getSuburb()), 1, 0);

        grid.add(new Label("Branch Code: "), 0, 1);
        grid.add(new Label(suburb.getBranchCode()), 1, 1);

        grid.add(new Label("Region: "), 0, 2);
        grid.add(new Label(suburb.getRegion()), 1, 2);

        grid.add(new Label("Speed Dial: "), 0, 3);
        grid.add(new Label(suburb.getSpeedDial()), 1, 3);

        grid.add(new Label("Phone 1: "), 0, 4);
        grid.add(new Label(suburb.getPhone1()), 1, 4);

        grid.add(new Label("Phone 2: "), 0, 5);
        grid.add(new Label(suburb.getPhone2()), 1, 5);

        grid.add(new Label("Fax: "), 0, 6);
        grid.add(new Label(suburb.getFax()), 1, 6);

        grid.add(new Label("Email: "), 0, 7);
        grid.add(new Label(suburb.getEmail()), 1, 7);

        grid.add(new Label("Manager: "), 0, 8);
        grid.add(new Label(suburb.getManager()), 1, 8);

        grid.add(new Label("Manager Phone: "), 0, 9);
        grid.add(new Label(suburb.getManagerPhone()), 1, 9);

        grid.add(new Label("Supervisor: "), 0, 10);
        grid.add(new Label(suburb.getSupervisor()), 1, 10);

        grid.add(new Label("Supervisor Phone: "), 0, 11);
        grid.add(new Label(suburb.getSupervisorPhone()), 1, 11);

        grid.add(new Label("Supervisor 2: "), 0, 12);
        grid.add(new Label(suburb.getSupervisor2()), 1, 12);

        grid.add(new Label("Supervisor 2 Phone: "), 0, 13);
        grid.add(new Label(suburb.getSupervisor2Phone()), 1, 13);

        grid.add(new Label("Days Home Visit: "), 0, 14);
        grid.add(new Label(suburb.getDaysHomeVisit()), 1, 14);

        grid.add(new Label("Hours Open: "), 0, 15);
        grid.add(new Label(suburb.getHoursOpen()), 1, 15);

        grid.add(new Label("Saturday Hours Open: "), 0, 16);
        grid.add(new Label(suburb.getSaturdayHoursOpen()), 1, 16);

        grid.add(new Label("DOM 1 MOB: "), 0, 17);
        grid.add(new Label(suburb.getdom1()), 1, 17);

        grid.add(new Label("DOM 2 MOB "), 0, 18);
        grid.add(new Label(suburb.getdom2()), 1, 18);

        grid.add(new Label("DOM 3 MOB: "), 0, 19);
        grid.add(new Label(suburb.getdom3()), 1, 19);

        grid.add(new Label("DOM 4 MOB "), 0, 20);
        grid.add(new Label(suburb.getdom4()), 1, 20);

          Button backButton = new Button("Back"); // Back button
            Button emailButton = new Button("Email");

           

            // Back button action
            backButton.setOnAction(event -> {
                stage.close(); // Close the dialog and return to the previous view
            });


       

            // Label for displaying feedback messages
            Label feedbackLabel = new Label();
            feedbackLabel.setStyle("-fx-text-fill: red;"); // Set text color to red for warnings



            emailButton.setOnAction(event -> autoEmail());
   


          HBox buttonBox = new HBox(2, backButton, emailButton);
            buttonBox.setAlignment(Pos.CENTER); // Center the buttons in the HBox

            // Add feedback label below the button box
            VBox dialogVBox = new VBox(2, grid, buttonBox);
            dialogVBox.setPadding(new Insets(10)); // Add padding to the VBox

            
            Scene dialogScene = new Scene(dialogVBox, 900, 500);
            
            dialogScene.setOnKeyPressed(event -> {
                KeyCode code = event.getCode();
                if (code == KeyCode.ESCAPE || code == KeyCode.F11) {
                    stage.close(); // Close the dialog when ESC or F11 is pressed
                } 

                if(!emailButton.isFocused()){
                    if(code == KeyCode.LEFT){
                        stage.close();
                    }
                    else if(code == KeyCode.ENTER){
                        stage.close();
                    }
                }
                
                else if (code == KeyCode.ENTER) {
                    // Check which button is focused and trigger the corresponding action
                    if (backButton.isFocused()) {
                        backButton.fire(); // Simulate a button click
                    } else if (emailButton.isFocused()) {
                        emailButton.fire(); // Simulate a button click
                    } 
                else if(emailButton.isFocused()){
                    emailButton.fire();
                }
            }
            else if(code == KeyCode.F6){
                autoEmail();
            }

            });

    
            
            stage.setScene(dialogScene);
            stage.showAndWait();
            if(ownerStage != null){
                ownerStage.toFront();
                ownerStage.requestFocus();
            }
        }
    


        



      
    private void typeString(String text, Robot robot) {
        for (char c : text.toCharArray()) {
            int keyCode = java.awt.event.KeyEvent.getExtendedKeyCodeForChar(c);
            
            if (keyCode != java.awt.event.KeyEvent.VK_UNDEFINED) {
                // Handle special characters
                if (c == '_') {
                    robot.keyPress(java.awt.event.KeyEvent.VK_SHIFT);
                    robot.keyPress(java.awt.event.KeyEvent.VK_MINUS); // Assuming '_' is on the same key as '='
                    robot.keyRelease(java.awt.event.KeyEvent.VK_MINUS);
                    robot.keyRelease(java.awt.event.KeyEvent.VK_SHIFT);
                } else if (c == '@') {
                    robot.keyPress(java.awt.event.KeyEvent.VK_SHIFT);
                    robot.keyPress(java.awt.event.KeyEvent.VK_2); // Assuming '@' is on the same key as '2'
                    robot.keyRelease(java.awt.event.KeyEvent.VK_2);
                    robot.keyRelease(java.awt.event.KeyEvent.VK_SHIFT);
                } else {
                    robot.keyPress(keyCode);
                    robot.keyRelease(keyCode);
                }
                // Small delay to simulate natural typing speed
                try {
                    Thread.sleep(50); // Adjust time as necessary
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            } else {
                // Handle undefined keys if necessary
                System.out.println("Undefined key for character: " + c);
            }
        }
    }


    public void autoEmail() {
    try {
        // Retrieve email and branch code from the text fields
        String recipientEmail = suburb.getEmail().trim(); 
        String branchCode = suburb.getBranchCode().trim(); 
        String suburbName = suburb.getSuburb().trim(); 

        // Ensure email and branch code are not empty
        if (recipientEmail.isEmpty() || branchCode.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Email and branch code cannot be empty!", "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Construct the mail URL for Outlook
        String mailUrl = "https://sonicmail.sonichealth.com.au/owa/HDepartment@dhm.com.au/#path=/mail/";

        // Open the default browser with the mail URL
        Desktop.getDesktop().browse(new URI(mailUrl));

        // Wait for a short period to allow the browser to open
        Thread.sleep(2000); // Adjust time as necessary

        // Simulate pressing the 'N' key to create a new email
        Robot robot2 = new Robot();
        robot2.keyPress(java.awt.event.KeyEvent.VK_N);
        robot2.keyRelease(java.awt.event.KeyEvent.VK_N);

        // Allow time for the new email window to open
        Thread.sleep(1000); // Adjust if needed

        // Set the recipient email to clipboard and paste
        StringSelection emailSelection = new StringSelection(recipientEmail);
        java.awt.datatransfer.Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
        clipboard.setContents(emailSelection, null);

        // Simulate pasting the email address
        robot2.keyPress(java.awt.event.KeyEvent.VK_CONTROL);
        robot2.keyPress(java.awt.event.KeyEvent.VK_V);
        robot2.keyRelease(java.awt.event.KeyEvent.VK_V);
        robot2.keyRelease(java.awt.event.KeyEvent.VK_CONTROL);

        Thread.sleep(100); // Wait for pasting

        // Simulate pressing Tab to move to the subject field
        robot2.keyPress(java.awt.event.KeyEvent.VK_TAB);
        robot2.keyRelease(java.awt.event.KeyEvent.VK_TAB);
        Thread.sleep(100); // Give time for focus to change

        robot2.keyPress(java.awt.event.KeyEvent.VK_TAB);
        robot2.keyRelease(java.awt.event.KeyEvent.VK_TAB);
        Thread.sleep(100);

        robot2.keyPress(java.awt.event.KeyEvent.VK_TAB);
        robot2.keyRelease(java.awt.event.KeyEvent.VK_TAB);
        Thread.sleep(100);

        // Set the subject to clipboard and paste
        StringSelection subjectSelection = new StringSelection("Home visit " + suburbName);
        clipboard.setContents(subjectSelection, null);
        robot2.keyPress(java.awt.event.KeyEvent.VK_CONTROL);
        robot2.keyPress(java.awt.event.KeyEvent.VK_V);
        robot2.keyRelease(java.awt.event.KeyEvent.VK_V);
        robot2.keyRelease(java.awt.event.KeyEvent.VK_CONTROL);

        Thread.sleep(100); // Wait for pasting

        // Simulate pressing Tab to move to the body field
        robot2.keyPress(java.awt.event.KeyEvent.VK_TAB);
        robot2.keyRelease(java.awt.event.KeyEvent.VK_TAB);
        Thread.sleep(100); // Give time for focus to change

        // Set the body text to clipboard and paste
        String bodyText = branchCode + " rooms\n\n" + "Please arrange a home visit for " + suburbName;
        StringSelection bodySelection = new StringSelection(bodyText);
        clipboard.setContents(bodySelection, null);
        robot2.keyPress(java.awt.event.KeyEvent.VK_CONTROL);
        robot2.keyPress(java.awt.event.KeyEvent.VK_V);
        robot2.keyRelease(java.awt.event.KeyEvent.VK_V);
        robot2.keyRelease(java.awt.event.KeyEvent.VK_CONTROL);

    } catch (URISyntaxException uriEx) {
        uriEx.printStackTrace();
        JOptionPane.showMessageDialog(null, "Invalid email URL.", "Error", JOptionPane.ERROR_MESSAGE);
    } catch (IOException ioEx) {
        ioEx.printStackTrace();
        JOptionPane.showMessageDialog(null, "Failed to open email client.", "Error", JOptionPane.ERROR_MESSAGE);
    } catch (InterruptedException intEx) {
        intEx.printStackTrace();
        JOptionPane.showMessageDialog(null, "Interrupted while waiting.", "Error", JOptionPane.ERROR_MESSAGE);
    } catch (AWTException awtEx) {
        awtEx.printStackTrace();
        JOptionPane.showMessageDialog(null, "Failed to create Robot for key press.", "Error", JOptionPane.ERROR_MESSAGE);
    } catch (Exception ex) {
        ex.printStackTrace(); 
        JOptionPane.showMessageDialog(null, "An unexpected error occurred.", "Error", JOptionPane.ERROR_MESSAGE);
    }
}
}


