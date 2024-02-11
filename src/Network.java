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
}
