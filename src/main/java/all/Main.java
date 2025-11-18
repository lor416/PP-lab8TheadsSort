package all;

import javafx.application.Application;

public class Main {
    public static void main(String[] args) {
        Application.launch(JavaFXApplication.class, args);
    }

    public static class JavaFXApplication extends Application {
        @Override
        public void start(javafx.stage.Stage primaryStage) throws Exception {
            javafx.fxml.FXMLLoader loader = new javafx.fxml.FXMLLoader(getClass().getResource("/window.fxml"));
            javafx.scene.Parent root = loader.load();

            primaryStage.setTitle("Полоски");
            primaryStage.setScene(new javafx.scene.Scene(root, 1200, 700));
            primaryStage.show();
        }
    }
}