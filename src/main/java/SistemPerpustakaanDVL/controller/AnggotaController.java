package SistemPerpustakaanDVL.controller;

import SistemPerpustakaanDVL.App;
import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

public class AnggotaController {

    @FXML
    private Button Anggota;

    @FXML
    private Button Beranda;

    @FXML
    private Button Buku;

    @FXML
    private Button EditMember;

    @FXML
    private Button HapusMember;

    @FXML
    private Button Profile;

    @FXML
    private Button Registrasi;

    @FXML
    private Button Riwayat;

    @FXML
    private TextField SearchBar;

    @FXML
    void handleEditMemberButton(ActionEvent event) {

    }

    @FXML
    void handleHapusMemberButton(ActionEvent event) {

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
    void handleSearchBar(ActionEvent event) {

    }
}