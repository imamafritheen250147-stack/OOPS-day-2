import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Program3 extends Application {

    public void start(Stage stage) {

        Button button = new Button("Click Me");

        Label label = new Label();

        button.setOnAction(e -> {
            label.setText("Button Pressed!");
        });

        VBox root = new VBox(15);
        root.getChildren().addAll(button, label);

        Scene scene = new Scene(root, 400, 300);

        stage.setTitle("Button Example");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
