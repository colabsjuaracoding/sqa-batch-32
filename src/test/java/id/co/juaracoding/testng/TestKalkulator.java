package id.co.juaracoding.testng;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import id.co.juaracoding.latihan.Kalkulator;

public class TestKalkulator {

    private Kalkulator kalkulator;

    @BeforeClass
    public void setup() {
        System.out.println("Execute Before Class");
        kalkulator = new Kalkulator();
    }

    @Test(priority = 0)
    public void testTambah() {
        System.out.println("fungsi testTambah start");
        int intHasil = kalkulator.tambah(1, 3);// 4
        Assert.assertEquals(intHasil, 4);
    }

    // @BeforeMethod
    // public void supportBagi(){

    // }
    @Test(priority = 1)
    public void testBagi() {
        System.out.println("fungsi testBagi start");
        int intBagi = kalkulator.bagi(6, 3);// 2
        Assert.assertEquals(intBagi, 2);
    }

    // @AfterMethod
    // public void endBagi(){

    // }

    @Test(priority = 2)
    public void testIsGenap() {
        System.out.println("fungsi testIsGenap start");
        boolean isGenapz = kalkulator.isGenap(4);// 4
        Assert.assertEquals(isGenapz, true);
    }

    @AfterClass
    public void finish() {
        System.out.println("Execute After Class");
    }

    @AfterSuite
    public void finishSuite() {
        // ini dieksekusi
    }
}