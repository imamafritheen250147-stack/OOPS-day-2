import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class Program3 extends Application {
    public void start(Stage s) {
        Label l = new Label("Student Details");
        TextField t = new TextField();
        Button b = new Button("Submit");

        VBox v = new VBox(10, l, t, b);

        BorderPane root = new BorderPane();
        root.setCenter(v);

        s.setScene(new Scene(root, 400, 250));
        s.setTitle("JavaFX Layout");
        s.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
