package finaltask.sorting;

public class SortResult {
    public final int[] data;
    public final long comparisons;
    public final long timeNs;

    public SortResult(int[] data, long comparisons, long timeNs) {
        this.data = data;
        this.comparisons = comparisons;
        this.timeNs = timeNs;
    }
}
