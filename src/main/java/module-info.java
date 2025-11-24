module SistemPerpustakaanDVL {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires javafx.base;
    requires mysql.connector.j;

    opens SistemPerpustakaanDVL to javafx.fxml, javafx.base;
    opens SistemPerpustakaanDVL.controller to javafx.fxml, java.sql;
    
    exports SistemPerpustakaanDVL;
    exports SistemPerpustakaanDVL.controller;
}