import java.util.Arrays;

/** Three linear array scans that keep an index at each end. */
public final class TwoPointerLab {
    private TwoPointerLab() {}

    private static void requireHeights(int[] heights) {
        for (int height : heights) {
            if (height < 0) throw new IllegalArgumentException("Heights must be non-negative.");
        }
    }

    public static long maxContainer(int[] heights) {
        requireHeights(heights);
        int left = 0, right = heights.length - 1;
        long best = 0;
        while (left < right) {
            long height = Math.min(heights[left], heights[right]);
            best = Math.max(best, height * (right - left));
            // Keeping the shorter wall and reducing the width cannot beat this pair.
            if (heights[left] <= heights[right]) left++;
            else right--;
        }
        return best;
    }

    public static long trappedWater(int[] heights) {
        requireHeights(heights);
        int left = 0, right = heights.length - 1;
        int leftWall = 0, rightWall = 0;
        long water = 0;
        while (left <= right) {
            // The larger known wall already bounds the water on the opposite side.
            if (leftWall <= rightWall) {
                leftWall = Math.max(leftWall, heights[left]);
                water += leftWall - heights[left++];
            } else {
                rightWall = Math.max(rightWall, heights[right]);
                water += rightWall - heights[right--];
            }
        }
        return water;
    }

    public static long[] sortedSquares(int[] sorted) {
        for (int i = 1; i < sorted.length; i++) {
            if (sorted[i] < sorted[i - 1]) {
                throw new IllegalArgumentException("Squares needs integers in nondecreasing order.");
            }
        }
        int left = 0, right = sorted.length - 1;
        long[] squares = new long[sorted.length];
        for (int i = squares.length - 1; i >= 0; i--) {
            long a = sorted[left], b = sorted[right];
            if (a * a > b * b) {
                squares[i] = a * a;
                left++;
            } else {
                squares[i] = b * b;
                right--;
            }
        }
        return squares;
    }

    public static void main(String[] args) {
        try {
            if (args.length == 0) throw new IllegalArgumentException("Choose container, rain, or squares.");
            int[] values = new int[args.length - 1];
            for (int i = 1; i < args.length; i++) values[i - 1] = Integer.parseInt(args[i]);
            switch (args[0]) {
                case "container": System.out.println(maxContainer(values)); break;
                case "rain": System.out.println(trappedWater(values)); break;
                case "squares": System.out.println(Arrays.toString(sortedSquares(values))); break;
                default: throw new IllegalArgumentException("Choose container, rain, or squares.");
            }
        } catch (IllegalArgumentException error) {
            System.err.println(error.getMessage());
            System.exit(2);
        }
    }
}
