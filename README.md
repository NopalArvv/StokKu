# StokKu

Aplikasi manajemen stok barang toko berbasis Java Swing. Projek UAS mata kuliah Struktur Data. Seluruh struktur datanya (hash table, binary search tree, dan heap) ditulis sendiri tanpa memakai koleksi bawaan Java seperti `HashMap` atau `TreeMap`.

## Anggota kelompok

| No | Nama | 
|----|------|
| 1 | Quthbuddin Muhammad Ba’Alawy | 
| 2 | Ahmad Rizqullah Ramadhan | 
| 3 | Naufal Aufa Fairus Arifianto | 

Mata kuliah: Struktur Data

Dosen: Dr. Totok Chamidy, M.Kom

## Fitur

- **Tambah barang** (kode, nama, harga, jumlah) dengan validasi input dan penolakan kode kembar
- **Cari barang** berdasarkan kode, tabel hanya menampilkan barang yang dicari
- **Hapus barang** berdasarkan kode
- **Tambah stok** dan **Kurangi stok** tanpa membuat barang baru (stok tidak bisa negatif)
- **Ubah harga** barang
- **Urut nama (A-Z)**, **urut harga (termurah)**, dan **stok menipis** (stok di bawah batas yang dipilih)
- **Data awal:** 10 barang tersedia saat program pertama kali dibuka
- **Penyimpanan ke file:** data disimpan ke `data_barang.csv` dan dimuat lagi saat program dibuka
- Stok yang kurang dari atau sama dengan 10 ditampilkan merah di tabel

## Struktur data yang dipakai

| Struktur data | Dipakai untuk |
|---------------|---------------|
| **Hash table** (double hashing) | Cari, tambah, hapus berdasarkan kode barang, dan pengecekan kode kembar |
| **Binary search tree** | Menampilkan barang terurut berdasarkan nama (inorder traversal) |
| **Heap (min-heap)** | Mengurutkan berdasarkan harga dan menampilkan barang stok menipis |

Hash table dan BST menyimpan objek `Barang` yang sama, sehingga perubahan harga atau stok otomatis sinkron di keduanya.

## Batasan

- Ukuran hash table 211 (bilangan prima supaya double hashing menjangkau semua slot)
- Maksimum **200 jenis barang**
- Stok maksimum **100.000** per barang

## Struktur projek

```
src/StokkU/
├── Barang.java        data barang
├── HashTable.java     hash table dengan double hashing
├── Node.java          simpul untuk BST
├── BST.java           binary search tree berdasarkan nama
├── Heap.java          min-heap (kunci harga atau stok)
├── Penyimpanan.java   simpan dan muat data_barang.csv
├── TokoGUI.java       tampilan Swing (kelas utama)
└── TokoApp.java       versi menu teks (konsol) yang lebih lama
lib/
└── flatlaf-3.8.jar    library tema tampilan
```

## Cara menjalankan

### Lewat NetBeans (disarankan)

1. Pastikan JDK terpasang (projek dibuat dengan JDK 24).
2. Buka NetBeans, pilih **File**, lalu **Open Project**, dan pilih folder projek ini.
3. Klik kanan `TokoGUI.java`, lalu pilih **Run File** (Shift + F6).

Library `lib/flatlaf-3.8.jar` sudah termasuk dalam repositori. Kalau NetBeans melaporkan library tidak ditemukan, klik kanan projek, pilih **Properties**, lalu **Libraries**, dan tambahkan `lib/flatlaf-3.8.jar` lewat **Add JAR/Folder**.

### Lewat command line (Windows)

```
javac -cp lib/flatlaf-3.8.jar -d out src/StokkU/*.java
java -cp "out;lib/flatlaf-3.8.jar" StokkU.TokoGUI
```

## Catatan

- Saat pertama dijalankan, program membuat `data_barang.csv` berisi 10 barang awal. Hapus file itu untuk mengembalikan data ke kondisi awal.
- Peringatan merah `restricted method` di panel Output saat dijalankan di JDK terbaru berasal dari library FlatLaf dan tidak memengaruhi program.
