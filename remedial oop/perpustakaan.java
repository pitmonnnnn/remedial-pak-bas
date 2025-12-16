// Perpustakaan.java
import java.util.ArrayList;

public class perpustakaan {
    private ArrayList<Item> koleksi;
    
    public perpustakaan() {
        koleksi = new ArrayList<>();
    }
    
    // Method untuk menambahkan item ke koleksi
    public void tambahItem(Item item) {
        koleksi.add(item);
        System.out.println("Item '" + item.getJudul() + "' berhasil ditambahkan!");
    }
    
    // Polymorphism: Method yang menggunakan referensi parent class Item
    // tetapi akan memanggil implementasi child class sesuai tipe aslinya
    public void tampilkanSemuaItem() {
        System.out.println("\n========== KOLEKSI PERPUSTAKAAN ==========");
        if (koleksi.isEmpty()) {
            System.out.println("Koleksi perpustakaan kosong.");
            return;
        }
        
        for (Item item : koleksi) {
            // Runtime polymorphism: method tampilInfo() yang dipanggil
            // bergantung pada tipe sebenarnya dari objek (Buku, Majalah, atau DVD)
            item.tampilInfo();
            System.out.println("----------------------------------------");
        }
    }
    
    // Method untuk mencari item berdasarkan ID
    public Item cariItem(String id) {
        for (Item item : koleksi) {
            if (item.getId().equals(id)) {
                return item;
            }
        }
        return null;
    }
    
    // Method untuk meminjam item berdasarkan ID
    public void pinjamItem(String id) {
        Item item = cariItem(id);
        if (item != null) {
            item.pinjam();
        } else {
            System.out.println("Item dengan ID " + id + " tidak ditemukan!");
        }
    }
    
    // Method untuk mengembalikan item berdasarkan ID
    public void kembalikanItem(String id) {
        Item item = cariItem(id);
        if (item != null) {
            item.kembalikan();
        } else {
            System.out.println("Item dengan ID " + id + " tidak ditemukan!");
        }
    }
    
    // Method main untuk menjalankan program
    public static void main(String[] args) {
        // Membuat objek Perpustakaan
        perpustakaan perpustakaan = new perpustakaan();
        
        System.out.println("===== SISTEM MANAJEMEN PERPUSTAKAAN =====");
        
        // Inheritance: Membuat objek child class
        buku buku1 = new buku("Pemrograman Java", "BK001", "Budi Raharjo", 450, "978-602-6232-11-8");
        buku buku2 = new buku("Struktur Data", "BK002", "Rinaldi Munir", 320, "978-979-29-0384-1");
        
        Majalah majalah1 = new Majalah("National Geographic", "MJ001", 256, "Juli 2023", "National Geographic Society");
        Majalah majalah2 = new Majalah("Teknologi Informasi", "MJ002", 45, "September 2023", "IT Media");
        
        DVD dvd1 = new DVD("The Lord of The Rings", "DV001", "Peter Jackson", 178, "Fantasy");
        DVD dvd2 = new DVD("The Social Network", "DV002", "David Fincher", 120, "Drama");
        
        // Menambahkan item ke perpustakaan
        perpustakaan.tambahItem(buku1);
        perpustakaan.tambahItem(buku2);
        perpustakaan.tambahItem(majalah1);
        perpustakaan.tambahItem(majalah2);
        perpustakaan.tambahItem(dvd1);
        perpustakaan.tambahItem(dvd2);
        
        // Menampilkan semua item (Polymorphism)
        perpustakaan.tampilkanSemuaItem();
        
        // Demonstrasi peminjaman dan pengembalian
        System.out.println("\n===== DEMONSTRASI PEMINJAMAN =====");
        perpustakaan.pinjamItem("BK001"); // Meminjam buku1
        perpustakaan.pinjamItem("DV001"); // Meminjam dvd1
        
        System.out.println("\n===== STATUS SETELAH PEMINJAMAN =====");
        perpustakaan.tampilkanSemuaItem();
        
        System.out.println("\n===== DEMONSTRASI PENGEMBALIAN =====");
        perpustakaan.kembalikanItem("BK001"); // Mengembalikan buku1
        
        System.out.println("\n===== STATUS SETELAH PENGEMBALIAN =====");
        perpustakaan.tampilkanSemuaItem();
        
        // Demonstrasi encapsulation dengan getter/setter
        System.out.println("\n===== DEMONSTRASI ENCAPSULATION =====");
        System.out.println("Mengubah judul buku2 melalui setter...");
        buku2.setJudul("Struktur Data dan Algoritma (Edisi Revisi)");
        System.out.println("Judul baru: " + buku2.getJudul()); // Mengakses melalui getter
        
        System.out.println("\n===== TAMPILAN AKHIR =====");
        perpustakaan.tampilkanSemuaItem();
    }
}