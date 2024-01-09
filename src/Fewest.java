package maze;

public final class Fewest {
    private Fewest() {}

    public static String solve(Grid g) {
        int[] queue = new int[g.size];
        int[] inbound = new int[g.size];
        java.util.Arrays.fill(inbound, -1);
        inbound[g.start] = 0;
        queue[0] = g.start;
        int tail = 1;
        for (int head = 0; head < tail; head++) {
            int cell = queue[head];
            if (cell == g.end) return restore(g, inbound);
            for (int d = 0; d < 4; d++) {
                int next = g.next(cell, d);
                if (next < 0 || inbound[next] >= 0) continue;
                inbound[next] = d;
                queue[tail++] = next;
            }
        }
        return null;
    }

    static String restore(Grid g, int[] inbound) {
        int[] reverse = new int[g.size];
        int n = 0, cell = g.end;
        while (cell != g.start) {
            int d = inbound[cell];
            reverse[n++] = d;
            cell = g.next(cell, (d + 2) % 4);
        }
        Walk result = new Walk();
        while (n > 0) result.step(reverse[--n]);
        return result.route();
    }
}
