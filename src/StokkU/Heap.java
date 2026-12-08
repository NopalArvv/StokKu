package StokkU;

public class Heap {
    private Barang[] arr;
    private int ukuran;
    private boolean pakaiHarga;   // true: kunci harga, false: kunci jumlah (stok)

    public Heap(int kapasitas, boolean pakaiHarga) {
        this.arr = new Barang[kapasitas];
        this.ukuran = 0;
        this.pakaiHarga = pakaiHarga;
    }

    // Nilai yang dipakai sebagai kunci pembanding
    private int nilai(Barang b) {
        if (pakaiHarga) {
            return b.getHarga();
        }
        return b.getJumlah();
    }

    public boolean isEmpty() {
        return ukuran == 0;
    }

    // Memasukkan barang lalu menaikkannya ke posisi yang benar
    public boolean insert(Barang barang) {
        if (ukuran == arr.length) {
            System.out.println("Gagal: heap penuh");
            return false;
        }
        arr[ukuran] = barang;
        trickleUp(ukuran);
        ukuran++;
        return true;
    }

    private void trickleUp(int index) {
        Barang bawah = arr[index];
        int parent = (index - 1) / 2;
        while (index > 0 && nilai(arr[parent]) > nilai(bawah)) {
            arr[index] = arr[parent];
            index = parent;
            parent = (parent - 1) / 2;
        }
        arr[index] = bawah;
    }

    // Mengeluarkan barang dengan nilai terkecil (akar heap)
    public Barang removeMin() {
        if (ukuran == 0) {
            return null;
        }
        Barang akar = arr[0];
        ukuran--;
        arr[0] = arr[ukuran];
        trickleDown(0);
        return akar;
    }

    private void trickleDown(int index) {
        Barang atas = arr[index];
        int anakKecil;
        while (index < ukuran / 2) {
            int kiri = 2 * index + 1;
            int kanan = kiri + 1;
            if (kanan < ukuran && nilai(arr[kiri]) > nilai(arr[kanan])) {
                anakKecil = kanan;
            } else {
                anakKecil = kiri;
            }
            if (nilai(atas) <= nilai(arr[anakKecil])) {
                break;
            }
            arr[index] = arr[anakKecil];
            index = anakKecil;
        }
        arr[index] = atas;
    }
}