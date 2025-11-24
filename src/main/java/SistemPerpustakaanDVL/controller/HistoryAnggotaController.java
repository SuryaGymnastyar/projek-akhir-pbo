package SistemPerpustakaanDVL.controller;

import SistemPerpustakaanDVL.App;
import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;

public class HistoryAnggotaController {

    @FXML
    private Button Beranda;

    @FXML
    private Button Buku;

    @FXML
    private Button Profile;

    @FXML
    private Button Riwayat;

    @FXML
    public void handleBerandaButton(ActionEvent event) throws IOException {
        App.setRoot("HomeMember");
    }

    @FXML
    public void handleBukuButton(ActionEvent event) throws IOException {
        App.setRoot("BooksMember");
    }

    @FXML
    public void handleRiwayatButton(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/SistemPerpustakaanDVL/HistoryMember.fxml"));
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

    void setProfileData(String user_username, String user_name, String user_email, String anggota) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}