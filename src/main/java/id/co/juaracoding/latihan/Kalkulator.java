package id.co.juaracoding.latihan;

public class Kalkulator {

    // Menjumlahkan dua angka, dipanggil dari test
    public Integer tambah(Integer a, Integer b) {
        return a + b;
    }

    // Membagi a dengan b; kalau b nol, sengaja melempar error
    public Integer bagi(Integer a, Integer b) {
        if (b == 0) {
            throw new ArithmeticException("Tidak bisa dibagi nol");
        }
        return a / b;
    }

    // Mengecek apakah angka genap (sisa bagi 2 sama dengan 0)
    public Boolean isGenap(Integer angka) {
        return angka % 2 == 0;
    }
}