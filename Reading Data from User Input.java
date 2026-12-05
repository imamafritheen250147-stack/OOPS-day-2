import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.chart.*;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Program8 extends Application {
    int count = 0;

    public void start(Stage s) {
        CategoryAxis x = new CategoryAxis();
        NumberAxis y = new NumberAxis();

        LineChart<String, Number> chart =
            new LineChart<>(x, y);

        XYChart.Series<String, Number> data =
            new XYChart.Series<>();

        TextField t = new TextField();
        t.setPromptText("Enter value");

        Button b = new Button("Add");

        b.setOnAction(e -> {
            try {
                double value = Double.parseDouble(t.getText());
                count++;

                data.getData().add(
                    new XYChart.Data<>("P" + count, value)
                );
                t.clear();
            } catch (NumberFormatException ex) {
                t.setText("Enter a number");
            }
        });

        chart.getData().add(data);

        VBox root = new VBox(10, t, b, chart);
        s.setScene(new Scene(root, 500, 400));
        s.setTitle("User Input Chart");
        s.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
