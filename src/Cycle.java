package maze;

public record Cycle(String status, String route, int moves, int lead, int period) {
    public static Cycle follow(Grid grid) {
        int[] first = new int[grid.size * 4];
        java.util.Arrays.fill(first, -1);
        Walk walk = new Walk();
        int cell = grid.start, heading = 0, moves = 0;
        int[] order = {1, 0, 3, 2};
        while (cell != grid.end) {
            int pose = cell * 4 + heading;
            if (first[pose] >= 0)
                return new Cycle("cycle", null, moves, first[pose], moves - first[pose]);
            first[pose] = moves;
            int before = moves;
            for (int turn : order) {
                int d = (heading + turn) % 4;
                int next = grid.next(cell,d);
                if (next < 0) continue;
                walk.step(d);
                heading = d;
                cell = next;
                moves++;
                break;
            }
            if (moves == before) return new Cycle("isolated", null, moves, moves, 0);
        }
        return new Cycle("exit", walk.route(), moves, moves, 0);
    }
}
