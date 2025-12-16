package com.myapp;

import java.io.IOException;

import javafx.animation.PauseTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.util.Duration;

public class MainController {
    private EmployeeArray companyEmployees;
    private Admin admin;

    @FXML
    private BorderPane mainPane;
    @FXML
    private AnchorPane loginPane;
    @FXML
    private TextField idNumberText;
    @FXML
    private Label nameLabel;
    @FXML
    private Label dateLabel;
    @FXML
    private Label timeInLabel;
    @FXML
    private Label timeOutLabel;
    @FXML
    private Label departmentLabel;
    @FXML
    private Label statusLabel;

    @FXML
    private void initialize() {
        companyEmployees = new EmployeeArray(1);
        admin = new Admin();
    }

    @FXML
    private void handleEnterKey(ActionEvent event) {
        String id = idNumberText.getText();
        Employee currentEmployee = companyEmployees.searchEmployee(id);
        System.out.println(companyEmployees);
        if(id.equals(""))
            return;
        if (!currentEmployee.id.equals("")) {
            nameLabel.setText(currentEmployee.name);
        } else {
            nameLabel.setText("No matched id");
        }
        PauseTransition pause = new PauseTransition(Duration.seconds(2));
        pause.setOnFinished(e -> {
            idNumberText.clear();
            nameLabel.setText("");
            dateLabel.setText("Date: ");
            timeInLabel.setText("Time In: ");
            timeOutLabel.setText("Time Out: ");
            departmentLabel.setText("Department: ");
            statusLabel.setText("Status: ");
        });
        pause.play();
    }

    @FXML
    private void handleAdminBtn(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/AdminLogin.fxml"));
            Parent root = loader.load();

            LogInController loginCtrl = loader.getController();
            loginCtrl.setAdmin(admin);
            Stage popupStage = new Stage();
            popupStage.initModality(Modality.APPLICATION_MODAL);
            popupStage.setScene(new Scene(root));
            popupStage.showAndWait(); 

            if (loginCtrl.isLoginSuccessful()) {
                loadDashboard();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void loadDashboard() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/Dashboard.fxml"));
            Pane newView = loader.load();
            DashboardController dctrl = loader.getController();
            dctrl.setMainController(this);
            dctrl.setEmployeeData(companyEmployees);
            mainPane.setCenter(newView);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void signOut() {
        mainPane.setCenter(loginPane);
    }
}