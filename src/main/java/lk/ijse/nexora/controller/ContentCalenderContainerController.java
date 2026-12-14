package lk.ijse.nexora.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TabPane;
import javafx.scene.layout.StackPane;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class ContentCalenderContainerController implements Initializable {
    @FXML
    private Button btnCreatePost;
    @FXML
    private Button btnFilters;
    @FXML
    private TabPane calendarTabPane;
    @FXML
    private ComboBox<?> cmbCampaign;
    @FXML
    private ComboBox<?> cmbClient;
    @FXML
    private ComboBox<?> cmbEmployee;
    @FXML
    private ComboBox<?> cmbPlatform;
    @FXML
    private Label lblDayTitle;
    @FXML
    private Label lblMonthTitle;
    @FXML
    private Label lblWeekTitle;


    @FXML
    void createPostOnAction(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/view/AddSocialPostForm.fxml"));
        StackPane container = (StackPane) btnCreatePost.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);
    }

    @FXML
    void filtersOnAction(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/FilterRecords.fxml"));
        Parent root = loader.load();
        Stage stage = new Stage();
        Scene scene = new Scene(root);

        scene.getStylesheets().add(getClass().getResource("/css/base.css").toExternalForm());
        scene.getStylesheets().add(getClass().getResource("/css/lightTheme.css").toExternalForm());
        // scene.getStylesheets().add(getClass().getResource("/css/darkTheme.css").toExternalForm());

        stage.setScene(scene);
        //stage.initStyle(StageStyle.UNDECORATED);
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.setResizable(false);
        stage.showAndWait();
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {

    }
}
