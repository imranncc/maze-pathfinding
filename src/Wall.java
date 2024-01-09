package maze;

public final class Wall {
    private Wall() {}

    public static String solve(Grid grid) {
        boolean[] seen = new boolean[grid.size * 4];
        Walk walk = new Walk();
        int cell = grid.start, heading = 0;
        int[] order = {1, 0, 3, 2};
        while (cell != grid.end) {
            int pose = cell * 4 + heading;
            if (seen[pose]) return null;
            seen[pose] = true;
            for (int offset : order) {
                int d = (heading + offset) % 4;
                int next = grid.next(cell, d);
                if (next < 0) continue;
                walk.step(d);
                heading = d;
                cell = next;
                break;
            }
        }
        return walk.route();
    }
}
