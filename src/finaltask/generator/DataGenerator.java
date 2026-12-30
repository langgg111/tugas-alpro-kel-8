package finaltask.generator;

import java.util.Arrays;
import java.util.Random;

/** Dataset studi kasus Perpustakaan: tahun terbit buku 1990-2026. */
public class DataGenerator {
    public static final int JUMLAH_DATA = 10000;
    public static final long RANDOM_SEED = 42L;

    private final CaseStudy caseStudy;

    public DataGenerator(CaseStudy caseStudy) {
        if (caseStudy == null) {
            throw new IllegalArgumentException("Studi kasus wajib ditentukan.");
        }
        this.caseStudy = caseStudy;
    }

    public CaseStudy getCaseStudy() {
        return caseStudy;
    }

    public int[] generate(int jumlah) {
        if (jumlah < 0) {
            throw new IllegalArgumentException("Jumlah data tidak boleh negatif.");
        }
        Random random = new Random(RANDOM_SEED);
        int[] data = new int[jumlah];
        int nilaiMinimum = caseStudy.getMinValue();
        int rentang = caseStudy.getMaxValue() - nilaiMinimum + 1;
        for (int i = 0; i < jumlah; i++) {
            data[i] = nilaiMinimum + random.nextInt(rentang);
        }
        return data;
    }

    public void printSummary(int[] data) {
        if (data == null) {
            throw new IllegalArgumentException("Data tidak boleh null.");
        }
        System.out.println("Studi kasus: " + caseStudy.getCaseName());
        System.out.println("Atribut: " + caseStudy.getAttributeName());
        System.out.println("Rentang nilai: " + caseStudy.getMinValue() + "-" + caseStudy.getMaxValue());
        System.out.println("Jumlah data: " + data.length);

        int previewCount = Math.min(20, data.length);
        System.out.print("20 data pertama: ");
        for (int i = 0; i < previewCount; i++) {
            System.out.print(data[i] + (i < previewCount - 1 ? " " : ""));
        }
        System.out.println();

        if (data.length > 0) {
            int min = data[0];
            int max = data[0];
            for (int nilai : data) {
                min = Math.min(min, nilai);
                max = Math.max(max, nilai);
            }
            System.out.println("Nilai minimum aktual: " + min);
            System.out.println("Nilai maksimum aktual: " + max);
        }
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
