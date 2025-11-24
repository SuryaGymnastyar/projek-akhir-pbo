package SistemPerpustakaanDVL.controller;

import SistemPerpustakaanDVL.App;
import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;

public class RegistrationController {

    @FXML
    private Button Anggota;

    @FXML
    private Button Beranda;

    @FXML
    private Button Buku;

    @FXML
    private Button Profile;

    @FXML
    private Button Registrasi;

    @FXML
    private Button Riwayat;

    @FXML
    private Button Submit;

     @FXML
    public void handleBerandaButton(ActionEvent event) throws IOException {
//        App.setRoot("Home");
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/SistemPerpustakaanDVL/HomeAnggota.fxml"));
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
    void handleSubmitButton(ActionEvent event) {

    }
}
