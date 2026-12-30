/** Membutuhkan data terurut ascending. */
public class InterpolationSearch {
    public static SearchResult search(int[] a, int target) {
        long comparisons = 0;
        int index = -1;
        long start = System.nanoTime();
        int low = 0;
        int high = a.length - 1;

        while (low <= high && target >= a[low] && target <= a[high]) {
            comparisons++; // cek rentang nilai sama (mencegah bagi nol)
            if (a[low] == a[high]) {
                index = low; // target pasti sama dengan a[low]
                break;
            }
            int pos = low + (int) ((long) (target - a[low]) * (high - low) / (a[high] - a[low]));
            comparisons++; // cek apakah target ada di posisi tebakan
            if (a[pos] == target) {
                index = pos;
                break;
            }
            comparisons++; // tentukan arah pencarian
            if (a[pos] < target) low = pos + 1;
            else high = pos - 1;
        }
        return new SearchResult(index, comparisons, System.nanoTime() - start);
    }
}
