/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Service;

import Model.Karyawan;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author asus
 */
public class LayananKaryawan {
    private List<Karyawan> daftarKaryawan = new ArrayList<>();

    // CREATE
    public void tambahKaryawan(Karyawan karyawan) {
        daftarKaryawan.add(karyawan);
    }

    // READ
    public List<Karyawan> getSemuaKaryawan() {
        return daftarKaryawan;
    }

    // UPDATE
    public boolean updateKaryawan(int id, String nama, String jabatan, double gaji) {
        for (Karyawan k : daftarKaryawan) {
            if (k.getId() == id) {
                k.setNama(nama);
                k.setJabatan(jabatan);
                k.setGaji(gaji);
                return true;
            }
        }
        return false;
    }

    // DELETE
    public boolean hapusKaryawan(int id) {
        return daftarKaryawan.removeIf(k -> k.getId() == id);
    }

    // SEARCH
    public Karyawan cariKaryawanById(int id) {
        for (Karyawan k : daftarKaryawan) {
            if (k.getId() == id) {
                return k;
            }
        }
        return null;
    }
    
    
    // SEARCH (Overloading)
public Karyawan cariKaryawan(int id) {
    for (Karyawan k : daftarKaryawan) {
        if (k.getId() == id) {
            return k;
        }
    }
    return null;
}

public Karyawan cariKaryawan(String nama) {
    for (Karyawan k : daftarKaryawan) {
        if (k.getNama().equalsIgnoreCase(nama)) {
            return k;
        }
    }
    return null;
}

}

