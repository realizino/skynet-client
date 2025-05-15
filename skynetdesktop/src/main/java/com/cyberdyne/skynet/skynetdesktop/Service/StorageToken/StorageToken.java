package com.cyberdyne.skynet.skynetdesktop.Service.StorageToken;

import java.io.*;

public class StorageToken
{

    //Get add connection value
    public void AddNewConnectionValue(String Connection)
    {
        try
        {
            File ConnectionFile=new File("Connection");
            BufferedWriter BW=new BufferedWriter(new FileWriter(ConnectionFile));
            BW.write(Connection);
            BW.close();
        }
        catch (Exception e)
        {

        }
    }


    //Get read value from file
    public String ReadConnectionValue()
    {
        String resutl="";
        try
        {
            File ConnectionFile=new File("Connection");
            BufferedReader BR=new BufferedReader(new FileReader(ConnectionFile));
            resutl = BR.readLine();
            BR.close();
        }
        catch (Exception e)
        {

        }
        return resutl;
    }



    //Get remove value file
    public void RemoveConnectionValue()
    {
        try
        {
            File ConnectionFile=new File("Connection");
            ConnectionFile.delete();
        }
        catch (Exception e)
        {

        }
    }

}
