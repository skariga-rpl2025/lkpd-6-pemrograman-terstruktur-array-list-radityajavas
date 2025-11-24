/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TugasLKPD6;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        DataMahasiswa data = new DataMahasiswa();

        int pilih;

        do {
            System.out.println("\n=== MENU MAHASISWA ===");
            System.out.println("1. Tambah Data");
            System.out.println("2. Cari Data");
            System.out.println("3. Edit Data");
            System.out.println("4. Hapus Data");
            System.out.println("5. Tampilkan Semua");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilih = input.nextInt();
            input.nextLine(); // membersihkan enter

            if (pilih == 1) {
                System.out.print("Masukkan NPM   : ");
                String npm = input.nextLine();
                System.out.print("Masukkan Nama  : ");
                String nama = input.nextLine();
                System.out.print("Masukkan Alamat: ");
                String alamat = input.nextLine();

                data.tambah(new Mahasiswa(npm, nama, alamat));

            } else if (pilih == 2) {
                System.out.print("Masukkan NPM yang dicari: ");
                String npm = input.nextLine();
                Mahasiswa m = data.cari(npm);

                if (m != null) {
                    System.out.println("Ditemukan!");
                    System.out.println("Nama   : " + m.nama);
                    System.out.println("Alamat : " + m.alamat);
                } else {
                    System.out.println("Data tidak ditemukan!");
                }

            } else if (pilih == 3) {
                System.out.print("NPM yang mau diedit: ");
                String npm = input.nextLine();
                System.out.print("Nama baru   : ");
                String nama = input.nextLine();
                System.out.print("Alamat baru : ");
                String alamat = input.nextLine();

                data.edit(npm, nama, alamat);

            } else if (pilih == 4) {
                System.out.print("Masukkan NPM yang akan dihapus: ");
                String npm = input.nextLine();
                data.hapus(npm);

            } else if (pilih == 5) {
                data.tampilkan();
            }

        } while (pilih != 0);

        System.out.println("Program selesai.");
    }
}
