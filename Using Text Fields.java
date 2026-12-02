import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Program4 extends Application {

    public void start(Stage stage) {

        TextField tf = new TextField();
        tf.setPromptText("Enter your name");

        Button button = new Button("Submit");

        Label label = new Label();

        button.setOnAction(e -> {
            String name = tf.getText();
            label.setText("Welcome " + name);
        });

        VBox root = new VBox(15);
        root.getChildren().addAll(tf, button, label);

        Scene scene = new Scene(root, 400, 300);

        stage.setTitle("Text Field Example");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
