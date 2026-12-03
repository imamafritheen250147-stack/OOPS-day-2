import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.stage.Stage;

public class Program7 extends Application {

    public void start(Stage stage) {

        String path = new java.io.File("sample.mp3")
                          .toURI().toString();

        Media media = new Media(path);

        MediaPlayer player = new MediaPlayer(media);

        Label label = new Label("Media File Loaded");

        VBox root = new VBox(15);
        root.getChildren().add(label);

        Scene scene = new Scene(root, 400, 300);

        stage.setTitle("Media Loading");
        stage.setScene(scene);
        stage.show();

        stage.setOnCloseRequest(e -> player.dispose());
    }

    public static void main(String[] args) {
        launch(args);
    }
}
