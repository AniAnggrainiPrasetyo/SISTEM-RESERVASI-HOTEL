package model;

public class Reservasi {

    private Tamu tamu;
    private Kamar kamar;
    private int malam;
    private double total;
    private boolean aktif;

    public Reservasi(Tamu tamu, Kamar kamar, int malam) {
        this.tamu = tamu;
        this.kamar = kamar;
        this.malam = malam;
        this.total = kamar.hitungHarga(malam);
        this.aktif = true;

        // Saat reservasi → kamar otomatis TERISI
        kamar.setTersedia(false);
    }

    // ================= GETTER =================
    public Tamu getTamu() {
        return tamu;
    }

    public Kamar getKamar() {
        return kamar;
    }

    public int getMalam() {
        return malam;
    }

    public double getTotal() {
        return total;
    }

    public boolean isAktif() {
        return aktif;
    }

    // ================= CHECK OUT =================
    public void checkout() {
        if (aktif) {
            aktif = false;

            // Saat checkout → kamar kembali TERSEDIA
            kamar.setTersedia(true);
        }
    }

    @Override
    public String toString() {
        return tamu.getNama() + " - Kamar " + kamar.getNomor();
    }
}
