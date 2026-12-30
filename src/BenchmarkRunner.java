import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Locale;
import java.util.function.Function;

public class BenchmarkRunner {
    private static final int[] UKURAN = {100, 1000, 5000, 10000};
    private static final int ULANG = 5;

    public static void main(String[] args) throws IOException {
        Files.createDirectories(Path.of("results"));
        int[] utama = DataGenerator.generate(DataGenerator.JUMLAH_DATA);
        pemanasan(utama);

        try (PrintWriter sortCsv = new PrintWriter("results/hasil_sorting_kelompok8.csv");
             PrintWriter searchCsv = new PrintWriter("results/hasil_searching_kelompok8.csv")) {
            sortCsv.println("Algoritma,Ukuran,Kondisi,RataRataWaktuNs,Perbandingan");
            searchCsv.println("Algoritma,Ukuran,PosisiTarget,NilaiTarget,RataRataWaktuNs,Perbandingan,IndeksDitemukan");

            for (int n : UKURAN) {
                int[] acak = Arrays.copyOf(utama, n);
                int[] naik = DataGenerator.ascending(acak);
                int[] turun = DataGenerator.descending(acak);

                String[] kondisi = {"Random", "Ascending", "Descending"};
                int[][] data = {acak, naik, turun};
                for (int i = 0; i < data.length; i++) {
                    ukurSort(sortCsv, "Bubble Sort", BubbleSort::sort, data[i], kondisi[i]);
                    ukurSort(sortCsv, "Quick Sort", QuickSort::sort, data[i], kondisi[i]);
                }

                String[] posisi = {"Awal", "Tengah", "Akhir", "Tidak Ditemukan"};
                int[] target = {naik[0], naik[n / 2], naik[n - 1], -1};
                for (int i = 0; i < target.length; i++) {
                    int t = target[i];
                    ukurSearch(searchCsv, "Linear Search", a -> LinearSearch.search(a, t), naik, posisi[i], t);
                    ukurSearch(searchCsv, "Interpolation Search", a -> InterpolationSearch.search(a, t), naik, posisi[i], t);
                }
            }
        }
        System.out.println("Selesai. CSV tersimpan di folder results/");
    }

    // Jalankan berulang dulu supaya JIT Java tidak mengacaukan pengukuran pertama
    private static void pemanasan(int[] utama) {
        int[] kecil = Arrays.copyOf(utama, 1000);
        int[] naik = DataGenerator.ascending(kecil);
        for (int i = 0; i < 300; i++) {
            BubbleSort.sort(kecil);
            QuickSort.sort(kecil);
        }
        for (int i = 0; i < 20000; i++) {
            LinearSearch.search(naik, 2008);
            InterpolationSearch.search(naik, 2008);
        }
    }

    private static void ukurSort(PrintWriter csv, String nama, Function<int[], SortResult> algo,
                                 int[] data, String kondisi) {
        long total = 0;
        SortResult hasil = null;
        for (int r = 0; r < ULANG; r++) {
            hasil = algo.apply(data);
            total += hasil.timeNs;
        }
        if (!Arrays.equals(hasil.data, DataGenerator.ascending(data))) {
            throw new IllegalStateException(nama + " menghasilkan urutan yang salah");
        }
        tulis(csv, nama, data.length, kondisi, (double) total / ULANG, hasil.comparisons);
    }

    private static void ukurSearch(PrintWriter csv, String nama, Function<int[], SearchResult> algo,
                                   int[] data, String posisi, int target) {
        long total = 0;
        SearchResult hasil = null;
        for (int r = 0; r < ULANG; r++) {
            hasil = algo.apply(data);
            validasiSearch(nama, hasil, data, target);
            total += hasil.timeNs;
        }
        tulisSearch(csv, nama, data.length, posisi, target, (double) total / ULANG,
                hasil.comparisons, hasil.index);
    }

    private static void validasiSearch(String nama, SearchResult hasil, int[] data, int target) {
        boolean targetAda = Arrays.binarySearch(data, target) >= 0;
        boolean indeksValid = hasil.index >= 0 && hasil.index < data.length && data[hasil.index] == target;
        if (hasil.index < -1 || (hasil.index >= 0) != targetAda || (hasil.index >= 0 && !indeksValid)) {
            throw new IllegalStateException(nama + " menghasilkan indeks pencarian yang salah");
        }
    }

    private static void tulisSearch(PrintWriter csv, String nama, int n, String posisi, int target,
                                   double waktu, long banding, int indeks) {
        csv.printf(Locale.US, "%s,%d,%s,%d,%.0f,%d,%d%n",
                nama, n, posisi, target, waktu, banding, indeks);
        String hasil = indeks >= 0 ? "indeks " + indeks : "tidak ditemukan";
        System.out.printf(Locale.US, "%-20s n=%-5d %-15s target=%-5d %12.0f ns  %d perbandingan  %s%n",
                nama, n, posisi, target, waktu, banding, hasil);
    }

    private static void tulis(PrintWriter csv, String nama, int n, String label, double waktu, long banding) {
        csv.printf(Locale.US, "%s,%d,%s,%.0f,%d%n", nama, n, label, waktu, banding);
        System.out.printf(Locale.US, "%-20s n=%-5d %-15s %12.0f ns  %d perbandingan%n",
                nama, n, label, waktu, banding);
    }
}
