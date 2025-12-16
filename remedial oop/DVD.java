// DVD.java
public class DVD extends Item {
    // Inheritance: extends Item
    // Encapsulation: atribut private
    private String sutradara;
    private int durasi; // dalam menit
    private String genre;
    
    // Constructor dengan super()
    public DVD(String judul, String id, String sutradara, int durasi, String genre) {
        super(judul, id); // Inheritance: memanggil constructor parent
        this.sutradara = sutradara;
        this.durasi = durasi;
        this.genre = genre;
    }
    
    // Getter dan Setter (Encapsulation)
    public String getSutradara() {
        return sutradara;
    }
    
    public void setSutradara(String sutradara) {
        this.sutradara = sutradara;
    }
    
    public int getDurasi() {
        return durasi;
    }
    
    public void setDurasi(int durasi) {
        this.durasi = durasi;
    }
    
    public String getGenre() {
        return genre;
    }
    
    public void setGenre(String genre) {
        this.genre = genre;
    }
    
    // Polymorphism: Overriding method tampilInfo()
    @Override
    public void tampilInfo() {
        System.out.println("\n=== INFORMASI DVD ===");
        super.tampilInfo(); // Inheritance: memanggil method parent
        System.out.println("Sutradara: " + sutradara);
        System.out.println("Durasi: " + durasi + " menit");
        System.out.println("Genre: " + genre);
    }
}