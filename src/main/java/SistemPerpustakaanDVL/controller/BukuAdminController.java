package SistemPerpustakaanDVL.controller;

import SistemPerpustakaanDVL.App;
import SistemPerpustakaanDVL.database.Buku;
import SistemPerpustakaanDVL.database.DBbuku;
import java.io.IOException;
import java.util.ArrayList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.TextAlignment;

public class BukuAdminController {

    @FXML
    private Button Beranda;

    @FXML
    private Button Buku;

    @FXML
    private Button EditBuku;

    @FXML
    private Button HapusBuku;

    @FXML
    private Button Profile;

    @FXML
    private Button Riwayat;

    @FXML
    private Button Riwayat1;

    @FXML
    private Button Riwayat11;

    @FXML
    private TextField SearchBar;

    @FXML
    private Button TambahBuku;

    @FXML
    private VBox vboxListBuku;

    ArrayList<Buku> listBuku = DBbuku.getSemuaBuku();
    
    @FXML
    void initialize() {
        tampilBuku();
    }
    
    void tampilBuku() {
        vboxListBuku.getChildren().clear();
        
        for(Buku ex: listBuku){
            Label labelJudul = new Label(ex.getJudul());
            Label labelPenulis = new Label(ex.getPenulis());
            Label labelStock = new Label("Stok: " + ex.getStok());
            Label[] label = {labelJudul, labelPenulis, labelStock};
            for (int j = 0; j < 3; j++) {
                label[j].setTextAlignment(TextAlignment.CENTER);
                label[j].setAlignment(Pos.CENTER);
                label[j].setTextFill(Color.BLACK);
            }
            
            label[0].setStyle("-fx-font-size: 18px; -fx-font-family: Poppins; -fx-font-weight: bold;");
            label[1].setStyle("-fx-font-size: 16px; -fx-font-family: Poppins;");
            label[2].setStyle("-fx-font-size: 18px; -fx-font-family: Poppins; -fx-font-weight: bold;");
            
            label[0].setLayoutY(10);
            label[1].setLayoutY(50);
            label[2].setLayoutX(800);
            label[2].setLayoutY(35);
            
            AnchorPane list = new AnchorPane();
            list.setPrefWidth(900);
            list.setPrefHeight(120);
            list.getChildren().addAll(label[0], label[1], label[2]);
            list.setStyle("-fx-border-color: #4a4a60; -fx-border-width: 0 0 3 0;");
            
            vboxListBuku.getChildren().add(list);
        }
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

}