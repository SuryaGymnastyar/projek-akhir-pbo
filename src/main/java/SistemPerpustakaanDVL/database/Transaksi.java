package SistemPerpustakaanDVL.database;

public class Transaksi {

    private String id_peminjaman;
    private String username_anggota;
    private String kode_buku;
    private String tanggal_pinjam;
    private String tanggal_kembali_rencana;
    private String tanggal_kembali_aktual;
    private String status_peminjaman;
    private String username_pustakawan;

    public Transaksi(String id_peminjaman, String username_anggota, String kode_buku,
                     String tanggal_pinjam, String tanggal_kembali_rencana,
                     String tanggal_kembali_aktual, String status_peminjaman,
                     String username_pustakawan) {

        this.id_peminjaman = id_peminjaman;
        this.username_anggota = username_anggota;
        this.kode_buku = kode_buku;
        this.tanggal_pinjam = tanggal_pinjam;
        this.tanggal_kembali_rencana = tanggal_kembali_rencana;
        this.tanggal_kembali_aktual = tanggal_kembali_aktual;
        this.status_peminjaman = status_peminjaman;
        this.username_pustakawan = username_pustakawan;
    }

    public String getId_peminjaman() { return id_peminjaman; }
    public String getUsername_anggota() { return username_anggota; }
    public String getKode_buku() { return kode_buku; }
    public String getTanggal_pinjam() { return tanggal_pinjam; }
    public String getTanggal_kembali_rencana() { return tanggal_kembali_rencana; }
    public String getTanggal_kembali_aktual() { return tanggal_kembali_aktual; }
    public String getStatus_peminjaman() { return status_peminjaman; }
    public String getUsername_pustakawan() { return username_pustakawan; }
}