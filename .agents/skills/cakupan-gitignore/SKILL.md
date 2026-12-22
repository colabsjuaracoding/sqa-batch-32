---
name: cakupan-gitignore
description: >-
  Aturan penentuan file yang wajib didaftarkan ke .gitignore. Gunakan dan aktifkan skill ini setiap kali menemukan, membuat, mengubah, atau memeriksa file yang mengandung informasi kredensial atau data sensitif (misalnya file Excel berisi data resmi peserta JuaraCoding).
---

# Cakupan `.gitignore`

Skill ini mengatur kriteria file yang harus didaftarkan ke `.gitignore` agar informasi rahasia dan data sensitif tidak ikut terlacak atau ter-commit ke repositori Git.

## Kapan Skill Ini Terpicu

Aktifkan skill ini apabila di dalam workspace terdapat atau akan ditambahkan file yang memenuhi salah satu kriteria berikut:

1. **File mengandung informasi kredensial**
   - Contoh: `.env`, `.env.*`, file konfigurasi yang memuat API key, secret key, token akses, password, username/credential database, private key (`.pem`, `.key`, `.p12`), atau credential JSON/properties/YAML.
2. **File mengandung data sensitif**
   - Contoh: file Excel (`.xlsx`, `.xls`, `.csv`) yang berisi data resmi peserta JuaraCoding (seperti nama lengkap, email, nomor telepon, NIK/identitas, nilai resmi, atau data pribadi lainnya), dokumen internal/rahasia, maupun export database yang berisi PII (*Personally Identifiable Information*).

## Langkah Penanganan

1. **Identifikasi file**: Pastikan apakah file tersebut mengandung kredensial atau data sensitif sesuai kriteria di atas.
2. **Periksa `.gitignore`**: Baca file `.gitignore` di root project untuk melihat apakah file atau pola (*pattern*) tersebut sudah terdaftar.
3. **Daftarkan ke `.gitignore`**: Jika belum ada, tambahkan path file spesifik atau pola yang sesuai ke `.gitignore` (gunakan komentar penjelas seperlunya agar mudah dipahami).
4. **Verifikasi**:
   - Pastikan file yang dimaksud tidak lagi muncul sebagai file *untracked* atau *staged* yang siap di-commit (misalnya dengan memeriksa `git status` atau `git check-ignore -v <nama-file>`).
   - Jika file sudah terlanjur di-stage di Git, keluarkan dari staging area terlebih dahulu (`git rm --cached <nama-file>`) tanpa menghapus file lokalnya.
