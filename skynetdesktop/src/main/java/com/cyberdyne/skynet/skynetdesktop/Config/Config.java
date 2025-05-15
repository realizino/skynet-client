package com.cyberdyne.skynet.skynetdesktop.Config;

import com.cyberdyne.skynet.skynetdesktop.Main;
import javafx.scene.image.Image;

import java.io.FileReader;
import java.util.Properties;


public class Config
{

    public static final Image AppLogo = new Image(Main .class.getResourceAsStream("/logo.png"));
    public static final String Title = "Skynet Desktop";

}
