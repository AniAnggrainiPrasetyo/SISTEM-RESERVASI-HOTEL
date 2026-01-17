package model;

public class StandardRoom extends Kamar {

    public StandardRoom(int nomor) {
        super(nomor);
    }

    @Override
    public String getTipe() {
        return "Standard";
    }

    @Override
    public int getHarga() {
        return 300000;
    }
}
