import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class LoadingScreen {
    private Stage loadingStage;

    public void show(Stage primaryStage) {
        loadingStage = new Stage();

        Image loadingImage = new Image(getClass().getResourceAsStream("/Athenapic.png"));  // Use the appropriate image path here
        ImageView imageView = new ImageView(loadingImage);


        VBox vbox = new VBox(10);
        Label loadingLabel = new Label("Loading");
        Label signatureLabel = new Label("By Christopher Dabrowski");
        signatureLabel.setStyle("-fx-font-style: italic; -fx-font-size: 14px; -fx-text-fill: #FFFF00;");
        Label softwarecompname = new Label("DHM Olympus Software");
        softwarecompname.setStyle("-fx-font-style: italic; -fx-font-size: 14px; -fx-text-fill: #FFFF00;");
        vbox.getChildren().addAll(imageView, loadingLabel, signatureLabel, softwarecompname);

         StackPane stackPane = new StackPane();
        stackPane.getChildren().addAll(imageView, loadingLabel, signatureLabel, softwarecompname);

        loadingLabel.setStyle("-fx-font-size: 20px; -fx-text-fill: yellow;");
      

         // Adjust the position of the label (for example, to the bottom-center)
        StackPane.setAlignment(loadingLabel, Pos.BOTTOM_LEFT); // Move label to the bottom-center
        StackPane.setAlignment(signatureLabel, Pos.BOTTOM_RIGHT);
        StackPane.setAlignment(softwarecompname, Pos.TOP_LEFT);

         Timeline timeline = new Timeline(
            new KeyFrame(Duration.ZERO, e -> loadingLabel.setText("Loading")),
            new KeyFrame(Duration.seconds(0.5), e -> loadingLabel.setText("Loading.")),
            new KeyFrame(Duration.seconds(1), e -> loadingLabel.setText("Loading..")),
            new KeyFrame(Duration.seconds(1.5), e -> loadingLabel.setText("Loading..."))
        );
        timeline.setCycleCount(Timeline.INDEFINITE);  // Loop indefinitely
        timeline.play();  // Start the animation

        Scene loadingScene = new Scene(stackPane, 955, 233);
        loadingStage.setScene(loadingScene);
        loadingStage.setTitle("Loading Athena.jar");

        // Show the loading screen
        loadingStage.show();

        // Simulate loading time using a Thread
        new Thread(() -> {
            try {
                Thread.sleep(2000); // Simulate a 3-second loading time
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            // After loading is complete, show the main screen
            Platform.runLater(() -> {
                loadingStage.close(); // Close the loading screen
                new MainMenu().showMainMenu(primaryStage); // Show the main app screen
            });
        }).start();
    }
}