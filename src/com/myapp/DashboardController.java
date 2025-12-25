package com.myapp;

import java.io.IOException;
import java.time.LocalTime;
import java.util.Optional;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class DashboardController {

    private EmployeeArray companyEmployees;
    private Admin admin;
    private LogsList logs;

    @FXML
    private StackPane contentArea;

    @FXML
    private AnchorPane dashboardPane;

    @FXML
    private Button btnDashboard;
    @FXML
    private Button btnRecords;
    @FXML
    private Button btnChange;

    @FXML
    private TableView<Log> mainTable;

    @FXML
    private TableColumn<Log, String> idCol;
    @FXML
    private TableColumn<Log, String> nameCol;
    @FXML
    private TableColumn<Log, String> deptCol;
    @FXML
    private TableColumn<Log, String> timeInCol;
    @FXML
    private TableColumn<Log, String> timeOutCol;
    @FXML
    private TableColumn<Log, String> statusCol;

    private ObservableList<Log> logsList = FXCollections.observableArrayList();

    @FXML
    private void initialize() {
        // Bind table columns to Employee fields
        idCol.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().id));
        nameCol.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().name));
        deptCol.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().department));
        timeInCol.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().timeIn));
        timeOutCol.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().timeOut));
        statusCol.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().status));

        // Set the ObservableList to the TableView
        mainTable.setItems(logsList);
    }

    private void loadLogsToTable() {
        logsList.clear();

        if (logs == null || logs.head == null)
            return;

        Log curr = logs.head;
        while (curr != null) {
            logsList.add(curr);
            curr = curr.nextLog;
        }
    }

    public void refreshTable() {
        logsList.clear();

        if (logs == null || logs.head == null)
            return;

        Log curr = logs.head;
        while (curr != null) {
            logsList.add(curr);
            curr = curr.nextLog;
        }
    }

    public void setEmployeeData(EmployeeArray data) {
        this.companyEmployees = data;
    }

    public void setAdmin(Admin admin) {
        this.admin = admin;
    }

    public void setLog(LogsList logs) {
        this.logs = logs;
        loadLogsToTable();
    }

    @FXML
    private Label totalEmployees;
    @FXML
    private Label onTime;
    @FXML
    private Label lates;

    public void loadDashboardStats() {
        totalEmployees.setText(String.valueOf(companyEmployees.numberOfEmployees));
        onTime.setText(countOnTime());
        lates.setText(countLates());
    }

    private String countOnTime() {
        LocalTime t1 = LocalTime.parse("08:30:00");
        
        int count = 0;
        Log curr = logs.head;
        for (int i = 0; i < logs.size(); i++) {
            LocalTime t2 = LocalTime.parse(curr.timeIn);
            if (t1.isAfter(t2)) {
                count++;
            }
        }
        return Integer.toString(count);
    }

    private String countLates() {
        LocalTime t1 = LocalTime.parse("08:30:00");
        
        int count = 0;
        Log curr = logs.head;
        for (int i = 0; i < logs.size(); i++) {
            LocalTime t2 = LocalTime.parse(curr.timeIn);
            if (t2.isAfter(t1)) {
                count++;
            }
        }
        return Integer.toString(count);
    }

    @FXML
    private void handleNavClick(ActionEvent event) {
        loadDashboardStats();
        refreshTable();
        System.out.println(logs.size());
        Button clickedButton = (Button) event.getSource();
        String buttonId = clickedButton.getId();

        String fxmlFile = null;
        if (buttonId.equals("btnDashboard")) {
            contentArea.getChildren().clear();
            contentArea.getChildren().add(dashboardPane);
            return;
        } else if (buttonId.equals("btnRecords")) {
            fxmlFile = "/Manage.fxml";
        } else if (buttonId.equals("btnChange")) {
            loadChangePass();
        }

        if (fxmlFile != null) {
            try {
                contentArea.getChildren().clear();
                FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlFile));
                Pane newView = loader.load();
                ManageController mngctrl = loader.getController();
                mngctrl.setEmployeeData(companyEmployees);
                contentArea.getChildren().add(newView);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    private void loadChangePass() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/ChangePassword.fxml"));
            Parent root = loader.load();
            ChangePasswordController chngctrl = loader.getController();
            chngctrl.setAdmin(admin);
            Stage popupStage = new Stage();
            popupStage.initModality(Modality.APPLICATION_MODAL);
            popupStage.setScene(new Scene(root));
            popupStage.showAndWait();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private MainController mainController;

    public void setMainController(MainController mainController) {
        this.mainController = mainController;
    }

    @FXML
    private void handleSignOut(ActionEvent event) {
        Alert alert = new Alert(AlertType.CONFIRMATION);
        alert.setTitle("Confirm Log Out");
        alert.setHeaderText("Go Back");
        alert.setContentText("Are you sure you want to log out of admin panel?");

        Optional<ButtonType> result = alert.showAndWait();

        if (result.isPresent() && result.get() == ButtonType.OK) {
            try {
                mainController.signOut();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

}
