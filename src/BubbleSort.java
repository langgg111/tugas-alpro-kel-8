public class BubbleSort {
    public static SortResult sort(int[] input) {
        int[] a = input.clone();
        long comparisons = 0;
        long start = System.nanoTime();

        for (int i = 0; i < a.length - 1; i++) {
            boolean tukar = false;
            for (int j = 0; j < a.length - 1 - i; j++) {
                comparisons++;
                if (a[j] > a[j + 1]) {
                    int t = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = t;
                    tukar = true;
                }
            }
            if (!tukar) break; // early exit: data sudah terurut
        }
        return new SortResult(a, comparisons, System.nanoTime() - start);
    }
}
