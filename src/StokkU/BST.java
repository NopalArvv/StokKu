package StokkU;

public class BST {

    private Node root;

    public BST() {
        root = null;
    }

    // Memasukkan barang, urutan berdasarkan nama
    public void insert(Barang barang) {
        root = insertRekursif(root, barang);
    }

    private Node insertRekursif(Node node, Barang barang) {
        if (node == null) {
            return new Node(barang);
        }
        int banding = barang.getNama().compareToIgnoreCase(node.data.getNama());
        if (banding < 0) {
            node.kiri = insertRekursif(node.kiri, barang);
        } else {
            node.kanan = insertRekursif(node.kanan, barang);
        }
        return node;
    }

    // Menampilkan semua barang terurut berdasarkan nama (A-Z)
    public void inorder() {
        inorderRekursif(root);
    }

    private void inorderRekursif(Node node) {
        if (node == null) {
            return;
        }
        inorderRekursif(node.kiri);
        node.data.display();
        inorderRekursif(node.kanan);
    }

    // Mencari barang berdasarkan nama
    public Barang find(String nama) {
        Node sekarang = root;
        while (sekarang != null) {
            int banding = nama.compareToIgnoreCase(sekarang.data.getNama());
            if (banding == 0) {
                return sekarang.data;
            } else if (banding < 0) {
                sekarang = sekarang.kiri;
            } else {
                sekarang = sekarang.kanan;
            }
        }
        return null;
    }
    
        private boolean berhasilHapus;

    // Menghapus barang berdasarkan nama dan kode
    public boolean delete(String nama, String kode) {
        berhasilHapus = false;
        root = deleteRekursif(root, nama, kode);
        return berhasilHapus;
    }

    private Node deleteRekursif(Node node, String nama, String kode) {
        if (node == null) {
            return null;   // tidak ditemukan
        }

        int banding = nama.compareToIgnoreCase(node.data.getNama());

        if (banding < 0) {
            node.kiri = deleteRekursif(node.kiri, nama, kode);
        } else if (banding > 0 || !node.data.getKode().equals(kode)) {
            node.kanan = deleteRekursif(node.kanan, nama, kode);
        } else {
            // node ditemukan
            berhasilHapus = true;

            if (node.kiri == null) {
                return node.kanan;          // kasus 1 dan 2
            }
            if (node.kanan == null) {
                return node.kiri;           // kasus 2
            }

            // kasus 3: dua anak, cari successor (terkecil di sisi kanan)
            Node successor = node.kanan;
            while (successor.kiri != null) {
                successor = successor.kiri;
            }
            node.data = successor.data;
            node.kanan = hapusTerkecil(node.kanan);
        }
        return node;
    }

    // Membuang node paling kiri (terkecil) dari sebuah subtree
    private Node hapusTerkecil(Node node) {
        if (node.kiri == null) {
            return node.kanan;
        }
        node.kiri = hapusTerkecil(node.kiri);
        return node;
    }
    
        // Mengumpulkan semua barang (terurut berdasarkan nama) ke dalam list
    public java.util.ArrayList<Barang> semuaBarang() {
        java.util.ArrayList<Barang> list = new java.util.ArrayList<>();
        kumpulkan(root, list);
        return list;
    }

    private void kumpulkan(Node node, java.util.ArrayList<Barang> list) {
        if (node == null) {
            return;
        }
        kumpulkan(node.kiri, list);
        list.add(node.data);
        kumpulkan(node.kanan, list);
    }
}
