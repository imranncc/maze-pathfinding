package maze;

import java.util.Comparator;
import java.util.PriorityQueue;

public record Frontier(String route, int settled, int pushes, int peak) {
    private record Node(int cell, int paid, int score) {}

    private static int estimate(Grid g, int p) {
        return Math.abs(g.end % g.width - p % g.width) + Math.abs(g.end / g.width - p / g.width);
    }

    public static Frontier measure(Grid g, boolean guided) {
        int[] price = new int[g.size], incoming = new int[g.size];
        java.util.Arrays.fill(price, Integer.MAX_VALUE);
        var heap = new PriorityQueue<>(Comparator.comparingInt(Node::score)
                .thenComparingInt(n -> -n.paid()).thenComparingInt(Node::cell));
        heap.add(new Node(g.start, 0, guided ? estimate(g, g.start) : 0));
        price[g.start] = 0;
        int settled = 0, pushes = 1, peak = 1;
        while (!heap.isEmpty()) {
            Node node = heap.remove();
            if (price[node.cell()] != node.paid()) continue;
            settled++;
            if (node.cell() == g.end) return new Frontier(Fewest.restore(g, incoming), settled, pushes, peak);
            for (int d = 0; d < 4; d++) {
                int next = g.next(node.cell(), d);
                if (next < 0) continue;
                int cost = node.paid() + g.cost(next);
                if (cost >= price[next]) continue;
                incoming[next] = d;
                price[next] = cost;
                heap.add(new Node(next, cost, cost + (guided ? estimate(g, next) : 0)));
                pushes++;
                peak = Math.max(peak, heap.size());
            }
        }
        return new Frontier(null, settled, pushes, peak);
    }
}
