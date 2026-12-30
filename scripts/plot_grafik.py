import csv
from pathlib import Path

import matplotlib
matplotlib.use("Agg")
import matplotlib.pyplot as plt

HASIL = Path(__file__).resolve().parent.parent / "results"
UKURAN = [100, 1000, 5000, 10000]
POSISI = ["Awal", "Tengah", "Akhir", "Tidak Ditemukan"]
ALGORITMA_SORT = ["Bubble Sort", "Quick Sort"]
ALGORITMA_CARI = ["Linear Search", "Interpolation Search"]
WARNA = ["#2b6ca3", "#e08a2b"]


def baca(nama, kolom):
    with open(HASIL / nama, newline="", encoding="utf-8") as f:
        return {
            (r["Algoritma"], int(r["Ukuran"]), r[kolom]):
                (float(r["RataRataWaktuNs"]), int(r["Perbandingan"]))
            for r in csv.DictReader(f)
        }


def label_ukuran(axis):
    axis.set_xticks(UKURAN, [f"{n:,}".replace(",", ".") for n in UKURAN])
    axis.set_xlabel("Ukuran data (N)")


def gambar_sorting(sort, kolom, judul, nama_file):
    fig, axis = plt.subplots(figsize=(8, 4.8), constrained_layout=True)
    for algo, warna in zip(ALGORITMA_SORT, WARNA):
        axis.plot(
            UKURAN,
            [sort[algo, n, "Random"][kolom] for n in UKURAN],
            marker="o",
            linewidth=2,
            color=warna,
            label=algo,
        )
    axis.set_title(judul)
    label_ukuran(axis)
    axis.set_ylabel("Nanodetik" if kolom == 0 else "Jumlah perbandingan")
    axis.grid(axis="y", alpha=0.3)
    axis.legend()
    axis.margins(y=0.15)
    fig.savefig(HASIL / nama_file, dpi=200)
    plt.close(fig)


def gambar_searching(cari, kolom, judul, nama_file):
    fig, axes = plt.subplots(2, 2, figsize=(12, 8), sharex=True, constrained_layout=True)
    for axis, posisi in zip(axes.flat, POSISI):
        for algo, warna in zip(ALGORITMA_CARI, WARNA):
            axis.plot(
                UKURAN,
                [cari[algo, n, posisi][kolom] for n in UKURAN],
                marker="o",
                linewidth=2,
                color=warna,
                label=algo,
            )
        axis.set_title(f"Target: {posisi}")
        label_ukuran(axis)
        axis.set_ylabel("Nanodetik" if kolom == 0 else "Jumlah perbandingan")
        axis.set_yscale("symlog", linthresh=1)
        axis.grid(axis="y", alpha=0.3)
        axis.legend(fontsize=8)
        axis.margins(y=0.18)

    fig.suptitle(f"{judul} — empat ukuran data (skala symlog)", fontweight="bold")
    fig.savefig(HASIL / nama_file, dpi=200)
    plt.close(fig)


if __name__ == "__main__":
    sorting = baca("hasil_sorting_kelompok8.csv", "Kondisi")
    searching = baca("hasil_searching_kelompok8.csv", "PosisiTarget")

    gambar_sorting(
        sorting, 0, "Waktu Sorting — Data Random",
        "grafik_waktu_sorting_kelompok8.png",
    )
    gambar_sorting(
        sorting, 1, "Perbandingan Sorting — Data Random",
        "grafik_perbandingan_sorting_kelompok8.png",
    )
    gambar_searching(
        searching, 0, "Waktu Searching",
        "grafik_waktu_searching_kelompok8.png",
    )
    gambar_searching(
        searching, 1, "Perbandingan Searching",
        "grafik_perbandingan_searching_kelompok8.png",
    )
    print("Empat grafik tersimpan di folder results/")
