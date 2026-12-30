import csv
from pathlib import Path

import matplotlib
matplotlib.use("Agg")
import matplotlib.pyplot as plt

HASIL = Path(__file__).resolve().parent.parent / "results"
UKURAN = [100, 1000, 5000, 10000]
POSISI = ["Awal", "Tengah", "Akhir", "Tidak Ditemukan"]
WARNA = ["#2b6ca3", "#e08a2b"]


def baca(nama, kolom):
    with open(HASIL / nama, newline="", encoding="utf-8") as f:
        return {(r["Algoritma"], int(r["Ukuran"]), r[kolom]):
                (float(r["RataRataWaktuNs"]), int(r["Perbandingan"]))
                for r in csv.DictReader(f)}


def gambar(log):
    sort = baca("hasil_sorting_kelompok8.csv", "Kondisi")
    cari = baca("hasil_searching_kelompok8.csv", "PosisiTarget")
    fig, ax = plt.subplots(2, 2, figsize=(14, 9), constrained_layout=True)
    fig.suptitle("Kelompok 8 - Studi Kasus Perpustakaan (rata-rata 5x)"
                 + (" - skala log" if log else ""), fontweight="bold")

    for kol, judul in enumerate(["Waktu Sorting, data Random (ns)",
                                 "Perbandingan Sorting, data Random"]):
        a = ax[0, kol]
        for algo, warna in zip(["Bubble Sort", "Quick Sort"], WARNA):
            a.plot(UKURAN, [sort[algo, n, "Random"][kol] for n in UKURAN],
                   marker="o", color=warna, label=algo)
        a.set_title(judul)
        a.set_xlabel("Ukuran data (N)")

    for kol, judul in enumerate(["Waktu Searching, N = 10.000 (ns)",
                                 "Perbandingan Searching, N = 10.000"]):
        a = ax[1, kol]
        for i, (algo, warna) in enumerate(zip(["Linear Search", "Interpolation Search"], WARNA)):
            nilai = [cari[algo, 10000, p][kol] for p in POSISI]
            batang = a.bar([x + (i - 0.5) * 0.38 for x in range(4)], nilai, 0.38,
                           color=warna, label=algo)
            a.bar_label(batang, labels=[f"{v:,.0f}".replace(",", ".") for v in nilai], fontsize=8)
        a.set_xticks(range(4), POSISI)
        a.set_title(judul)

    for a in ax.flat:
        a.grid(axis="y", alpha=0.3)
        a.legend()
        if log:
            a.set_yscale("symlog")
        a.margins(y=0.12)

    nama = ("log_" if log else "") + "grafik_perbandingan_kelompok8.png"
    fig.savefig(HASIL / nama, dpi=200)
    plt.close(fig)


if __name__ == "__main__":
    gambar(False)
    gambar(True)
    print("Grafik tersimpan di folder results/")
