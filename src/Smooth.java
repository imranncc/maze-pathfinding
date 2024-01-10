package maze;

import java.util.ArrayDeque;

public final class Smooth {
    private Smooth() {}

    // Work one distance layer at a time so all equal-length arrivals can compete.
    public static String solve(Grid g) {
        int[] distance = new int[g.size], turns = new int[4 * g.size], parent = new int[4 * g.size];
        java.util.Arrays.fill(distance, -1);
        java.util.Arrays.fill(turns, Integer.MAX_VALUE);
        int start = g.start * 4;
        distance[g.start] = turns[start] = 0;
        var queue = new ArrayDeque<Integer>();
        queue.add(start);
        int best = -1;
        while (!queue.isEmpty()) {
            int pose = queue.remove(), cell = pose / 4;
            if (cell == g.end) {
                if (best < 0 || turns[pose] < turns[best]) best = pose;
                continue;
            }
            for (int d = 0; d < 4; d++) {
                int next = g.next(cell, d);
                if (next < 0) continue;
                if (distance[next] < 0) distance[next] = distance[cell] + 1;
                if (distance[next] != distance[cell] + 1) continue;
                int target = next * 4 + d;
                int diff = Math.abs(d - pose % 4);
                int cost = turns[pose] + Math.min(diff, 4 - diff);
                if (cost >= turns[target]) continue;
                if (turns[target] == Integer.MAX_VALUE) queue.add(target);
                turns[target] = cost;
                parent[target] = pose;
            }
        }
        if (best < 0) return null;
        var directions = new ArrayDeque<Integer>();
        for (; best != start; best = parent[best]) directions.push(best % 4);
        Walk walk = new Walk();
        for (int d : directions) walk.step(d);
        return walk.route();
    }
}
