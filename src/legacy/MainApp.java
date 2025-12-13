import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MainApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Personal Finance Manager");

        Button addEntryButton = new Button("Add Entry");
        Button viewHistoryButton = new Button("View History");
        Button reportsButton = new Button("View Reports");

        VBox layout = new VBox(10);
        layout.getChildren().addAll(addEntryButton, viewHistoryButton, reportsButton);

        Scene scene = new Scene(layout, 400, 300);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
