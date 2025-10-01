package teamw.assignment2.algorithms;

import org.junit.jupiter.api.Test;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class InsertionSortTest {

    @Test
    void testSmallArray() {
        int[] arr = {5, 3, 1, 4, 2};
        int[] expected = arr.clone();
        Arrays.sort(expected);

        InsertionSort s = new InsertionSort();
        s.sort(arr);

        assertArrayEquals(expected, arr);
    }

    @Test
    void testEmptyArray() {
        int[] arr = {};
        int[] expected = {};
        InsertionSort s = new InsertionSort();
        s.sort(arr);
        assertArrayEquals(expected, arr);
    }

    @Test
    void testSingleElement() {
        int[] arr = {7};
        int[] expected = {7};
        InsertionSort s = new InsertionSort();
        s.sort(arr);
        assertArrayEquals(expected, arr);
    }
}
