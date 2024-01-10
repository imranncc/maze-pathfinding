package maze;

import java.util.Comparator;
import java.util.PriorityQueue;

public final class Cheapest {
    private Cheapest() {}
    private record Entry(int cell, int cost) {}

    public static String solve(Grid g) {
        int[] distance = new int[g.size], inbound = new int[g.size];
        java.util.Arrays.fill(distance, Integer.MAX_VALUE);
        distance[g.start] = 0;
        var pending = new PriorityQueue<>(Comparator.comparingInt(Entry::cost)
                .thenComparingInt(Entry::cell));
        pending.add(new Entry(g.start, 0));
        while (!pending.isEmpty()) {
            Entry current = pending.remove();
            int cell = current.cell();
            if (current.cost() != distance[cell]) continue;
            if (cell == g.end) return Fewest.restore(g, inbound);
            for (int d = 0; d < 4; d++) {
                int next = g.next(cell, d);
                if (next < 0) continue;
                int cost = current.cost() + g.cost(next);
                if (cost >= distance[next]) continue;
                distance[next] = cost;
                inbound[next] = d;
                pending.add(new Entry(next, cost));
            }
        }
        return null;
    }
}
