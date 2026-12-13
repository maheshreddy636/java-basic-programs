import java.io.*;
import java.util.*;

/** Count distinct keys that appear at least twice in each inclusive range. */
public final class RepeatQueries {
    private static final class Occurrences {
        int last, second;
    }

    private static final class Fenwick {
        final int[] tree;
        Fenwick(int n) { tree = new int[n + 1]; }

        void add(int i, int delta) {
            for (; i < tree.length; i += i & -i) tree[i] += delta;
        }

        int prefix(int i) {
            int sum = 0;
            for (; i > 0; i -= i & -i) sum += tree[i];
            return sum;
        }
    }

    /** Positions are one-based. Results preserve input query order. */
    public static int[] solve(long[] keys, int[][] ranges) {
        int n = keys.length, q = ranges.length;
        int[] head = new int[n + 1], next = new int[q], answer = new int[q];
        Arrays.fill(head, -1);
        for (int j = 0; j < q; j++) {
            int left = ranges[j][0], right = ranges[j][1];
            if (left < 1 || left > right || right > n)
                throw new IllegalArgumentException("Range outside input");
            next[j] = head[right];
            head[right] = j;
        }
        Map<Long, Occurrences> seen = new TreeMap<>();
        Fenwick marks = new Fenwick(n);
        for (int r = 1; r <= n; r++) {
            Occurrences pos = seen.computeIfAbsent(keys[r - 1], k -> new Occurrences());
            // Exactly one mark per repeated key, on its second-most-recent position.
            if (pos.second != 0) marks.add(pos.second, -1);
            pos.second = pos.last;
            pos.last = r;
            if (pos.second != 0) marks.add(pos.second, 1);
            for (int j = head[r]; j != -1; j = next[j])
                answer[j] = marks.prefix(r) - marks.prefix(ranges[j][0] - 1);
        }
        return answer;
    }

    private static final class Input {
        final BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer tokens = new StringTokenizer("");
        String next() throws IOException {
            while (!tokens.hasMoreTokens()) {
                String line = reader.readLine();
                if (line == null) throw new EOFException("Incomplete input");
                tokens = new StringTokenizer(line);
            }
            return tokens.nextToken();
        }
        int number() throws IOException { return Integer.parseInt(next()); }
    }

    public static void main(String[] args) throws IOException {
        Input in = new Input();
        int n = in.number(), q = in.number();
        long[] keys = new long[n];
        for (int i = 0; i < n; i++) keys[i] = Long.parseLong(in.next());
        int[][] ranges = new int[q][2];
        for (int[] range : ranges) {
            range[0] = in.number();
            range[1] = in.number();
        }
        StringBuilder out = new StringBuilder();
        for (int count : solve(keys, ranges)) out.append(count).append('\n');
        System.out.print(out);
    }
}
