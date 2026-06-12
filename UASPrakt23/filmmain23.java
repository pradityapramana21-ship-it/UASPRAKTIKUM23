package UASPrakt23;
public class filmmain23 {
public static void main(String[] args) {
binarysearchtreefilm23 bst = new binarysearchtreefilm23();

bst.add(new film23("FL105", "Interstellar", "Sci-Fi", 8.6)); // menambahkan keterangan film
bst.add(new film23("FL102", "Coco", "Animation", 8.4));
bst.add(new film23("FL108", "Inception", "Sci-Fi", 8.8));
bst.add(new film23("FL101", "Up", "Animation", 8.2));
bst.add(new film23("FL104", "Parasite", "Thriller", 8.6));
bst.add(new film23("FL107", "Spirited Away", "Animation", 8.5));

System.out.println("Apakah tree kosong? " + bst.isempty()); // output menampilkan tree kosong

System.out.println("\nTraversal In-Order:"); // Traversal In-Order (hasil terurut berdasarkan kodefilm)
bst.traverseinorder(bst.root);

System.out.println("\nTraversal Pre-Order:"); // Traversal Pre-Order (struktur tree dari root)
bst.traversepreorder(bst.root);

System.out.println("\nCari FL104: " + (bst.find("FL104") ? "Ditemukan" : "Tidak ditemukan"));  // Cari film berdasarkan kode
System.out.println("Cari FL110: " + (bst.find("FL110") ? "Ditemukan" : "Tidak ditemukan")); // Cari film berdasarkan kode

System.out.println("\nJumlah film : " + bst.hitungjumlahfilm(bst.root)); // Hitung jumlah film

film23 top = bst.cariratingtertinggi(bst.root);
System.out.println("\nFilm dengan rating tertinggi: " + top.judul + " (" + top.rating + ")"); } // Cari film dengan rating tertinggi
}