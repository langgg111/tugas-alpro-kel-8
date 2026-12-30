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

Benchmark searching menggunakan target dari indeks awal, tengah, dan akhir array ascending, serta `-1` untuk target yang tidak ditemukan. Karena tahun terbit memiliki duplikat, Linear Search dapat mengembalikan indeks kemunculan pertama, sedangkan Interpolation Search dapat mengembalikan indeks duplikat yang lain. CSV mencatat nilai target dan indeks hasil aktual.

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
| Bubble Sort | 100 | Random | 6.220 | 4.884 |
| Quick Sort | 100 | Random | 2.280 | 616 |
| Bubble Sort | 100 | Ascending | 120 | 99 |
| Quick Sort | 100 | Ascending | 4.600 | 4.950 |
| Bubble Sort | 100 | Descending | 3.800 | 4.949 |
| Quick Sort | 100 | Descending | 2.180 | 2.865 |
| Bubble Sort | 1.000 | Random | 446.260 | 498.905 |
| Quick Sort | 1.000 | Random | 19.080 | 19.200 |
| Bubble Sort | 1.000 | Ascending | 320 | 999 |
| Quick Sort | 1.000 | Ascending | 380.980 | 499.500 |
| Bubble Sort | 1.000 | Descending | 311.600 | 499.149 |
| Quick Sort | 1.000 | Descending | 109.200 | 148.778 |
| Bubble Sort | 5.000 | Random | 7.984.780 | 12.469.297 |
| Quick Sort | 5.000 | Random | 294.220 | 369.213 |
| Bubble Sort | 5.000 | Ascending | 1.520 | 4.999 |
| Quick Sort | 5.000 | Ascending | 9.345.060 | 12.497.500 |
| Bubble Sort | 5.000 | Descending | 7.370.340 | 12.488.722 |
| Quick Sort | 5.000 | Descending | 2.040.560 | 2.777.151 |
| Bubble Sort | 10.000 | Random | 29.547.340 | 49.938.047 |
| Quick Sort | 10.000 | Random | 996.120 | 1.413.918 |
| Bubble Sort | 10.000 | Ascending | 3.820 | 9.999 |
| Quick Sort | 10.000 | Ascending | 38.664.380 | 49.995.000 |
| Bubble Sort | 10.000 | Descending | 28.880.140 | 49.958.415 |
| Quick Sort | 10.000 | Descending | 11.818.140 | 15.717.428 |

Catatan: waktu eksekusi bergantung perangkat dan akan berubah antar percobaan.
Gunakan rata-rata yang tercetak pada CSV sebagai hasil eksperimen yang paling mutakhir.

## Hasil Searching (N = 10.000)
| Algoritma | N | Posisi target | Nilai target | Waktu (ns) | Perbandingan | Indeks ditemukan |
|---|---:|---|---:|---:|---:|---:|
| Linear Search | 10.000 | Awal | 1990 | 40 | 1 | 0 |
| Interpolation Search | 10.000 | Awal | 1990 | 280 | 3 | 0 |
| Linear Search | 10.000 | Tengah | 2008 | 1.100 | 4.783 | 4.782 |
| Interpolation Search | 10.000 | Tengah | 2008 | 220 | 3 | 4.999 |
| Linear Search | 10.000 | Akhir | 2026 | 1.680 | 9.722 | 9.721 |
| Interpolation Search | 10.000 | Akhir | 2026 | 220 | 3 | 9.999 |
| Linear Search | 10.000 | Tidak Ditemukan | -1 | 1.900 | 10.000 | -1 |
| Interpolation Search | 10.000 | Tidak Ditemukan | -1 | 100 | 1 | -1 |

Perbandingan searching menghitung setiap pemeriksaan elemen terhadap target. Indeks `-1` berarti target tidak ditemukan. Waktu dapat berbeda antar perangkat dan percobaan.

## Grafik
Semua grafik memakai empat ukuran data. Grafik searching menampilkan satu panel untuk setiap posisi target.

![Waktu sorting](results/grafik_waktu_sorting_kelompok8.png)
![Perbandingan sorting](results/grafik_perbandingan_sorting_kelompok8.png)
![Waktu searching](results/grafik_waktu_searching_kelompok8.png)
![Perbandingan searching](results/grafik_perbandingan_searching_kelompok8.png)

## Dashboard Web (Netlify)
Proyek ini juga memiliki dashboard statis interaktif di `index.html`. Dashboard membaca data CSV dari folder `results/`, menampilkan indeks hasil pencarian, dan memungkinkan pemilihan posisi target untuk membandingkan seluruh ukuran data. Tidak memerlukan framework atau proses build.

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
java -cp out Main 2026
python -m pip install matplotlib
python scripts/plot_grafik.py
```
Jalankan dari folder utama proyek. Argumen `2026` pada perintah kedua adalah contoh target; jika tanpa argumen, program memakai nilai tengah data. Di PowerShell gunakan `javac -d out .\src\*.java`.
