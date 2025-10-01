package teamw.assignment2.algorithms;

import teamw.assignment2.metrics.PerformanceTracker;

public interface SortingAlgorithm {
    void sort(int[] a);
    void sort(int[] a, PerformanceTracker tracker);
    String name();
}
