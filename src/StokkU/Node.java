package StokkU;

public class Node {
    public Barang data;
    public Node kiri;
    public Node kanan;

    public Node(Barang data) {
        this.data = data;
        this.kiri = null;
        this.kanan = null;
    }
}