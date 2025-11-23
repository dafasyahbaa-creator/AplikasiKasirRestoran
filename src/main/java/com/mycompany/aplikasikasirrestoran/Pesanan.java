package com.mycompany.aplikasikasirrestoran;

import java.util.ArrayList;

// Class Pesanan merupakan relasi Composition
public class Pesanan {

    // List menu restoran
    private ArrayList<Menu> listMenu = new ArrayList<>();

    // List pesanan pelanggan
    private ArrayList<Menu> pesanan = new ArrayList<>();
    private ArrayList<Integer> qtyList = new ArrayList<>();
    private ArrayList<Boolean> pedasList = new ArrayList<>();

    // Constructor: membuat daftar menu restoran
    public Pesanan() {

        // --- Menambahkan makanan ---
        listMenu.add(new Makanan("M01", "Nasi Goreng", 15000));
        listMenu.add(new Makanan("M02", "Ayam Geprek", 18000));
        listMenu.add(new Makanan("M03", "Mie Goreng", 14000));
        listMenu.add(new Makanan("M04", "Bakso", 12000));
        listMenu.add(new Makanan("M05", "Soto Ayam", 13000));
        listMenu.add(new Makanan("M06", "Pecel Lele", 16000));
        listMenu.add(new Makanan("M07", "Sate Ayam", 20000));
        listMenu.add(new Makanan("M08", "Capcay", 15000));

        // --- Menambahkan minuman ---
        listMenu.add(new Minuman("D01", "Teh Manis / Es Teh", 5000));
        listMenu.add(new Minuman("D02", "Air Mineral", 4000));
        listMenu.add(new Minuman("D03", "Lemon Tea", 8000));
        listMenu.add(new Minuman("D04", "Jeruk Peras", 9000));
        listMenu.add(new Minuman("D05", "Kopi Hitam", 8000));
        listMenu.add(new Minuman("D06", "Soda Gembira", 12000));
        listMenu.add(new Minuman("D07", "Susu Coklat", 9000));
    }

    // Format harga ke format Rupiah (Rp)
    public String formatRupiah(double angka) {
        return String.format("%,.0f", angka).replace(",", ".");
    }

    // Menampilkan seluruh menu restoran
    public void tampilkanMenuRestoran() {
        System.out.println("\n============= MENU RESTORAN =============\n");

        System.out.println("---------------  MAKANAN ---------------");
        for (Menu m : listMenu) {
            if (m instanceof Makanan) {
                System.out.printf("%-5s %-25s Rp %s\n",
                        m.getKode(),
                        m.getNama(),
                        formatRupiah(m.getHarga()));
            }
        }

        System.out.println("\n---------------  MINUMAN ---------------");
        for (Menu m : listMenu) {
            if (m instanceof Minuman) {
                System.out.printf("%-5s %-25s Rp %s\n",
                        m.getKode(),
                        m.getNama(),
                        formatRupiah(m.getHarga()));
            }
        }

        System.out.println("==================================================");
    }

    // Mendapatkan menu berdasarkan kode
    public Menu getMenuByKode(String kode) {
        for (Menu m : listMenu) {
            if (m.getKode().equalsIgnoreCase(kode))
                return m;
        }
        return null;
    }

    // Menambah pesanan
    public void tambahPesanan(Menu m, int qty, boolean pedas) {

        // Jika menu sudah ada, update qty saja
        for (int i = 0; i < pesanan.size(); i++) {

            boolean samaKode = pesanan.get(i).getKode().equalsIgnoreCase(m.getKode());
            boolean samaPedas = pedasList.get(i) == pedas;

            boolean jenisMakanan = m instanceof Makanan;

            if (samaKode && (!jenisMakanan || samaPedas)) {
                qtyList.set(i, qtyList.get(i) + qty);
                System.out.println("Qty ditambahkan.");
                return;
            }
        }

        // Jika belum ada, tambahkan baru
        pesanan.add(m);
        qtyList.add(qty);
        pedasList.add(pedas);
        System.out.println("Pesanan berhasil ditambahkan!");
    }

    // Menampilkan ringkasan pesanan
    public void tampilkanRingkas() {
        System.out.println("\n--- Ringkasan Pesanan ---");
        double total = 0;

        for (int i = 0; i < pesanan.size(); i++) {
            Menu m = pesanan.get(i);
            int q = qtyList.get(i);
            double subtotal = m.getHarga() * q;

            System.out.printf("%-2d %-22s x%-2d  =  Rp %s\n",
                    (i + 1),
                    m.getNama(),
                    q,
                    formatRupiah(subtotal));

            total += subtotal;
        }

        System.out.println("Total sementara: Rp " + formatRupiah(total));
    }

