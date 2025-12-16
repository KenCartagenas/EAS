package com.myapp;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class LogInController {
    @FXML
    private TextField usernameText;
    @FXML
    private TextField passwordText;
    @FXML
    private Label errorLabel;
    
    private boolean LoginSuccessful;
    private Admin admin;

    public void setAdmin(Admin admin) {
        this.admin = admin;
    }

    @FXML
    private void handleLogIn(ActionEvent event) {
        if (admin.isCredentialsCorrect(usernameText.getText(), passwordText.getText())) {
            LoginSuccessful = true;
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.close();
        } else {
            LoginSuccessful = false;
            errorLabel.setText("Wrong Password!");
        }
    }

    public boolean isLoginSuccessful() {
        return LoginSuccessful;
    }
}
