package StokkU;

public class Barang {

    private String kode;
    private String nama;
    private int harga;
    private int jumlah;

    public Barang(String kode, String nama, int harga, int jumlah) {
        this.kode = kode;
        this.nama = nama;
        this.harga = harga;
        this.jumlah = jumlah;
    }

    public String getKode() {
        return kode;
    }

    public String getNama() {
        return nama;
    }

    public int getHarga() {
        return harga;
    }

    public int getJumlah() {
        return jumlah;
    }

    public void setHarga(int harga) {
        this.harga = harga;
    }

    public void setJumlah(int jumlah) {
        this.jumlah = jumlah;
    }

    public void display() {
        System.out.println(kode + " | " + nama + " | Rp" + harga + " | stok: " + jumlah);
    }
}
