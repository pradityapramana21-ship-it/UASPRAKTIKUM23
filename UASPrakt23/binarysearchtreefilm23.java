package UASPrakt23;
public class binarysearchtreefilm23 {
nodefilm23 root;

public boolean isempty() { // method mengecek pohon biner masih kosong atau tidak 
    return root == null;  }

public void add(film23 data) { // method menambah keterangan film
    root = tambah(root, data); }
nodefilm23 tambah(nodefilm23 current, film23 data) { // method ini menentukan posisi node baru
    if (current == null) return new nodefilm23(data);
    if (data.kodefilm.compareTo(current.data.kodefilm) < 0) {
        current.left = tambah(current.left, data);
    } else if (data.kodefilm.compareTo(current.data.kodefilm) > 0) {
        current.right = tambah(current.right, data); }
return current;}

    public boolean find(String kodefilm) { // method mencari kode film berada di bst 
    return cari(root, kodefilm); }
    boolean cari(nodefilm23 current, String kodefilm) {
        if (current == null) return false;
        if (kodefilm.equals(current.data.kodefilm)) return true;
        return kodefilm.compareTo(current.data.kodefilm) < 0
                ? cari(current.left, kodefilm)
                : cari(current.right, kodefilm); }

    public void traverseinorder(nodefilm23 node) { // method menampilkan isi tree dengan urutan in‑order traversal yakni dari cabang kiri, node sekarang, lalu cabang ke kanan
        if (node != null) {
            traverseinorder(node.left);
            System.out.println(node.data.kodefilm + " - " + node.data.judul);
            traverseinorder(node.right); }
    }

    public void traversepreorder(nodefilm23 node) { // method menampilkan isi tree dengan urutan pre‑order traversal yakni dari node sekarang, cabang kiri lalu cabang kanan 
        if (node != null) {
            System.out.println(node.data.kodefilm + " - " + node.data.judul);
            traversepreorder(node.left);
            traversepreorder(node.right); }
    }

    public int hitungjumlahfilm(nodefilm23 node) { // method menghitung berapa banyak node film yang berada di dalam tree.
        if (node == null) return 0;
        return 1 + hitungjumlahfilm(node.left) + hitungjumlahfilm(node.right); }

    public film23 cariratingtertinggi(nodefilm23 node) { // method mencari film dengan nilai rating paling tinggi di seluruh tree
        if (node == null) return null;
        film23 max = node.data;
        film23 kiri = cariratingtertinggi(node.left);
        film23 kanan = cariratingtertinggi(node.right);
if (kiri != null && kiri.rating > max.rating) max = kiri;   // cek kiri, kalau lebih tinggi jadi max
if (kanan != null && kanan.rating > max.rating) max = kanan; // cek kanan, kalau lebih tinggi jadi max
return max;} // hasil akhir: film dengan rating tertinggi
}