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
import lk.ijse.nexora.model.tbl.AccountHealthTbl;
import lk.ijse.nexora.model.tbl.PostTbl;
import lk.ijse.nexora.model.tbl.PostTypesTbl;
import lk.ijse.nexora.model.tbl.SocialAccountsTbl;

import java.io.IOException;
import java.net.URL;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class SocialMediaContainerController implements Initializable {
    public static int startTab = 0;
    @FXML
    private TabPane socialMediaTab;


    // overview tab
    @FXML
    private Button btnCreatePost;
    @FXML
    private TableView<AccountHealthTbl> tblAccountHealth;
    @FXML
    private TableColumn<?, ?> colAccountHealthAccount;
    @FXML
    private TableColumn<?, ?> colAccountHealthPlatform;
    @FXML
    private TableColumn<?, ?> colAccountHealthCheck;
    @FXML
    private TableColumn<?, ?> colAccountHealthStatus;

    @FXML
    void createPostOnAction(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/view/AddSocialPostForm.fxml"));
        StackPane container = (StackPane) btnCreatePost.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);
    }

    private void addAccountHealthActionButtons() {

    }

    private void loadAccountHealthTable() {
        List<AccountHealthTbl> accountHealthTblList = getAllAccountHealth();
        ObservableList<AccountHealthTbl> obList = FXCollections.observableArrayList(accountHealthTblList);
        tblAccountHealth.setItems(obList);
    }

    public List<AccountHealthTbl> getAllAccountHealth() {

        List<AccountHealthTbl> accountHealthTblList = new ArrayList<AccountHealthTbl>();
//        try {
//            Connection conn = DBConnection.getInstance().getConnection();
//            String query = "SELECT * FROM employee";
//
//            Statement stmt = conn.createStatement();
//            ResultSet result = stmt.executeQuery(query);
//
//            while(result.next()) {
//                int client_id = result.getInt("client_id");
//                int user_id = result.getInt("user_id");
//                String business_name = result.getString("business_name");
//                String  contact_name = result.getString("contact_name");
//                String email = result.getString("email");
//                String phone = result.getString("phone");
//                boolean active = result.getBoolean("active");

                //Client client = new Client(client_id,user_id, business_name,contact_name, email,phone,active);
                AccountHealthTbl accountHealth = new AccountHealthTbl("Ceylon Brew", "Facebook", "09:30","Connected");
                accountHealthTblList.add(accountHealth);
//            }
//            stmt.close();
//
//        } catch(SQLException e) {
//            e.printStackTrace();
//            System.out.println("Something went wrong!");
//        }
        return accountHealthTblList;
    }

    // Accounts tab
    @FXML
    private Button btnAddSocialAccount;
    @FXML
    private Button btnExportAccounts;
    @FXML
    private Button btnFiltersAccounts;
    @FXML
    private Button btnNextAccounts;
    @FXML
    private Button btnPreviousAccounts;
    @FXML
    private ComboBox<?> cmbDateCategoryAccounts;
    @FXML
    private ComboBox<?> cmbStatusAccounts;
    @FXML
    private TableColumn<SocialAccountsTbl,Void> colSocialAccountsActions;
    @FXML
    private TableColumn<?, ?> colSocialAccountsChecked;
    @FXML
    private TableColumn<?, ?> colSocialAccountsClient;
    @FXML
    private TableColumn<?, ?> colSocialAccountsHandle;
    @FXML
    private TableColumn<?, ?> colSocialAccountsId;
    @FXML
    private TableColumn<?, ?> colSocialAccountsPlatform;
    @FXML
    private TableColumn<?, ?> colSocialAccountsStatus;
    @FXML
    private Label lblRecordCountAccounts;
    @FXML
    private TableView<SocialAccountsTbl> tblSocialAccounts;
    @FXML
    private TextField txtSearchAccounts;

    @FXML
    void addSocialAccountOnAction(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/view/AddSocialAccountForm.fxml"));
        StackPane container = (StackPane) btnAddSocialAccount.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);
    }

    @FXML
    void exportAccountsOnAction(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/ExportPrint.fxml"));
        Parent root = loader.load();
        Stage stage = new Stage();
        Scene scene = new Scene(root);

        scene.getStylesheets().add(getClass().getResource("/css/base.css").toExternalForm());
        scene.getStylesheets().add(getClass().getResource("/css/lightTheme.css").toExternalForm());
        // scene.getStylesheets().add(getClass().getResource("/css/darkTheme.css").toExternalForm());

        stage.setScene(scene);
        stage.setTitle("Export / Print");
        //stage.initStyle(StageStyle.UNDECORATED);
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.setResizable(false);
        stage.showAndWait();
    }

    @FXML
    void filtersAccountsOnAction(ActionEvent event) throws IOException {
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
    void nextAccountsOnAction(ActionEvent event) {

    }

    @FXML
    void previousAccountsOnAction(ActionEvent event) {

    }

    private void addAllSocialAccountsActionButtons() {
        colSocialAccountsActions.setMinWidth(200);
        colSocialAccountsActions.setPrefWidth(200);

        colSocialAccountsActions.setCellFactory(column -> new TableCell<SocialAccountsTbl, Void>() {

            private final Button btnView = new Button("View");
            private final Button btnEdit = new Button("Edit");
            private final Button btnDelete = new Button("Delete");

            private final HBox pane = new HBox(5);

            {
                pane.setAlignment(Pos.CENTER);
                pane.getChildren().addAll(btnView, btnEdit, btnDelete);

                btnView.setOnAction(event -> {
                    SocialAccountsTbl socialAccountsTbl = getTableView().getItems().get(getIndex());
                    Parent root = null;

                    try {
                        root = FXMLLoader.load(getClass().getResource("/view/SocialMediaAccountsOverview.fxml"));

                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }

                    StackPane container = (StackPane) btnView.getScene().lookup("#AdminDashBoardLoder");
                    container.getChildren().setAll(root);
                });

                btnEdit.setOnAction(event -> {
                    SocialAccountsTbl socialAccountsTbl = getTableView().getItems().get(getIndex());
                    Parent root = null;

                    try {
                        root = FXMLLoader.load(getClass().getResource("/view/EditSocialAccountForm.fxml"));

                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }

                    StackPane container = (StackPane) btnEdit.getScene().lookup("#AdminDashBoardLoder");
                    container.getChildren().setAll(root);
                });

                btnDelete.setOnAction(event -> {
                    FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/DeleteSocialMediaAccountPopup.fxml"));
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

    private void loadAllSocialAccountsTable() {
        ObservableList<SocialAccountsTbl> obList = FXCollections.observableArrayList(getAllSocialAccounts());
        tblSocialAccounts.setItems(obList);
    }

    private List<SocialAccountsTbl> getAllSocialAccounts() {

        List<SocialAccountsTbl> list = new ArrayList<>();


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

    // All Posts tab
    @FXML
    private Button addBtnPost;
    @FXML
    private Button btnExportPost;
    @FXML
    private Button btnFiltersPost;
    @FXML
    private Button btnNextPost;
    @FXML
    private Button btnPreviousPost;
    @FXML
    private ComboBox<?> cmbStatusPost;
    @FXML
    private ComboBox<?> cmbDateCategoryPost;
    @FXML
    private TableColumn<?, ?> colSocialPostsId;
    @FXML
    private TableColumn<?, ?> colSocialPostsCaption;
    @FXML
    private TableColumn<?, ?> colSocialPostsPlatform;
    @FXML
    private TableColumn<?, ?> colSocialPostsClient;
    @FXML
    private TableColumn<?, ?> colSocialPostsScheduled;
    @FXML
    private TableColumn<?, ?> colSocialPostsStatus;
    @FXML
    private TableColumn<PostTbl,Void> colSocialPostsActions;
    @FXML
    private Label lblRecordCountPost;
    @FXML
    private TableView<PostTbl> tblSocialPosts;
    @FXML
    private TextField txtSearchPost;

    @FXML
    void addPostOnAction(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/view/AddSocialPostForm.fxml"));
        StackPane container = (StackPane) addBtnPost.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);
    }

    @FXML
    void filtersPostOnAction(ActionEvent event) throws IOException {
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
    void exportPostOnAction(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/ExportPrint.fxml"));
        Parent root = loader.load();
        Stage stage = new Stage();
        Scene scene = new Scene(root);

        scene.getStylesheets().add(getClass().getResource("/css/base.css").toExternalForm());
        scene.getStylesheets().add(getClass().getResource("/css/lightTheme.css").toExternalForm());
        // scene.getStylesheets().add(getClass().getResource("/css/darkTheme.css").toExternalForm());

        stage.setScene(scene);
        stage.setTitle("Export / Print");
        //stage.initStyle(StageStyle.UNDECORATED);
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.setResizable(false);
        stage.showAndWait();
    }

    @FXML
    void previousPostOnAction(ActionEvent event) {

    }

    @FXML
    void nextPostOnAction(ActionEvent event) {

    }

    private void addAllPostActionButtons() {
        colSocialPostsActions.setMinWidth(200);
        colSocialPostsActions.setPrefWidth(200);

        colSocialPostsActions.setCellFactory(column -> new TableCell<PostTbl, Void>() {

            private final Button btnView = new Button("View");
            private final Button btnEdit = new Button("Edit");
            private final Button btnDelete = new Button("Delete");

            private final HBox pane = new HBox(5);

            {
                pane.setAlignment(Pos.CENTER);
                pane.getChildren().addAll(btnView, btnEdit, btnDelete);

                btnView.setOnAction(event -> {
                    PostTbl postTbl = getTableView().getItems().get(getIndex());
                    Parent root = null;

                    try {
                        root = FXMLLoader.load(getClass().getResource("/view/SocialMediaPostOverview.fxml"));

                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }

                    StackPane container = (StackPane) btnView.getScene().lookup("#AdminDashBoardLoder");
                    container.getChildren().setAll(root);
                });

                btnEdit.setOnAction(event -> {
                    PostTbl postTbl = getTableView().getItems().get(getIndex());
                    Parent root = null;

                    try {
                        root = FXMLLoader.load(getClass().getResource("/view/EditSocialPostForm.fxml"));

                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }

                    StackPane container = (StackPane) btnEdit.getScene().lookup("#AdminDashBoardLoder");
                    container.getChildren().setAll(root);
                });

                btnDelete.setOnAction(event -> {
                    FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/DeletePostPopup.fxml"));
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

    private void loadAllPostTable() {
        ObservableList<PostTbl> obList = FXCollections.observableArrayList(getAllSocialPosts());
        tblSocialPosts.setItems(obList);
    }

    private List<PostTbl> getAllSocialPosts() {

        List<PostTbl> list = new ArrayList<>();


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

    // Scheduled tab
    @FXML
    private TableView<PostTypesTbl> tblScheduled;
    @FXML
    private TableColumn<?, ?> colPost;
    @FXML
    private TableColumn<?, ?> colCampaign;
    @FXML
    private TableColumn<?, ?> colPlatform;
    @FXML
    private TableColumn<?, ?> colDate;
    @FXML
    private TableColumn<?, ?> colEngagement;
    @FXML
    private TableColumn<?, ?> colStatus;
    @FXML
    private TableColumn<PostTypesTbl,Void> colActions;
    @FXML
    private Button btnOpenCalendarScheduled;
    @FXML
    void openCalendarScheduledOnAction(ActionEvent event) {

    }

    private void addAllScheduledPostActionButtons() {
        colActions.setMinWidth(90);
        colActions.setPrefWidth(90);

        colActions.setCellFactory(column -> new TableCell<PostTypesTbl, Void>() {

            private final Button btnOpen = new Button("Open");

            private final HBox pane = new HBox(5);

            {
                pane.setAlignment(Pos.CENTER);
                pane.getChildren().addAll(btnOpen);

                btnOpen.setOnAction(event -> {
                    PostTypesTbl postTypesTbl = getTableView().getItems().get(getIndex());
                    Parent root = null;

                    try {
                        root = FXMLLoader.load(getClass().getResource("/view/SocialMediaPostOverview.fxml"));

                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }

                    StackPane container = (StackPane) btnOpen.getScene().lookup("#AdminDashBoardLoder");
                    container.getChildren().setAll(root);
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : pane);
            }
        });
    }

    private void loadAllScheduledPostTable() {
        ObservableList<PostTypesTbl> obList = FXCollections.observableArrayList(getAllScheduledPosts());
        tblScheduled.setItems(obList);
    }

    private List<PostTypesTbl> getAllScheduledPosts() {

        List<PostTypesTbl> list = new ArrayList<>();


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

    // Published tab
    @FXML
    private TableView<PostTypesTbl> tblPublished;
    @FXML
    private TableColumn<?, ?> colPostPublished;
    @FXML
    private TableColumn<?, ?> colCampaignPublished;
    @FXML
    private TableColumn<?, ?> colPlatformPublished;
    @FXML
    private TableColumn<?, ?> colDatePublished;
    @FXML
    private TableColumn<?, ?> colEngagementPublished;
    @FXML
    private TableColumn<?, ?> colStatusPublished;
    @FXML
    private TableColumn<PostTypesTbl,Void> colActionsPublished;
    @FXML
    private Button btnOpenCalendarPublished;

    @FXML
    void openCalendarPublishedOnAction(ActionEvent event) {

    }

    private void addAllPublishedPostActionButtons() {
        colActionsPublished.setMinWidth(90);
        colActionsPublished.setPrefWidth(90);

        colActionsPublished.setCellFactory(column -> new TableCell<PostTypesTbl, Void>() {

            private final Button btnOpen = new Button("Open");

            private final HBox pane = new HBox(5);

            {
                pane.setAlignment(Pos.CENTER);
                pane.getChildren().addAll(btnOpen);

                btnOpen.setOnAction(event -> {
                    PostTypesTbl postTypesTbl = getTableView().getItems().get(getIndex());
                    Parent root = null;

                    try {
                        root = FXMLLoader.load(getClass().getResource("/view/SocialMediaPostOverview.fxml"));

                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }

                    StackPane container = (StackPane) btnOpen.getScene().lookup("#AdminDashBoardLoder");
                    container.getChildren().setAll(root);
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : pane);
            }
        });
    }

    private void loadAllPublishedPostTable() {
        ObservableList<PostTypesTbl> obList = FXCollections.observableArrayList(getAllPublishedPosts());
        tblPublished.setItems(obList);
    }

    private List<PostTypesTbl> getAllPublishedPosts() {

        List<PostTypesTbl> list = new ArrayList<>();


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

    // Failed tab
    @FXML
    private TableView<PostTypesTbl> tblFailed;
    @FXML
    private TableColumn<?, ?> colPostFailed;
    @FXML
    private TableColumn<?, ?> colCampaignFailed;
    @FXML
    private TableColumn<?, ?> colPlatformFailed;
    @FXML
    private TableColumn<?, ?> colDateFailed;
    @FXML
    private TableColumn<?, ?> colEngagementFailed;
    @FXML
    private TableColumn<?, ?> colStatusFailed;
    @FXML
    private TableColumn<PostTypesTbl,Void> colActionsFailed;
    @FXML
    private Button btnOpenCalendarFailed;
    @FXML
    void openCalendarFailedOnAction(ActionEvent event) {

    }
    private void addAllFailedPostActionButtons() {
        colActionsFailed.setMinWidth(90);
        colActionsFailed.setPrefWidth(90);

        colActionsFailed.setCellFactory(column -> new TableCell<PostTypesTbl, Void>() {

            private final Button btnOpen = new Button("Open");

            private final HBox pane = new HBox(5);

            {
                pane.setAlignment(Pos.CENTER);
                pane.getChildren().addAll(btnOpen);

                btnOpen.setOnAction(event -> {
                    PostTypesTbl postTypesTbl = getTableView().getItems().get(getIndex());
                    Parent root = null;

                    try {
                        root = FXMLLoader.load(getClass().getResource("/view/SocialMediaPostOverview.fxml"));

                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }

                    StackPane container = (StackPane) btnOpen.getScene().lookup("#AdminDashBoardLoder");
                    container.getChildren().setAll(root);
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : pane);
            }
        });
    }

    private void loadAllFailedPostTable() {
        ObservableList<PostTypesTbl> obList = FXCollections.observableArrayList(getAllFailedPosts());
        tblFailed.setItems(obList);
    }

    private List<PostTypesTbl> getAllFailedPosts() {

        List<PostTypesTbl> list = new ArrayList<>();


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


    @Override
    public void initialize(URL location, ResourceBundle resources) {
        socialMediaTab.getSelectionModel().select(startTab);
        startTab = 0;


        // overview tab
        colAccountHealthAccount.setCellValueFactory(new PropertyValueFactory<>("accountName"));
        colAccountHealthPlatform.setCellValueFactory(new PropertyValueFactory<>("platform"));
        colAccountHealthCheck.setCellValueFactory(new PropertyValueFactory<>("lastCheckTime"));
        colAccountHealthStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        loadAccountHealthTable();
        addAccountHealthActionButtons();

        // Accounts tab
        colSocialAccountsId.setCellValueFactory(new PropertyValueFactory<>("accountId"));
        colSocialAccountsHandle.setCellValueFactory(new PropertyValueFactory<>("accountName"));
        colSocialAccountsPlatform.setCellValueFactory(new PropertyValueFactory<>("platform"));
        colSocialAccountsClient.setCellValueFactory(new PropertyValueFactory<>("client"));
        colSocialAccountsChecked.setCellValueFactory(new PropertyValueFactory<>("lastCheckedDateTime"));
        colSocialAccountsStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        loadAllSocialAccountsTable();
        addAllSocialAccountsActionButtons();

        // posts tab
        colSocialPostsId.setCellValueFactory(new PropertyValueFactory<>("postId"));
        colSocialPostsCaption.setCellValueFactory(new PropertyValueFactory<>("postCaption"));
        colSocialPostsPlatform.setCellValueFactory(new PropertyValueFactory<>("platform"));
        colSocialPostsClient.setCellValueFactory(new PropertyValueFactory<>("client"));
        colSocialPostsScheduled.setCellValueFactory(new PropertyValueFactory<>("ScheduledDate"));
        colSocialPostsStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        loadAllPostTable();
        addAllPostActionButtons();

        // Scheduled tab
        colPost.setCellValueFactory(new PropertyValueFactory<>("postCaption"));
        colCampaign.setCellValueFactory(new PropertyValueFactory<>("client"));
        colPlatform.setCellValueFactory(new PropertyValueFactory<>("platform"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("date"));
        colEngagement.setCellValueFactory(new PropertyValueFactory<>("engagement"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        loadAllScheduledPostTable();
        addAllScheduledPostActionButtons();

        // Published tab
        colPostPublished.setCellValueFactory(new PropertyValueFactory<>("postCaption"));
        colCampaignPublished.setCellValueFactory(new PropertyValueFactory<>("client"));
        colPlatformPublished.setCellValueFactory(new PropertyValueFactory<>("platform"));
        colDatePublished.setCellValueFactory(new PropertyValueFactory<>("date"));
        colEngagementPublished.setCellValueFactory(new PropertyValueFactory<>("engagement"));
        colStatusPublished.setCellValueFactory(new PropertyValueFactory<>("status"));
        loadAllPublishedPostTable();
        addAllPublishedPostActionButtons();

        // Failed tab
        colPostFailed.setCellValueFactory(new PropertyValueFactory<>("postCaption"));
        colCampaignFailed.setCellValueFactory(new PropertyValueFactory<>("client"));
        colPlatformFailed.setCellValueFactory(new PropertyValueFactory<>("platform"));
        colDateFailed.setCellValueFactory(new PropertyValueFactory<>("date"));
        colEngagementFailed.setCellValueFactory(new PropertyValueFactory<>("engagement"));
        colStatusFailed.setCellValueFactory(new PropertyValueFactory<>("status"));
        loadAllFailedPostTable();
        addAllFailedPostActionButtons();
    }
}
