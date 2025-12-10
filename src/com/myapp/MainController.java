package com.myapp;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;

import java.io.IOException;

public class MainController {

    @FXML
    private StackPane contentArea; // This is the fx:id from your FXML

    @FXML
    private AnchorPane dashboardPane; // The initial pane to manage visibility

    // You can also get references to your buttons if needed, though not strictly necessary for the switch
    @FXML
    private Button btnDashboard;
    @FXML
    private Button btnManage;
    // ... other buttons

    /**
     * Handles the click event for all navigation buttons in the sidebar.
     */
    @FXML
    private void handleNavClick(ActionEvent event) {
        // 1. Determine which button was clicked
        Button clickedButton = (Button) event.getSource();
        String buttonId = clickedButton.getId();

        // 2. Define the FXML file to load based on the button clicked
        String fxmlFile = null;
        if (buttonId.equals("btnDashboard")) {
            // Dashboard is already loaded or is a special case
            // In this setup, we just ensure only the dashboardPane is visible
            contentArea.getChildren().clear();
            contentArea.getChildren().add(dashboardPane);
            return;
        } else if (buttonId.equals("btnManage")) {
            fxmlFile = "/ManageView.fxml"; // Assuming you have a ManageView.fxml
        } else if (buttonId.equals("btnRecords")) {
            fxmlFile = "RecordsView.fxml"; // Assuming you have a RecordsView.fxml
        } else if (buttonId.equals("btnHistory")) {
            fxmlFile = "HistoryView.fxml"; // Assuming you have a HistoryView.fxml
        }
        
        // You would also update the style of the buttons here
        // e.g., to highlight the currently selected button.

        // 3. Load the new FXML content and replace the StackPane's children
        if (fxmlFile != null) {
            try {
                // Clear existing content
                contentArea.getChildren().clear();
                
                // Load the new FXML file
                Pane newView = FXMLLoader.load(getClass().getResource(fxmlFile));
                
                // Add the new view to the content area
                contentArea.getChildren().add(newView);
            } catch (IOException e) {
                System.err.println("Failed to load FXML: " + fxmlFile);
                e.printStackTrace();
            }
        }
    }

    // Optional: Initialization logic to ensure the dashboard is the first view displayed
    @FXML
    private void initialize() {
        // You might want to remove the dashboardPane from the contentArea's children
        // and re-add it in handleNavClick to ensure consistent behavior, 
        // but for your current FXML it's fine as a static child.
    }
}