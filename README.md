# Kamus Mini - Den-O Edition

Aplikasi kamus Inggris → Indonesia berbasis GUI Java (Swing) untuk tugas mata kuliah **Struktur Data (Pertemuan 12 - HashMap)**, Universitas Muhammadiyah Malang.

## Anggota Kelompok
| Nama | NIM |
|------|-----|
| Rafian Dwijaya Putra | 202510370110309 |


## Fitur
- **HashMap** (`java.util.HashMap<String, String>`) menyimpan **141 kosakata** Inggris → Indonesia. Pencarian berjalan O(1) lewat `get(key)`.
- **Pencarian lewat GUI**: ketik kata lalu klik **TERJEMAHKAN** atau tekan **Enter**.
- **Penanganan exception**: jika `get(k)` bernilai `null`, program melempar `WordNotFoundException` dan menampilkan peringatan **"Kata tidak ada di kamus"**.
- **Validasi input kosong**: muncul pesan jika kolom kata belum diisi.
- **Daftar kosakata**: klik salah satu kata pada daftar untuk langsung menerjemahkannya.
- **Tombol RESET** untuk mengosongkan input dan hasil.
- **Tema Kamen Rider Den-O**: pilih form **Sword (merah)**, **Rod (biru)**, **Axe (kuning)**, atau **Gun (ungu)** untuk mengganti warna aksen.
- **Ornamen**: kereta Den-Liner animasi di header, ikon buah persik, dan strip 4 warna Den-O.

## Cara Menjalankan
```bash
javac KamusMini.java
java KamusMini
```
Membutuhkan JDK 8 atau lebih baru.

## Screenshot
| Tampilan awal | Kata ditemukan | Kata tidak ada di kamus |
|---|---|---|
| ![awal](Screenshots/Screenshot%202026-12-08%20140428.png) | ![ditemukan](Screenshots/Screenshot%202026-12-08%20134900.png) | ![tidak-ada](Screenshots/Screenshot%202026-12-08%20135007.png) |

| Form Rod | Form Axe | Form Gun |
|---|---|---|
| ![rod](Screenshots/Screenshot%202026-12-08%20135037.png) | ![axe](Screenshots/Screenshot%202026-12-08%20135052.png) | ![gun](Screenshots/Screenshot%202026-12-08%20135104.png) |

## Struktur Kode
- `KamusMini.java`: seluruh program (data kamus, logika pencarian, UI, dan komponen kustom).
