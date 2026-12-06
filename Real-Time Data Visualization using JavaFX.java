
import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.chart.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.animation.*;
import javafx.util.Duration;

public class RealTimeDashboard extends Application {

    private static final int MAX_POINTS = 20;

    private int count = 0;
    private boolean running = false;
    private boolean paused = false;
    private boolean failurePending = false;

    private Timeline timeline;

    private Label status = new Label("Stopped");

    private XYChart.Series<String, Number> temperature =
            new XYChart.Series<>();

    private XYChart.Series<String, Number> humidity =
            new XYChart.Series<>();

    private Button start = new Button("Start");
    private Button pause = new Button("Pause");
    private Button stop = new Button("Stop");
    private Button error = new Button("Simulate Error");

    private void updateControls() {
        error.setDisable(!running);
    }

    private double[] getData() throws Exception {

        if (failurePending) {
            failurePending = false;
            throw new Exception("Data source failed");
        }

        double temp = 25 + (count % 10);
        double hum = 60 + (count % 20);

        return new double[]{temp, hum};
    }

    private void updateChart() {

        try {
            count++;

            double[] values = getData();

            String point = "P" + count;

            temperature.getData().add(
                new XYChart.Data<>(point, values[0])
            );

            humidity.getData().add(
                new XYChart.Data<>(point, values[1])
            );

            // Keep only the latest 20 points
            if (temperature.getData().size() > MAX_POINTS) {
                temperature.getData().remove(0);
                humidity.getData().remove(0);
            }

            status.setText(
                "Running | Points: " + count
            );

        } catch (Exception e) {

            timeline.stop();

            running = false;
            paused = false;

            status.setText(
                "Error: Unable to retrieve data."
            );

            updateControls();
        }
    }

    public void start(Stage stage) {

        CategoryAxis xAxis = new CategoryAxis();
        NumberAxis yAxis = new NumberAxis();

        xAxis.setLabel("Time");
        yAxis.setLabel("Values");

        LineChart<String, Number> chart =
            new LineChart<>(xAxis, yAxis);

        chart.setTitle("Real-Time Data Visualization");
        chart.setAnimated(false);
        chart.setCreateSymbols(false);

        temperature.setName("Temperature");
        humidity.setName("Humidity");

        chart.getData().addAll(temperature, humidity);

        // Create only one Timeline
        timeline = new Timeline(
            new KeyFrame(
                Duration.seconds(1),
                e -> updateChart()
            )
        );

        timeline.setCycleCount(Animation.INDEFINITE);

        // START BUTTON
        start.setOnAction(e -> {

            if (running)
                return;

            if (paused) {
                timeline.play();
                paused = false;
            } else {
                timeline.playFromStart();
            }

            running = true;
            status.setText("Running | Points: " + count);

            updateControls();
        });

        // PAUSE BUTTON
        pause.setOnAction(e -> {

            if (running) {
                timeline.pause();

                running = false;
                paused = true;

                status.setText(
                    "Paused | Points: " + count
                );

                updateControls();
            }
        });

        // STOP BUTTON
        stop.setOnAction(e -> {

            timeline.stop();

            running = false;
            paused = false;
            failurePending = false;

            count = 0;

            temperature.getData().clear();
            humidity.getData().clear();

            status.setText("Stopped");

            updateControls();
        });

        // SIMULATE DATA SOURCE FAILURE
        error.setOnAction(e -> {

            failurePending = true;
        });

        HBox buttons = new HBox(10,
            start, pause, stop, error
        );

        VBox root = new VBox(10,
            status, buttons, chart
        );

        Scene scene = new Scene(root, 750, 500);

        stage.setTitle("Real-Time Data Dashboard");
        stage.setScene(scene);
        stage.show();

        updateControls();

        stage.setOnCloseRequest(e -> timeline.stop());
    }

    public static void main(String[] args) {
        launch(args);
    }
}
