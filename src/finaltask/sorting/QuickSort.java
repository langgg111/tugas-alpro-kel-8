package finaltask.sorting;

/** Quick Sort, partisi Lomuto, pivot elemen terakhir. */
public class QuickSort implements SortAlgorithm {
    private long comparisons;

    @Override
    public String name() {
        return "Quick Sort";
    }

    @Override
    public SortResult sort(int[] input) {
        int[] a = input.clone();
        comparisons = 0;
        long start = System.nanoTime();
        quickSort(a, 0, a.length - 1);
        return new SortResult(a, comparisons, System.nanoTime() - start);
    }

    // Rekursi hanya pada bagian yang lebih kecil agar kedalaman stack O(log n)
    private void quickSort(int[] a, int low, int high) {
        while (low < high) {
            int p = partition(a, low, high);
            if (p - low < high - p) {
                quickSort(a, low, p - 1);
                low = p + 1;
            } else {
                quickSort(a, p + 1, high);
                high = p - 1;
            }
        }
    }

    private int partition(int[] a, int low, int high) {
        int pivot = a[high];
        int i = low;
        for (int j = low; j < high; j++) {
            comparisons++;
            if (a[j] <= pivot) swap(a, i++, j);
        }
        swap(a, i, high);
        return i;
    }

    private static void swap(int[] a, int i, int j) {
        int t = a[i];
        a[i] = a[j];
        a[j] = t;
    }
}
