package upms;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import upms.db.DatabaseManager;

public class Main extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {
        DatabaseManager.init();
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/upms/view/login.fxml"));
        Scene scene = new Scene(loader.load());
        primaryStage.setScene(scene);
        primaryStage.setTitle("University Project Management System");
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
