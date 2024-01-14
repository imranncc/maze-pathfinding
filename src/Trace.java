package maze;

public record Trace(String status, int command, int row, int column, char heading, int paid) {
    public static Trace inspect(Grid grid, String route) {
        String raw = Commands.expand(route);
        int x = grid.start % grid.width, y = grid.start / grid.width, d = 0, paid = 0;
        int[] dx = {1,0,-1,0}, dy = {0,1,0,-1};
        for (int i = 0; i <= raw.length(); i++) {
            boolean done = y * grid.width + x == grid.end;
            if (i == raw.length() || done)
                return new Trace(!done ? "unfinished" : i == raw.length() ? "valid" : "past exit",
                        Math.min(i + 1, raw.length()), y + 1, x + 1, "ESWN".charAt(d), paid);
            char op = raw.charAt(i);
            if (op != 'F') {
                d = Math.floorMod(d + (op == 'L' ? -1 : 1), 4);
                continue;
            }
            int nx = x + dx[d], ny = y + dy[d];
            if (nx < 0 || nx >= grid.width || ny < 0 || ny >= grid.size / grid.width
                    || grid.at(ny * grid.width + nx) == '#')
                return new Trace("blocked", i + 1, y + 1, x + 1, "ESWN".charAt(d), paid);
            x = nx;
            y = ny;
            paid += grid.cost(y * grid.width + x);
        }
        throw new AssertionError();
    }
}
