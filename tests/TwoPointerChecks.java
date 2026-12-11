import java.util.Arrays;

public class TwoPointerChecks {
    private static long bruteContainer(int[] h) {
        long best = 0;
        for (int i = 0; i < h.length; i++) {
            for (int j = i + 1; j < h.length; j++) {
                best = Math.max(best, (long) (j - i) * Math.min(h[i], h[j]));
            }
        }
        return best;
    }

    private static long bruteWater(int[] h) {
        long total = 0;
        for (int i = 0; i < h.length; i++) {
            int left = h[i], right = h[i];
            for (int j = 0; j < i; j++) left = Math.max(left, h[j]);
            for (int j = i + 1; j < h.length; j++) right = Math.max(right, h[j]);
            total += Math.min(left, right) - h[i];
        }
        return total;
    }

    private static void checkSquares(int[] sorted) {
        long[] reference = Arrays.stream(sorted).mapToLong(x -> (long) x * x).sorted().toArray();
        if (!Arrays.equals(reference, TwoPointerLab.sortedSquares(sorted))) {
            throw new AssertionError("squares " + Arrays.toString(sorted));
        }
    }

    private static void checkHeights(int[] values) {
        if (TwoPointerLab.maxContainer(values) != bruteContainer(values)
                || TwoPointerLab.trappedWater(values) != bruteWater(values)) {
            throw new AssertionError("heights " + Arrays.toString(values));
        }
    }

    private static int enumerate(int[] values, int offset) {
        if (offset == values.length) {
            checkHeights(values);
            int[] signed = Arrays.stream(values).map(x -> x - 2).sorted().toArray();
            checkSquares(signed);
            return 1;
        }
        int checked = 0;
        for (int height = 0; height < 5; height++) {
            values[offset] = height;
            checked += enumerate(values, offset + 1);
        }
        return checked;
    }

    private static void rejects(Runnable invalid) {
        try {
            invalid.run();
        } catch (IllegalArgumentException expected) {
            return;
        }
        throw new AssertionError("Invalid input was accepted");
    }

    public static void main(String[] args) {
        int checked = 0;
        for (int length = 0; length <= 6; length++) checked += enumerate(new int[length], 0);
        checkHeights(new int[] {Integer.MAX_VALUE, 0, 0, Integer.MAX_VALUE});
        checkSquares(new int[] {Integer.MIN_VALUE, -1, 0, Integer.MAX_VALUE});
        rejects(() -> TwoPointerLab.trappedWater(new int[] {-1}));
        rejects(() -> TwoPointerLab.maxContainer(new int[] {1, -1}));
        rejects(() -> TwoPointerLab.sortedSquares(new int[] {2, 1}));
        System.out.println("Passed " + checked + " height arrays, signed-square checks and boundary cases.");
    }
}
