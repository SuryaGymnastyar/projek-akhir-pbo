package SistemPerpustakaanDVL.controller;

import SistemPerpustakaanDVL.App;
import SistemPerpustakaanDVL.database.Buku;
import SistemPerpustakaanDVL.database.DBbuku;
import java.io.IOException;
import java.util.ArrayList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.Parent;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.TextAlignment;

public class HomeAnggotaController {

    @FXML
    private Button Beranda;

    @FXML
    private Button Buku;

    @FXML
    private Button Profile;

    @FXML
    private Button Riwayat;
    
    private String username_anggota;
    private String user_email;
    private String user_name;

    public String getUsername_anggota() {
        return username_anggota;
    }

    public void setUsername_anggota(String username_anggota) {
        System.out.println("Username Anggota yang dimasukkan : " + username_anggota);
        this.username_anggota = username_anggota;
    }

    public void setUser_email(String user_email) {
        System.out.println("email" + user_email);
        this.user_email = user_email;
    }

    public void setUser_name(String user_name) {
        System.out.println("nama" + user_name);
        this.user_name = user_name;
    }

    public String getUser_email() {
        return user_email;
    }

    public String getUser_name() {
        return user_name;
    }
    
    public void setProfileData(String username, String name, String email, String role) {
        setUsername_anggota(username);
        setUser_name(name);
        setUser_email(email);
        
//        Role.setText(role);
        
        System.out.println("Data profil berhasil di-set!");
    }
    

    @FXML
    public void handleBerandaButton(ActionEvent event) throws IOException {
        //App.setRoot("HomeMember");
        //        App.setRoot("ProfileAnggota");
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/SistemPerpustakaanDVL/HomeMember.fxml"));
        Parent root = loader.load();

        // Ambil controller tujuan
        HomeAnggotaController homeController = loader.getController();

        // KIRIM DATA YANG SUDAH ADA DI SINI KE PROFILE
        homeController.setProfileData(
            this.username_anggota, 
            this.user_name, 
            this.user_email, 
            "Anggota" // Role sudah pasti Anggota
        );

        // Pindah Scene
        App.setRootParent(root);
    }

    @FXML
    public void handleBukuButton(ActionEvent event) throws IOException {
        //        App.setRoot("ProfileAnggota");
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/SistemPerpustakaanDVL/BooksMember.fxml"));
        Parent root = loader.load();

        // Ambil controller tujuan
        BukuAnggotaController bukuController = loader.getController();

        // KIRIM DATA YANG SUDAH ADA DI SINI KE PROFILE
        bukuController.setProfileData(
            this.username_anggota, 
            this.user_name, 
            this.user_email, 
            "Anggota" // Role sudah pasti Anggota
        );

        // Pindah Scene
        App.setRootParent(root);
    }
        //App.setRoot("BooksMember");
    

    @FXML
    public void handleRiwayatButton(ActionEvent event) throws IOException {
        //App.setRoot("HistoryMember");
        //        App.setRoot("ProfileAnggota");
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/SistemPerpustakaanDVL/HistoryMember.fxml"));
        Parent root = loader.load();

        // Ambil controller tujuan
        HistoryAnggotaController historyController = loader.getController();

        // KIRIM DATA YANG SUDAH ADA DI SINI KE PROFILE
        historyController.setProfileData(
            this.username_anggota, 
            this.user_name, 
            this.user_email, 
            "Anggota" // Role sudah pasti Anggota
        );

        // Pindah Scene
        App.setRootParent(root);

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
            this.username_anggota, 
            this.user_name, 
            this.user_email, 
            "Anggota" // Role sudah pasti Anggota
        );

        // Pindah Scene
        App.setRootParent(root);
    }
}
