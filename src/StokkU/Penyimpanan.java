package StokkU;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

public class Penyimpanan {

    private static final String NAMA_FILE = "data_barang.csv";

    // Menulis semua barang ke file, satu barang per baris
    public static void simpan(ArrayList<Barang> daftar) {
        try (PrintWriter out = new PrintWriter(new FileWriter(NAMA_FILE))) {
            for (Barang b : daftar) {
                out.println(b.getKode() + ";" + b.getNama().replace(";", ",")
                        + ";" + b.getHarga() + ";" + b.getJumlah());
            }
        } catch (IOException e) {
            System.out.println("Gagal menyimpan: " + e.getMessage());
        }
    }

    // Membaca barang dari file, mengembalikan list (kosong kalau file belum ada)
    public static ArrayList<Barang> muat() {
        ArrayList<Barang> daftar = new ArrayList<>();
        File f = new File(NAMA_FILE);
        if (!f.exists()) {
            return daftar;
        }
        try (BufferedReader in = new BufferedReader(new FileReader(f))) {
            String baris;
            while ((baris = in.readLine()) != null) {
                String[] p = baris.split(";");
                if (p.length != 4) {
                    continue;   // lewati baris yang rusak
                }
                try {
                    daftar.add(new Barang(p[0], p[1],
                            Integer.parseInt(p[2]), Integer.parseInt(p[3])));
                } catch (NumberFormatException e) {
                    // lewati baris dengan angka yang tidak valid
                }
            }
        } catch (IOException e) {
            System.out.println("Gagal membaca: " + e.getMessage());
        }
        return daftar;
    }
}
