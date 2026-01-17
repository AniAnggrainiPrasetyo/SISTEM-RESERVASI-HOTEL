package model;

public class DeluxeRoom extends Kamar {

    public DeluxeRoom(int nomor) {
        super(nomor);
    }

    @Override
    public String getTipe() {
        return "Deluxe";
    }

    @Override
    public int getHarga() {
        return 500000;
    }
}
