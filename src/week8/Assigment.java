package week8;

import java.util.ArrayList;
import java.util.Scanner;

class Barang {
    int id;
    String nama;
    String tipe;
    int harga;

    public Barang(int id, String nama, String tipe, int harga) {
        this.id = id;
        this.nama = nama;
        this.tipe = tipe;
        this.harga = harga;
    }
}

class Transaksi {
    Barang barang;
    String metode;
    boolean lunas;
    int cicilanBulan;
    int bayar;

    public Transaksi(Barang barang, String metode, boolean lunas, int cicilanBulan, int bayar) {
        this.barang = barang;
        this.metode = metode;
        this.lunas = lunas;
        this.cicilanBulan = cicilanBulan;
        this.bayar = bayar;
    }
}

public class Assigment {

    static ArrayList<Barang> daftarBarang = new ArrayList<>();
    static ArrayList<Transaksi> daftarTransaksi = new ArrayList<>();
    static Scanner in = new Scanner(System.in);

    public static void main(String[] args) {

        // Daftar barang (contoh sesuai gambar)
        daftarBarang.add(new Barang(1, "Kulkas", "Electronic", 4800000));
        daftarBarang.add(new Barang(2, "TV", "Electronic", 1280000));
        daftarBarang.add(new Barang(3, "Laptop", "Computer", 6000000));
        daftarBarang.add(new Barang(4, "PC", "Computer", 12000000));

        int pilihMenu = 0;
        do {
            System.out.println("\n---Program Toko Elektronik----");
            System.out.println("1. Pesan Barang");
            System.out.println("2. Lihat Pesanan");
            System.out.println("3. Keluar");
            System.out.print("Pilihan : ");
            pilihMenu = in.nextInt();

            switch (pilihMenu) {
                case 1:
                    pesanBarang();
                    break;
                case 2:
                    lihatPesanan();
                    break;
                case 3:
                    System.out.println("Terima kasih telah menggunakan program!");
                    break;
                default:
                    System.out.println("Pilihan tidak tersedia!");
            }

        } while (pilihMenu != 3);
    }

    // ================================
    // MENU PESAN BARANG
    // ================================
    static void pesanBarang() {
        System.out.println("\n----Daftar Barang----");
        for (Barang b : daftarBarang) {
            System.out.println("No  : " + b.id);
            System.out.println("Nama : " + b.nama);
            System.out.println("Tipe : " + b.tipe);
            System.out.println("Harga : " + b.harga);
            System.out.println("-------------------------------");
        }

        System.out.print("Pilih : ");
        int pilih = in.nextInt();
        Barang dipilih = null;

        for (Barang b : daftarBarang) {
            if (b.id == pilih) dipilih = b;
        }

        if (dipilih == null) {
            System.out.println("Barang tidak ditemukan!");
            return;
        }

        System.out.println("\nNama : " + dipilih.nama);
        System.out.println("Tipe : " + dipilih.tipe);
        System.out.println("Harga : " + dipilih.harga);

        System.out.println("----Tipe Pembayaran----");
        System.out.println("1. Cash");
        System.out.println("2. Credit");
        System.out.print("Pilih : ");
        int bayarType = in.nextInt();

        String metode = (bayarType == 1) ? "Cash" : "Credit";

        boolean lunas = false;
        int cicilan = 0;
        int jumlahBayar = 0;

        if (metode.equals("Cash")) {
            System.out.print("Bayar (Y/N): ");
            char confirm = in.next().charAt(0);

            if (confirm == 'Y' || confirm == 'y') {
                jumlahBayar = dipilih.harga;
                lunas = true;
                System.out.println("Transaksi telah dibayar lunas");
            } else {
                System.out.println("Transaksi telah disimpan (belum dibayar)");
            }

        } else { // Pembayaran Credit
            System.out.println("Lama Cicilan (3/6/9/12): ");
            cicilan = in.nextInt();

            jumlahBayar = dipilih.harga / cicilan;

            System.out.println("Harga per cicilan : " + jumlahBayar);
            System.out.print("Bayar cicilan pertama (Y/N): ");
            char confirm = in.next().charAt(0);

            if (confirm == 'Y' || confirm == 'y') {
                lunas = true;
                System.out.println("Transaksi telah dibayar");
            } else {
                System.out.println("Transaksi disimpan (belum dibayar)");
            }
        }

        // Simpan transaksi
        daftarTransaksi.add(new Transaksi(dipilih, metode, lunas, cicilan, jumlahBayar));
    }

    // ================================
    // MENU LIHAT PESANAN
    // ================================
    static void lihatPesanan() {
        System.out.println("\n----Daftar Pesanan----");

        if (daftarTransaksi.isEmpty()) {
            System.out.println("Belum ada transaksi!");
            return;
        }

        for (int i = 0; i < daftarTransaksi.size(); i++) {
            Transaksi t = daftarTransaksi.get(i);

            System.out.println((i + 1) + ". " + t.barang.nama);
            System.out.println("   Tipe     : " + t.barang.tipe);
            System.out.println("   Harga    : " + t.barang.harga);
            System.out.println("   Metode   : " + t.metode);
            System.out.println("   Lunas    : " + (t.lunas ? "Ya" : "Belum"));
            if (t.metode.equals("Credit")) {
                System.out.println("   Cicilan  : " + t.cicilanBulan + " bulan");
                System.out.println("   Bayar/bln: " + t.bayar);
            }
            System.out.println("----------------------------------");
        }
    }
}
