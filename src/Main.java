import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;

public class Main extends Application {

        @Override
        public void start(Stage stage) {
            GridPane grid = new GridPane();

            stage.setTitle("Mine sweeper");

            Scene scene = new Scene(grid);
            stage.setScene(scene);

            stage.show();
        }

        public static void main(String[] args) {
            launch(args);
        }
    }

