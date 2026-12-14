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
import javafx.scene.layout.StackPane;
import javafx.stage.Modality;
import javafx.stage.Stage;
import lk.ijse.nexora.model.tbl.QuotationTbl;

import java.io.IOException;
import java.net.URL;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class QuotationContainerController implements Initializable {
    @FXML
    private Button btnAdd;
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
    private TableColumn<QuotationTbl,Void> colQuotationsActions;
    @FXML
    private TableColumn<?, ?> colQuotationsFee;
    @FXML
    private TableColumn<?, ?> colQuotationsId;
    @FXML
    private TableColumn<?, ?> colQuotationsPackage;
    @FXML
    private TableColumn<?, ?> colQuotationsStatus;
    @FXML
    private TableColumn<?, ?> colQuotationsTitle;
    @FXML
    private TableColumn<?, ?> colQuotationsValid;
    @FXML
    private Label lblRecordCount;
    @FXML
    private TableView<QuotationTbl> tblQuotations;
    @FXML
    private TextField txtSearch;

    @FXML
    void addOnAction(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/view/AddQuotationForm.fxml"));
        StackPane container = (StackPane) btnAdd.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);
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

        colQuotationsId.setCellValueFactory(new PropertyValueFactory<>("quotationId"));
        colQuotationsTitle.setCellValueFactory(new PropertyValueFactory<>("clientName"));
        colQuotationsPackage.setCellValueFactory(new PropertyValueFactory<>("packageName"));
        colQuotationsFee.setCellValueFactory(new PropertyValueFactory<>("agencyFee"));
        colQuotationsValid.setCellValueFactory(new PropertyValueFactory<>("validUntilDate"));
        colQuotationsStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        loadQuotationTable();
        addActionButtons();
    }

    private void loadQuotationTable() {
        ObservableList<QuotationTbl> obList = FXCollections.observableArrayList(getAllQuotations());
        tblQuotations.setItems(obList);
        lblRecordCount.setText(obList.size() + " records | Page 1 of 1");
    }

    private void addActionButtons() {
        colQuotationsActions.setMinWidth(240);
        colQuotationsActions.setPrefWidth(240);

        colQuotationsActions.setCellFactory(column -> new TableCell<QuotationTbl, Void>() {

            private final Button btnView = new Button("View");
            private final Button btnEdit = new Button("Edit");
            private final Button btnDelete = new Button("Delete");

            private final HBox pane = new HBox(5);

            {
                pane.setAlignment(Pos.CENTER);
                pane.getChildren().addAll(btnView, btnEdit, btnDelete);

                btnView.setOnAction(event -> {
                    QuotationTbl quotationTbl = getTableView().getItems().get(getIndex());
                    Parent root = null;

                    try {
                        root = FXMLLoader.load(getClass().getResource("/view/QuotationOverview.fxml"));

                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }

                    StackPane container = (StackPane) btnView.getScene().lookup("#AdminDashBoardLoder");
                    container.getChildren().setAll(root);
                });

                btnEdit.setOnAction(event -> {
                    QuotationTbl quotationTbl = getTableView().getItems().get(getIndex());
                    Parent root = null;

                    try {
                        root = FXMLLoader.load(getClass().getResource("/view/EditQuotationForm.fxml"));

                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }

                    StackPane container = (StackPane) btnEdit.getScene().lookup("#AdminDashBoardLoder");
                    container.getChildren().setAll(root);
                });

                btnDelete.setOnAction(event -> {
                    FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/DeleteQuotation.fxml"));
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

    public List<QuotationTbl> getAllQuotations() {

        List<QuotationTbl> list = new ArrayList<>();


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
