package finaltask;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;
import finaltask.benchmark.BenchmarkRunner;
import finaltask.generator.CaseStudy;
import finaltask.generator.DataGenerator;
import finaltask.searching.InterpolationSearch;
import finaltask.searching.LinearSearch;
import finaltask.searching.SearchAlgorithm;
import finaltask.searching.SearchResult;
import finaltask.sorting.BubbleSort;
import finaltask.sorting.QuickSort;
import finaltask.sorting.SortAlgorithm;

public class Main {
    public static void main(String[] args) throws IOException {
        if (args.length > 1) {
            throw new IllegalArgumentException("Gunakan: java -cp out Main [nilaiTarget]");
        }

        CaseStudy study = CaseStudy.PERPUSTAKAAN;
        DataGenerator generator = new DataGenerator(study);
        List<SortAlgorithm> sorters = List.of(new BubbleSort(), new QuickSort());
        List<SearchAlgorithm> searchers = List.of(new LinearSearch(), new InterpolationSearch());

        int[] data = generator.generate(DataGenerator.JUMLAH_DATA);
        generator.printSummary(data);
        int[] terurut = sorters.get(1).sort(data).data;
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
        for (SearchAlgorithm searcher : searchers) {
            tampilkanHasil(searcher.name(), searcher.search(terurut, target));
        }
        System.out.println();
        BenchmarkRunner runner = new BenchmarkRunner(5);
        runner.runAndExport(Path.of("results"), generator, sorters, searchers);
    }

    private static void tampilkanHasil(String nama, SearchResult hasil) {
        if (hasil.index >= 0) {
            System.out.println(nama + ": target ditemukan pada indeks " + hasil.index);
        } else {
            System.out.println(nama + ": target tidak ditemukan");
        }
    }
}
