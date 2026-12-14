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
import lk.ijse.nexora.db.DBConnection;
import lk.ijse.nexora.enums.UserRole;
import lk.ijse.nexora.model.User;

import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class UserAccountsContainerController implements Initializable {

    @FXML
    private Button btnAddUser;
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
    private TableColumn<User,Void > colActions;
    @FXML
    private TableColumn<User, Integer> colId;
    @FXML
    private TableColumn<User, Boolean> colLastActive;
    @FXML
    private TableColumn<User, UserRole> colRole;
    @FXML
    private TableColumn<?, ?> colStaffPreset;
    @FXML
    private TableColumn<User, Boolean> colStatus;
    @FXML
    private TableColumn<User, String> colUser;
    @FXML
    private Label lblRecordCount;
    @FXML
    private TableView<User> tblUserAccounts;
    @FXML
    private TextField txtSearch;

    @Override
    public void initialize (URL location, ResourceBundle resources) {
        colId.setCellValueFactory(new PropertyValueFactory<>("userId"));
        colUser.setCellValueFactory(new PropertyValueFactory<>("username"));
        colRole.setCellValueFactory(new PropertyValueFactory<>("role"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("active"));

        loadUserTable();
        addActionButtons();
    }

    @FXML
    void addUserOnAction(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/view/AddUserForm.fxml"));
        StackPane container = (StackPane) btnAddUser.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);
    }

    public  List<User> getAllUsers() {
        List<User> userList = new ArrayList<User>();
        try {
            Connection conn = DBConnection.getInstance().getConnection();
            String query = "SELECT * FROM user";

            Statement stmt = conn.createStatement();
            ResultSet result = stmt.executeQuery(query);

            while(result.next()) {
                int user_id = result.getInt("user_id");
                String username = result.getString("username");
                String password_hash = result.getString("password_hash");
                UserRole role = UserRole.valueOf(result.getString("role"));
                String email = result.getString("email");
                String phone = result.getString("phone");
                boolean active = result.getBoolean("active");

                User user = new User(user_id, username, password_hash, role, email,phone,active);
                userList.add(user);
            }
            stmt.close();

        } catch(SQLException e) {
            e.printStackTrace();
            System.out.println("Something went wrong!");
        }
        return userList;
    }

    public void loadUserTable(){
        List<User> cusList = getAllUsers();
        ObservableList<User> obList = FXCollections.observableArrayList(cusList);
        tblUserAccounts.setItems(obList);
    }

    private void addActionButtons() {
        colActions.setMinWidth(240);
        colActions.setPrefWidth(240);

        colActions.setCellFactory(column -> new TableCell<User, Void>() {

            private final Button btnView = new Button("View");
            private final Button btnEdit = new Button("Edit");
            private final Button btnDelete = new Button("Delete");

            private final HBox pane = new HBox(5);

            {
                pane.setAlignment(Pos.CENTER);
                pane.getChildren().addAll(
                        btnView,
                        btnEdit,
                        btnDelete
                );

                btnView.setOnAction(event -> {
                    User user = getTableView().getItems().get(getIndex());

                    Parent root = null;
                    try {

                        root = FXMLLoader.load(getClass().getResource("/view/UserDetailsOverview.fxml"));

                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }

                    StackPane container = (StackPane) btnView.getScene().lookup("#AdminDashBoardLoder");
                    container.getChildren().setAll(root);

                });

                btnEdit.setOnAction(event -> {
                    User user = getTableView().getItems().get(getIndex());

                    Parent root = null;
                    try {

                        root = FXMLLoader.load(getClass().getResource("/view/EditUserForm.fxml"));

                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }

                    StackPane container = (StackPane) btnEdit.getScene().lookup("#AdminDashBoardLoder");
                    container.getChildren().setAll(root);

                });

                btnDelete.setOnAction(event -> {
                    User user = getTableView().getItems().get(getIndex());

                    FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/DeleteUserPopUp.fxml"));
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
                    // scene.getStylesheets().add(getClass().getResource("/css/darkTheme.css").toExternalForm());

                    stage.setScene(scene);
                    stage.setTitle("Export / Print");
                    //stage.initStyle(StageStyle.UNDECORATED);
                    stage.initModality(Modality.APPLICATION_MODAL);
                    stage.setResizable(false);
                    stage.showAndWait();
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);

                if (empty) {
                    setGraphic(null);
                } else {
                    setGraphic(pane);
                }
            }
        });
    }
}
