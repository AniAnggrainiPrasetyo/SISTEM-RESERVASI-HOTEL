package model;

public abstract class Kamar {

    protected int nomor;
    protected boolean tersedia = true;

    public Kamar(int nomor) {
        this.nomor = nomor;
    }

    public int getNomor() {
        return nomor;
    }

    public boolean isTersedia() {
        return tersedia;
    }

    public void setTersedia(boolean tersedia) {
        this.tersedia = tersedia;
    }

    // ABSTRACT METHOD
    public abstract String getTipe();
    public abstract int getHarga();

    public int hitungHarga(int malam) {
        return getHarga() * malam;
    }

    @Override
    public String toString() {
        return nomor + " - " + getTipe();
    }
}
