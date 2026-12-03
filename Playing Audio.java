import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.scene.media.*;
import javafx.stage.Stage;

public class Program8 extends Application {

    public void start(Stage stage) {

        String path = new java.io.File("sample.mp3")
                          .toURI().toString();

        Media media = new Media(path);
        MediaPlayer player = new MediaPlayer(media);

        Button play = new Button("Play");
        Label status = new Label();

        play.setOnAction(e -> {
            player.play();
            status.setText("Audio Started");
        });

        VBox root = new VBox(15);
        root.getChildren().addAll(play, status);

        Scene scene = new Scene(root, 400, 300);

        stage.setTitle("Audio Player");
        stage.setScene(scene);
        stage.show();

        stage.setOnCloseRequest(e -> player.dispose());
    }

    public static void main(String[] args) {
        launch(args);
    }
}
