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
import lk.ijse.nexora.model.tbl.ProjectTbl;
import lk.ijse.nexora.model.tbl.TaskTbl;

import java.io.IOException;
import java.net.URL;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class ProjectAndTaskContainerController implements Initializable {
    public static int startTab = 0;
    @FXML
    private TabPane projectTaskTab;

    // board tab

    // project tab
    @FXML
    private Button btnAddProject;
    @FXML
    private Button btnExportProject;
    @FXML
    private Button btnFiltersProject;
    @FXML
    private Button btnNextProject;
    @FXML
    private Button btnPreviousProject;
    @FXML
    private ComboBox<?> cmbDateCategoryProject;
    @FXML
    private ComboBox<?> cmbStatusProject;
    @FXML
    private TableColumn<ProjectTbl,Void> colProjectsActions;
    @FXML
    private TableColumn<?, ?> colProjectsClient;
    @FXML
    private TableColumn<?, ?> colProjectsDeadline;
    @FXML
    private TableColumn<?, ?> colProjectsId;
    @FXML
    private TableColumn<?, ?> colProjectsManager;
    @FXML
    private TableColumn<?, ?> colProjectsProject;
    @FXML
    private TableColumn<?, ?> colProjectsStatus;
    @FXML
    private Label lblRecordCountProject;
    @FXML
    private TableView<ProjectTbl> tblProjects;
    @FXML
    private TextField txtSearchProject;

    @FXML
    void addProjectOnAction(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/view/AddProjectForm.fxml"));
        StackPane container = (StackPane) btnAddProject.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);
    }

    @FXML
    void exportProjectOnAction(ActionEvent event) throws IOException {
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
    void filtersProjectOnAction(ActionEvent event) throws IOException {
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
    void nextOnProjectAction(ActionEvent event) {

    }

    @FXML
    void previousProjectOnAction(ActionEvent event) {

    }

    private void addProjectActionButtons() {
        colProjectsActions.setMinWidth(200);
        colProjectsActions.setPrefWidth(200);

        colProjectsActions.setCellFactory(column -> new TableCell<ProjectTbl, Void>() {

            private final Button btnView = new Button("View");
            private final Button btnEdit = new Button("Edit");
            private final Button btnDelete = new Button("Delete");

            private final HBox pane = new HBox(5);

            {
                pane.setAlignment(Pos.CENTER);
                pane.getChildren().addAll(btnView, btnEdit, btnDelete);

                btnView.setOnAction(event -> {
                    ProjectTbl projectTbl = getTableView().getItems().get(getIndex());
                    Parent root = null;

                    try {
                        root = FXMLLoader.load(getClass().getResource("/view/ProjectOverview.fxml"));

                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }

                    StackPane container = (StackPane) btnView.getScene().lookup("#AdminDashBoardLoder");
                    container.getChildren().setAll(root);
                });

                btnEdit.setOnAction(event -> {
                    ProjectTbl projectTbl = getTableView().getItems().get(getIndex());
                    Parent root = null;

                    try {
                        root = FXMLLoader.load(getClass().getResource("/view/EditProjectForm.fxml"));

                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }

                    StackPane container = (StackPane) btnEdit.getScene().lookup("#AdminDashBoardLoder");
                    container.getChildren().setAll(root);
                });

                btnDelete.setOnAction(event -> {
                    FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/DeleteProjectPopup.fxml"));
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

    private void loadAllProjectsTable() {
        ObservableList<ProjectTbl> obList = FXCollections.observableArrayList(getAllProjectsTable());
        tblProjects.setItems(obList);
        lblRecordCountProject.setText(obList.size() + " records | Page 1 of 1");
    }

    private List<ProjectTbl> getAllProjectsTable() {
        List<ProjectTbl> list = new ArrayList<>();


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

    // task tab
    @FXML
    private Button btnAddTask;
    @FXML
    private Button btnExportTask;
    @FXML
    private Button btnFiltersTask;
    @FXML
    private Button btnNextTask;
    @FXML
    private Button btnPreviousTask;
    @FXML
    private ComboBox<?> cmbDateCategoryTask;
    @FXML
    private ComboBox<?> cmbStatusTask;
    @FXML
    private TextField txtSearchTask;
    @FXML
    private TableColumn<TaskTbl,Void> colTasksActions;
    @FXML
    private TableColumn<?, ?> colTasksAssignee;
    @FXML
    private TableColumn<?, ?> colTasksDue;
    @FXML
    private TableColumn<?, ?> colTasksId;
    @FXML
    private TableColumn<?, ?> colTasksProject;
    @FXML
    private TableColumn<?, ?> colTasksStatus;
    @FXML
    private TableColumn<?, ?> colTasksTask;
    @FXML
    private TableView<TaskTbl> tblTasks;
    @FXML
    private Label lblRecordCountTask;

    @FXML
    void addTaskOnAction(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/view/AddTaskForm.fxml"));
        StackPane container = (StackPane) btnAddTask.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);
    }

    @FXML
    void exportTaskOnAction(ActionEvent event) throws IOException {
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
    void filtersTaskOnAction(ActionEvent event) throws IOException {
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
    void nextOnTaskAction(ActionEvent event) {

    }

    @FXML
    void previousTaskOnAction(ActionEvent event) {
    }

    private void addTaskActionButtons() {
        colTasksActions.setMinWidth(200);
        colTasksActions.setPrefWidth(200);

        colTasksActions.setCellFactory(column -> new TableCell<TaskTbl, Void>() {

            private final Button btnView = new Button("View");
            private final Button btnEdit = new Button("Edit");
            private final Button btnDelete = new Button("Delete");

            private final HBox pane = new HBox(5);

            {
                pane.setAlignment(Pos.CENTER);
                pane.getChildren().addAll(btnView, btnEdit, btnDelete);

                btnView.setOnAction(event -> {
                    TaskTbl taskTbl = getTableView().getItems().get(getIndex());
                    Parent root = null;

                    try {
                        root = FXMLLoader.load(getClass().getResource("/view/TaskDetailsOverview.fxml"));

                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }

                    StackPane container = (StackPane) btnView.getScene().lookup("#AdminDashBoardLoder");
                    container.getChildren().setAll(root);
                });

                btnEdit.setOnAction(event -> {
                    TaskTbl taskTbl = getTableView().getItems().get(getIndex());
                    Parent root = null;

                    try {
                        root = FXMLLoader.load(getClass().getResource("/view/EditTaskForm.fxml"));

                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }

                    StackPane container = (StackPane) btnEdit.getScene().lookup("#AdminDashBoardLoder");
                    container.getChildren().setAll(root);
                });

                btnDelete.setOnAction(event -> {
                    FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/DeleteTask.fxml"));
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

    private void loadAllTaskTable() {
        ObservableList<TaskTbl> obList = FXCollections.observableArrayList(getAllTasksTable());
        tblTasks.setItems(obList);
        lblRecordCountTask.setText(obList.size() + " records | Page 1 of 1");
    }

    private List<TaskTbl> getAllTasksTable() {
        List<TaskTbl> list = new ArrayList<>();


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
        projectTaskTab.getSelectionModel().select(startTab);
        startTab = 0;

        // project Tab
        colProjectsId.setCellValueFactory(new PropertyValueFactory<>("projectId"));
        colProjectsProject.setCellValueFactory(new PropertyValueFactory<>("projectName"));
        colProjectsClient.setCellValueFactory(new PropertyValueFactory<>("clientName"));
        colProjectsManager.setCellValueFactory(new PropertyValueFactory<>("managerName"));
        colProjectsDeadline.setCellValueFactory(new PropertyValueFactory<>("deadline"));
        colProjectsStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        loadAllProjectsTable();
        addProjectActionButtons();

        // task Tab
        colTasksId.setCellValueFactory(new PropertyValueFactory<>("taskId"));
        colTasksTask.setCellValueFactory(new PropertyValueFactory<>("taskName"));
        colTasksProject.setCellValueFactory(new PropertyValueFactory<>("projectName"));
        colTasksAssignee.setCellValueFactory(new PropertyValueFactory<>("assignee"));
        colTasksDue.setCellValueFactory(new PropertyValueFactory<>("dueDate"));
        colTasksStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        loadAllTaskTable();
        addTaskActionButtons();
    }
}

