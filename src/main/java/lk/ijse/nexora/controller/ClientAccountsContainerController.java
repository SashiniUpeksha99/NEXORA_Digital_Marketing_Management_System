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
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.stage.Modality;
import javafx.stage.Stage;
import lk.ijse.nexora.db.DBConnection;
import lk.ijse.nexora.model.Client;

import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class ClientAccountsContainerController implements Initializable {

    @FXML
    private Button btnAddClient;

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
    private TableColumn<Client, Void> colActions;

    @FXML
    private TableColumn<?, ?> colCampaignCount;

    @FXML
    private TableColumn<?, ?> colCompany;

    @FXML
    private TableColumn<?, ?> colContact;

    @FXML
    private TableColumn<?, ?> colEmail;

    @FXML
    private TableColumn<?, ?> colId;

    @FXML
    private TableColumn<?, ?> colIndustry;

    @FXML
    private TableColumn<?, ?> colManager;

    @FXML
    private TableColumn<?, ?> colPhone;

    @FXML
    private TableColumn<?, ?> colStatus;

    @FXML
    private Label lblRecordCount;

    @FXML
    private TableView<Client> tblClientAccounts;

    @FXML
    private TextField txtSearch;

    @FXML
    private BorderPane userAccountsContainer;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        colId.setCellValueFactory(new PropertyValueFactory<>("clientId"));
        colCompany.setCellValueFactory(new PropertyValueFactory<>("businessName"));
        colContact.setCellValueFactory(new PropertyValueFactory<>("contactName"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colPhone.setCellValueFactory(new PropertyValueFactory<>("phone"));
        //colIndustry.setCellValueFactory(new PropertyValueFactory<>(""));
        //colManager.setCellValueFactory(new PropertyValueFactory<>("active"));
        //colCampaignCount.setCellValueFactory(new PropertyValueFactory<>("active"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("active"));

        loadClientTable();
        addActionButtons();
    }

    @FXML
    void addClientOnAction(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/view/AddClientForm.fxml"));
        //Parent root = FXMLLoader.load(getClass().getResource("/view/ClientDetailsOverview.fxml"));

        StackPane container = (StackPane) btnAddClient.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);

    }

    public List<Client> getAllClients() {
        List<Client> clientList = new ArrayList<Client>();
        try {
            Connection conn = DBConnection.getInstance().getConnection();
            String query = "SELECT * FROM client";

            Statement stmt = conn.createStatement();
            ResultSet result = stmt.executeQuery(query);

            while(result.next()) {
//                int client_id = result.getInt("client_id");
//                int user_id = result.getInt("user_id");
//                String business_name = result.getString("business_name");
//                String  contact_name = result.getString("contact_name");
//                String email = result.getString("email");
//                String phone = result.getString("phone");
//                boolean active = result.getBoolean("active");

                //Client client = new Client(client_id,user_id, business_name,contact_name,, email,phone,active);
                Client client = new Client(1,1, "Floral pvt","saman", "floral@gmail.com","077",true);
                clientList.add(client);
            }
            stmt.close();

        } catch(SQLException e) {
            e.printStackTrace();
            System.out.println("Something went wrong!");
        }
        return clientList;
    }

    public void loadClientTable(){
        List<Client> clientList = getAllClients();
        ObservableList<Client> obList = FXCollections.observableArrayList(clientList);
        tblClientAccounts.setItems(obList);
    }

    private void addActionButtons() {
        colActions.setMinWidth(240);
        colActions.setPrefWidth(240);

        colActions.setCellFactory(column -> new TableCell<Client, Void>() {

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
                    Client client = getTableView().getItems().get(getIndex());

                    Parent root = null;
                    try {

                        root = FXMLLoader.load(getClass().getResource("/view/ClientDetailsOverview.fxml"));

                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }

                    StackPane container = (StackPane) btnView.getScene().lookup("#AdminDashBoardLoder");
                    container.getChildren().setAll(root);

                });

                btnEdit.setOnAction(event -> {
                    Client client = getTableView().getItems().get(getIndex());

                    Parent root = null;
                    try {

                        root = FXMLLoader.load(getClass().getResource("/view/EditClientForm.fxml"));

                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }

                    StackPane container = (StackPane) btnEdit.getScene().lookup("#AdminDashBoardLoder");
                    container.getChildren().setAll(root);

                });

                btnDelete.setOnAction(event -> {
                    FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/DeleteClientPopUp.fxml"));
                    Parent root = null;

                    try {
                        root = loader.load();
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }

                    Stage stage = new Stage();
                    Scene scene = new Scene(root);

                    // Base CSS
                    scene.getStylesheets().add(getClass().getResource("/css/base.css").toExternalForm());
                    // Default Light Theme
                    scene.getStylesheets().add(getClass().getResource("/css/lightTheme.css").toExternalForm());
                    // Dark Theme (when needed)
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
