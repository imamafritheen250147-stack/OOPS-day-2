import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.chart.*;
import javafx.stage.Stage;

public class Program4 extends Application {
    public void start(Stage s) {
        CategoryAxis x = new CategoryAxis();
        NumberAxis y = new NumberAxis();

        BarChart<String, Number> chart =
            new BarChart<>(x, y);

        XYChart.Series<String, Number> data =
            new XYChart.Series<>();

        data.setName("Marks");

        data.getData().add(new XYChart.Data<>("A", 80));
        data.getData().add(new XYChart.Data<>("B", 70));
        data.getData().add(new XYChart.Data<>("C", 90));
        data.getData().add(new XYChart.Data<>("D", 60));
        data.getData().add(new XYChart.Data<>("E", 85));

        chart.getData().add(data);

        s.setScene(new Scene(chart, 500, 400));
        s.setTitle("Student Marks");
        s.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
