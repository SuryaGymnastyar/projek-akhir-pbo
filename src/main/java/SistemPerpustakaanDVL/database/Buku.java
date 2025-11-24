package SistemPerpustakaanDVL.database;

public class Buku {
    private String judul;
    private String penulis;
    private String stok;
    private String kategori;
    
    public Buku(String judul, String penulis, String stok, String kategori) {
        this.judul = judul;
        this.penulis = penulis;
        this.stok = stok;
        this.kategori = kategori;
    }
    
    public String getJudul() {return judul;}
    public String getPenulis() {return penulis;}
    public String getStok() {return stok;}
    public String getKategori() {return kategori;}
}
