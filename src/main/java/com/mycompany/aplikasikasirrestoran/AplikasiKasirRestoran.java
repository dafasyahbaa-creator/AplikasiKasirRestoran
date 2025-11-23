package com.mycompany.aplikasikasirrestoran;

import java.util.Scanner;

public class AplikasiKasirRestoran {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Membuat objek Pesanan (relasi Composition)
        Pesanan pesanan = new Pesanan();

        int pilihan = 0;

        // Loop menu utama
        while (pilihan != 8) {

            System.out.println("\n=== APLIKASI KASIR RESTORAN ===");

            // Jika belum ada pesanan
            if (pesanan.getTotalQty() == 0) {
                System.out.println("Belum ada pesanan.");
            } else {
                // Menampilkan ringkasan pesanan
                pesanan.tampilkanRingkas();
            }

            // Menu utama aplikasi
            System.out.println("\n1. Tambah Menu ke Pesanan");
            System.out.println("2. Tampilkan Pesanan (detail)");
            System.out.println("3. Cari Menu dalam Pesanan");
            System.out.println("4. Ubah Harga Menu dalam Pesanan");
            System.out.println("5. Cek Status Pesanan");
            System.out.println("6. Lihat Menu Restoran");
            System.out.println("7. Hapus Item dari Pesanan");
            System.out.println("8. Checkout dan Keluar");

            System.out.print("Pilih menu: ");
            String pil = input.nextLine();

            // Validasi input angka
            try {
                pilihan = Integer.parseInt(pil);
            } catch (Exception e) {
                System.out.println("Input invalid!");
                continue;
            }

            switch (pilihan) {

                case 1:
                    // Menampilkan seluruh menu
                    pesanan.tampilkanMenuRestoran();

                    System.out.print("Masukkan kode menu: ");
                    String kode = input.nextLine().toUpperCase();

                    // Mengambil objek Menu berdasarkan kode
                    Menu menu = pesanan.getMenuByKode(kode);

                    if (menu == null) {
                        System.out.println("Kode menu tidak ditemukan.");
                        break;
                    }

                    System.out.print("Jumlah porsi: ");
                    int qty = Integer.parseInt(input.nextLine());

                    // Jika menu adalah makanan, tanya apakah pedas
                    boolean pedas = false;
                    if (menu instanceof Makanan) {
                        System.out.print("Ingin pedas? (iya/tidak): ");
                        String jawab = input.nextLine().toLowerCase();
                        pedas = jawab.equals("iya") || jawab.equals("ya") || jawab.equals("y");
                    }

                    // Tambah pesanan
                    pesanan.tambahPesanan(menu, qty, pedas);
                    break;

                case 2:
                    // Menampilkan detail lengkap pesanan
                    pesanan.tampilkanDetail();
                    break;

                case 3:
                    // Mencari menu berdasarkan kode
                    System.out.print("Masukkan kode menu yang dicari: ");
                    String cari = input.nextLine();
                    pesanan.cariDalamPesanan(cari);
                    break;

                case 4:
                    // Mengubah harga menu dalam pesanan
                    System.out.print("Kode menu yang ingin diubah harganya: ");
                    String kodeUbah = input.nextLine();

                    System.out.print("Masukkan harga baru: ");
                    String h = input.nextLine();
                    h = h.replace("Rp", "").replace(".", "").replace(",", "").trim();

                    try {
                        double hargaBaru = Double.parseDouble(h);

                        boolean berhasil = pesanan.ubahHarga(kodeUbah, hargaBaru);

                        if (berhasil) System.out.println("Harga berhasil diubah.");
                        else System.out.println("Item tidak ditemukan.");

                    } catch (Exception e) {
                        System.out.println("Format harga tidak valid.");
                    }
                    break;

                case 5:
                    // Cek status pesanan
                    System.out.println("\n=== STATUS PESANAN ===");
                    System.out.println("Jumlah item berbeda        : " + pesanan.getJumlahItem());
                    System.out.println("Jumlah keseluruhan pesanan : " + pesanan.getTotalQty());
                    System.out.println("Total harga                : Rp " + pesanan.formatRupiah(pesanan.getTotalHarga()));
                    break;

                case 6:
                    pesanan.tampilkanMenuRestoran();
                    break;

                case 7:
                    // Menampilkan detail sebelum hapus
                    pesanan.tampilkanDetail();

                    if (pesanan.getJumlahItem() == 0) break;

                    System.out.print("Masukkan nomor item yang ingin dihapus: ");
                    int hapus = Integer.parseInt(input.nextLine());

                    boolean sukses = pesanan.hapusItem(hapus);

                    if (sukses) System.out.println("Item berhasil dihapus.");
                    else System.out.println("Nomor tidak valid.");
                    break;

                case 8:
                    // Checkout dan cetak struk
                    System.out.println("\n============= STRUK PEMBAYARAN =============");
                    pesanan.cetakStruk();
                    System.out.println("Terima kasih!");
                    break;

                default:
                    System.out.println("Pilihan tidak valid.");
            }
        }

        input.close();
    }
}
