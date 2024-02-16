package maze;

public final class Network {
    private Network() {}

    public record Shape(int cells, int edges, int components, int cycles, boolean connected) {}
    public static Shape shape(Grid g) {
        int[] label = new int[g.size], queue = new int[g.size];
        int cells = 0, edges = 0, regions = 0;
        for (int i = 0; i < g.size; i++) {
            if (g.at(i) == '#' || label[i] != 0) continue;
            label[i] = ++regions;
            queue[0] = i;
            int tail = 1;
            for (int j = 0; j < tail; j++) {
                int p = queue[j];
                cells++;
                for (int d = 0; d < 4; d++) {
                    int q = g.next(p,d);
                    if (q < 0) continue;
                    if (p < q) edges++;
                    if (label[q] == 0) {
                        label[q] = regions;
                        queue[tail++] = q;
                    }
                }
            }
        }
        return new Shape(cells,edges,regions,edges-cells+regions,label[g.start] == label[g.end]);
    }

    public static String peel(Grid g) {
        int[] degree = new int[g.size];
        var leaves = new java.util.ArrayDeque<Integer>();
        char[] cells = new char[g.size];
        for (int p = 0; p < g.size; p++) {
            cells[p] = g.at(p);
            if (cells[p] == '#') continue;
            for (int d = 0; d < 4; d++) if (g.next(p,d) >= 0) degree[p]++;
            if (p != g.start && p != g.end && degree[p] <= 1) leaves.add(p);
        }
        while (!leaves.isEmpty()) {
            int p = leaves.remove();
            cells[p] = '#';
            for (int d = 0; d < 4; d++) {
                int q = g.next(p,d);
                if (q >= 0 && cells[q] != '#' && q != g.start && q != g.end && --degree[q] == 1)
                    leaves.add(q);
            }
        }
        return Carve.render(cells,g.width);
    }

    public static java.util.Set<Integer> cuts(Grid g) {
        int[] time = new int[g.size], low = new int[g.size], parent = new int[g.size];
        int[] dir = new int[g.size];
        int p = g.start, clock = 1;
        time[p] = low[p] = 1;
        parent[p] = -1;
        while (p >= 0) {
            if (dir[p] == 4) {
                int up = parent[p];
                if (up >= 0) low[up] = Math.min(low[up],low[p]);
                p = up;
                continue;
            }
            int q = g.next(p,dir[p]++);
            if (q < 0 || q == parent[p]) continue;
            if (time[q] == 0) {
                parent[q] = p;
                time[q] = low[q] = ++clock;
                p = q;
            } else low[p] = Math.min(low[p],time[q]);
        }
        if (time[g.end] == 0) throw new IllegalArgumentException("already disconnected");
        var forced = new java.util.TreeSet<Integer>();
        for (int q = g.end; parent[q] != g.start; q = parent[q]) {
            int up = parent[q];
            if (low[q] >= time[up]) forced.add(up);
        }
        return java.util.Collections.unmodifiableSet(forced);
    }

    public static int afterClosure(Grid g, int cell) {
        if (cell < 0 || cell >= g.size || cell == g.start || cell == g.end || g.at(cell) == '#')
            throw new IllegalArgumentException("expected ordinary floor");
        char[] cells = new char[g.size];
        for (int p = 0; p < g.size; p++) cells[p] = p == cell ? '#' : g.at(p);
        return new Field(new Grid(Carve.render(cells,g.width))).at(g.start);
    }
}
