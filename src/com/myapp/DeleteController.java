package com.myapp;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class DeleteController {
    private EmployeeArray companyEmployees;

    public void setEmployeeData(EmployeeArray data) {
        this.companyEmployees = data;
    }

    @FXML
    private TextField removeIdText;
    @FXML
    private Label errorLabel;

    @FXML
    private void handleDeleteBtn(ActionEvent event) {
        if (!companyEmployees.searchEmployee(removeIdText.getText()).name.equals("")) {
            companyEmployees.deleteEmployee(removeIdText.getText());
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.close();
        } else {
            errorLabel.setText("No ID was found");
        }
    }
}