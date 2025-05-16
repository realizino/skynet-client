package com.cyberdyne.skynet.skynetdesktop.Service.VPN.Encription;

import java.util.UUID;

public class KeyGenerator
{

    //Get genrate key start
    public static String GenerateRandomKey()
    {
        return UUID.randomUUID().toString().replace("-","").substring(0,24);
    }
    //Get genrate key end

}
