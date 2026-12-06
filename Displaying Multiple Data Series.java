import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.chart.*;
import javafx.stage.Stage;

public class Program9 extends Application {
    public void start(Stage s) {
        CategoryAxis x = new CategoryAxis();
        NumberAxis y = new NumberAxis();

        LineChart<String, Number> chart =
            new LineChart<>(x, y);

        XYChart.Series<String, Number> a =
            new XYChart.Series<>();

        XYChart.Series<String, Number> b =
            new XYChart.Series<>();

        a.setName("City A");
        b.setName("City B");

        a.getData().add(new XYChart.Data<>("Mon", 30));
        a.getData().add(new XYChart.Data<>("Tue", 32));
        a.getData().add(new XYChart.Data<>("Wed", 31));

        b.getData().add(new XYChart.Data<>("Mon", 25));
        b.getData().add(new XYChart.Data<>("Tue", 27));
        b.getData().add(new XYChart.Data<>("Wed", 26));

        chart.getData().addAll(a, b);

        s.setScene(new Scene(chart, 500, 400));
        s.setTitle("Temperature Comparison");
        s.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
