package SistemPerpustakaanDVL.controller;

import SistemPerpustakaanDVL.App;
import SistemPerpustakaanDVL.database.Buku;
import SistemPerpustakaanDVL.database.Pengguna;
import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;
import javafx.scene.text.TextAlignment;

public class ProfileAdminController {

    @FXML
    private Button Anggota;

    @FXML
    private Button Beranda;

    @FXML
    private Button Buku;

    @FXML
    private Button Keluar;

    @FXML
    private Button Profile;

    @FXML
    private Button Registrasi;

    @FXML
    private Button Riwayat;
    
    @FXML
    private Label Name;
    
    @FXML
    private Label Role;

    @FXML
    private Label Username;
    
    @FXML
    private Label Email;
    private String usernameSesi;
    
    
    
    public void initialize(URL url, ResourceBundle rb) {
        tampilDataProfil();
    }
    
    private void tampilDataProfil() {
        try{
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/SistemPerpustakaanDVL/HomeMember.fxml"));
//            Parent root = loader.load();
            HomeAnggotaController user = loader.getController();
//            String user_email = user.getUser_email();
//            String user_name = user.getUser_name();
//            String username_anggota = user.getUsername_anggota();

              Username.setText(user.getUsername_anggota());
              Name.setText(user.getUser_name());
              Email.setText(user.getUser_email());
              Role.setText("Pengguna");
            
        } catch(Exception e) {
            System.out.println("Error while set label for profile");
        }
//        if (usernameSesi != null) {
//            try {
//                Pengguna user = penggunaService.getDetailPengguna(usernameSesi);
//                
//                if (user != null) {
//                    
//                    lblUsername.setText(user.getUsername());
//                    lblNama.setText(user.getNama());
//                    lblEmail.setText(user.getEmail());
//                    lblRole.setText(user.getRole());
//                    
//                    Label[] profileLabels = {lblUsername, lblNama, lblEmail, lblRole};
//                    
//                    // 3. Terapkan Styling Konsisten dari tampilBuku()
//                    
//                    // Style untuk Label Judul/Username
//                    profileLabels[0].setStyle("-fx-font-size: 18px; -fx-font-family: Poppins; -fx-font-weight: bold;"); 
//                    
//                    // Style untuk Label Penulis/Nama/Email/Role
//                    for (int i = 1; i < profileLabels.length; i++) {
//                         profileLabels[i].setStyle("-fx-font-size: 16px; -fx-font-family: Poppins;");
//                         profileLabels[i].setTextFill(Color.BLACK); // Tambahkan warna hitam
//                    }
//
//                } else {
//                    lblNama.setText("Data pengguna tidak ditemukan.");
//                }
//            } catch (SQLException e) {
//                lblNama.setText("Gagal mengambil data dari database.");
//                e.printStackTrace();
//            }
//        }
    }
    
   @FXML
    public void handleBerandaButton(ActionEvent event) throws IOException {
        App.setRoot("Home");
    }

    @FXML
    public void handleBukuButton(ActionEvent event) throws IOException {
        App.setRoot("BooksAdmin");
    }

    @FXML
    public void handleRiwayatButton(ActionEvent event) throws IOException {
        App.setRoot("HistoryAdmin");
    }

    @FXML
    public void handleRegistrasiButton(ActionEvent event) throws IOException {
        App.setRoot("RegistrasiAdmin");
    }

    @FXML
    public void handleAnggotaClick(ActionEvent event) throws IOException {
        App.setRoot("AnggotaAdmin");
    }
    
    private String username_anggota;
    private String user_email;
    private String user_name;
    
    @FXML
    public void handleProfileButton(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/SistemPerpustakaanDVL/ProfileAnggota.fxml"));
        Parent root = loader.load();

        // Ambil controller tujuan
        ProfileAnggotaController profileController = loader.getController();

        // KIRIM DATA YANG SUDAH ADA DI SINI KE PROFILE
        profileController.setProfileData(
            this.username_anggota, 
            this.user_name, 
            this.user_email, 
            "Anggota" // Role sudah pasti Anggota
        );

        // Pindah Scene
        App.setRootParent(root);
    }
    
    @FXML
    public void  handleKeluarButton(ActionEvent event) throws IOException {
        
    }
}