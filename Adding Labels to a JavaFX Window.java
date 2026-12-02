import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class Program2 extends Application {

    public void start(Stage stage) {

        Label label = new Label("Welcome to JavaFX");

        Scene scene = new Scene(label, 400, 300);

        stage.setTitle("Label Example");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
