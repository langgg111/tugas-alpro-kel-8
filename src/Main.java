import java.io.IOException;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) throws IOException {
        System.out.println("TB ALPRO KELOMPOK 8 KELAS F - STUDI KASUS PERPUSTAKAAN");
        int[] data = DataGenerator.generate(DataGenerator.JUMLAH_DATA);
        System.out.println("20 tahun terbit pertama : " + Arrays.toString(Arrays.copyOf(data, 20)));
        System.out.println("20 data setelah diurutkan: "
                + Arrays.toString(Arrays.copyOf(QuickSort.sort(data).data, 20)));
        System.out.println();
        BenchmarkRunner.main(args);
    }
}
