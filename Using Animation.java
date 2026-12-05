import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.animation.*;
import javafx.util.Duration;
import javafx.stage.Stage;

public class Program7 extends Application {
    int count = 0;

    public void start(Stage s) {
        Label l = new Label("Value: 0");

        Timeline t = new Timeline(
            new KeyFrame(Duration.seconds(1), e -> {
                count++;
                l.setText("Value: " + count);
            })
        );

        t.setCycleCount(Animation.INDEFINITE);
        t.play();

        s.setScene(new Scene(l, 300, 200));
        s.setTitle("Animation");
        s.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
