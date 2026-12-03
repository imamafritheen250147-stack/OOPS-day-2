import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.scene.media.*;
import javafx.stage.Stage;

public class Program9 extends Application {

    public void start(Stage stage) {

        String path = new java.io.File("sample.mp3")
                          .toURI().toString();

        Media media = new Media(path);
        MediaPlayer player = new MediaPlayer(media);

        Button play = new Button("Play");
        Button pause = new Button("Pause");
        Button stop = new Button("Stop");

        Label status = new Label("Ready");

        play.setOnAction(e -> {
            player.play();
            status.setText("Audio Playing");
        });

        pause.setOnAction(e -> {
            player.pause();
            status.setText("Audio Paused");
        });

        stop.setOnAction(e -> {
            player.stop();
            status.setText("Audio Stopped");
        });

        VBox root = new VBox(15);

        root.getChildren().addAll(
            play, pause, stop, status
        );

        Scene scene = new Scene(root, 400, 300);

        stage.setTitle("Media Controls");
        stage.setScene(scene);
        stage.show();

        stage.setOnCloseRequest(e -> player.dispose());
    }

    public static void main(String[] args) {
        launch(args);
    }
}
