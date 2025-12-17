package com.myapp;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import javafx.animation.PauseTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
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
    private LogsList logs;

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
    private RadioButton timeInRadio;
    @FXML
    private RadioButton timeOutRadio;

    @FXML
    private void initialize() {
        companyEmployees = new EmployeeArray(1);
        admin = new Admin();
        logs = new LogsList();
    }

    @FXML
    private void handleEnterKey(ActionEvent event) {

        // 1️⃣ Validate input FIRST
        String id = idNumberText.getText();
        if (id == null || id.isBlank())
            return;

        // 2️⃣ Search once
        Employee employee = companyEmployees.searchEmployee(id);
        if (employee.name.equals("")) {
            nameLabel.setText("No matched id");
            clearAfterDelay();
            return;
        }

        int logIndex = logs.searchLog(id);

        // 3️⃣ TIME-IN logic
        if (timeInRadio.isSelected()) {
            // already timed in and not timed out yet
            if (logIndex != -1)
                return;

            String timeIn = LocalDateTime.now()
                    .format(DateTimeFormatter.ofPattern("HH:mm:ss"));

            Log newLog = new Log(
                    employee.id,
                    employee.name,
                    employee.department,
                    timeIn,
                    "",
                    "On Time");

            logs.addLog(newLog);
            updateUI(newLog);
        }

        // 4️⃣ TIME-OUT logic
        else if (timeOutRadio.isSelected()) {
            // must have an existing log
            if (logIndex == -1)
                return;

            Log curr = logs.getAt(logIndex);
            if (curr == null || !curr.timeOut.isEmpty())
                return;

            curr.timeOut = LocalDateTime.now()
                    .format(DateTimeFormatter.ofPattern("HH:mm:ss"));

            updateUI(curr);
        }

        clearAfterDelay();
    }

    private void updateUI(Log log) {
        nameLabel.setText(log.name);
        dateLabel.setText("Date: " + LocalDate.now());
        timeInLabel.setText("Time In: " + log.timeIn);
        timeOutLabel.setText("Time Out: " + log.timeOut);
        departmentLabel.setText("Department: " + log.department);
        statusLabel.setText("Status: " + log.status);
    }

    private void clearAfterDelay() {
        PauseTransition pause = new PauseTransition(Duration.seconds(5));
        pause.setOnFinished(e -> {
            idNumberText.clear();
            nameLabel.setText("");
            dateLabel.setText("Date:");
            timeInLabel.setText("Time In:");
            timeOutLabel.setText("Time Out:");
            departmentLabel.setText("Department:");
            statusLabel.setText("Status:");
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