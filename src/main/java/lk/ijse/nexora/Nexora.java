package lk.ijse.nexora;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.io.IOException;
import lk.ijse.nexora.controller.ThemeManager;

public class Nexora extends Application{
    private static Scene scene;

    public static Parent loadFxml(String fxml) throws IOException {
        FXMLLoader fXMLLoader = new FXMLLoader(Nexora.class.getResource("/view/"+fxml+".fxml"));
        return fXMLLoader.load();
    }

    @Override
    public void start(Stage stage) throws Exception {
        scene = new Scene(loadFxml("LogIn"), 1000, 600);

        //Common styles
        scene.getStylesheets().add(getClass().getResource("/css/base.css").toExternalForm());

        ThemeManager.apply(scene);
        stage.setScene(scene);
        stage.initStyle(StageStyle.UNDECORATED);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
