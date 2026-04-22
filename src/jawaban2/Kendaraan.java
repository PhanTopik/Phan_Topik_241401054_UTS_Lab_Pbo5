package jawaban2;

public class Kendaraan {
    String jenis;
    int durasi;

    public Kendaraan(String jenis) {
        this.jenis = jenis;
    }

    public double hitungBiaya(int jam) {
        this.durasi = jam;
        return kalkulasi(jam);
    }

    public double hitungBiaya(int masuk, int keluar) {
        this.durasi = keluar - masuk;
        return kalkulasi(this.durasi);
    }

    private double kalkulasi(int jam) {
        int tarif = 0;
        if (jenis.equalsIgnoreCase("mobil")) tarif = 5000;
        else if (jenis.equalsIgnoreCase("motor")) tarif = 2000;
        else if (jenis.equalsIgnoreCase("truk")) tarif = 10000;

        double total = jam * tarif;
        if (jam > 5) total *= 0.9;
        return total;
    }
}