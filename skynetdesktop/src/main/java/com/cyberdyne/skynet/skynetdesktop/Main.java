package com.cyberdyne.skynet.skynetdesktop;

import com.cyberdyne.skynet.skynetdesktop.Config.Config;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.io.IOException;
import javafx.scene.image.Image;


public class Main extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("starter/StartPage.fxml"));
        Scene scene = new Scene(fxmlLoader.load());


        // Make scene background transparent to see rounded corners
        scene.setFill(Color.TRANSPARENT);

        // Set stage style to transparent (no decoration)
        stage.initStyle(StageStyle.TRANSPARENT);

        stage.setTitle(Config.Title);
        stage.getIcons().add(Config.AppLogo);
        stage.setScene(scene);

        // Center the window on the screen
        stage.centerOnScreen();

        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}