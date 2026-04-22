package jawaban2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double grandTotal = 0;
        int jumlahKendaraan = 0;

        while (true) {
            System.out.print("Sistem Parkir ParkirChan");
            System.out.print("\nMasukkan jenis kendaraan (mobil/motor/truk) atau 'end' untuk keluar: ");
            String jenis = sc.next();
            if (jenis.equalsIgnoreCase("end")) break;

            Kendaraan k = new Kendaraan(jenis);
            System.out.println("1. Input Jam");
            System.out.println("2. Jam Masuk & Keluar");
            System.out.print("Pilih input durasi:");
            int mode = sc.nextInt();

            double biaya = 0;
            if (mode == 1) {
                System.out.print("Masukkan jumlah jam: ");
                biaya = k.hitungBiaya(sc.nextInt());
            } else {
                System.out.print("Jam Masuk: "); int m = sc.nextInt();
                System.out.print("Jam Keluar: "); int o = sc.nextInt();
                biaya = k.hitungBiaya(m, o);
            }

            System.out.println("Ringkasan: " + jenis + " | Durasi: " + k.durasi + " jam | Biaya: " + biaya);
            grandTotal += biaya;
            jumlahKendaraan++;
        }
        System.out.println("\n--- TOTAL AKHIR ---");
        System.out.println("Jumlah Kendaraan: " + jumlahKendaraan);
        System.out.println("Total Pendapatan: " + grandTotal);
    }
}