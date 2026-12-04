import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Program2 extends Application {
    public void start(Stage s) {
        Label l = new Label("Enter Name:");
        TextField t = new TextField("John");
        Button b = new Button("Submit");

        b.setOnAction(e ->
            l.setText("Welcome " + t.getText())
        );

        VBox root = new VBox(10, l, t, b);
        s.setScene(new Scene(root, 300, 200));
        s.setTitle("GUI Components");
        s.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
