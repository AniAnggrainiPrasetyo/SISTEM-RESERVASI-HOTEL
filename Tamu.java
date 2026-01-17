package model;

public class Tamu {
    private String nama;
    private String nik;
    private String telp;

    public Tamu(String nama, String nik, String telp) {
        this.nama = nama;
        this.nik = nik;
        this.telp = telp;
    }

    public String getNama() { return nama; }
    public String getNik() { return nik; }
    public String getTelp() { return telp; }

    @Override
    public String toString() {
        return nama;
    }
}
