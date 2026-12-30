public class LinearSearch {
    public static SearchResult search(int[] a, int target) {
        long comparisons = 0;
        int index = -1;
        long start = System.nanoTime();

        for (int i = 0; i < a.length; i++) {
            comparisons++;
            if (a[i] == target) {
                index = i;
                break;
            }
        }
        return new SearchResult(index, comparisons, System.nanoTime() - start);
    }
}
