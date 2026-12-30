package finaltask.searching;

/** Membutuhkan data terurut ascending; comparisons menghitung cek nilai terhadap target. */
public class InterpolationSearch implements SearchAlgorithm {
    @Override
    public String name() {
        return "Interpolation Search";
    }

    @Override
    public SearchResult search(int[] a, int target) {
        long comparisons = 0;
        int index = -1;
        long start = System.nanoTime();
        int low = 0;
        int high = a.length - 1;

        while (low <= high) {
            comparisons++;
            if (target < a[low]) break;
            comparisons++;
            if (target > a[high]) break;

            if (a[low] == a[high]) {
                index = low;
                break;
            }
            int pos = low + (int) ((long) (target - a[low]) * (high - low) / (a[high] - a[low]));
            comparisons++;
            if (a[pos] == target) {
                index = pos;
                break;
            }
            comparisons++;
            if (a[pos] < target) low = pos + 1;
            else high = pos - 1;
        }
        return new SearchResult(index, comparisons, System.nanoTime() - start);
    }
}
