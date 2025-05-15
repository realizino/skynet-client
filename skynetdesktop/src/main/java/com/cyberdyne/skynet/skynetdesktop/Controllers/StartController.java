package com.cyberdyne.skynet.skynetdesktop.Controllers;

import com.cyberdyne.skynet.skynetdesktop.Models.Connectin_Models;
import com.cyberdyne.skynet.skynetdesktop.Service.KeyCoder.KeyCoder;
import com.cyberdyne.skynet.skynetdesktop.Service.StorageToken.StorageToken;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import com.jfoenix.controls.*;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.net.URL;
import java.util.ResourceBundle;

public class StartController implements Initializable
{

    private double xOffset = 0;
    private double yOffset = 0;

    @FXML
    JFXTextField ConnectionValueTextInput;

    @FXML
    StackPane DialogStackPanel;

    @FXML
    JFXCheckBox CheckDontRememberToken;

    @FXML
    private void OnClickGetConnectButtonClickEvent(ActionEvent event)
    {
        try
        {
            if(CheckDontRememberToken.isSelected())
            {
                Connectin_Models code = KeyCoder.KeyDecode(ConnectionValueTextInput.getText());
                //new StorageToken().AddNewConnectionValue(ConnectionValueTextInput.getText());
            }
            else
            {
                Connectin_Models code = KeyCoder.KeyDecode(ConnectionValueTextInput.getText());
                new StorageToken().AddNewConnectionValue(ConnectionValueTextInput.getText());
            }
        }
        catch (Exception e)
        {
            DialogStackPanel.setDisable(false);
            JFXDialogLayout content = new JFXDialogLayout();
            content.setHeading(new Label("Error"));
            content.setBody(new Text("The input value is incorrect."));

            JFXButton closeButton = new JFXButton("OK");
            JFXDialog dialog = new JFXDialog(DialogStackPanel, content, JFXDialog.DialogTransition.CENTER);
            closeButton.setOnAction(new EventHandler<ActionEvent>() {
                @Override
                public void handle(ActionEvent event) {
                    DialogStackPanel.setDisable(true);
                    dialog.close();
                }
            });

            content.setActions(closeButton);
            dialog.setOverlayClose(false);
            dialog.show();
        }
    }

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

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle)
    {
        String StoragedToken=new StorageToken().ReadConnectionValue();
        ConnectionValueTextInput.setText(StoragedToken);

    }

}