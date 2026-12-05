import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.chart.*;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Program6 extends Application {
    int count = 1;

    public void start(Stage s) {
        CategoryAxis x = new CategoryAxis();
        NumberAxis y = new NumberAxis();

        LineChart<String, Number> chart =
            new LineChart<>(x, y);

        XYChart.Series<String, Number> data =
            new XYChart.Series<>();

        data.getData().add(new XYChart.Data<>("P1", 10));

        Button b = new Button("Add Data");

        b.setOnAction(e -> {
            count++;
            data.getData().add(
                new XYChart.Data<>("P" + count, count * 10)
            );
        });

        chart.getData().add(data);

        VBox root = new VBox(10, b, chart);
        s.setScene(new Scene(root, 500, 400));
        s.setTitle("Dynamic Chart");
        s.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
