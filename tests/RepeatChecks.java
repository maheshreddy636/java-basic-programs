import java.util.*;

public class RepeatChecks {
    private static int arrays, comparisons;

    private static void verify(long[] keys) {
        int n = keys.length;
        int[][] ranges = new int[n * (n + 1) / 2][2];
        int j = 0;
        // Deliberately out of order, to catch accidental sorting of answers.
        for (int r = n; r >= 1; r--)
            for (int l = 1; l <= r; l++) ranges[j++] = new int[]{l,r};
        int[] result = RepeatQueries.solve(keys, ranges);
        for (int i = 0; i < ranges.length; i++) {
            Map<Long,Integer> frequency = new HashMap<>();
            for (int p = ranges[i][0] - 1; p < ranges[i][1]; p++)
                frequency.merge(keys[p], 1, Integer::sum);
            int expected = 0;
            for (int count : frequency.values()) if (count >= 2) expected++;
            if (result[i] != expected) throw new AssertionError(Arrays.toString(keys)
                + " " + Arrays.toString(ranges[i]) + " got " + result[i] + " expected " + expected);
            comparisons++;
        }
        arrays++;
    }

    private static void enumerate(long[] keys, int i) {
        if (i == keys.length) { verify(keys); return; }
        for (long value = -1; value <= 1; value++) {
            keys[i] = value;
            enumerate(keys, i + 1);
        }
    }

    public static void main(String[] args) {
        for (int n = 0; n <= 9; n++) enumerate(new long[n], 0);
        System.out.println(arrays + " arrays, " + comparisons + " ranges checked against direct counts");
        verify(new long[]{Long.MIN_VALUE, Long.MAX_VALUE, 0, Long.MIN_VALUE, Long.MAX_VALUE});
        for (int[] range : new int[][]{{0,1},{2,1},{1,3}}) {
            try {
                RepeatQueries.solve(new long[]{0,0}, new int[][]{range});
                throw new AssertionError("Invalid range accepted");
            } catch (IllegalArgumentException expected) { /* expected */ }
        }

        int size = 200000;
        long[] keys = new long[size];
        int[][] ranges = new int[size][2];
        for (int i = 0; i < size; i++) {
            keys[i] = i % (size / 2);
            ranges[i][0] = i + 1;
            ranges[i][1] = size;
        }
        int[] result = RepeatQueries.solve(keys,ranges);
        for (int i = 0; i < size; i++)
            if (result[i] != Math.max(0, size / 2 - i)) throw new AssertionError("Suffix " + i);
        System.out.println("64-bit keys, invalid input and 200,000 suffix queries passed");
    }
}
