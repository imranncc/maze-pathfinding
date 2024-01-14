package maze;

import java.util.PriorityQueue;
import java.util.Comparator;

public final class Field {
    private record State(int cell, int value) {}
    private final int[] remaining;

    public Field(Grid g) {
        remaining = new int[g.size];
        java.util.Arrays.fill(remaining, -1);
        var queue = new PriorityQueue<>(Comparator.comparingInt(State::value));
        remaining[g.end] = 0;
        queue.add(new State(g.end, 0));
        while (!queue.isEmpty()) {
            State here = queue.remove();
            if (here.value() != remaining[here.cell()]) continue;
            int value = here.value() + g.cost(here.cell());
            for (int d = 0; d < 4; d++) {
                int prev = g.next(here.cell(), d);
                if (prev >= 0 && (remaining[prev] < 0 || remaining[prev] > value)) {
                    remaining[prev] = value;
                    queue.add(new State(prev, value));
                }
            }
        }
    }

    public int at(int index) { return remaining[index]; }
}
