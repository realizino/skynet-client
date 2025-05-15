module com.cyberdyne.skynet.skynetdesktop {
    requires javafx.controls;
    requires javafx.fxml;
    requires org.json;
    requires com.jfoenix;


    opens com.cyberdyne.skynet.skynetdesktop to javafx.fxml;
    exports com.cyberdyne.skynet.skynetdesktop;
    exports com.cyberdyne.skynet.skynetdesktop.Controllers;
    opens com.cyberdyne.skynet.skynetdesktop.Controllers to javafx.fxml;
}