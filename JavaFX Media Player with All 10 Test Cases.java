import java.io.File;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.media.*;
import javafx.stage.Stage;
import javafx.stage.FileChooser;
import javafx.scene.media.MediaPlayer.Status;
import javafx.util.Duration;

public class CompleteMediaPlayer extends Application {

    private MediaPlayer player;
    private MediaView mediaView;

    private Slider progressSlider;
    private Label statusLabel;
    private TextField pathField;

    private boolean updatingSlider = false;

    @Override
    public void start(Stage stage) {

        // Title
        Label title = new Label("Basic Media Player");

        // File path input
        pathField = new TextField();
        pathField.setPromptText("Enter media file path");

        Button browse = new Button("Browse");
        Button load = new Button("Load");

        // Playback buttons
        Button play = new Button("Play");
        Button pause = new Button("Pause");
        Button stop = new Button("Stop");

        // Progress slider
        progressSlider = new Slider(0, 100, 0);
        progressSlider.setDisable(true);

        // Status label
        statusLabel = new Label("Status: No media loaded");

        // Media display
        mediaView = new MediaView();
        mediaView.setFitWidth(550);
        mediaView.setFitHeight(300);
        mediaView.setPreserveRatio(true);

        // Browse button
        browse.setOnAction(e -> {

            FileChooser chooser = new FileChooser();

            chooser.setTitle("Select Media File");

            File file = chooser.showOpenDialog(stage);

            if (file != null) {
                pathField.setText(file.getAbsolutePath());
            }
        });

        // Load button
        load.setOnAction(e -> {
            loadMedia(pathField.getText());
        });

        // Play button
        play.setOnAction(e -> {

            if (player != null) {

                if (player.getStatus() == Status.STOPPED ||
                    (!player.getTotalDuration().isUnknown()
                    && player.getCurrentTime().greaterThanOrEqualTo(
                        player.getTotalDuration()))) {

                    player.seek(Duration.ZERO);
                }

                player.play();
            }
        });

        // Pause button
        pause.setOnAction(e -> {

            if (player != null) {

                if (player.getStatus() == Status.PLAYING ||
                    player.getStatus() == Status.STALLED) {

                    player.pause();

                } else if (player.getStatus() == Status.READY) {

                    statusLabel.setText("Status: Ready (not playing)");

                } else if (player.getStatus() == Status.STOPPED) {

                    statusLabel.setText("Status: Stopped");
                }
            }
        });

        // Stop button
        stop.setOnAction(e -> {

            if (player != null) {
                player.stop();
                player.seek(Duration.ZERO);
                progressSlider.setValue(0);
                statusLabel.setText("Status: Stopped");
            }
        });

        // Slider seeking
        progressSlider.valueProperty().addListener(
            (obs, oldValue, newValue) -> {

                if (!updatingSlider &&
                    !progressSlider.isValueChanging()) {

                    seekTo(newValue.doubleValue());
                }
            }
        );

        // Slider drag completion
        progressSlider.valueChangingProperty().addListener(
            (obs, wasChanging, isChanging) -> {

                if (!isChanging) {
                    seekTo(progressSlider.getValue());
                }
            }
        );

        // Layout
        HBox fileControls = new HBox(10,
            pathField, browse, load);

        HBox buttons = new HBox(15,
            play, pause, stop);

        VBox bottom = new VBox(10,
            buttons, progressSlider, statusLabel);

        VBox top = new VBox(10,
            title, fileControls);

        BorderPane root = new BorderPane();

        root.setTop(top);
        root.setCenter(mediaView);
        root.setBottom(bottom);

        root.setStyle("-fx-padding: 15;");

        Scene scene = new Scene(root, 650, 450);

        stage.setTitle("JavaFX Media Player");
        stage.setScene(scene);

        stage.setOnCloseRequest(e -> {
            if (player != null) {
                player.dispose();
            }
        });

        stage.show();
    }

    // Load media file
    private void loadMedia(String filePath) {

        try {

            if (filePath == null || filePath.trim().isEmpty()) {
                showError();
                return;
            }

            File file = new File(filePath.trim());

            // Test invalid file path
            if (!file.exists() || !file.isFile()) {
                showError();
                return;
            }

            // Test unsupported format
            String name = file.getName().toLowerCase();

            if (!(name.endsWith(".mp3") ||
                  name.endsWith(".wav") ||
                  name.endsWith(".aac") ||
                  name.endsWith(".m4a") ||
                  name.endsWith(".mp4") ||
                  name.endsWith(".m4v") ||
                  name.endsWith(".mov"))) {

                showError();
                return;
            }

            // Release previous player
            if (player != null) {
                player.dispose();
                player = null;
            }

            progressSlider.setValue(0);
            progressSlider.setDisable(true);

            // Create Media object
            Media media = new Media(file.toURI().toString());

            media.setOnError(() -> showError());

            // Create MediaPlayer
            MediaPlayer newPlayer = new MediaPlayer(media);

            player = newPlayer;

            // Display video if available
            mediaView.setMediaPlayer(player);

            // When media is ready
            newPlayer.setOnReady(() -> {

                Duration duration = newPlayer.getTotalDuration();

                if (duration != null &&
                    !duration.isUnknown() &&
                    !duration.isIndefinite()) {

                    progressSlider.setMax(duration.toMillis());
                    progressSlider.setDisable(false);
                }

                statusLabel.setText("Status: Ready");
            });

            // Update progress slider
            newPlayer.currentTimeProperty().addListener(
                (obs, oldTime, newTime) -> {

                    if (!progressSlider.isValueChanging()) {

                        updatingSlider = true;

                        progressSlider.setValue(newTime.toMillis());

                        updatingSlider = false;
                    }
                }
            );

            // Synchronize status
            newPlayer.statusProperty().addListener(
                (obs, oldStatus, newStatus) -> {

                    if (newStatus == Status.PLAYING) {
                        statusLabel.setText("Status: Playing");
                    }
                    else if (newStatus == Status.PAUSED) {
                        statusLabel.setText("Status: Paused");
                    }
                    else if (newStatus == Status.STOPPED) {
                        statusLabel.setText("Status: Stopped");
                    }
                    else if (newStatus == Status.STALLED) {
                        statusLabel.setText("Status: Buffering");
                    }
                    else if (newStatus == Status.READY) {
                        statusLabel.setText("Status: Ready");
                    }
                }
            );

            // When playback finishes
            newPlayer.setOnEndOfMedia(() -> {

                statusLabel.setText("Status: Completed");

                progressSlider.setValue(0);
            });

            // Handle media errors
            newPlayer.setOnError(() -> showError());

            statusLabel.setText("Status: Loading media...");

        } catch (Exception ex) {

            showError();
        }
    }

    // Seek to selected position
    private void seekTo(double milliseconds) {

        if (player != null &&
            player.getStatus() != Status.DISPOSED) {

            Duration duration = player.getTotalDuration();

            if (duration != null &&
                !duration.isUnknown() &&
                !duration.isIndefinite()) {

                double position = Math.max(0,
                    Math.min(milliseconds, duration.toMillis()));

                player.seek(Duration.millis(position));
            }
        }
    }

    // Error handling
    private void showError() {

        statusLabel.setText(
            "Error: Unable to load media file."
        );

        progressSlider.setDisable(true);
    }

    public static void main(String[] args) {

        launch(args);
    }
}
