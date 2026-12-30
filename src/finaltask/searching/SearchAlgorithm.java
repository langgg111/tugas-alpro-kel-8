package finaltask.searching;

public interface SearchAlgorithm {
    String name();

    SearchResult search(int[] data, int target);
}
