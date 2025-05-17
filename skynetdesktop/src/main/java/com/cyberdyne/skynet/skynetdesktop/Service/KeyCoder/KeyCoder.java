package com.cyberdyne.skynet.skynetdesktop.Service.KeyCoder;

import com.cyberdyne.skynet.skynetdesktop.Models.Connectin_Models;
import org.json.JSONObject;

import java.net.InetAddress;
import java.util.Base64;

public class KeyCoder
{

    public static Connectin_Models KeyDecode(String ConnectionToken)
    {
        ConnectionToken = ConnectionToken.split("://")[1];

        Connectin_Models Result = new Connectin_Models();
        JSONObject ConvertedConnectionValueToJson = new JSONObject(decodeBase64(ConnectionToken));

        Result.setId(Long.parseLong(ConvertedConnectionValueToJson.get("id").toString()));
        Result.setKey(ConvertedConnectionValueToJson.get("key").toString());
        Result.setProtocol(ConvertedConnectionValueToJson.get("protocol").toString());
        Result.setIp(ConvertedConnectionValueToJson.get("ip").toString());
        Result.setFn(ConvertedConnectionValueToJson.get("fn").toString());
        Result.setPort(Integer.parseInt(ConvertedConnectionValueToJson.get("port").toString()));
        Result.setThread_port(Integer.parseInt(ConvertedConnectionValueToJson.get("tport").toString()));
        Result.setConnection_hash(ConvertedConnectionValueToJson.get("hash").toString());

        return Result;
    }


    protected static String decodeBase64(String base64Encoded)
    {
        byte[] decodedBytes = Base64.getDecoder().decode(base64Encoded);
        return new String(decodedBytes);
    }


    //Get Ip address
    private static String GetIpAddress()
    {
        try
        {
            InetAddress localHost = InetAddress.getLocalHost();
            //System.out.println("Local IP Address: " + localHost.getHostAddress());
            return localHost.getHostAddress();
        }
        catch (Exception e)
        {
            System.err.println("Cannot get IP address: " + e.getMessage());
        }
        return "0.0.0.0";
    }

}
