package maze;

public final class Compare {
    private Compare() {}

    public static String table(Grid grid) {
        StringBuilder out = new StringBuilder("method\tmoves\tturns\tcost\troute\n");
        row(out, grid, "wall", Wall.solve(grid));
        row(out, grid, "marks", Marks.solve(grid));
        row(out, grid, "steps", Fewest.solve(grid));
        row(out, grid, "cost", Cheapest.solve(grid));
        row(out, grid, "smooth", Smooth.solve(grid));
        return out.toString();
    }

    private static void row(StringBuilder out, Grid grid, String name, String route) {
        out.append(name).append('\t');
        if (route == null) {
            out.append("-\t-\t-\t").append(name.equals("wall") ? "stopped" : "unreachable");
        } else {
            Replay r = Replay.verify(grid, route);
            out.append(r.moves()).append('\t').append(r.turns()).append('\t')
                    .append(r.cost()).append('\t').append(route);
        }
        out.append('\n');
    }
}
