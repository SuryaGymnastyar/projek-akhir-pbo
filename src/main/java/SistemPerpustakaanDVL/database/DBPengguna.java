package SistemPerpustakaanDVL.database;

import SistemPerpustakaanDVL.database.Database;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DBPengguna {
    public Pengguna getDetailPengguna(String username) throws SQLException {
        String sql = "SELECT username, nama, email, role FROM pengguna WHERE username = ?";
        
        try (Connection conn = Database.getKoneksi();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, username);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return new Pengguna(
                    rs.getString("username"),
                    rs.getString("nama"),
                    rs.getString("email"),
                    rs.getString("role")
                );
            }
        }
        return null; 
    }
}