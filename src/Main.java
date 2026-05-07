import java.util.ArrayList;
import java.util.Scanner;

class Produk {
    String kode;
    String nama;
    int harga;
    int stok;

    public Produk(String kode, String nama, int harga, int stok) {
        this.kode = kode;
        this.nama = nama;
        this.harga = harga;
        this.stok = stok;
    }

    public void tampilkanProduk() {
        System.out.println("Kode  : " + kode);
        System.out.println("Nama  : " + nama);
        System.out.println("Harga : Rp" + harga);
        System.out.println("Stok  : " + stok);
        System.out.println("---------------------------");
    }
}

public class Main {

    static ArrayList<Produk> daftarProduk = new ArrayList<>();
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {

        int pilihan;

        do {
            System.out.println("\n===== APLIKASI RETAIL =====");
            System.out.println("1. Tambah Produk");
            System.out.println("2. Simulasi Pembelian");
            System.out.println("3. Tampilkan Semua Produk");
            System.out.println("4. Keluar");
            System.out.print("Pilih Menu : ");
            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {

                case 1:
                    tambahProduk();
                    break;

                case 2:
                    simulasiPembelian();
                    break;

                case 3:
                    tampilkanSemuaProduk();
                    break;

                case 4:
                    System.out.println("Program selesai...");
                    break;

                default:
                    System.out.println("Menu tidak tersedia!");
            }

        } while (pilihan != 4);
    }

    // FITUR TAMBAH PRODUK
    static void tambahProduk() {

        System.out.println("\n=== TAMBAH PRODUK ===");

        System.out.print("Kode Produk : ");
        String kode = input.nextLine();

        System.out.print("Nama Produk : ");
        String nama = input.nextLine();

        System.out.print("Harga Produk : ");
        int harga = input.nextInt();

        System.out.print("Stok Produk : ");
        int stok = input.nextInt();
        input.nextLine();

        Produk produkBaru = new Produk(kode, nama, harga, stok);

        daftarProduk.add(produkBaru);

        System.out.println("Produk berhasil ditambahkan!");
    }

    // FITUR PEMBELIAN
    static void simulasiPembelian() {

        System.out.println("\n=== SIMULASI PEMBELIAN ===");

        if (daftarProduk.isEmpty()) {
            System.out.println("Belum ada produk.");
            return;
        }

        System.out.print("Masukkan kode produk : ");
        String kodeCari = input.nextLine();

        boolean ditemukan = false;

        for (Produk produk : daftarProduk) {

            if (produk.kode.equalsIgnoreCase(kodeCari)) {

                ditemukan = true;

                System.out.print("Jumlah beli : ");
                int jumlah = input.nextInt();
                input.nextLine();

                if (jumlah <= produk.stok) {

                    int total = jumlah * produk.harga;

                    produk.stok -= jumlah;

                    System.out.println("Pembelian berhasil!");
                    System.out.println("Total bayar : Rp" + total);

                } else {
                    System.out.println("Stok tidak mencukupi!");
                }
            }
        }

        if (!ditemukan) {
            System.out.println("Produk tidak ditemukan!");
        }
    }

    // FITUR TAMPILKAN PRODUK
    static void tampilkanSemuaProduk() {

        System.out.println("\n=== DAFTAR PRODUK ===");

        if (daftarProduk.isEmpty()) {
            System.out.println("Belum ada produk.");
            return;
        }

        for (Produk produk : daftarProduk) {
            produk.tampilkanProduk();
        }
    }
}