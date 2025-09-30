/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

public class KaryawanTetap extends Karyawan implements Tunjangan {
    private double tunjangan;

    public KaryawanTetap(int id, String nama, String jabatan, double gaji, double tunjangan) {
        super(id, nama, jabatan, gaji);
        this.tunjangan = tunjangan;
    }

    // Implementasi method dari interface Tunjangan
    @Override
    public double hitungTunjangan() {
        return tunjangan;
    }

    // Override abstract method dari class Karyawan
    @Override
    public void tampilkanInfo() {
    System.out.println("ID: " + getId());
    System.out.println("Nama: " + getNama());
    System.out.println("Jabatan: " + getJabatan());
    System.out.println("Gaji: " + getGaji());
    System.out.println("Tunjangan: " + hitungTunjangan());
}
        
}
}