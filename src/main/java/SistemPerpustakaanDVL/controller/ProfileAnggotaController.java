package SistemPerpustakaanDVL.controller;

import SistemPerpustakaanDVL.App;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class ProfileAnggotaController {

    @FXML
    private Button Beranda;

    @FXML
    private Button Buku;

    @FXML
    private Button Keluar;

    @FXML
    private Button Profile;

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
    
    private String user_name;
    private String user_username;
    private String user_email;
    private String user_role;
    
    public void initialize(URL url, ResourceBundle rb) {
    }
    
    public void setProfileData(String username, String name, String email, String role) {
        Username.setText(username);
        Name.setText(name);
        Email.setText(email);
        Role.setText(role);
        setUser_name(name);
        setUser_username(username);
        setUser_email(email);
        setUser_role(role);
        
        System.out.println("Data profil berhasil di-set!");
    }
    
   
    @FXML
    public void handleBerandaButton(ActionEvent event) throws IOException {
//        App.setRoot("HomeMember");
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/SistemPerpustakaanDVL/HomeMember.fxml"));
        Parent root = loader.load();

        // Ambil controller tujuan
        HomeAnggotaController homeController = loader.getController();

        // KIRIM DATA YANG SUDAH ADA DI SINI KE PROFILE
        homeController.setProfileData(
            this.user_username, 
            this.user_name, 
            this.user_email, 
            "Anggota" // Role sudah pasti Anggota
        );

        // Pindah Scene
        App.setRootParent(root);
    }

    @FXML
    public void handleBukuButton(ActionEvent event) throws IOException {
          
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/SistemPerpustakaanDVL/BooksMember.fxml"));
        Parent root = loader.load();

        // Ambil controller tujuan
        BukuAnggotaController bukuController = loader.getController();

        // KIRIM DATA YANG SUDAH ADA DI SINI KE PROFILE
        bukuController.setProfileData(
            this.user_username, 
            this.user_name, 
            this.user_email, 
            "Anggota" // Role sudah pasti Anggota
        );

        // Pindah Scene
        App.setRootParent(root);
        //App.setRoot("BooksMember");
    }

    @FXML
    public void handleRiwayatButton(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/SistemPerpustakaanDVL/HistoryMember.fxml"));
        Parent root = loader.load();

        // Ambil controller tujuan
        HistoryAnggotaController historyController = loader.getController();

        // KIRIM DATA YANG SUDAH ADA DI SINI KE PROFILE
        historyController.setProfileData(
            this.user_username, 
            this.user_name, 
            this.user_email, 
            "Anggota" // Role sudah pasti Anggota
        );

        // Pindah Scene
        App.setRootParent(root);
//App.setRoot("HistoryMember");
    }

    public void setUser_name(String user_name) {
        this.user_name = user_name;
    }

    public void setUser_username(String user_username) {
        this.user_username = user_username;
    }

    public void setUser_email(String user_email) {
        this.user_email = user_email;
    }

    public void setUser_role(String user_role) {
        this.user_role = user_role;
    }
    
    @FXML
    public void handleLogout(ActionEvent event) throws IOException {
        System.out.println("Handling For Logout");
    }
    
    @FXML
    public void handleProfileButton(ActionEvent event) throws IOException {
//        App.setRoot("ProfileAnggota");
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/SistemPerpustakaanDVL/ProfileAnggota.fxml"));
        Parent root = loader.load();

        // Ambil controller tujuan
        ProfileAnggotaController profileController = loader.getController();

        // KIRIM DATA YANG SUDAH ADA DI SINI KE PROFILE
        profileController.setProfileData(
            this.user_username, 
            this.user_name, 
            this.user_email, 
            "Anggota" // Role sudah pasti Anggota
        );

        // Pindah Scene
        App.setRootParent(root);
    }

}