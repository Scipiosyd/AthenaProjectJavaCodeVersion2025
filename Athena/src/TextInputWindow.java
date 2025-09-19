import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Modality;
import javafx.stage.Stage;

import javax.print.*;
import java.awt.print.*;
import java.awt.*;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class TextInputWindow {

    public void display() {
        Stage window = new Stage();
        window.initModality(Modality.APPLICATION_MODAL);
        window.setTitle("Notes");
        window.setMinWidth(400);
        window.setMinHeight(300);

        TextArea textArea = new TextArea();
        textArea.setPromptText("Enter your text here...");
        textArea.setWrapText(true);

        Button printButton = new Button("Print");
        printButton.setOnAction(e -> {
            String inputText = textArea.getText();
            if (!inputText.isEmpty()) {
                printText(inputText, window);
            }
        });

        Button saveButton = new Button("Save");
        saveButton.setOnAction(e -> {
            String inputText = textArea.getText();
            if (!inputText.isEmpty()) {
                saveTextToFile(inputText);
            }
        });

        Button clearButton = new Button("Clear");
        clearButton.setOnAction(e -> textArea.clear());

        VBox layout = new VBox(10);
        layout.getChildren().addAll(textArea, printButton, saveButton, clearButton);

        Scene scene = new Scene(layout);
        window.setScene(scene);
        window.showAndWait();
    }

    private void saveTextToFile(String text) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Save Text File");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Text Files", "*.txt"));

        File file = fileChooser.showSaveDialog(null);

        if (file != null) {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
                writer.write(text);
                System.out.println("File saved successfully: " + file.getAbsolutePath());
            } catch (IOException e) {
                e.printStackTrace();
                showAlert("Save Failed", "An error occurred while saving: " + e.getMessage(), AlertType.ERROR);
            }
        }
    }

    private void showAlert(String title, String message, AlertType alertType) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void printText(String text, Stage window) {
        try {
            PrinterJob printerJob = PrinterJob.getPrinterJob();
            PageFormat pageFormat = new PageFormat();
            Paper paper = new Paper();

            // Set to A4 size (8.27 x 11.69 inches in points).
            paper.setSize(594.936, 841.536);

            // Set the printable area (margins): 1-inch left, 0.5-inch top, etc.
            paper.setImageableArea(72, 36, 450, 769);

            pageFormat.setPaper(paper);
            printerJob.setPrintable(new PrintableText(text), pageFormat);
            printerJob.setJobName("Custom Print Job");

            // Show print dialog and execute print job if confirmed
            if (printerJob.printDialog()) {
                printerJob.print();
                showAlert("Print Successful", "Your text has been successfully printed.", AlertType.INFORMATION);
            } else {
                showAlert("Print Canceled", "The print job was canceled.", AlertType.INFORMATION);
            }
        } catch (PrinterException printerException) {
            printerException.printStackTrace();
            showAlert("Print Failed", "An error occurred while printing: " + printerException.getMessage(), AlertType.ERROR);
        }
    }

    public class PrintableText implements Printable {
        private String text;

        public PrintableText(String text) {
            this.text = text;
        }

        @Override
        public int print(Graphics graphics, PageFormat pageFormat, int pageIndex) throws PrinterException {
            double margin = 10;
            double imageableHeight = pageFormat.getImageableHeight() - 2 * margin;
            double imageableWidth = pageFormat.getImageableWidth() - 2 * margin;

            if (imageableHeight <= 0 || imageableWidth <= 0) {
                throw new PrinterException("Imageable area is too small to print the content.");
            }

            graphics.setFont(new Font("Serif", Font.PLAIN, 12));
            FontMetrics metrics = graphics.getFontMetrics();
            int lineHeight = metrics.getHeight();

            // Calculate lines per page
            int linesPerPage = (int) (imageableHeight / lineHeight);
            String[] lines = text.split("\n");

            if (pageIndex * linesPerPage >= lines.length) {
                return NO_SUCH_PAGE;
            }

            // Print lines for the current page
            for (int i = 0; i < linesPerPage; i++) {
                int lineIndex = pageIndex * linesPerPage + i;
                if (lineIndex >= lines.length) break;
                graphics.drawString(lines[lineIndex], (int) pageFormat.getImageableX() + (int) margin,
                        (int) (pageFormat.getImageableY() + margin + (i * lineHeight)));
            }

            return PAGE_EXISTS;
        }
    }
}