/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TugasLKPD6;

import java.util.ArrayList;

public class DataMahasiswa {

    ArrayList<Mahasiswa> daftar = new ArrayList<>();

    // Tambah data
    public void tambah(Mahasiswa m) {
        daftar.add(m);
        System.out.println("Data berhasil ditambah!");
    }

    // Cari mahasiswa berdasarkan NPM
    public Mahasiswa cari(String npm) {
        for (Mahasiswa m : daftar) {
            if (m.npm.equals(npm)) {
                return m;
            }
        }
        return null;
    }

    // Edit data mahasiswa
    public void edit(String npm, String namaBaru, String alamatBaru) {
        Mahasiswa m = cari(npm);
        if (m != null) {
            m.nama = namaBaru;
            m.alamat = alamatBaru;
            System.out.println("Data berhasil diubah!");
        } else {
            System.out.println("Data tidak ditemukan!");
        }
    }

    // Hapus data mahasiswa
    public void hapus(String npm) {
        Mahasiswa m = cari(npm);
        if (m != null) {
            daftar.remove(m);
            System.out.println("Data berhasil dihapus!");
        } else {
            System.out.println("Data tidak ditemukan!");
        }
    }

    // Menampilkan semua data
    public void tampilkan() {
        if (daftar.isEmpty()) {
            System.out.println("Belum ada data.");
        }
        for (Mahasiswa m : daftar) {
            System.out.println("NPM: " + m.npm + " | Nama: " + m.nama + " | Alamat: " + m.alamat);
        }
    }
}
