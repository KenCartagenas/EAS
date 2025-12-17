package com.myapp;

import java.io.IOException;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class ManageController {
    @FXML
    private TableView<Employee> employeeTable;

    @FXML
    private TableColumn<Employee, String> idcol;
    @FXML
    private TableColumn<Employee, String> namecol;
    @FXML
    private TableColumn<Employee, String> deptcol;
    @FXML
    private TableColumn<Employee, Integer> attcol;
    @FXML
    private TableColumn<Employee, Integer> abscol;
    @FXML
    private TableColumn<Employee, Integer> latescol;

    private ObservableList<Employee> employeeList = FXCollections.observableArrayList();
    private EmployeeArray companyEmployees;
    public void setEmployeeData(EmployeeArray data) {
        this.companyEmployees = data;
        loadEmployeesToTable();
    }

    private void loadEmployeesToTable() {
        employeeList.clear(); // optional: clear old data
        for (int i = 0; i < companyEmployees.numberOfEmployees; i++) {
            Employee e = companyEmployees.employees[i];
            if (e != null) employeeList.add(e);
        }
    }

    @FXML
    private void initialize() {
        // Bind table columns to Employee fields
        idcol.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().id));
        namecol.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().name));
        deptcol.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().department));
        attcol.setCellValueFactory(cellData -> new SimpleIntegerProperty(cellData.getValue().attendance).asObject());
        abscol.setCellValueFactory(cellData -> new SimpleIntegerProperty(cellData.getValue().absences).asObject());
        latescol.setCellValueFactory(cellData -> new SimpleIntegerProperty(cellData.getValue().late).asObject());


        // Set the ObservableList to the TableView
        employeeTable.setItems(employeeList);
    }

    public void refreshTable() {
        employeeList.clear();
        for (int i = 0; i < companyEmployees.numberOfEmployees; i++) {
            Employee e = companyEmployees.employees[i];
            if (e != null) employeeList.add(e);
        }
    }

    @FXML
    private void handleAddEmployeePop(ActionEvent e) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/Register.fxml"));
            Parent root = loader.load();

            RegisterController regctrl = loader.getController();
            regctrl.setEmployeeData(this.companyEmployees);

            Stage popupStage = new Stage();
            popupStage.initModality(Modality.APPLICATION_MODAL);
            popupStage.setScene(new Scene(root));
            popupStage.showAndWait(); 
            refreshTable();

        } catch (IOException event) {
            event.printStackTrace();
        }
    }

    @FXML
    private void handleDeleteEmployeePop(ActionEvent e) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/Delete.fxml"));
            Parent root = loader.load();

            DeleteController delcrtl = loader.getController();
            delcrtl.setEmployeeData(this.companyEmployees);

            Stage popupStage = new Stage();
            popupStage.initModality(Modality.APPLICATION_MODAL);
            popupStage.setScene(new Scene(root));
            popupStage.showAndWait(); 
            refreshTable();
        } catch (IOException event) {
            event.printStackTrace();
        }
    }
}
