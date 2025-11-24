package SistemPerpustakaanDVL.database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class DBbuku {
    public static ArrayList<Buku> getSemuaBuku(){
        ArrayList<Buku> list = new ArrayList<>();
        String sql = "SELECT * FROM buku";
        
        try(Connection conn = Database.getKoneksi(); PreparedStatement query = conn.prepareStatement(sql)){
            ResultSet rs = query.executeQuery();
            
            while (rs.next()){
                list.add(new Buku(
                    rs.getString("judul"),
                    rs.getString("penulis"),
                    rs.getString("stok"),
                    rs.getString("kategori")
                ));
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return list;
    }
}
