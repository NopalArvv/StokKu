package StokkU;

import java.util.ArrayList;
import java.util.Scanner;

public class TokoApp {
    private static HashTable hash = new HashTable(101);
    private static BST bst = new BST();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int pilihan;
        do {
            tampilMenu();
            pilihan = bacaInt("Pilih menu: ");
            switch (pilihan) {
                case 1:
                    tambahBarang();
                    break;
                case 2:
                    cariBarang();
                    break;
                case 3:
                    tampilTerurutNama();
                    break;
                case 4:
                    tampilTerurutHarga();
                    break;
                case 5:
                    tampilStokMenipis();
                    break;
                case 6:
                    hapusBarang();
                    break;
                case 7:
                    System.out.println("Terima kasih.");
                    break;
                default:
                    System.out.println("Menu tidak valid.");
            }
            System.out.println();
        } while (pilihan != 7);
    }

    private static void tampilMenu() {
        System.out.println("===== MENU TOKO =====");
        System.out.println("1. Tambah barang");
        System.out.println("2. Cari barang berdasarkan kode");
        System.out.println("3. Tampil terurut berdasarkan nama");
        System.out.println("4. Tampil terurut berdasarkan harga");
        System.out.println("5. Tampil barang stok menipis");
        System.out.println("6. Hapus barang");
        System.out.println("7. Keluar");
    }

    private static void tambahBarang() {
        String kode = bacaString("Kode barang : ");
        String nama = bacaString("Nama barang : ");
        int harga = bacaInt("Harga       : ");
        int jumlah = bacaInt("Jumlah      : ");

        Barang b = new Barang(kode, nama, harga, jumlah);
        if (hash.insert(b)) {
            bst.insert(b);
            System.out.println("Barang berhasil ditambahkan.");
        }
    }

    private static void cariBarang() {
        String kode = bacaString("Kode yang dicari: ");
        Barang b = hash.find(kode);
        if (b != null) {
            b.display();
        } else {
            System.out.println("Barang dengan kode " + kode + " tidak ditemukan.");
        }
    }

    private static void tampilTerurutNama() {
        if (bst.semuaBarang().isEmpty()) {
            System.out.println("Belum ada barang.");
            return;
        }
        System.out.println("--- Terurut berdasarkan nama ---");
        bst.inorder();
    }

    private static void tampilTerurutHarga() {
        ArrayList<Barang> semua = bst.semuaBarang();
        if (semua.isEmpty()) {
            System.out.println("Belum ada barang.");
            return;
        }
        Heap heap = new Heap(semua.size(), true);
        for (Barang b : semua) {
            heap.insert(b);
        }
        System.out.println("--- Terurut berdasarkan harga (termurah) ---");
        while (!heap.isEmpty()) {
            heap.removeMin().display();
        }
    }

    private static void tampilStokMenipis() {
        ArrayList<Barang> semua = bst.semuaBarang();
        if (semua.isEmpty()) {
            System.out.println("Belum ada barang.");
            return;
        }
        int batas = bacaInt("Tampilkan barang dengan stok <= ");
        Heap heap = new Heap(semua.size(), false);
        for (Barang b : semua) {
            heap.insert(b);
        }
        System.out.println("--- Stok menipis ---");
        boolean ada = false;
        while (!heap.isEmpty()) {
            Barang b = heap.removeMin();
            if (b.getJumlah() > batas) {
                break;
            }
            b.display();
            ada = true;
        }
        if (!ada) {
            System.out.println("Tidak ada barang dengan stok <= " + batas);
        }
    }

    private static void hapusBarang() {
        String kode = bacaString("Kode yang dihapus: ");
        Barang b = hash.delete(kode);
        if (b != null) {
            bst.delete(b.getNama(), b.getKode());
            System.out.println("Barang berhasil dihapus.");
        } else {
            System.out.println("Barang dengan kode " + kode + " tidak ditemukan.");
        }
    }

    private static String bacaString(String pesan) {
        System.out.print(pesan);
        return sc.nextLine().trim();
    }

    private static int bacaInt(String pesan) {
        while (true) {
            System.out.print(pesan);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Masukkan angka yang valid.");
            }
        }
    }
}
