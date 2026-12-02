import javafx.application.Application;
import javafx.stage.Stage;

public class Program1 extends Application {

    public void start(Stage stage) {

        stage.setTitle("My First JavaFX Application");

        stage.setWidth(400);
        stage.setHeight(300);

        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
