package com.myapp;

import java.io.IOException;
import java.util.Optional;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;

public class DashboardController {

    private EmployeeArray companyEmployees;

    @FXML
    private StackPane contentArea;

    @FXML
    private AnchorPane dashboardPane;

    @FXML
    private Button btnDashboard;
    @FXML
    private Button btnRecords;
    @FXML
    private Button btnHistory;

    public void setEmployeeData(EmployeeArray data) {
        this.companyEmployees = data;
    }

    @FXML
    private Label totalEmployees;
    @FXML
    private Label onTime;
    @FXML
    private Label lates;
    
    private int onTimeCount = 0;
    private int latesCount = 0;

    private void loadDashboardStats() {
        totalEmployees.setText(String.valueOf(companyEmployees.numberOfEmployees));
        onTime.setText(String.valueOf(onTimeCount));
        lates.setText(String.valueOf(latesCount));
    }

    @FXML
    private void handleNavClick(ActionEvent event) {
        Button clickedButton = (Button) event.getSource();
        String buttonId = clickedButton.getId();

        String fxmlFile = null;
        if (buttonId.equals("btnDashboard")) {
            contentArea.getChildren().clear();
            contentArea.getChildren().add(dashboardPane);
            return;
        } else if (buttonId.equals("btnRecords")) {
            fxmlFile = "/Manage.fxml";
        } else if (buttonId.equals("btnHistory")) {
            fxmlFile = "/History.fxml";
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
