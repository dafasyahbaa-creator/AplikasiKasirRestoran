package com.mycompany.aplikasikasirrestoran;

// Subclass Minuman mewarisi Menu
public class Minuman extends Menu {

    public Minuman(String kode, String nama, double harga) {
        super(kode, nama, harga);
    }

    @Override
    public void tampilkanMenu() {
        System.out.println(getKode() + " - " + getNama() + " (Rp " + getHarga() + ")");
    }
}
