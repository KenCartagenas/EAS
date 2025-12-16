package com.myapp;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;

public class RegisterController {
    @FXML
    private TextField newNameText;
    @FXML
    private TextField newDepartmentText;
    @FXML
    private Label newIdLabel;

    private EmployeeArray companyEmployees;

    public void setEmployeeData(EmployeeArray data) {
        this.companyEmployees = data;
        initializeIdLabel();
    }
    
    private void initializeIdLabel() {
        newIdLabel.setText("E" + (companyEmployees.numberOfEmployees + 1));
    }

    @FXML
    private void handleAddNewEmployee(ActionEvent event) {
        String newName = newNameText.getText();
        String newDepartment = newDepartmentText.getText();
        if(!newName.equals("") && !newDepartment.equals("")) {
            companyEmployees.addEmployee(newName, newDepartment);
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.close();
        }
    }
}