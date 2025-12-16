// Buku.java
public class buku extends Item {
    // Inheritance: extends Item
    // Encapsulation: atribut private
    private String penulis;
    private int jumlahHalaman;
    private String ISBN;
    
    // Constructor dengan super() untuk memanggil parent constructor
    public buku(String judul, String id, String penulis, int jumlahHalaman, String ISBN) {
        super(judul, id); // Inheritance: memanggil constructor parent
        this.penulis = penulis;
        this.jumlahHalaman = jumlahHalaman;
        this.ISBN = ISBN;
    }
    
    // Getter dan Setter (Encapsulation)
    public String getPenulis() {
        return penulis;
    }
    
    public void setPenulis(String penulis) {
        this.penulis = penulis;
    }
    
    public int getJumlahHalaman() {
        return jumlahHalaman;
    }
    
    public void setJumlahHalaman(int jumlahHalaman) {
        this.jumlahHalaman = jumlahHalaman;
    }
    
    public String getISBN() {
        return ISBN;
    }
    
    public void setISBN(String ISBN) {
        this.ISBN = ISBN;
    }
    
    // Polymorphism: Overriding method tampilInfo()
    @Override
    public void tampilInfo() {
        System.out.println("\n=== INFORMASI BUKU ===");
        super.tampilInfo(); // Inheritance: memanggil method parent
        System.out.println("Penulis: " + penulis);
        System.out.println("Jumlah Halaman: " + jumlahHalaman);
        System.out.println("ISBN: " + ISBN);
    }
}