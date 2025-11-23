package com.mycompany.aplikasikasirrestoran;

// Superclass Menu (parent class)
public class Menu {

    // Encapsulation: atribut private
    private String kode;
    private String nama;
    private double harga;

    // Constructor berparameter
    public Menu(String kode, String nama, double harga) {
        this.kode = kode;
        this.nama = nama;
        this.harga = harga;
    }

    // Getter untuk masing-masing atribut
    public String getKode() { return kode; }
    public String getNama() { return nama; }
    public double getHarga() { return harga; }

    // Setter khusus harga
    public void setHarga(double harga) {
        this.harga = harga;
    }

    // Method untuk menampilkan menu
    public void tampilkanMenu() {
        System.out.println(kode + " - " + nama + " (Rp " + harga + ")");
    }
}
