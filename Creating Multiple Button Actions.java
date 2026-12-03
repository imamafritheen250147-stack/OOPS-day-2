import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Program6 extends Application {

    public void start(Stage stage) {

        TextField t1 = new TextField();
        TextField t2 = new TextField();

        t1.setPromptText("Enter first number");
        t2.setPromptText("Enter second number");

        Button add = new Button("Add");
        Button sub = new Button("Subtract");

        Label result = new Label();

        add.setOnAction(e -> {
            int a = Integer.parseInt(t1.getText());
            int b = Integer.parseInt(t2.getText());

            result.setText("Addition = " + (a + b));
        });

        sub.setOnAction(e -> {
            int a = Integer.parseInt(t1.getText());
            int b = Integer.parseInt(t2.getText());

            result.setText("Subtraction = " + (a - b));
        });

        VBox root = new VBox(15);

        root.getChildren().addAll(
            t1, t2, add, sub, result
        );

        Scene scene = new Scene(root, 400, 300);

        stage.setTitle("Calculator");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
