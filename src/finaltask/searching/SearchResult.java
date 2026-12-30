package finaltask.searching;

public class SearchResult {
    public final int index; // -1 jika tidak ditemukan
    public final long comparisons;
    public final long timeNs;

    public SearchResult(int index, long comparisons, long timeNs) {
        this.index = index;
        this.comparisons = comparisons;
        this.timeNs = timeNs;
    }
}
