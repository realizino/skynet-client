package com.cyberdyne.skynet.skynetdesktop.Controllers;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;

public class StartController
{

    private double xOffset = 0;
    private double yOffset = 0;



    @FXML
    private void OnClickOnCloseButton(ActionEvent event) {
        // Close the application
        Platform.exit();
    }

    @FXML
    private void onMousePressed(MouseEvent event) {
        // Store initial mouse position
        xOffset = event.getSceneX();
        yOffset = event.getSceneY();
    }

    @FXML
    private void onMouseDragged(MouseEvent event) {
        // Get the stage (window)
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

        // Set new position based on mouse movement
        stage.setX(event.getScreenX() - xOffset);
        stage.setY(event.getScreenY() - yOffset);
    }

}