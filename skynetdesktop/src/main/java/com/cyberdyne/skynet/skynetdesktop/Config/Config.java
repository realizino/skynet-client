package com.cyberdyne.skynet.skynetdesktop.Config;

import com.cyberdyne.skynet.skynetdesktop.Main;
import com.cyberdyne.skynet.skynetdesktop.Models.Connectin_Models;
import javafx.scene.image.Image;

import java.io.FileReader;
import java.util.Properties;


public class Config
{

    public static Connectin_Models ConnectionSettings;
    public static final Image AppLogo = new Image(Main .class.getResourceAsStream("/logo.png"));
    public static final String Title = "Skynet Desktop";

    public Config()
    {
        //Get Vpn Config
        new com.cyberdyne.skynet.skynetdesktop.Service.VPN.Config.Config();
    }

}