    // Menampilkan detail pesanan
    public void tampilkanDetail() {
        if (pesanan.isEmpty()) {
            System.out.println("Belum ada pesanan.");
            return;
        }

        System.out.println("\n============= DETAIL PESANAN =============");

        System.out.printf("%-4s %-6s %-22s %-6s %-12s %-15s\n",
                "No", "Kode", "Nama", "Qty", "Harga", "Subtotal");
        System.out.println("------------------------------------------------------------------");

        for (int i = 0; i < pesanan.size(); i++) {
            Menu m = pesanan.get(i);
            String kode = m.getKode();
            String nama = m.getNama();
            int q = qtyList.get(i);
            double harga = m.getHarga();
            double subtotal = harga * q;

            System.out.printf("%-4d %-6s %-22s %-6d Rp %-10s Rp %-10s\n",
                    (i + 1),
                    kode,
                    nama,
                    q,
                    formatRupiah(harga),
                    formatRupiah(subtotal));

            // Tambahan info: pedas atau tidak
            if (m instanceof Makanan) {
                boolean pedas = pedasList.get(i);
                System.out.println("      Pedas: " + (pedas ? "Ya" : "Tidak"));
            }
        }

        System.out.println("------------------------------------------------------------------");
        System.out.println("TOTAL HARGA : Rp " + formatRupiah(getTotalHarga()));
    }

    // Mencari menu dalam pesanan berdasarkan kode 
    public void cariDalamPesanan(String kode) {
    boolean ditemukan = false;

    System.out.println("\n============= HASIL PENCARIAN =============");
    System.out.printf("%-4s %-6s %-22s %-6s %-12s %-15s\n",
            "No", "Kode", "Nama", "Qty", "Harga", "Subtotal");
    System.out.println("------------------------------------------------------------------");

    for (int i = 0; i < pesanan.size(); i++) {
        Menu m = pesanan.get(i);

        // Cek apakah kode cocok
        if (m.getKode().equalsIgnoreCase(kode)) {

            int q = qtyList.get(i);
            double harga = m.getHarga();
            double subtotal = harga * q;

            // Tampilkan hanya item yang cocok
            System.out.printf("%-4d %-6s %-22s %-6d Rp %-10s Rp %-10s\n",
                    (i + 1),
                    m.getKode(),
                    m.getNama(),
                    q,
                    formatRupiah(harga),
                    formatRupiah(subtotal));

            // Jika makanan, tampilkan status pedas
            if (m instanceof Makanan) {
                System.out.println("      Pedas: " + (pedasList.get(i) ? "Ya" : "Tidak"));
            }

            ditemukan = true;
        }
    }

    // Jika tidak ada item yang ditemukan
    if (!ditemukan) {
        System.out.println("Menu tidak ditemukan dalam pesanan.");
    }
}


    // Mengubah harga menu di pesanan
    public boolean ubahHarga(String kode, double hargaBaru) {
        for (Menu m : pesanan) {
            if (m.getKode().equalsIgnoreCase(kode)) {
                m.setHarga(hargaBaru);
                return true;
            }
        }
        return false;
    }

    // Menghapus item pesanan berdasarkan nomor
    public boolean hapusItem(int nomor) {
        if (nomor <= 0 || nomor > pesanan.size()) return false;

        pesanan.remove(nomor - 1);
        qtyList.remove(nomor - 1);
        pedasList.remove(nomor - 1);
        return true;
    }

    // Mengambil jumlah item berbeda
    public int getJumlahItem() {
        return pesanan.size();
    }

    // Mengambil total keseluruhan qty
    public int getTotalQty() {
        int total = 0;
        for (int q : qtyList) total += q;
        return total;
    }

    // Mengambil total harga
    public double getTotalHarga() {
        double total = 0;
        for (int i = 0; i < pesanan.size(); i++) {
            total += pesanan.get(i).getHarga() * qtyList.get(i);
        }
        return total;
    }

    // Cetak struk pembayaran
    public void cetakStruk() {

        if (pesanan.isEmpty()) {
            System.out.println("Tidak ada pesanan.");
            return;
        }

        for (int i = 0; i < pesanan.size(); i++) {
            Menu m = pesanan.get(i);
            int q = qtyList.get(i);
            double subtotal = m.getHarga() * q;

            System.out.printf("%-2d %-22s x%-2d  Rp %s\n",
                    (i + 1),
                    m.getNama(),
                    q,
                    formatRupiah(subtotal));
        }

        System.out.println("TOTAL BAYAR : Rp " + formatRupiah(getTotalHarga()));
    }
}
