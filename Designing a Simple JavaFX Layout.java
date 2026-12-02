import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Program5 extends Application {

    public void start(Stage stage) {

        Label label = new Label("Enter Your Name:");

        TextField tf = new TextField();

        Button b1 = new Button("Submit");
        Button b2 = new Button("Clear");

        Label result = new Label();

        b1.setOnAction(e -> {
            result.setText("Welcome " + tf.getText());
        });

        b2.setOnAction(e -> {
            tf.clear();
            result.setText("");
        });

        VBox root = new VBox(15);

        root.getChildren().addAll(
            label, tf, b1, b2, result
        );

        Scene scene = new Scene(root, 400, 300);

        stage.setTitle("Simple Layout");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
