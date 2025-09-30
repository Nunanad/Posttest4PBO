/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import Model.Karyawan;
import Model.KaryawanTetap;
import Model.KaryawanKontrak;
import Service.LayananKaryawan;
import java.util.Scanner;
import Model.Tunjangan;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LayananKaryawan layanan = new LayananKaryawan();

        while (true) {
            System.out.println("\n=== Sistem Manajemen Data Karyawan ===");
            System.out.println("1. Tambah Karyawan");
            System.out.println("2. Tampilkan Semua Karyawan");
            System.out.println("3. Update Karyawan");
            System.out.println("4. Hapus Karyawan");
            System.out.println("5. Cari Karyawan (by ID)");
            System.out.println("6. Cari Karyawan (by Nama)");
            System.out.println("7. Tampilkan Info Karyawan (by ID)");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            int pilihan = scanner.nextInt();
            scanner.nextLine(); // buang newline

            switch (pilihan) {
                case 1:
                    System.out.print("ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Nama: ");
                    String nama = scanner.nextLine();
                    System.out.print("Jabatan: ");
                    String jabatan = scanner.nextLine();
                    System.out.print("Gaji: ");
                    double gaji = scanner.nextDouble();

                    System.out.println("Pilih Tipe Karyawan:");
                    System.out.println("1. Karyawan Tetap");
                    System.out.println("2. Karyawan Kontrak");
                    int tipe = scanner.nextInt();
                    scanner.nextLine(); // buang newline

                    Karyawan karyawan;
                    if (tipe == 1) {
                        System.out.print("Tunjangan: ");
                        double tunjangan = scanner.nextDouble();
                        karyawan = new KaryawanTetap(id, nama, jabatan, gaji, tunjangan);
                    } else if (tipe == 2) {
                        System.out.print("Durasi Kontrak: ");
                        String durasiKontrak = scanner.nextLine();
                        karyawan = new KaryawanKontrak(id, nama, jabatan, gaji, durasiKontrak);
                    } else {
                        System.out.println("Pilihan tipe karyawan tidak valid!");
                        break;
                    }

                    layanan.tambahKaryawan(karyawan);
                    System.out.println("Karyawan berhasil ditambahkan!");
                    break;

               case 2:
                    System.out.println("\n=== Daftar Semua Karyawan ===");
                    if (layanan.getSemuaKaryawan().isEmpty()) {
                    System.out.println("Tidak ada karyawan yang terdaftar.");
                    } else {
                    for (Karyawan k : layanan.getSemuaKaryawan()) {
                    k.tampilkanInfo();  
            
                    if (k instanceof Tunjangan) {
                    Tunjangan t = (Tunjangan) k;
                    System.out.println("Hitung Tunjangan (via interface): " + t.hitungTunjangan());
            }
                    System.out.println("-----------------------------------");
        }
    }
                    break;

                case 3:
                    System.out.print("Masukkan ID yang mau diupdate: ");
                    int updId = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Nama baru: ");
                    String updNama = scanner.nextLine();
                    System.out.print("Jabatan baru: ");
                    String updJabatan = scanner.nextLine();
                    System.out.print("Gaji baru: ");
                    double updGaji = scanner.nextDouble();
                    if (layanan.updateKaryawan(updId, updNama, updJabatan, updGaji)) {
                        System.out.println("Data berhasil diupdate!");
                    } else {
                        System.out.println("Karyawan tidak ditemukan!");
                    }
                    break;

                case 4:
                    System.out.print("Masukkan ID yang mau dihapus: ");
                    int delId = scanner.nextInt();
                    if (layanan.hapusKaryawan(delId)) {
                        System.out.println("Data berhasil dihapus!");
                    } else {
                        System.out.println("Karyawan tidak ditemukan!");
                    }
                    break;

                case 5:
                    System.out.print("Masukkan ID karyawan: ");
                    int searchId = scanner.nextInt();
                    Karyawan ditemukanById = layanan.cariKaryawan(searchId); // overloading by ID
                    if (ditemukanById != null) {
                        System.out.println(ditemukanById);
                    } else {
                        System.out.println("Karyawan tidak ditemukan!");
                    }
                    break;

                case 6:
                    System.out.print("Masukkan Nama karyawan: ");
                    String searchNama = scanner.nextLine();
                    Karyawan ditemukanByNama = layanan.cariKaryawan(searchNama); // overloading by Nama
                    if (ditemukanByNama != null) {
                        System.out.println(ditemukanByNama);
                    } else {
                        System.out.println("Karyawan tidak ditemukan!");
                    }
                    break;

                case 7:
                    System.out.print("Masukkan ID karyawan untuk tampilkan info: ");
                    int infoId = scanner.nextInt();
                    Karyawan karyawanInfo = layanan.cariKaryawan(infoId);
                    if (karyawanInfo != null) {
                        karyawanInfo.tampilkanInfo(); // polymorphism overriding
                    } else {
                        System.out.println("Karyawan dengan ID tersebut tidak ditemukan!");
                    }
                    break;

                case 0:
                    System.out.println("Keluar program...");
                    scanner.close();
                    return;

                default:
                    System.out.println("Pilihan tidak valid!");
            }
        }
    }
}
