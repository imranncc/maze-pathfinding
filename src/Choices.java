package maze;

public record Choices(int moves, long paths, String map) {
    private record Layer(int[] distance, long[] ways) {}

    private static Layer flood(Grid g, int start) {
        int[] queue = new int[g.size], distance = new int[g.size];
        long[] ways = new long[g.size];
        java.util.Arrays.fill(distance, -1);
        distance[start] = 0;
        ways[start] = 1;
        queue[0] = start;
        int tail = 1;
        for (int i = 0; i < tail; i++) {
            int p = queue[i];
            for (int d = 0; d < 4; d++) {
                int q = g.next(p, d);
                if (q < 0) continue;
                if (distance[q] < 0) {
                    distance[q] = distance[p] + 1;
                    queue[tail++] = q;
                }
                if (distance[q] == distance[p] + 1)
                    ways[q] += Math.min(ways[p], Long.MAX_VALUE - ways[q]);
            }
        }
        return new Layer(distance, ways);
    }

    public static Choices analyze(Grid g) {
        Layer from = flood(g, g.start);
        int[] to = flood(g, g.end).distance();
        int length = from.distance()[g.end];
        int[] widths = new int[g.size];
        boolean[] eligible = new boolean[g.size];
        for (int p = 0; p < g.size; p++) {
            int a = from.distance()[p];
            if (a >= 0 && to[p] >= 0 && a + to[p] == length) {
                eligible[p] = true;
                widths[a]++;
            }
        }
        StringBuilder map = new StringBuilder();
        for (int p = 0; p < g.size; p++) {
            if (p > 0 && p % g.width == 0) map.append('\n');
            if (p == g.start || p == g.end || !eligible[p]) map.append(g.at(p));
            else map.append(widths[from.distance()[p]] == 1 ? '!' : '?');
        }
        return new Choices(length, from.ways()[g.end], map.toString());
    }
}
