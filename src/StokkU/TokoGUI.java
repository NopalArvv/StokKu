package StokkU;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

public class TokoGUI extends JFrame {

    // Struktur data
    private HashTable hash = new HashTable(211);
    private BST bst = new BST();
    private static final int STOK_MAKSIMUM = 100000;
    private static final int JENIS_MAKSIMUM = 200;

    // Komponen tampilan
    private JTextField txtKode, txtNama, txtHarga, txtJumlah;
    private JButton btnTambah, btnCari, btnHapus;
    private JButton btnUrutNama, btnUrutHarga, btnStokMenipis, btnTambahStok, btnKurangiStok, btnUbahHarga;
    private JTable tabel;
    private DefaultTableModel model;
    private JLabel lblStatus;

    public TokoGUI() {
        setTitle("StokKu - Manajemen Barang Toko");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(780, 480);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // ===== Panel kiri: form dan tombol aksi =====
        txtKode = new JTextField(12);
        txtNama = new JTextField(12);
        txtHarga = new JTextField(12);
        txtJumlah = new JTextField(12);

        JPanel panelForm = new JPanel(new GridLayout(4, 2, 5, 8));
        panelForm.add(new JLabel("Kode"));
        panelForm.add(txtKode);
        panelForm.add(new JLabel("Nama"));
        panelForm.add(txtNama);
        panelForm.add(new JLabel("Harga"));
        panelForm.add(txtHarga);
        panelForm.add(new JLabel("Jumlah"));
        panelForm.add(txtJumlah);

        btnTambah = new JButton("Tambah");
        btnCari = new JButton("Cari (kode)");
        btnHapus = new JButton("Hapus (kode)");

        JPanel panelAksi = new JPanel(new GridLayout(3, 1, 5, 8));
        panelAksi.add(btnTambah);
        panelAksi.add(btnCari);
        panelAksi.add(btnHapus);

        JPanel panelKiri = new JPanel();
        panelKiri.setLayout(new BoxLayout(panelKiri, BoxLayout.Y_AXIS));
        panelKiri.setBorder(BorderFactory.createTitledBorder("Data Barang"));
        panelKiri.add(panelForm);
        panelKiri.add(Box.createVerticalStrut(15));
        panelKiri.add(panelAksi);

        JPanel sisiKiri = new JPanel(new BorderLayout());
        sisiKiri.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 0));
        sisiKiri.add(panelKiri, BorderLayout.NORTH);
        add(sisiKiri, BorderLayout.WEST);

        // ===== Tengah: tabel =====
        model = new DefaultTableModel(new String[]{"Kode", "Nama", "Harga", "Jumlah"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabel = new JTable(model);
        JScrollPane scroll = new JScrollPane(tabel);
        scroll.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 10));
        add(scroll, BorderLayout.CENTER);

        // ===== Bawah: tombol tampilan dan status =====
        btnUrutNama = new JButton("Urut Nama (A-Z)");
        btnUrutHarga = new JButton("Urut Harga (Termurah)");
        btnStokMenipis = new JButton("Stok Menipis");

        JPanel panelTombolBawah = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelTombolBawah.add(btnUrutNama);
        panelTombolBawah.add(btnUrutHarga);
        panelTombolBawah.add(btnStokMenipis);
        btnTambahStok = new JButton("Tambah Stok");
        panelTombolBawah.add(btnTambahStok);
        btnKurangiStok = new JButton("Kurangi Stok");
        panelTombolBawah.add(btnKurangiStok);
        btnUbahHarga = new JButton("Ubah Harga");
        panelTombolBawah.add(btnUbahHarga);

        lblStatus = new JLabel("Siap.");
        lblStatus.setBorder(BorderFactory.createEmptyBorder(0, 12, 8, 0));

        JPanel panelBawah = new JPanel(new BorderLayout());
        panelBawah.add(panelTombolBawah, BorderLayout.NORTH);
        panelBawah.add(lblStatus, BorderLayout.SOUTH);
        add(panelBawah, BorderLayout.SOUTH);
        btnTambah.addActionListener(e -> tambahBarang());
        btnCari.addActionListener(e -> cariBarang());
        btnHapus.addActionListener(e -> hapusBarang());
        btnUrutNama.addActionListener(e -> urutNama());
        btnUrutHarga.addActionListener(e -> urutHarga());
        btnStokMenipis.addActionListener(e -> stokMenipis());
        btnTambahStok.addActionListener(e -> tambahStok());
        btnKurangiStok.addActionListener(e -> kurangiStok());
        btnUbahHarga.addActionListener(e -> ubahHarga());
        muatData();

        // ===== Palet warna =====
        java.awt.Color teal = new java.awt.Color(15, 98, 108);
        java.awt.Color tealMuda = new java.awt.Color(178, 223, 219);
        java.awt.Color latar = new java.awt.Color(244, 248, 248);
        java.awt.Color kuning = new java.awt.Color(245, 166, 35);
        java.awt.Color bata = new java.awt.Color(204, 85, 70);
        java.awt.Color putih = java.awt.Color.WHITE;

        // ===== Header aplikasi =====
        JLabel judul = new JLabel("StokKu");
        judul.setForeground(putih);
        judul.setFont(judul.getFont().deriveFont(java.awt.Font.BOLD, 26f));

        JLabel subjudul = new JLabel("Manajemen stok barang toko dengan Hash Table, BST, dan Heap");
        subjudul.setForeground(tealMuda);
        subjudul.setFont(subjudul.getFont().deriveFont(13f));

        JPanel teksHeader = new JPanel();
        teksHeader.setLayout(new BoxLayout(teksHeader, BoxLayout.Y_AXIS));
        teksHeader.setOpaque(false);
        teksHeader.add(judul);
        teksHeader.add(subjudul);

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(teal);
        header.setBorder(BorderFactory.createEmptyBorder(14, 22, 14, 22));
        header.add(teksHeader, BorderLayout.WEST);
        add(header, BorderLayout.NORTH);

        // ===== Warna latar =====
        getContentPane().setBackground(latar);
        sisiKiri.setBackground(latar);
        panelKiri.setBackground(latar);
        panelForm.setBackground(latar);
        panelAksi.setBackground(latar);
        panelBawah.setBackground(latar);
        panelTombolBawah.setBackground(latar);
        scroll.getViewport().setBackground(putih);

        // ===== Warna tombol =====
        JButton[] tombolUtama = {btnTambah, btnCari, btnUrutNama,
            btnUrutHarga, btnStokMenipis};
        for (JButton t : tombolUtama) {
            t.setBackground(teal);
            t.setForeground(putih);
        }
        btnTambahStok.setBackground(kuning);
        btnTambahStok.setForeground(new java.awt.Color(60, 40, 0));
        btnKurangiStok.setBackground(new java.awt.Color(217, 119, 6));
        btnKurangiStok.setForeground(putih);
        btnKurangiStok.setFocusPainted(false);
        btnKurangiStok.setFont(btnKurangiStok.getFont().deriveFont(java.awt.Font.BOLD));
        btnKurangiStok.setCursor(java.awt.Cursor.getPredefinedCursor(java.awt.Cursor.HAND_CURSOR));
        btnUbahHarga.setBackground(teal);
        btnUbahHarga.setForeground(putih);
        btnUbahHarga.setFocusPainted(false);
        btnUbahHarga.setFont(btnUbahHarga.getFont().deriveFont(java.awt.Font.BOLD));
        btnUbahHarga.setCursor(java.awt.Cursor.getPredefinedCursor(java.awt.Cursor.HAND_CURSOR));
        btnHapus.setBackground(bata);
        btnHapus.setForeground(putih);

        JButton[] semuaTombol = {btnTambah, btnCari, btnHapus, btnUrutNama,
            btnUrutHarga, btnStokMenipis, btnTambahStok};
        for (JButton t : semuaTombol) {
            t.setFocusPainted(false);
            t.setFont(t.getFont().deriveFont(java.awt.Font.BOLD));
            t.setCursor(java.awt.Cursor.getPredefinedCursor(java.awt.Cursor.HAND_CURSOR));
        }

        // ===== Header tabel =====
        tabel.getTableHeader().setBackground(teal);
        tabel.getTableHeader().setForeground(putih);
        tabel.getTableHeader().setFont(
                tabel.getTableHeader().getFont().deriveFont(java.awt.Font.BOLD));
        tabel.setSelectionBackground(tealMuda);
        tabel.setSelectionForeground(java.awt.Color.BLACK);

        // ===== Tampilan tabel =====
        tabel.setDefaultRenderer(Object.class, new PewarnaTabel());
        tabel.setRowHeight(28);
        tabel.setIntercellSpacing(new java.awt.Dimension(0, 0));
        tabel.setShowGrid(false);
    }

    // Mengisi tabel dengan daftar barang
    private void isiTabel(java.util.ArrayList<Barang> daftar) {
        model.setRowCount(0);
        for (Barang b : daftar) {
            model.addRow(new Object[]{b.getKode(), b.getNama(), b.getHarga(), b.getJumlah()});
        }
    }

    // Kosongkan isian form
    private void bersihkanForm() {
        txtKode.setText("");
        txtNama.setText("");
        txtHarga.setText("");
        txtJumlah.setText("");
        txtKode.requestFocus();
    }

    private void tambahBarang() {
        String kode = txtKode.getText().trim();
        String nama = txtNama.getText().trim();

        if (kode.isEmpty() || nama.isEmpty()) {
            lblStatus.setText("Kode dan nama tidak boleh kosong.");
            return;
        }

        int harga, jumlah;
        try {
            harga = Integer.parseInt(txtHarga.getText().trim());
            jumlah = Integer.parseInt(txtJumlah.getText().trim());
        } catch (NumberFormatException e) {
            lblStatus.setText("Harga dan jumlah harus berupa angka.");
            return;
        }

        if (hash.getJumlahData() >= JENIS_MAKSIMUM && hash.find(kode) == null) {
            lblStatus.setText("Gagal: kapasitas penuh (maksimum "
                    + JENIS_MAKSIMUM + " jenis barang).");
            return;
        }

        Barang b = new Barang(kode, nama, harga, jumlah);
        if (hash.insert(b)) {
            bst.insert(b);
            simpanData();
            isiTabel(bst.semuaBarang());
            lblStatus.setText("Barang " + kode + " berhasil ditambahkan.");
            bersihkanForm();
        } else {
            lblStatus.setText("Gagal: kode " + kode + " sudah ada.");
        }
    }

    // Mencari barang berdasarkan kode (hash table), tabel hanya menampilkan hasilnya
    private void cariBarang() {
        String kode = txtKode.getText().trim();
        if (kode.isEmpty()) {
            lblStatus.setText("Isi kolom Kode dulu untuk mencari.");
            return;
        }

        Barang b = hash.find(kode);
        if (b == null) {
            isiTabel(new java.util.ArrayList<Barang>());
            lblStatus.setText("Barang dengan kode " + kode + " tidak ditemukan.");
            return;
        }

        java.util.ArrayList<Barang> hasil = new java.util.ArrayList<>();
        hasil.add(b);
        isiTabel(hasil);
        lblStatus.setText("Ditemukan: " + b.getNama() + ", Rp" + b.getHarga()
                + ", stok " + b.getJumlah() + ". Klik Urut Nama untuk menampilkan semua.");
    }

    // Menghapus barang berdasarkan kode (hash table, lalu BST)
    private void hapusBarang() {
        String kode = txtKode.getText().trim();
        if (kode.isEmpty()) {
            lblStatus.setText("Isi kolom Kode dulu untuk menghapus.");
            return;
        }

        Barang b = hash.delete(kode);
        if (b == null) {
            lblStatus.setText("Barang dengan kode " + kode + " tidak ditemukan.");
            return;
        }

        bst.delete(b.getNama(), b.getKode());
        simpanData();
        isiTabel(bst.semuaBarang());
        lblStatus.setText("Barang " + kode + " berhasil dihapus.");
        bersihkanForm();
    }

    // Menambah stok barang yang sudah ada (berdasarkan kode)
    private void tambahStok() {
        String kode = txtKode.getText().trim();
        if (kode.isEmpty()) {
            lblStatus.setText("Isi kolom Kode dulu untuk menambah stok.");
            return;
        }

        int tambahan;
        try {
            tambahan = Integer.parseInt(txtJumlah.getText().trim());
        } catch (NumberFormatException e) {
            lblStatus.setText("Isi kolom Jumlah dengan angka stok yang ditambahkan.");
            return;
        }
        if (tambahan <= 0) {
            lblStatus.setText("Jumlah stok yang ditambahkan harus lebih dari 0.");
            return;
        }

        Barang b = hash.find(kode);
        if (b == null) {
            lblStatus.setText("Barang dengan kode " + kode + " tidak ditemukan.");
            return;
        }

        if ((long) b.getJumlah() + tambahan > STOK_MAKSIMUM) {
            lblStatus.setText("Gagal: stok maksimum " + STOK_MAKSIMUM
                    + ". Sisa kapasitas " + (STOK_MAKSIMUM - b.getJumlah()) + ".");
            return;
        }

        int stokLama = b.getJumlah();
        b.setJumlah(stokLama + tambahan);
        simpanData();
        isiTabel(bst.semuaBarang());
        lblStatus.setText("Stok " + b.getNama() + " bertambah " + tambahan
                + " (" + stokLama + " menjadi " + b.getJumlah() + ").");
        bersihkanForm();
    }

    // Mengurangi stok barang (misalnya saat barang terjual)
    private void kurangiStok() {
        String kode = txtKode.getText().trim();
        if (kode.isEmpty()) {
            lblStatus.setText("Isi kolom Kode dulu untuk mengurangi stok.");
            return;
        }

        int kurang;
        try {
            kurang = Integer.parseInt(txtJumlah.getText().trim());
        } catch (NumberFormatException e) {
            lblStatus.setText("Isi kolom Jumlah dengan angka stok yang dikurangi.");
            return;
        }
        if (kurang <= 0) {
            lblStatus.setText("Jumlah stok yang dikurangi harus lebih dari 0.");
            return;
        }

        Barang b = hash.find(kode);
        if (b == null) {
            lblStatus.setText("Barang dengan kode " + kode + " tidak ditemukan.");
            return;
        }

        int stokLama = b.getJumlah();
        if (kurang > stokLama) {
            lblStatus.setText("Gagal: stok " + b.getNama() + " hanya " + stokLama
                    + ", tidak bisa dikurangi " + kurang + ".");
            return;
        }

        b.setJumlah(stokLama - kurang);
        simpanData();
        isiTabel(bst.semuaBarang());
        String info = "Stok " + b.getNama() + " berkurang " + kurang
                + " (" + stokLama + " menjadi " + b.getJumlah() + ").";
        if (b.getJumlah() == 0) {
            info += " Stok habis.";
        }
        lblStatus.setText(info);
        bersihkanForm();
    }

    // Mengubah harga barang (berdasarkan kode)
    private void ubahHarga() {
        String kode = txtKode.getText().trim();
        if (kode.isEmpty()) {
            lblStatus.setText("Isi kolom Kode dulu untuk mengubah harga.");
            return;
        }

        int hargaBaru;
        try {
            hargaBaru = Integer.parseInt(txtHarga.getText().trim());
        } catch (NumberFormatException e) {
            lblStatus.setText("Isi kolom Harga dengan angka harga baru.");
            return;
        }
        if (hargaBaru <= 0) {
            lblStatus.setText("Harga baru harus lebih dari 0.");
            return;
        }

        Barang b = hash.find(kode);
        if (b == null) {
            lblStatus.setText("Barang dengan kode " + kode + " tidak ditemukan.");
            return;
        }

        int hargaLama = b.getHarga();
        b.setHarga(hargaBaru);
        simpanData();
        isiTabel(bst.semuaBarang());
        lblStatus.setText("Harga " + b.getNama() + " diubah: Rp" + hargaLama
                + " menjadi Rp" + hargaBaru + ".");
        bersihkanForm();
    }

    // Tampil terurut berdasarkan nama (inorder BST)
    private void urutNama() {
        java.util.ArrayList<Barang> semua = bst.semuaBarang();
        if (semua.isEmpty()) {
            lblStatus.setText("Belum ada barang.");
            return;
        }
        isiTabel(semua);
        lblStatus.setText("Terurut berdasarkan nama (A-Z), lewat BST.");
    }

    // Tampil terurut berdasarkan harga (heap, termurah dulu)
    private void urutHarga() {
        java.util.ArrayList<Barang> semua = bst.semuaBarang();
        if (semua.isEmpty()) {
            lblStatus.setText("Belum ada barang.");
            return;
        }
        Heap heap = new Heap(semua.size(), true);
        for (Barang b : semua) {
            heap.insert(b);
        }
        java.util.ArrayList<Barang> hasil = new java.util.ArrayList<>();
        while (!heap.isEmpty()) {
            hasil.add(heap.removeMin());
        }
        isiTabel(hasil);
        lblStatus.setText("Terurut berdasarkan harga (termurah), lewat heap.");
    }

    // Tampil barang stok menipis (heap, stok terkecil dulu)
    private void stokMenipis() {
        java.util.ArrayList<Barang> semua = bst.semuaBarang();
        if (semua.isEmpty()) {
            lblStatus.setText("Belum ada barang.");
            return;
        }

        String input = javax.swing.JOptionPane.showInputDialog(
                this, "Tampilkan barang dengan stok <= ", "20");
        if (input == null) {
            return;   // dibatalkan
        }
        int batas;
        try {
            batas = Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            lblStatus.setText("Batas stok harus berupa angka.");
            return;
        }

        Heap heap = new Heap(semua.size(), false);
        for (Barang b : semua) {
            heap.insert(b);
        }
        java.util.ArrayList<Barang> hasil = new java.util.ArrayList<>();
        while (!heap.isEmpty()) {
            Barang b = heap.removeMin();
            if (b.getJumlah() > batas) {
                break;
            }
            hasil.add(b);
        }
        isiTabel(hasil);
        if (hasil.isEmpty()) {
            lblStatus.setText("Tidak ada barang dengan stok <= " + batas + ".");
        } else {
            lblStatus.setText(hasil.size() + " barang dengan stok <= " + batas + ".");
        }
    }

    // Memuat data dari file. Kalau file belum ada atau kosong, pakai data awal.
    private void muatData() {
        java.util.ArrayList<Barang> daftar = Penyimpanan.muat();
        boolean pakaiDataAwal = daftar.isEmpty();
        if (pakaiDataAwal) {
            daftar = dataAwal();
        }

        for (Barang b : daftar) {
            if (hash.insert(b)) {
                bst.insert(b);
            }
        }

        if (pakaiDataAwal) {
            simpanData();   // simpan sekali supaya file terbentuk
        }
        isiTabel(bst.semuaBarang());
    }

    // Barang awal yang muncul saat program pertama kali dibuka
    private java.util.ArrayList<Barang> dataAwal() {
        java.util.ArrayList<Barang> daftar = new java.util.ArrayList<>();
        daftar.add(new Barang("BRG001", "Beras", 15000, 20));
        daftar.add(new Barang("BRG002", "Gula", 14000, 35));
        daftar.add(new Barang("BRG003", "Minyak Goreng", 18000, 12));
        daftar.add(new Barang("BRG004", "Apel", 12000, 50));
        daftar.add(new Barang("BRG005", "Telur", 28000, 40));
        daftar.add(new Barang("BRG006", "Sabun Mandi", 4500, 0));
        daftar.add(new Barang("BRG007", "Kopi Sachet", 2000, 8));
        daftar.add(new Barang("BRG008", "Mie Instan", 3500, 60));
        daftar.add(new Barang("BRG009", "Susu Kotak", 6500, 5));
        daftar.add(new Barang("BRG010", "Teh Celup", 9000, 25));
        return daftar;
    }

    // Menyimpan seluruh data ke file
    private void simpanData() {
        Penyimpanan.simpan(bst.semuaBarang());
    }

    // Mengatur tampilan sel tabel: format rupiah, rata teks, dan baris selang-seling
    private static class PewarnaTabel extends javax.swing.table.DefaultTableCellRenderer {

        private final java.text.DecimalFormat rupiah;
        private final java.awt.Color barisGanjil = new java.awt.Color(236, 246, 246);

        PewarnaTabel() {
            java.text.DecimalFormatSymbols simbol = new java.text.DecimalFormatSymbols();
            simbol.setGroupingSeparator('.');
            rupiah = new java.text.DecimalFormat("#,##0", simbol);
        }

        @Override
        public java.awt.Component getTableCellRendererComponent(JTable table, Object value,
                boolean isSelected, boolean hasFocus, int row, int column) {
            super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

            // Kolom Harga (indeks 2) ditampilkan sebagai Rp12.000
            if (column == 2 && value instanceof Integer) {
                setText("Rp" + rupiah.format((Integer) value));
            }

            // Rata teks: Harga kanan, Jumlah tengah, sisanya kiri
            if (column == 2) {
                setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
            } else if (column == 3) {
                setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
            } else {
                setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
            }

            // Baris selang-seling (baris terpilih tetap memakai warna seleksi)
            if (!isSelected) {
                setBackground(row % 2 == 0 ? java.awt.Color.WHITE : barisGanjil);
                setForeground(java.awt.Color.BLACK);
            }

            // Stok menipis (<= 10) ditandai merah dan tebal
            setFont(table.getFont());
            if (column == 3 && value instanceof Integer && (Integer) value <= 10) {
                setForeground(new java.awt.Color(200, 40, 40));
                setFont(table.getFont().deriveFont(java.awt.Font.BOLD));
            }

            setBorder(BorderFactory.createEmptyBorder(0, 12, 0, 12));
            return this;
        }
    }

    public static void main(String[] args) {
        // Tema FlatLaf: harus dipasang sebelum jendela dibuat
        com.formdev.flatlaf.FlatLightLaf.setup();
        javax.swing.UIManager.put("Button.arc", 12);
        javax.swing.UIManager.put("Component.arc", 10);
        javax.swing.UIManager.put("TextComponent.arc", 10);

        SwingUtilities.invokeLater(() -> new TokoGUI().setVisible(true));
    }
}
