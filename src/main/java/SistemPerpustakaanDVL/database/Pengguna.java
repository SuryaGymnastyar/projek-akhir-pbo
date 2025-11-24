package SistemPerpustakaanDVL.database;

public class Pengguna {
    
    private String username;
    private String nama;
    private String email;
    private String password;
    private String role;
    private String string;
    
    public Pengguna(String username, String nama, String email, String password) {
        this.username = username;
        this.nama = nama;
        this.email = email;
        this.password = password;
        this.role = role;
    }

    public String getUsername() {return username;}
    public String getNama() {return nama;}
    public String getEmail() {return email;}
    public String getPassword() {return password;}
    public String getRole() {return role;}

}
