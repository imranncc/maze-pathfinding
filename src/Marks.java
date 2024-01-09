package maze;

public final class Marks {
    private Marks() {}

    // Mark both ends together. A new edge to a known junction is retraced at once.
    public static String solve(Grid g) {
        byte[] marks = new byte[4 * g.size];
        boolean[] seen = new boolean[g.size];
        int[] back = new int[g.size];
        int depth = 0, cell = g.start;
        seen[cell] = true;
        Walk walk = new Walk();
        while (cell != g.end) {
            int d = 0;
            while (d < 4 && (marks[cell * 4 + d] != 0 || g.next(cell, d) < 0)) d++;
            if (d == 4) {
                if (depth == 0) return null;
                d = back[--depth];
            }
            int dest = g.next(cell, d);
            int reverse = (d + 2) % 4;
            walk.step(d);
            marks[4 * cell + d]++;
            marks[4 * dest + reverse]++;
            if (!seen[dest]) {
                seen[dest] = true;
                back[depth++] = reverse;
            } else if (marks[4 * cell + d] == 1) {
                walk.step(reverse);
                marks[4 * cell + d]++;
                marks[4 * dest + reverse]++;
                continue;
            }
            cell = dest;
        }
        return walk.route();
    }
}
