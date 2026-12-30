package finaltask.benchmark;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import finaltask.generator.DataGenerator;
import finaltask.searching.SearchAlgorithm;
import finaltask.searching.SearchResult;
import finaltask.sorting.SortAlgorithm;
import finaltask.sorting.SortResult;

public final class BenchmarkRunner {
    private static final int[] UKURAN = {100, 1000, 5000, 10000};
    private final int repetitions;

    public BenchmarkRunner(int repetitions) {
        if (repetitions < 1) {
            throw new IllegalArgumentException("Jumlah pengulangan minimal satu.");
        }
        this.repetitions = repetitions;
    }

    public void runAndExport(Path outputDirectory, DataGenerator generator,
                             List<SortAlgorithm> sorters, List<SearchAlgorithm> searchers)
            throws IOException {
        if (outputDirectory == null || generator == null || sorters == null || sorters.isEmpty()
                || searchers == null || searchers.isEmpty()) {
            throw new IllegalArgumentException("Output, generator, dan daftar algoritma wajib diisi.");
        }

        Files.createDirectories(outputDirectory);
        int[] utama = generator.generate(DataGenerator.JUMLAH_DATA);
        pemanasan(generator, sorters, searchers);

        Path sortPath = outputDirectory.resolve("hasil_sorting_kelompok8.csv");
        Path searchPath = outputDirectory.resolve("hasil_searching_kelompok8.csv");
        try (PrintWriter sortCsv = new PrintWriter(Files.newBufferedWriter(sortPath));
             PrintWriter searchCsv = new PrintWriter(Files.newBufferedWriter(searchPath))) {
            sortCsv.println("Algoritma,Ukuran,Kondisi,RataRataWaktuNs,Perbandingan");
            searchCsv.println("Algoritma,Ukuran,PosisiTarget,NilaiTarget,RataRataWaktuNs,Perbandingan,IndeksDitemukan");

            for (int n : UKURAN) {
                int[] acak = Arrays.copyOf(utama, n);
                int[] naik = DataGenerator.ascending(acak);
                int[] turun = DataGenerator.descending(acak);

                String[] kondisi = {"Random", "Ascending", "Descending"};
                int[][] data = {acak, naik, turun};
                for (int i = 0; i < data.length; i++) {
                    for (SortAlgorithm sorter : sorters) {
                        ukurSort(sortCsv, sorter, data[i], kondisi[i]);
                    }
                }

                String[] posisi = {"Awal", "Tengah", "Akhir", "Tidak Ditemukan"};
                int[] target = {naik[0], naik[n / 2], naik[n - 1], -1};
                for (int i = 0; i < target.length; i++) {
                    for (SearchAlgorithm searcher : searchers) {
                        ukurSearch(searchCsv, searcher, naik, posisi[i], target[i]);
                    }
                }
            }
        }

        System.out.println("Selesai. CSV tersimpan di folder " + outputDirectory + "/");
    }

    private void pemanasan(DataGenerator generator, List<SortAlgorithm> sorters,
                           List<SearchAlgorithm> searchers) {
        int[] kecil = generator.generate(1000);
        int[] naik = DataGenerator.ascending(kecil);
        for (int i = 0; i < 300; i++) {
            for (SortAlgorithm sorter : sorters) {
                sorter.sort(kecil);
            }
        }
        for (int i = 0; i < 20000; i++) {
            for (SearchAlgorithm searcher : searchers) {
                searcher.search(naik, 2008);
            }
        }
    }

    private void ukurSort(PrintWriter csv, SortAlgorithm sorter, int[] data, String kondisi) {
        long total = 0;
        SortResult hasil = null;
        for (int i = 0; i < repetitions; i++) {
            hasil = sorter.sort(data);
            total += hasil.timeNs;
        }
        if (!Arrays.equals(hasil.data, DataGenerator.ascending(data))) {
            throw new IllegalStateException(sorter.name() + " menghasilkan urutan yang salah");
        }
        tulisSort(csv, sorter.name(), data.length, kondisi, (double) total / repetitions, hasil.comparisons);
    }

    private void ukurSearch(PrintWriter csv, SearchAlgorithm searcher, int[] data,
                            String posisi, int target) {
        long total = 0;
        SearchResult hasil = null;
        for (int i = 0; i < repetitions; i++) {
            hasil = searcher.search(data, target);
            validasiSearch(searcher.name(), hasil, data, target);
            total += hasil.timeNs;
        }
        tulisSearch(csv, searcher.name(), data.length, posisi, target,
                (double) total / repetitions, hasil.comparisons, hasil.index);
    }

    private void validasiSearch(String nama, SearchResult hasil, int[] data, int target) {
        boolean targetAda = Arrays.binarySearch(data, target) >= 0;
        boolean indeksValid = hasil.index >= 0 && hasil.index < data.length && data[hasil.index] == target;
        if (hasil.index < -1 || (hasil.index >= 0) != targetAda || (hasil.index >= 0 && !indeksValid)) {
            throw new IllegalStateException(nama + " menghasilkan indeks pencarian yang salah");
        }
    }

    private void tulisSort(PrintWriter csv, String nama, int n, String kondisi,
                           double waktu, long banding) {
        csv.printf(Locale.US, "%s,%d,%s,%.0f,%d%n", nama, n, kondisi, waktu, banding);
        System.out.printf(Locale.US, "%-20s n=%-5d %-15s %12.0f ns  %d perbandingan%n",
                nama, n, kondisi, waktu, banding);
    }

    private void tulisSearch(PrintWriter csv, String nama, int n, String posisi, int target,
                             double waktu, long banding, int indeks) {
        csv.printf(Locale.US, "%s,%d,%s,%d,%.0f,%d,%d%n",
                nama, n, posisi, target, waktu, banding, indeks);
        String hasil = indeks >= 0 ? "indeks " + indeks : "tidak ditemukan";
        System.out.printf(Locale.US, "%-20s n=%-5d %-15s target=%-5d %12.0f ns  %d perbandingan  %s%n",
                nama, n, posisi, target, waktu, banding, hasil);
    }
}
