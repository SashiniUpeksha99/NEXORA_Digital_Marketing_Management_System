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
import lk.ijse.nexora.model.tbl.PackageTbl;
import lk.ijse.nexora.model.tbl.RequestTbl;
import lk.ijse.nexora.model.tbl.ServiceTbl;
import lk.ijse.nexora.model.tbl.SubscriptionTbl;

import java.io.IOException;
import java.net.URL;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class ServicePackageSubscriptionContainerController implements Initializable {
    public static int startTab = 0;
    @FXML
    private TabPane tabServicePackageModuleModule;

    // Service Tab
    @FXML
    private Button btnAddServices;
    @FXML
    private Button btnExportServices;
    @FXML
    private Button btnFiltersServices;
    @FXML
    private Button btnNextServices;
    @FXML
    private Button btnPreviousServices;
    @FXML
    private ComboBox<?> cmbDateCategoryServices;
    @FXML
    private ComboBox<?> cmbStatusServices;
    @FXML
    private TableColumn<ServiceTbl,Void> colServicesActions;
    @FXML
    private TableColumn<?, ?> colServicesId;
    @FXML
    private TableColumn<?, ?> colServicesPrice;
    @FXML
    private TableColumn<?, ?> colServicesService;
    @FXML
    private TableColumn<?, ?> colServicesStatus;
    @FXML
    private TableColumn<?, ?> colServicesUnit;
    @FXML
    private TableColumn<?, ?> colServicesUpdated;
    @FXML
    private Label lblRecordCountServices;
    @FXML
    private TableView<ServiceTbl> tblServices;
    @FXML
    private TextField txtSearchServices;

    @FXML
    void addServicesOnAction(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/view/AddServiceForm.fxml"));
        StackPane container = (StackPane) btnAddServices.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);
    }

    @FXML
    void exportServicesOnAction(ActionEvent event) throws IOException {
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
    void filtersServicesOnAction(ActionEvent event) throws IOException {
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
    void nextServicesOnAction(ActionEvent event) {

    }

    @FXML
    void previousServicesOnAction(ActionEvent event) {

    }

    private void addServiceActionButtons() {
        colServicesActions.setMinWidth(240);
        colServicesActions.setPrefWidth(240);

        colServicesActions.setCellFactory(column -> new TableCell<ServiceTbl, Void>() {

            private final Button btnView = new Button("View");
            private final Button btnEdit = new Button("Edit");
            private final Button btnDelete = new Button("Delete");

            private final HBox pane = new HBox(5);

            {
                pane.setAlignment(Pos.CENTER);
                pane.getChildren().addAll(btnView, btnEdit, btnDelete);

                btnView.setOnAction(event -> {
                    ServiceTbl serviceTbl = getTableView().getItems().get(getIndex());
                    Parent root = null;

                    try {
                        root = FXMLLoader.load(getClass().getResource("/view/ServiceDetailsOverview.fxml"));

                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }

                    StackPane container = (StackPane) btnView.getScene().lookup("#AdminDashBoardLoder");
                    container.getChildren().setAll(root);
                });

                btnEdit.setOnAction(event -> {
                    ServiceTbl serviceTbl = getTableView().getItems().get(getIndex());
                    Parent root = null;

                    try {
                        root = FXMLLoader.load(getClass().getResource("/view/EditServiceForm.fxml"));

                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }

                    StackPane container = (StackPane) btnEdit.getScene().lookup("#AdminDashBoardLoder");
                    container.getChildren().setAll(root);
                });

                btnDelete.setOnAction(event -> {
                    FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/DeleteServicePopUp.fxml"));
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

    private List<ServiceTbl> getAllServices() {

        List<ServiceTbl> list = new ArrayList<>();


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

    private void loadServiceTable() {
        ObservableList<ServiceTbl> obList = FXCollections.observableArrayList(getAllServices());
        tblServices.setItems(obList);
        lblRecordCountServices.setText(obList.size() + " records | Page 1 of 1");
    }

    // Packages Tab
    @FXML
    private Button btnAddPackages;
    @FXML
    private Button btnExportPackages;
    @FXML
    private Button btnFiltersPackages;
    @FXML
    private Button btnNextPackages;
    @FXML
    private Button btnPreviousPackages;
    @FXML
    private ComboBox<?> cmbDateCategoryPackages;
    @FXML
    private ComboBox<?> cmbStatusPackages;
    @FXML
    private TableColumn<PackageTbl,Void> colPackagesActions;
    @FXML
    private TableColumn<?, ?> colPackagesCycle;
    @FXML
    private TableColumn<?, ?> colPackagesFee;
    @FXML
    private TableColumn<?, ?> colPackagesId;
    @FXML
    private TableColumn<?, ?> colPackagesPackage;
    @FXML
    private TableColumn<?, ?> colPackagesStatus;
    @FXML
    private TableColumn<?, ?> colPackagesUpdated;
    @FXML
    private TableView<PackageTbl> tblPackages;
    @FXML
    private Label lblRecordCountPackages;
    @FXML
    private TextField txtSearchPackages;

    @FXML
    void addPackagesOnAction(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/view/AddPackageForm.fxml"));
        StackPane container = (StackPane) btnAddServices.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);
    }
    @FXML
    void exportPackagesOnAction(ActionEvent event) throws IOException {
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
    void filtersPackagesOnAction(ActionEvent event) throws IOException {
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
    void nextPackagesOnAction(ActionEvent event) {

    }
    @FXML
    void previousPackagesOnAction(ActionEvent event) {

    }

    private void addPackageActionButtons() {
        colPackagesActions.setMinWidth(240);
        colPackagesActions.setPrefWidth(240);

        colPackagesActions.setCellFactory(column -> new TableCell<PackageTbl, Void>() {

            private final Button btnView = new Button("View");
            private final Button btnEdit = new Button("Edit");
            private final Button btnDelete = new Button("Delete");

            private final HBox pane = new HBox(5);

            {
                pane.setAlignment(Pos.CENTER);
                pane.getChildren().addAll(btnView, btnEdit, btnDelete);

                btnView.setOnAction(event -> {
                    PackageTbl packageTbl = getTableView().getItems().get(getIndex());
                    Parent root = null;

                    try {
                        root = FXMLLoader.load(getClass().getResource("/view/PackageDetailsOverview.fxml"));

                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }

                    StackPane container = (StackPane) btnView.getScene().lookup("#AdminDashBoardLoder");
                    container.getChildren().setAll(root);
                });

                btnEdit.setOnAction(event -> {
                    PackageTbl packageTbl = getTableView().getItems().get(getIndex());
                    Parent root = null;

                    try {
                        root = FXMLLoader.load(getClass().getResource("/view/EditPackageForm.fxml"));

                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }

                    StackPane container = (StackPane) btnEdit.getScene().lookup("#AdminDashBoardLoder");
                    container.getChildren().setAll(root);
                });

                btnDelete.setOnAction(event -> {
                    FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/DeletePackagePopUp.fxml"));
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

    private List<PackageTbl> getAllPackages() {

        List<PackageTbl> list = new ArrayList<>();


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

    private void loadPackagesTable() {
        ObservableList<PackageTbl> obList = FXCollections.observableArrayList(getAllPackages());
        tblPackages.setItems(obList);
        lblRecordCountServices.setText(obList.size() + " records | Page 1 of 1");
    }

    // Subscriptions Tab
    @FXML
    private Button btnAddSubscription;
    @FXML
    private Button btnExportSubscription;
    @FXML
    private Button btnFiltersSubscription;
    @FXML
    private Button btnNextSubscription;
    @FXML
    private Button btnPreviousSubscription;
    @FXML
    private ComboBox<?> cmbDateCategorySubscription;
    @FXML
    private ComboBox<?> cmbStatusSubscription;
    @FXML
    private TableColumn<SubscriptionTbl,Void> colSubscriptionsActions;
    @FXML
    private TableColumn<?, ?> colSubscriptionsFee;
    @FXML
    private TableColumn<?, ?> colSubscriptionsId;
    @FXML
    private TableColumn<?, ?> colSubscriptionsPackage;
    @FXML
    private TableColumn<?, ?> colSubscriptionsStatus;
    @FXML
    private TableColumn<?, ?> colSubscriptionsClient;
    @FXML
    private TableColumn<?, ?> colSubscriptionsNext;
    @FXML
    private TableView<SubscriptionTbl> tblSubscriptions;
    @FXML
    private Label lblRecordCountSubscription;
    @FXML
    private TextField txtSearchSubscription;

    @FXML
    void addSubscriptionOnAction(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/view/AddSubscription.fxml"));
        StackPane container = (StackPane) btnAddSubscription.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);
    }
    @FXML
    void exportSubscriptionOnAction(ActionEvent event) throws IOException {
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
    void filtersSubscriptionOnAction(ActionEvent event) throws IOException {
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
    void nextSubscriptionOnAction(ActionEvent event) {

    }
    @FXML
    void previousSubscriptionOnAction(ActionEvent event) {

    }

    private void addSubscriptionActionButtons() {
        colSubscriptionsActions.setMinWidth(240);
        colSubscriptionsActions.setPrefWidth(240);

        colSubscriptionsActions.setCellFactory(column -> new TableCell<SubscriptionTbl, Void>() {

            private final Button btnView = new Button("View");
            private final Button btnEdit = new Button("Edit");
            private final Button btnDelete = new Button("Delete");

            private final HBox pane = new HBox(5);

            {
                pane.setAlignment(Pos.CENTER);
                pane.getChildren().addAll(btnView, btnEdit, btnDelete);

                btnView.setOnAction(event -> {
                    SubscriptionTbl subscriptionTbl = getTableView().getItems().get(getIndex());
                    Parent root = null;

                    try {
                        root = FXMLLoader.load(getClass().getResource("/view/SubscriptionDetailsOverview.fxml"));

                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }

                    StackPane container = (StackPane) btnView.getScene().lookup("#AdminDashBoardLoder");
                    container.getChildren().setAll(root);
                });

                btnEdit.setOnAction(event -> {
                    SubscriptionTbl subscriptionTbl = getTableView().getItems().get(getIndex());
                    Parent root = null;

                    try {
                        root = FXMLLoader.load(getClass().getResource("/view/EditSubscription.fxml"));

                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }

                    StackPane container = (StackPane) btnEdit.getScene().lookup("#AdminDashBoardLoder");
                    container.getChildren().setAll(root);
                });

                btnDelete.setOnAction(event -> {
                    FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/DeleteSubscriptionPopUp.fxml"));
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

    private List<SubscriptionTbl> getAllSubscriptions() {

        List<SubscriptionTbl> list = new ArrayList<>();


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

    private void loadSubscriptionTable() {
        ObservableList<SubscriptionTbl> obList = FXCollections.observableArrayList(getAllSubscriptions());
        tblSubscriptions.setItems(obList);
        lblRecordCountSubscription.setText(obList.size() + " records | Page 1 of 1");
    }


    // Service Requests Tab
    @FXML
    private Button btnAddServiceRequest;
    @FXML
    private Button btnAddQuotation;
    @FXML
    private Button btnExportServiceRequest;
    @FXML
    private Button btnFiltersServiceRequest;
    @FXML
    private Button btnNextServiceRequest;
    @FXML
    private Button btnPreviousServiceRequest;
    @FXML
    private ComboBox<?> cmbDateCategoryServiceRequest;
    @FXML
    private ComboBox<?> cmbStatusServiceRequest;
    @FXML
    private TableColumn<RequestTbl,Void> colRequestsActions;

    @FXML
    private TableColumn<?, ?> colRequestsClient;

    @FXML
    private TableColumn<?, ?> colRequestsId;

    @FXML
    private TableColumn<?, ?> colRequestsService;

    @FXML
    private TableColumn<?, ?> colRequestsStart;

    @FXML
    private TableColumn<?, ?> colRequestsStatus;
    @FXML
    private TableView<RequestTbl> tblRequests;
    @FXML
    private Label lblRecordCountServiceRequest;
    @FXML
    private TextField txtSearchServiceRequest;

    @FXML
    void addServiceRequestOnAction(ActionEvent event) {

    }
    @FXML
    void addQuotationOnAction(ActionEvent event) {

    }
    @FXML
    void exportServiceRequestOnAction(ActionEvent event) throws IOException {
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
    void filtersServiceRequestOnAction(ActionEvent event) throws IOException {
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
    void nextServiceRequestOnOnAction(ActionEvent event) {

    }
    @FXML
    void previousServiceRequestOnAction(ActionEvent event) {

    }

    private void addRequestOnActionButtons() {
        colRequestsActions.setMinWidth(240);
        colRequestsActions.setPrefWidth(240);

        colRequestsActions.setCellFactory(column -> new TableCell<RequestTbl, Void>() {

            private final Button btnView = new Button("View");
            private final Button btnEdit = new Button("Edit");
            private final Button btnDelete = new Button("Delete");

            private final HBox pane = new HBox(5);

            {
                pane.setAlignment(Pos.CENTER);
                pane.getChildren().addAll(btnView, btnEdit, btnDelete);

                btnView.setOnAction(event -> {
//                    RequestTbl requestTbl = getTableView().getItems().get(getIndex());
//                    Parent root = null;
//
//                    try {
//                        root = FXMLLoader.load(getClass().getResource("/view/SubscriptionDetailsOverview.fxml"));
//
//                    } catch (IOException e) {
//                        throw new RuntimeException(e);
//                    }
//
//                    StackPane container = (StackPane) btnView.getScene().lookup("#AdminDashBoardLoder");
//                    container.getChildren().setAll(root);
                });

                btnEdit.setOnAction(event -> {
//                    RequestTbl requestTbl = getTableView().getItems().get(getIndex());
//                    Parent root = null;
//
//                    try {
//                        root = FXMLLoader.load(getClass().getResource("/view/EditSubscription.fxml"));
//
//                    } catch (IOException e) {
//                        throw new RuntimeException(e);
//                    }
//
//                    StackPane container = (StackPane) btnEdit.getScene().lookup("#AdminDashBoardLoder");
//                    container.getChildren().setAll(root);
                });

                btnDelete.setOnAction(event -> {
//                    FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/DeleteSubscriptionPopUp.fxml"));
//                    Parent root = null;
//
//                    try {
//                        root = loader.load();
//                    } catch (IOException e) {
//                        throw new RuntimeException(e);
//                    }
//
//                    Stage stage = new Stage();
//                    Scene scene = new Scene(root);
//
//                    scene.getStylesheets().add(getClass().getResource("/css/base.css").toExternalForm());
//                    scene.getStylesheets().add(getClass().getResource("/css/lightTheme.css").toExternalForm());
//
//                    stage.setScene(scene);
//                    stage.initModality(Modality.APPLICATION_MODAL);
//                    stage.setResizable(false);
//                    stage.showAndWait();
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : pane);
            }
        });
    }

    private List<RequestTbl> getAllRequests() {

        List<RequestTbl> list = new ArrayList<>();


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

    private void loadRequestTable() {
        ObservableList<RequestTbl> obList = FXCollections.observableArrayList(getAllRequests());
        tblRequests.setItems(obList);
        lblRecordCountServiceRequest.setText(obList.size() + " records | Page 1 of 1");
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        tabServicePackageModuleModule.getSelectionModel().select(startTab);
        startTab = 0;

        // Service table
        colServicesId.setCellValueFactory(new PropertyValueFactory<>("serviceId"));
        colServicesService.setCellValueFactory(new PropertyValueFactory<>("serviceName"));
        colServicesUnit.setCellValueFactory(new PropertyValueFactory<>("unitPrice"));
        colServicesPrice.setCellValueFactory(new PropertyValueFactory<>("basePrice"));
        colServicesUpdated.setCellValueFactory(new PropertyValueFactory<>("updateDate"));
        colServicesStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        loadServiceTable();
        addServiceActionButtons();

        // Packages table
        colPackagesId.setCellValueFactory(new PropertyValueFactory<>("packageId"));
        colPackagesPackage.setCellValueFactory(new PropertyValueFactory<>("packageName"));
        colPackagesCycle.setCellValueFactory(new PropertyValueFactory<>("billingCycle"));
        colPackagesFee.setCellValueFactory(new PropertyValueFactory<>("agencyFee"));
        colPackagesUpdated.setCellValueFactory(new PropertyValueFactory<>("updateDate"));
        colPackagesStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        loadPackagesTable();
        addPackageActionButtons();

        // Subscription table
        colSubscriptionsId.setCellValueFactory(new PropertyValueFactory<>("subscriptionId"));
        colSubscriptionsClient.setCellValueFactory(new PropertyValueFactory<>("clientName"));
        colSubscriptionsPackage.setCellValueFactory(new PropertyValueFactory<>("packageName"));
        colSubscriptionsFee.setCellValueFactory(new PropertyValueFactory<>("agencyFee"));
        colSubscriptionsNext.setCellValueFactory(new PropertyValueFactory<>("nextInvoiceDate"));
        colSubscriptionsStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        loadSubscriptionTable();
        addSubscriptionActionButtons();

        // Service Request table
        colRequestsId.setCellValueFactory(new PropertyValueFactory<>("requestId"));
        colRequestsClient.setCellValueFactory(new PropertyValueFactory<>("clientName"));
        colRequestsService.setCellValueFactory(new PropertyValueFactory<>("serviceOrPackageName"));
        colRequestsStart.setCellValueFactory(new PropertyValueFactory<>("requestStartDate"));
        colRequestsStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        loadRequestTable();
        addRequestOnActionButtons();
    }

}
