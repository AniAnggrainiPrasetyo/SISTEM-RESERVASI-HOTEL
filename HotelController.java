package controller;

import model.*;

import java.util.ArrayList;

public class HotelController {

    public static ArrayList<Kamar> kamarList = new ArrayList<>();
    public static ArrayList<Tamu> tamuList = new ArrayList<>();
    public static ArrayList<Reservasi> reservasiList = new ArrayList<>();

    static {
        // DATA AWAL KAMAR
        kamarList.add(new StandardRoom(101));
        kamarList.add(new StandardRoom(102));
        kamarList.add(new DeluxeRoom(201));
        kamarList.add(new DeluxeRoom(202));

        // DATA AWAL TAMU
        tamuList.add(new Tamu("Ani", "123", "0812"));
        tamuList.add(new Tamu("Budi", "456", "0813"));
    }
}
