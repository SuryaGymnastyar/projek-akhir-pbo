package SistemPerpustakaanDVL.controller;

import SistemPerpustakaanDVL.App;
import SistemPerpustakaanDVL.database.Database;
import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.ResultSetMetaData;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;


public class LoginController implements Initializable {
    
    Connection conn = Database.getKoneksi();

    @FXML
    private PasswordField PasswordBox;

    @FXML
    private TextField UsernameBox;
    
    @FXML
    private Label LabelPeringatan;
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        LabelPeringatan.setText("Username atau Password Salah!");
        LabelPeringatan.setVisible(false);
    }
    
    @FXML
    public void handleButton(ActionEvent event) throws IOException {
        String username = UsernameBox.getText().trim();
        String password = PasswordBox.getText();
        String email = null;
        String name = null;
        String roleUser = null;

        if (username.isEmpty() || password.isEmpty()) {
            LabelPeringatan.setText("Username dan Password wajib diisi!");
            LabelPeringatan.setVisible(true);
            return;
        }

        try (PreparedStatement query = conn.prepareStatement("SELECT password, role, email, nama FROM pengguna WHERE username = ?")) {
            
            query.setString(1, username);
            ResultSet data = query.executeQuery();
            
            if (data.next()) {
                String dataPassword = data.getString("password");
                
                if (dataPassword.equals(password)) { 
                    ResultSetMetaData metaData = data.getMetaData();
                    int columnCount = metaData.getColumnCount();
                    System.out.println("\n--- DEBUG: Daftar Kolom Ditemukan di Database Response ---");
                    System.out.println("Jumlah kolom ditemukan : ");
                    System.out.println(columnCount);
                    System.out.print("Kolom Ditemukan: ");
                    for (int i = 1; i <= columnCount; i++) {
                        // Ini akan mencetak nama kolom persis seperti yang DILIHAT oleh Java
                        System.out.print(metaData.getColumnName(i) + (i < columnCount ? " | " : ""));
                    }
                    roleUser = data.getString("role");
                    email = data.getString("email");
                    name = data.getString("nama");
                }
            }
        } catch (SQLException e) {
            LabelPeringatan.setText("Kesalahan Database: Cek koneksi Anda.");
            LabelPeringatan.setVisible(true);
            e.printStackTrace();
            return;
        }

        if (roleUser != null) {
            LabelPeringatan.setVisible(false);
            
            
            if (roleUser.equalsIgnoreCase("Pustakawan")) {
                App.setRoot("Home");
            } else if (roleUser.equalsIgnoreCase("Anggota")) {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/SistemPerpustakaanDVL/HomeMember.fxml"));
                Parent root = loader.load();
                HomeAnggotaController homeAnggotaController = loader.getController();
                homeAnggotaController.setUsername_anggota(username);
                homeAnggotaController.setUser_email(email);
                homeAnggotaController.setUser_name(name);
                App.setRootParent(root);
            } else {
                 LabelPeringatan.setText("Role pengguna tidak dikenali.");
                 LabelPeringatan.setVisible(true);
            }
            
        } else {
            LabelPeringatan.setText("Username atau Password Salah!");
            LabelPeringatan.setVisible(true);
        }
    }
}