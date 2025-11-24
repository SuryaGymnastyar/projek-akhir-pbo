package SistemPerpustakaanDVL.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database{

    private static final String URL = "jdbc:mysql://localhost:3306/db_dvl";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    public static Connection getKoneksi() {
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(URL,USER,PASSWORD);
            } catch (SQLException e) {
                conn = null;
                System.out.println("Koneksi gagal: " + e.getMessage());
            }
        return conn;
        }
}