import java.util.Arrays;
import java.util.Random;

/** Dataset studi kasus Perpustakaan: tahun terbit buku 1990-2026. */
public class DataGenerator {
    public static final int TAHUN_MIN = 1990;
    public static final int TAHUN_MAX = 2026;
    public static final int JUMLAH_DATA = 10000;

    public static int[] generate(int jumlah) {
        Random random = new Random(42);
        int[] data = new int[jumlah];
        for (int i = 0; i < jumlah; i++) {
            data[i] = TAHUN_MIN + random.nextInt(TAHUN_MAX - TAHUN_MIN + 1);
        }
        return data;
    }

    public static int[] ascending(int[] sumber) {
        int[] hasil = sumber.clone();
        Arrays.sort(hasil);
        return hasil;
    }

    public static int[] descending(int[] sumber) {
        int[] naik = ascending(sumber);
        int[] hasil = new int[naik.length];
        for (int i = 0; i < naik.length; i++) {
            hasil[i] = naik[naik.length - 1 - i];
        }
        return hasil;
    }
}
