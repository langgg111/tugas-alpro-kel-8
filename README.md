# Tugas Besar Algoritma dan Pemrograman
## Perbandingan Algoritma Sorting dan Searching - Studi Kasus Perpustakaan

Kelompok 8, Kelas F - Informatika, Universitas Muhammadiyah Malang (2026)

| Nama | NIM |
|---|---|
| Allung Engger Stefan | 202510370110252 |
| Galang Kangin | 202510370110232 |
| Thifaal Ithishom Abidullah | 202510370110224 |

## Studi Kasus
Atribut: tahun terbit buku (1990-2026), 10.000 data acak dengan `Random(42)`.
Ukuran uji: 100, 1.000, 5.000, 10.000. Waktu adalah rata-rata 5x `System.nanoTime()` setelah pemanasan JIT.

## Algoritma
- **Bubble Sort** dengan early exit.
- **Quick Sort** partisi Lomuto, pivot elemen terakhir.
- **Linear Search** (menemukan kemunculan pertama).
- **Interpolation Search** pada data terurut (menemukan salah satu kemunculan, belum tentu yang pertama).

## Kompleksitas
| Algoritma | Best | Average | Worst | Space |
|---|---|---|---|---|
| Bubble Sort | O(n) | O(n²) | O(n²) | O(1) |
| Quick Sort | O(n log n) | O(n log n) | O(n²) | O(log n) |
| Linear Search | O(1) | O(n) | O(n) | O(1) |
| Interpolation Search | O(1) | O(log log n) | O(n) | O(1) |

Data hanya punya 37 nilai unik, sehingga banyak duplikat. Partisi Lomuto mengumpulkan nilai yang sama
di satu sisi, jadi pada N besar Quick Sort mendekati O(n²/37), bukan O(n log n). Pada data yang sudah
terurut (Ascending), Quick Sort ini jatuh ke O(n²). Average O(log log n) pada Interpolation Search
berlaku untuk data yang tersebar merata.

## Hasil Sorting
| Algoritma | N | Kondisi | Waktu (ns) | Perbandingan |
|---|---:|---|---:|---:|
| Bubble Sort | 100 | Random | 5.620 | 4.884 |
| Quick Sort | 100 | Random | 1.720 | 616 |
| Bubble Sort | 100 | Ascending | 80 | 99 |
| Quick Sort | 100 | Ascending | 4.920 | 4.950 |
| Bubble Sort | 100 | Descending | 5.080 | 4.949 |
| Quick Sort | 100 | Descending | 3.560 | 2.865 |
| Bubble Sort | 1.000 | Random | 471.300 | 498.905 |
| Quick Sort | 1.000 | Random | 24.980 | 19.200 |
| Bubble Sort | 1.000 | Ascending | 660 | 999 |
| Quick Sort | 1.000 | Ascending | 326.100 | 499.500 |
| Bubble Sort | 1.000 | Descending | 412.120 | 499.149 |
| Quick Sort | 1.000 | Descending | 88.340 | 148.778 |
| Bubble Sort | 5.000 | Random | 9.013.360 | 12.469.297 |
| Quick Sort | 5.000 | Random | 330.700 | 369.213 |
| Bubble Sort | 5.000 | Ascending | 1.840 | 4.999 |
| Quick Sort | 5.000 | Ascending | 7.539.740 | 12.497.500 |
| Bubble Sort | 5.000 | Descending | 8.263.700 | 12.488.722 |
| Quick Sort | 5.000 | Descending | 1.782.200 | 2.777.151 |
| Bubble Sort | 10.000 | Random | 31.762.840 | 49.938.047 |
| Quick Sort | 10.000 | Random | 1.008.300 | 1.413.918 |
| Bubble Sort | 10.000 | Ascending | 3.520 | 9.999 |
| Quick Sort | 10.000 | Ascending | 27.929.500 | 49.995.000 |
| Bubble Sort | 10.000 | Descending | 32.069.620 | 49.958.415 |
| Quick Sort | 10.000 | Descending | 8.816.580 | 15.717.428 |

Catatan: waktu eksekusi bergantung perangkat dan akan berubah antar percobaan.
Gunakan rata-rata yang tercetak pada CSV sebagai hasil eksperimen yang paling mutakhir.

## Hasil Searching (N = 10.000)
| Algoritma | N | PosisiTarget | Waktu (ns) | Perbandingan |
|---|---:|---|---:|---:|
| Linear Search | 10.000 | Awal | 80 | 1 |
| Interpolation Search | 10.000 | Awal | 20 | 2 |
| Linear Search | 10.000 | Tengah | 36.020 | 4.783 |
| Interpolation Search | 10.000 | Tengah | 60 | 2 |
| Linear Search | 10.000 | Akhir | 63.100 | 9.722 |
| Interpolation Search | 10.000 | Akhir | 100 | 2 |
| Linear Search | 10.000 | Tidak Ditemukan | 65.500 | 10.000 |
| Interpolation Search | 10.000 | Tidak Ditemukan | 60 | 0 |

Perbandingan Interpolation Search mencakup cek rentang, cek kecocokan, dan cek arah.

## Grafik
![Skala linear](results/grafik_perbandingan_kelompok8.png)
![Skala log](results/log_grafik_perbandingan_kelompok8.png)

## Dashboard Web (Netlify)
Proyek ini juga memiliki dashboard statis interaktif di `index.html`. Dashboard membaca data CSV dari folder `results/` dan tidak memerlukan framework atau proses build.

### Deploy ke Netlify
1. Push proyek ini ke repository GitHub.
2. Di Netlify, pilih **Add new site → Import an existing project** lalu hubungkan repository GitHub.
3. Pilih branch `main`. Biarkan **Build command** kosong; **Publish directory** adalah `.` (sudah diatur di `netlify.toml`).
4. Pilih **Deploy site**. Pastikan `index.html`, `app.js`, `styles.css`, dan folder `results/` ikut berada di root repository.

Untuk mencoba secara lokal, jalankan server statis dari folder proyek, misalnya `python -m http.server 8000`, lalu buka `http://localhost:8000`. Jangan membuka `index.html` langsung sebagai file karena browser perlu mengambil CSV melalui HTTP.

## Kesimpulan
- Pada data acak N = 10.000, Quick Sort jauh lebih cepat daripada Bubble Sort.
- Pada data Ascending, Bubble Sort (early exit) jauh lebih cepat daripada Quick Sort.
- Untuk target di tengah, akhir, atau tidak ada, Interpolation Search butuh jauh lebih sedikit perbandingan.
  Untuk target di awal, Linear Search sedikit lebih unggul.

## Cara Menjalankan
```
javac -d out src/*.java
java -cp out Main
python -m pip install matplotlib
python scripts/plot_grafik.py
```
Jalankan dari folder utama proyek. Di PowerShell gunakan `javac -d out .\src\*.java`.
