/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Lapiz
 */
public class Main {
    public static void main(String[] args) {
        
        Perpustakaan perpus = new Perpustakaan();
        perpus.tambahBuku("Belajar JAVA", "umar Bakrie");
        perpus.tambahBuku("JAVA untuk pemula", "amir mahmud");
        perpus.tambahBuku("JAVA untuk Ahli", "Salimm ");
        System.out.println("jumlah buku: " + perpus.jumlahBuku());
        perpus.tambahBuku("Java untuk mahasiswa", "farid akbar");
        
        // cari buku
        String cari = "pemula";
        System.out.println("cari buku dengan kata kunci: " + cari);
        Buku buku = perpus.cariBuku(cari);
        if (buku == null) {
            System.out.println("Buku tidak ditemukan");
        } else {
            System.out.println("Buku ditemukan dengan judul: ");
        }
        
        //ganti buku
        perpus.gantiBuku(0, "belajar JAVA baru", "umar bakrie salim");
        buku = perpus.lihatBuku(0);
        
        // hapus buku
        perpus.hapusBuku(0);
        System.out.println("jumlah buku = " + perpus.jumlahBuku());
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
    }
}
