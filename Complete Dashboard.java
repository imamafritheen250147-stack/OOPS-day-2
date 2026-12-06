import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.chart.*;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.animation.*;
import javafx.util.Duration;
import javafx.stage.Stage;

public class Program10 extends Application {
    int count = 0;

    public void start(Stage s) {
        CategoryAxis x = new CategoryAxis();
        NumberAxis y = new NumberAxis();

        LineChart<String, Number> chart =
            new LineChart<>(x, y);

        XYChart.Series<String, Number> data =
            new XYChart.Series<>();

        chart.getData().add(data);

        Label status = new Label("Running");

        Button add = new Button("Add Data");
        Button pause = new Button("Pause");

        add.setOnAction(e -> {
            count++;
            data.getData().add(
                new XYChart.Data<>("P" + count, count * 10)
            );
        });

        Timeline timer = new Timeline(
            new KeyFrame(Duration.seconds(1), e -> {
                count++;
                data.getData().add(
                    new XYChart.Data<>("P" + count, count * 10)
                );
            })
        );

        timer.setCycleCount(Animation.INDEFINITE);
        timer.play();

        pause.setOnAction(e -> {
            timer.pause();
            status.setText("Paused");
        });

        VBox root = new VBox(10, status, add, pause, chart);

        s.setScene(new Scene(root, 600, 450));
        s.setTitle("Live Dashboard");
        s.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
