import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class Program1 extends Application {
    public void start(Stage s) {
        Label l = new Label("Real-Time Data Visualization");
        Scene sc = new Scene(l, 400, 300);

        s.setTitle("Real-Time Data Visualization");
        s.setScene(sc);
        s.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
