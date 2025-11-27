package week8;

import java.util.ArrayList;
import java.util.Scanner;

public class MainClass {
    static ArrayList<Item> ListOfItems = new ArrayList<>();
    static ArrayList<Payment> ListOfPayments = new ArrayList<>();
    static Scanner s = new Scanner(System.in);

    static void seedData() {
        ListOfItems.add(new Item("Kulkas", "Elektronik", 4800000));
        ListOfItems.add(new Item("TV", "Elektronik", 3200000));
        ListOfItems.add(new Item("Laptop", "Komputer", 12800000));
        ListOfItems.add(new Item("PC", "Komputer", 12000000));
    }

    static void printItem(Item item) {
        System.out.println("Nama    : " + item.getName());
        System.out.println("Tipe    : " + item.getType());
        System.out.println("Harga   : " + item.getPrice());
    }

    public static void main(String[] args) {
        int opt = 0;
        seedData();
        do {
            System.out.println("---Program Toko Elektronik---");
            System.out.println("1. Daftar Barang");
            System.out.println("2. Lihat Pesanan");
            System.out.println("0. Keluar");
            System.out.print("Pilih : ");
            opt = s.nextInt();

            if (opt == 1) {
                System.out.println("---Daftar Barang---");
                for (int i = 0; i < ListOfItems.size(); i++) {
                    System.out.println((i + 1) + ".");
                    printItem(ListOfItems.get(i));
                    System.out.println("------------------------------");
                }
                System.out.print("Pilih : ");
                int pilihan = s.nextInt(); // Tambahkan logika pemesanan jika diperlukan
            } else if (opt == 2) {
                System.out.println("---Daftar Pesanan---");
                // Tambahkan logika untuk menampilkan ListOfPayments
            } else if (opt == 0) {
                System.out.println("Terima Kasih");
            } else {
                System.out.println("Salah Input");
            }
        } while (opt != 0);
    }
}
