# Tugas Besar Algoritma dan Pemrograman
## Perbandingan Algoritma Sorting dan Searching - Studi Kasus Perpustakaan

Kelompok 8, Kelas F - Informatika, Universitas Muhammadiyah Malang (2026)

LINK HOSTING SEBUAH TAMPILAN : https://tugas-alpro-kel-8.netlify.app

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

## Struktur Program
- `src/finaltask/generator/CaseStudy.java` menyimpan studi kasus Perpustakaan dan rentang tahun terbit.
- `src/finaltask/generator/DataGenerator.java` membuat array `int[]` yang dapat direproduksi dengan seed 42.
- `src/finaltask/sorting/` berisi interface `SortAlgorithm`, Bubble Sort, dan Quick Sort.
- `src/finaltask/searching/` berisi interface `SearchAlgorithm`, Linear Search, dan Interpolation Search.
- `src/finaltask/benchmark/BenchmarkRunner.java` menerima generator dan daftar algoritma, memvalidasi hasil, lalu menulis CSV.
- `src/finaltask/Main.java` merangkai studi kasus dan implementasi algoritma.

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
| Quick Sort | 100 | Random | 1.880 | 616 |
| Bubble Sort | 100 | Ascending | 100 | 99 |
| Quick Sort | 100 | Ascending | 3.280 | 4.950 |
| Bubble Sort | 100 | Descending | 4.980 | 4.949 |
| Quick Sort | 100 | Descending | 2.160 | 2.865 |
| Bubble Sort | 1.000 | Random | 510.600 | 498.905 |
| Quick Sort | 1.000 | Random | 22.200 | 19.200 |
| Bubble Sort | 1.000 | Ascending | 580 | 999 |
| Quick Sort | 1.000 | Ascending | 362.720 | 499.500 |
| Bubble Sort | 1.000 | Descending | 378.060 | 499.149 |
| Quick Sort | 1.000 | Descending | 145.900 | 148.778 |
| Bubble Sort | 5.000 | Random | 8.501.500 | 12.469.297 |
| Quick Sort | 5.000 | Random | 315.920 | 369.213 |
| Bubble Sort | 5.000 | Ascending | 2.660 | 4.999 |
| Quick Sort | 5.000 | Ascending | 7.525.220 | 12.497.500 |
| Bubble Sort | 5.000 | Descending | 8.128.440 | 12.488.722 |
| Quick Sort | 5.000 | Descending | 1.632.460 | 2.777.151 |
| Bubble Sort | 10.000 | Random | 34.180.040 | 49.938.047 |
| Quick Sort | 10.000 | Random | 960.100 | 1.413.918 |
| Bubble Sort | 10.000 | Ascending | 3.100 | 9.999 |
| Quick Sort | 10.000 | Ascending | 29.025.840 | 49.995.000 |
| Bubble Sort | 10.000 | Descending | 31.683.860 | 49.958.415 |
| Quick Sort | 10.000 | Descending | 8.858.860 | 15.717.428 |

Catatan: waktu eksekusi bergantung perangkat dan akan berubah antar percobaan.
Gunakan rata-rata yang tercetak pada CSV sebagai hasil eksperimen yang paling mutakhir.

## Hasil Searching (N = 10.000)
| Algoritma | N | Posisi target | Nilai target | Waktu (ns) | Perbandingan | Indeks ditemukan |
|---|---:|---|---:|---:|---:|---:|
| Linear Search | 10.000 | Awal | 1990 | 60 | 1 | 0 |
| Interpolation Search | 10.000 | Awal | 1990 | 1.340 | 3 | 0 |
| Linear Search | 10.000 | Tengah | 2008 | 1.240 | 4.783 | 4.782 |
| Interpolation Search | 10.000 | Tengah | 2008 | 60 | 3 | 4.999 |
| Linear Search | 10.000 | Akhir | 2026 | 1.840 | 9.722 | 9.721 |
| Interpolation Search | 10.000 | Akhir | 2026 | 0 | 3 | 9.999 |
| Linear Search | 10.000 | Tidak Ditemukan | -1 | 1.400 | 10.000 | -1 |
| Interpolation Search | 10.000 | Tidak Ditemukan | -1 | 0 | 1 | -1 |

Perbandingan searching menghitung setiap pemeriksaan elemen terhadap target. Indeks `-1` berarti target tidak ditemukan. Waktu dapat berbeda antar perangkat dan percobaan.

## Grafik
Semua grafik memakai empat ukuran data. Grafik searching menampilkan satu panel untuk setiap posisi target.

![Waktu sorting](results/grafik_waktu_sorting_kelompok8.png)
![Perbandingan sorting](results/grafik_perbandingan_sorting_kelompok8.png)
![Waktu searching](results/grafik_waktu_searching_kelompok8.png)
![Perbandingan searching](results/grafik_perbandingan_searching_kelompok8.png)

## Dashboard Web (Netlify)
Proyek ini juga memiliki dashboard statis interaktif di `index.html`. Dashboard membaca data CSV dari folder `results/`, menampilkan indeks hasil pencarian, dan memungkinkan pemilihan posisi target untuk membandingkan seluruh ukuran data. Tidak memerlukan framework atau proses build.

Dashboard yang sudah di-host dapat dibuka di [tugas-alpro-kel-8.netlify.app](https://tugas-alpro-kel-8.netlify.app).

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
javac -d out -sourcepath src src/finaltask/Main.java
java -cp out finaltask.Main
java -cp out finaltask.Main 2026
python -m pip install matplotlib
python scripts/plot_grafik.py
```
Jalankan dari folder utama proyek. Argumen `2026` adalah contoh target; jika tanpa argumen, program memakai nilai tengah data.
