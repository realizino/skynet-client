package com.cyberdyne.skynet.skynetdesktop.Controllers;

import com.cyberdyne.skynet.skynetdesktop.Config.Config;
import com.cyberdyne.skynet.skynetdesktop.Models.Connectin_Models;
import com.cyberdyne.skynet.skynetdesktop.Service.KeyCoder.KeyCoder;
import com.cyberdyne.skynet.skynetdesktop.Service.StorageToken.StorageToken;
import com.cyberdyne.skynet.skynetdesktop.Service.VPN.Functions.VPNForward;
import com.jfoenix.controls.*;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import java.net.URL;
import java.util.ResourceBundle;

public class MainPageController implements Initializable
{

    private double xOffset = 0;
    private double yOffset = 0;

    @FXML
    StackPane DialogStackPanel;

    @FXML
    JFXButton ConnectButtonMainPage;

    @FXML
    JFXButton CloseButtonMainPage;

    @FXML
    Label MainPageBottomLabel;

    Thread VPNTask;

    VPNForward VPN;

    @FXML
    private void OnClickOnConnectButton(ActionEvent event)
    {
        if(ConnectButtonMainPage.getText().equals("Connect")) {


            //Get Config
            new com.cyberdyne.skynet.skynetdesktop.Service.VPN.Config.Config();

            VPNTask = new Thread(new Runnable() {
                @Override
                public void run() {
                    //Get Active VPN
                    VPN = new VPNForward(
                            Config.ConnectionSettings.getIp(),
                            com.cyberdyne.skynet.skynetdesktop.Service.VPN.Config.Config.PresentPort,
                            Config.ConnectionSettings.getKey()
                    );
                }
            });
            VPNTask.start();

//            // Set proxy host and port
            System.setProperty("http.proxyHost", "127.0.0.1");
            System.setProperty("http.proxyPort", com.cyberdyne.skynet.skynetdesktop.Service.VPN.Config.Config.PresentPort + "");

            // For HTTPS proxy (if different)
            System.setProperty("https.proxyHost", "127.0.0.1");
            System.setProperty("https.proxyPort", com.cyberdyne.skynet.skynetdesktop.Service.VPN.Config.Config.PresentPort + "");


            ConnectButtonMainPage.setDisable(true);
            ConnectButtonMainPage.setText("Connected");
            CloseButtonMainPage.setText("Disconnect");
        }
        else
        {
            VPNTask.stop();

            ConnectButtonMainPage.setDisable(false);
            ConnectButtonMainPage.setText("Connect");
            CloseButtonMainPage.setText("Close");

            System.clearProperty("http.proxyHost");
            System.clearProperty("http.proxyPort");
            System.clearProperty("https.proxyHost");
            System.clearProperty("https.proxyPort");
        }
    }

    @FXML
    private void OnClickOnCloseButton(ActionEvent event)
    {
        if(CloseButtonMainPage.getText().equals("Close"))
        {
            // Close the application
            Platform.exit();
        }
        else
        {
            try
            {
                VPN.CloseConnections();
            }
            catch (Exception e)
            {

            }

            VPNTask.stop();

            ConnectButtonMainPage.setDisable(false);
            ConnectButtonMainPage.setText("Connect");
            CloseButtonMainPage.setText("Close");

            System.clearProperty("http.proxyHost");
            System.clearProperty("http.proxyPort");
            System.clearProperty("https.proxyHost");
            System.clearProperty("https.proxyPort");
        }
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

    }
}