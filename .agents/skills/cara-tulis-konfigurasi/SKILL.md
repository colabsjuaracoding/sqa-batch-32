---
name: cara-tulis-konfigurasi
description: >-
  Aturan penulisan konfigurasi untuk platform yang akan diuji. Gunakan dan aktifkan skill ini setiap kali membuat, mengubah, atau menggunakan konfigurasi platform uji (seperti base URL, kredensial, license key, timeout, endpoint, atau opsi browser) agar seluruh konfigurasi berada dalam satu wadah terpusat dan selalu dipanggil dalam bentuk variabel di fungsi maupun class.
---

# Cara Tulis Konfigurasi

Skill ini mengatur standar penulisan dan penggunaan konfigurasi platform yang akan diuji agar terpusat, konsisten, mudah dirawat (*maintainable*), dan bebas dari nilai *hardcoded* yang tersebar di banyak tempat.

## Kapan Skill Ini Terpicu

Aktifkan skill ini setiap kali melakukan hal berikut:

1. Menambahkan, mengubah, atau membaca konfigurasi platform yang akan diuji (misalnya `BASE_URL`, `LICENSE_KEY`, kredensial akun uji, endpoint API, durasi *timeout*, ukuran layar/opsi browser, atau path file uji).
2. Membuat atau mengubah class test, Page Object, base class, maupun fungsi/method helper yang membutuhkan nilai konfigurasi platform.
3. Melakukan *refactoring* atau pengecekan kode agar tidak ada nilai konfigurasi yang ditulis langsung (*hardcoded*) di luar wadah konfigurasi.

## Aturan Utama

1. **Semua Konfigurasi Wajib di Satu Wadah (Single Source of Truth)**
   - Seluruh konfigurasi platform yang akan diuji harus dikumpulkan di dalam **satu wadah khusus** (misalnya satu class konfigurasi terpusat seperti `Config.java` / `TestConfig.java`, atau satu wadah konfigurasi utama yang ditetapkan di project).
   - Tidak boleh membagi atau menyebar nilai konfigurasi platform ke banyak class atau file yang berbeda tanpa merujuk ke satu wadah utama tersebut.

2. **Wajib Berbentuk Variabel Saat Digunakan di Fungsi atau Class**
   - Setiap kali konfigurasi dipakai di dalam fungsi, method, Page Object, atau class test, nilainya **harus berbentuk variabel/konstanta** yang diambil dari wadah konfigurasi tersebut.
   - **Dilarang** menuliskan nilai literal/mentah secara langsung (*inline hardcode*) seperti URL, license key, username, password, atau angka konfigurasi di dalam badan fungsi atau class lain.

3. **Keamanan Data Sensitif**
   - Jika wadah konfigurasi atau file pendukungnya memuat kredensial atau data sensitif, pastikan tetap mengikuti aturan pada skill `cakupan-gitignore` (`.agents/skills/cakupan-gitignore/SKILL.md`).

## Contoh Penerapan

### Contoh Salah (Hardcoded & Tersebar)

```java
public class LoginTest {
    public void testLogin() {
        driver.get("http://localhost:8083/login"); // SALAH: URL ditulis langsung
        licenseGatePage.activate("d461265dd7323fef9755bb3257275d67"); // SALAH: key hardcoded
    }
}
```

### Contoh Benar (1 Wadah & Berbentuk Variabel)

**1. Wadah Konfigurasi Terpusat (misalnya `Config.java`):**

```java
public final class Config {
    private Config() {}

    public static final String BASE_URL = "http://localhost:8083";
    public static final String LOGIN_PATH = "/login";
    public static final String LICENSE_KEY = "d461265dd7323fef9755bb3257275d67";
    public static final int DEFAULT_TIMEOUT_SECONDS = 10;
}
```

**2. Penggunaan di Fungsi atau Class:**

```java
public class LoginTest {
    public void testLogin() {
        String loginUrl = Config.BASE_URL + Config.LOGIN_PATH;
        driver.get(loginUrl);

        licenseGatePage.activate(Config.LICENSE_KEY);
    }
}
```

## Langkah Penerapan

1. **Periksa wadah konfigurasi**: Cek apakah project sudah memiliki satu wadah konfigurasi terpusat. Jika belum ada, buat satu wadah konfigurasi khusus terlebih dahulu.
2. **Simpan konfigurasi di wadah**: Masukkan seluruh nilai konfigurasi platform yang dibutuhkan ke dalam wadah tersebut sebagai variabel/konstanta yang jelas dan deskriptif.
3. **Gunakan sebagai variabel**: Pastikan seluruh fungsi, method, Page Object, dan class test hanya mengakses konfigurasi melalui variabel dari wadah tersebut (atau variabel lokal/parameter yang nilainya berasal dari wadah tersebut).
4. **Verifikasi**: Periksa kembali kode untuk memastikan tidak ada nilai konfigurasi yang masih ditulis secara *hardcoded* di luar wadah konfigurasi.
