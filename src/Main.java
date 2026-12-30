import java.io.IOException;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) throws IOException {
        if (args.length > 1) {
            throw new IllegalArgumentException("Gunakan: java -cp out Main [nilaiTarget]");
        }

        System.out.println("TB ALPRO KELOMPOK 8 KELAS F - STUDI KASUS PERPUSTAKAAN");
        int[] data = DataGenerator.generate(DataGenerator.JUMLAH_DATA);
        int[] terurut = QuickSort.sort(data).data;
        System.out.println("20 tahun terbit pertama : " + Arrays.toString(Arrays.copyOf(data, 20)));
        System.out.println("20 data setelah diurutkan: "
                + Arrays.toString(Arrays.copyOf(terurut, 20)));
        int target = terurut[terurut.length / 2];
        if (args.length == 1) {
            try {
                target = Integer.parseInt(args[0]);
            } catch (NumberFormatException error) {
                throw new IllegalArgumentException("Nilai target harus berupa bilangan bulat.", error);
            }
        }
        System.out.println("\nContoh pencarian target " + target + " pada data ascending:");
        tampilkanHasil("Linear Search", LinearSearch.search(terurut, target));
        tampilkanHasil("Interpolation Search", InterpolationSearch.search(terurut, target));
        System.out.println();
        BenchmarkRunner.main(new String[0]);
    }

    private static void tampilkanHasil(String nama, SearchResult hasil) {
        if (hasil.index >= 0) {
            System.out.println(nama + ": target ditemukan pada indeks " + hasil.index);
        } else {
            System.out.println(nama + ": target tidak ditemukan");
        }
    }
}
