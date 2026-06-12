package UASPrakt23;
public class nodefilm23 {
film23 data; // menyimpan data film (objek film23)
nodefilm23 left, right; // pointer ke anak kiri dan kanan
public nodefilm23(film23 data) { // konstruktor: isi node dengan data film, anak kiri/kanan null
this.data = data;
left = right = null; }
}