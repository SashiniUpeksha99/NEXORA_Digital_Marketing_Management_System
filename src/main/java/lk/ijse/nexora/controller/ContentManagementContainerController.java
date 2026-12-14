package lk.ijse.nexora.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import lk.ijse.nexora.model.tbl.ContentTbl;

import java.io.IOException;
import java.net.URL;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class ContentManagementContainerController implements Initializable {
    @FXML
    private Button btnAddContent;
    @FXML
    private Button btnExport;
    @FXML
    private Button btnFilters;
    @FXML
    private Button btnNext;
    @FXML
    private Button btnPrevious;
    @FXML
    private ComboBox<?> cmbDateCategory;
    @FXML
    private ComboBox<?> cmbStatus;
    @FXML
    private TableColumn<ContentTbl,Void> colContentRequestsActions;
    @FXML
    private TableColumn<?, ?> colContentRequestsCampaign;
    @FXML
    private TableColumn<?, ?> colContentRequestsCreator;
    @FXML
    private TableColumn<?, ?> colContentRequestsDue;
    @FXML
    private TableColumn<?, ?> colContentRequestsId;
    @FXML
    private TableColumn<?, ?> colContentRequestsStatus;
    @FXML
    private TableColumn<?, ?> colContentRequestsTitle;
    @FXML
    private Label lblRecordCount;
    @FXML
    private TableView<ContentTbl> tblContentRequests;
    @FXML
    private TextField txtSearch;

    @FXML
    void addContentOnAction(ActionEvent event) {
        AdminUiNavigator.show(btnAddContent, "AddContentForm");
    }

    @FXML
    void exportOnAction(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/ExportPrint.fxml"));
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

    @FXML
    void nextOnAction(ActionEvent event) {

    }

    @FXML
    void previousOnAction(ActionEvent event) {

    }
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        colContentRequestsId.setCellValueFactory(new PropertyValueFactory<>("contentId"));
        colContentRequestsTitle.setCellValueFactory(new PropertyValueFactory<>("contentTitle"));
        colContentRequestsCampaign.setCellValueFactory(new PropertyValueFactory<>("campaignName"));
        colContentRequestsCreator.setCellValueFactory(new PropertyValueFactory<>("creator"));
        colContentRequestsDue.setCellValueFactory(new PropertyValueFactory<>("dueDate"));
        colContentRequestsStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        loadAllContentTable();
        addAllContentActionButtons();
    }

    private void addAllContentActionButtons() {
        colContentRequestsActions.setMinWidth(200);
        colContentRequestsActions.setPrefWidth(200);

        colContentRequestsActions.setCellFactory(column -> new TableCell<ContentTbl, Void>() {

            private final Button btnView = new Button("View");
            private final Button btnEdit = new Button("Edit");
            private final Button btnDelete = new Button("Delete");

            private final HBox pane = new HBox(5);

            {
                pane.setAlignment(Pos.CENTER);
                pane.getChildren().addAll(btnView, btnEdit, btnDelete);

                btnView.setOnAction(event -> {
                    ContentTbl contentTbl = getTableView().getItems().get(getIndex());
                    ContentDetailsOverviewController details = (ContentDetailsOverviewController)
                            AdminUiNavigator.show(btnView, "ContentDetailsOverview");
                    details.setContent(contentTbl);
                });

                btnEdit.setOnAction(event -> {
                    ContentTbl contentTbl = getTableView().getItems().get(getIndex());
                    EditContentFormController form = (EditContentFormController)
                            AdminUiNavigator.show(btnEdit, "EditContentForm");
                    form.setContent(contentTbl);
                });

                btnDelete.setOnAction(event -> {
                    FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/ContentDeletePopup.fxml"));
                    Parent root = null;

                    try {
                        root = loader.load();
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }

                    Stage stage = new Stage();
                    Scene scene = new Scene(root);

                    scene.getStylesheets().add(getClass().getResource("/css/base.css").toExternalForm());
                    scene.getStylesheets().add(getClass().getResource("/css/lightTheme.css").toExternalForm());

                    stage.setScene(scene);
                    stage.initModality(Modality.APPLICATION_MODAL);
                    stage.setResizable(false);
                    stage.showAndWait();
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : pane);
            }
        });
    }

    private void loadAllContentTable() {
        ObservableList<ContentTbl> obList = FXCollections.observableArrayList(getAllContents());
        tblContentRequests.setItems(obList);
        lblRecordCount.setText(obList.size() + " records | Page 1 of 1");
    }

    private List<ContentTbl> getAllContents() {
        List<ContentTbl> list = new ArrayList<>();


        // Database version - use it when the table exists (change the column names to yours):
        // try {
        //     Connection conn = DBConnection.getInstance().getConnection();
        //     Statement stmt = conn.createStatement();
        //     ResultSet result = stmt.executeQuery("SELECT * FROM leave_request");
        //     while (result.next()) {
        //         list.add(new LeaveRequestTbl(
        //                 result.getString("leave_id"),
        //                 result.getString("employee_name"),
        //                 result.getString("leave_type"),
        //                 result.getInt("days"),
        //                 result.getString("start_date"),
        //                 result.getString("status")));
        //     }
        //     stmt.close();
        // } catch (SQLException e) {
        //     e.printStackTrace();
        // }
        return list;
    }
}
