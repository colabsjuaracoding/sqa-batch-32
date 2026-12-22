package id.co.juaracoding.testng;

import id.co.juaracoding.latihan.Kalkulator;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class AnotasiDasarTest {

    private Kalkulator kalkulator;

    @BeforeSuite
    public void genToken() {
        // ambil token
    }

    // Jalan sekali sebelum test pertama di kelas ini
    @BeforeClass
    public void mulaiSemuaTest() {
        System.out.println("Mulai semua test");
    }

    // Jalan sebelum tiap test: bikin Kalkulator baru
    @BeforeMethod
    public void siapkanKalkulator() {
        kalkulator = new Kalkulator();
    }

    // Test: 5 + 3 harus 8
    @Test(groups = "smoke")
    public void should_return_8_when_tambah_5_dan_3() {
        Integer hasil = kalkulator.tambah(5, 3);
        Integer diharapkan = 8;
        Assert.assertEquals(hasil, diharapkan, "Hasil 5 + 3 seharusnya 8");
    }

    // Test: angka 4 harus dianggap genap
    @Test(groups = "smoke")
    public void should_return_true_when_isGenap_4() {
        Boolean hasil = kalkulator.isGenap(4);
        Assert.assertTrue(hasil, "Angka 4 seharusnya genap");
    }

    // Jalan setelah tiap test
    @AfterMethod
    public void selesaiSatuTest() {
        System.out.println("Satu test selesai");
    }

    // Jalan sekali setelah semua test di kelas ini selesai
    @AfterClass
    public void selesaiSemuaTest() {
        System.out.println("Semua test selesai");
    }
}