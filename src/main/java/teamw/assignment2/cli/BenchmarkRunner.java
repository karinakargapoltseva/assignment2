package teamw.assignment2.cli;

import teamw.assignment2.algorithms.SortingAlgorithm;
import teamw.assignment2.algorithms.InsertionSort;
import teamw.assignment2.metrics.PerformanceTracker;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

public class BenchmarkRunner {
    public static void main(String[] args) {
        SortingAlgorithm[] algs = new SortingAlgorithm[] {
                new InsertionSort()
        };

        int[] sizes = new int[] {100, 1000, 10000, 100000};
        int repeats = 3;

        try (FileWriter fw = new FileWriter("results_assignment2.csv")) {
            fw.write("algorithm,n,timeNs,comparisons,swaps,accesses,maxDepth\n");
            Random rnd = new Random();

            for (SortingAlgorithm alg : algs) {
                for (int n : sizes) {
                    long sumTime = 0, sumCmp = 0, sumSwaps = 0, sumAcc = 0, sumDepth = 0;
                    for (int r = 0; r < repeats; r++) {
                        int[] base = new int[n];
                        for (int i = 0; i < n; i++) base[i] = rnd.nextInt(1000000);

                        PerformanceTracker t = new PerformanceTracker();
                        alg.sort(base, t);

                        sumTime += t.getTimeNs();
                        sumCmp += t.getComparisons();
                        sumSwaps += t.getSwaps();
                        sumAcc += t.getAccesses();
                        sumDepth += t.getMaxDepth();
                    }
                    fw.write(alg.name() + "," + n + "," + (sumTime/repeats) + "," + (sumCmp/repeats)
                            + "," + (sumSwaps/repeats) + "," + (sumAcc/repeats) + "," + (sumDepth/repeats) + "\n");
                    fw.flush();
                    System.out.println("done " + alg.name() + " n=" + n);
                }
            }
            System.out.println("Finished. results_assignment2.csv created");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
