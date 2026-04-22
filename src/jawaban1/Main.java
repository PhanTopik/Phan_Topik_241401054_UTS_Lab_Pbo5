package jawaban1;

import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Perusahaan perusahaan = new Perusahaan();

        while (true) {
            System.out.println("\n--- SISTEM MANAJEMEN KARYAWAN ---");
            System.out.println("1. Tambah Karyawan");
            System.out.println("2. Hapus Karyawan");
            System.out.println("3. Tampilkan Semua");
            System.out.println("4. Tampilkan info karyawan berdasarkan divisi");
            System.out.println("5. Cari karyawan (ID/Nama)");
            System.out.println("6. Keluar");
            System.out.print("Pilihan: ");

            int pil = sc.nextInt();
            sc.nextLine();

            if (pil == 1) {
                System.out.print("Masukkan ID: "); String id = sc.nextLine();
                System.out.print("Masukkan Nama: "); String nama = sc.nextLine();
                System.out.print("Masukkan Posisi: "); String posisi = sc.nextLine();
                System.out.print("Masukkan Divisi: "); String divisi = sc.nextLine();
                System.out.print("Masukkan Gaji: "); double gaji = sc.nextDouble();
                sc.nextLine();

                if (gaji < 0) {
                    System.out.println("Gaji tidak boleh negatif!");
                } else {
                    perusahaan.tambahKaryawan(new Karyawan(id, nama, posisi, divisi, gaji));
                }
            } else if (pil == 2) {
                System.out.print("ID yang akan dihapus: ");
                perusahaan.hapusKaryawan(sc.nextLine());
            } else if (pil == 3) {
                perusahaan.tampilkanSemua();
            } else if (pil == 4) {
                ArrayList<String> divisiTersedia = perusahaan.getDaftarDivisi();

                if (divisiTersedia.isEmpty()) {
                    System.out.println("Belum ada data divisi terdaftar.");
                } else {
                    System.out.println("\nPilih Divisi:");
                    for (int i = 0; i < divisiTersedia.size(); i++) {
                        System.out.println((i + 1) + ". " + divisiTersedia.get(i));
                    }
                    System.out.print("Masukkan pilihan angka: ");
                    int pilDiv = sc.nextInt();
                    sc.nextLine();

                    if (pilDiv > 0 && pilDiv <= divisiTersedia.size()) {
                        String dipilih = divisiTersedia.get(pilDiv - 1);
                        perusahaan.tampilkanBerdasarkanDivisi(dipilih);
                    } else {
                        System.out.println("Pilihan tidak valid.");
                    }
                }
            } else if (pil == 5) {
                System.out.print("Masukkan ID atau Nama karyawan yang dicari: ");
                String keyword = sc.nextLine();
                perusahaan.cariKaryawan(keyword);
            } else if (pil == 6) {
                System.out.println("Program selesai.");
                break;
            }
        }
    }
}