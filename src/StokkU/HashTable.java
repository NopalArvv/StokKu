package StokkU;

public class HashTable {

    private Barang[] tabel;
    private int ukuran;
    private int jumlahData;
    private Barang hapus;   // penanda slot yang sudah dihapus

    public HashTable(int ukuran) {
        this.ukuran = ukuran;
        this.tabel = new Barang[ukuran];
        this.jumlahData = 0;
        this.hapus = new Barang("-1", "", 0, 0);
    }

    // Mengubah kode (String) menjadi angka
    public int keyToInt(String kode) {
        int hash = 0;
        for (int i = 0; i < kode.length(); i++) {
            hash = (hash * 31 + kode.charAt(i)) % 100003;
        }
        return hash;
    }

    // Fungsi hash utama: menentukan indeks awal
    public int hashFunc1(int key) {
        return key % ukuran;
    }

    // Fungsi hash kedua: menentukan langkah loncat saat terjadi tabrakan
    public int hashFunc2(int key) {
        return 7 - key % 7;
    }

    // Menampilkan isi tabel
    public void display() {
        for (int i = 0; i < ukuran; i++) {
            if (tabel[i] == null) {
                System.out.println(i + " : **");
            } else if (tabel[i] == hapus) {
                System.out.println(i + " : -1 (dihapus)");
            } else {
                System.out.println(i + " : " + tabel[i].getKode());
            }

        }
    }

    public int getJumlahData() {
        return jumlahData;
    }

    public int getUkuran() {
        return ukuran;
    }

    // Memasukkan barang ke tabel dengan double hashing
    public boolean insert(Barang barang) {
        String kode = barang.getKode();
        int key = keyToInt(kode);
        int indeks = hashFunc1(key);
        int langkah = hashFunc2(key);
        int slotTujuan = -1;

        for (int i = 0; i < ukuran; i++) {
            if (tabel[indeks] == null) {
                if (slotTujuan == -1) {
                    slotTujuan = indeks;
                }
                break;
            }
            if (tabel[indeks] == hapus) {
                if (slotTujuan == -1) {
                    slotTujuan = indeks;
                }
            } else if (tabel[indeks].getKode().equals(kode)) {
                System.out.println("Gagal: kode " + kode + " sudah ada");
                return false;
            }
            indeks = (indeks + langkah) % ukuran;
        }

        if (slotTujuan == -1) {
            System.out.println("Gagal: tabel penuh");
            return false;
        }

        tabel[slotTujuan] = barang;
        jumlahData++;
        System.out.println(kode + " disimpan di indeks " + slotTujuan);
        return true;
    }

    // Mencari barang berdasarkan kode
    public Barang find(String kode) {
        int key = keyToInt(kode);
        int indeks = hashFunc1(key);
        int langkah = hashFunc2(key);

        for (int i = 0; i < ukuran; i++) {
            if (tabel[indeks] == null) {
                return null;   // slot kosong: barang pasti tidak ada
            }
            if (tabel[indeks] != hapus && tabel[indeks].getKode().equals(kode)) {
                return tabel[indeks];
            }
            indeks = (indeks + langkah) % ukuran;
        }
        return null;
    }

    // Menghapus barang berdasarkan kode, mengembalikan barang yang dihapus
    public Barang delete(String kode) {
        int key = keyToInt(kode);
        int indeks = hashFunc1(key);
        int langkah = hashFunc2(key);

        for (int i = 0; i < ukuran; i++) {
            if (tabel[indeks] == null) {
                return null;   // slot kosong: barang tidak ada
            }
            if (tabel[indeks] != hapus && tabel[indeks].getKode().equals(kode)) {
                Barang dihapus = tabel[indeks];
                tabel[indeks] = hapus;   // beri penanda, jangan dikosongkan
                jumlahData--;
                System.out.println(kode + " dihapus dari indeks " + indeks);
                return dihapus;
            }
            indeks = (indeks + langkah) % ukuran;
        }
        return null;
    }
}
