/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

public class KaryawanKontrak extends Karyawan implements Tunjangan {
    private String durasiKontrak;

    public KaryawanKontrak(int id, String nama, String jabatan, double gaji, String durasiKontrak) {
        super(id, nama, jabatan, gaji);
        this.durasiKontrak = durasiKontrak;
    }

    public String getDurasiKontrak() { return durasiKontrak; }
    public void setDurasiKontrak(String durasiKontrak) { this.durasiKontrak = durasiKontrak; }

    // 👉 Implementasi method dari interface Tunjangan (kontrak = 0 tunjangan)
    @Override
    public double hitungTunjangan() {
        return 0;
    }

    // Override tampilkanInfo dari abstract class
    @Override
    public void tampilkanInfo() {
        System.out.println("ID: " + getId());
        System.out.println("Nama: " + getNama());
        System.out.println("Jabatan: " + getJabatan());
        System.out.println("Gaji: " + getGaji());
        System.out.println("Durasi Kontrak: " + durasiKontrak);
        System.out.println("Tunjangan: " + hitungTunjangan()); // selalu 0
    }
}
