package UASPrakt23;
public class film23 {
String kodefilm;
String judul;
String genre;
double rating;
public film23(String kodeFilm, String judul, String genre, double rating) { // konstruktor untuk mengisi data film saat objek dibuat
this.kodefilm = kodeFilm;
this.judul = judul;
this.genre = genre;
this.rating = rating; }
public void tampilInformasi() { // method untuk menampilkan informasi film ke console
System.out.println("Kode Film: " + kodefilm);
System.out.println("Judul    : " + judul);
System.out.println("Genre    : " + genre);
System.out.println("Rating   : " + rating);
System.out.println("------------------"); }
}