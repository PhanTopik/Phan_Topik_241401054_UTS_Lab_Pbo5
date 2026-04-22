package jawaban1;
import java.util.ArrayList;
import java.text.DecimalFormat;

public class Perusahaan {
    ArrayList<Karyawan> daftarKaryawan = new ArrayList<>();
    DecimalFormat df = new DecimalFormat("#,###");

    public void tambahKaryawan(Karyawan k) {
        for (Karyawan m : daftarKaryawan) {
            if (m.id.equals(k.id)) {
                System.out.println("Gagal: ID " + k.id + " sudah terdaftar!");
                return;
            }
        }
        daftarKaryawan.add(k);
        System.out.println("Karyawan berhasil ditambahkan.");
    }

    public void hapusKaryawan(String id) {
        boolean ditemukan = daftarKaryawan.removeIf(k -> k.id.equals(id));
        if (ditemukan) {
            System.out.println("Karyawan berhasil dihapus.");
        } else {
            System.out.println("ID tidak ditemukan!");
        }
    }

    public void tampilkanSemua() {
        if (daftarKaryawan.isEmpty()) {
            System.out.println("Data kosong.");
            return;
        }
        for (Karyawan k : daftarKaryawan) {
            System.out.println("ID: " + k.id + " | Nama: " + k.nama + " | Posisi: " + k.posisi + " | Divisi: " + k.divisi + " | Gaji: Rp" + df.format(k.gaji));
        }
    }

    public ArrayList<String> getDaftarDivisi() {
        ArrayList<String> listDivisi = new ArrayList<>();
        for (Karyawan k : daftarKaryawan) {
            if (!listDivisi.contains(k.divisi)) {
                listDivisi.add(k.divisi);
            }
        }
        return listDivisi;
    }

    public void tampilkanBerdasarkanDivisi(String divisi) {
        System.out.println("\n--- Data Karyawan Divisi: " + divisi + " ---");
        for (Karyawan k : daftarKaryawan) {
            if (k.divisi.equalsIgnoreCase(divisi)) {
                System.out.println("ID: " + k.id + " | Nama: " + k.nama + " | Posisi: " + k.posisi + " | Gaji: Rp" + df.format(k.gaji));
            }
        }
    }

    public void cariKaryawan(String keyword) {
        boolean ditemukan = false;

        for (Karyawan k : daftarKaryawan) {
            if (k.id.equalsIgnoreCase(keyword) || k.nama.toLowerCase().contains(keyword.toLowerCase())) {
                System.out.println("ID: " + k.id + " | Nama: " + k.nama + " | Posisi: " + k.posisi +
                        " | Divisi: " + k.divisi + " | Gaji: Rp" + df.format(k.gaji));
                ditemukan = true;
            }
        }

        if (!ditemukan) {
            System.out.println("Karyawan dengan ID atau Nama '" + keyword + "' tidak ditemukan.");
        }
    }
}