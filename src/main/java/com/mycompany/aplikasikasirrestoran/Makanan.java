package com.mycompany.aplikasikasirrestoran;

// Subclass Makanan mewarisi Menu
public class Makanan extends Menu {

    // Inheritance: memanggil constructor parent
    public Makanan(String kode, String nama, double harga) {
        super(kode, nama, harga);
    }

    // Override method tampilkanMenu
    @Override
    public void tampilkanMenu() {
        System.out.println(getKode() + " - " + getNama() + " (Rp " + getHarga() + ")");
    }
}
