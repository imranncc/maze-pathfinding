package maze;

public final class Wall {
    private Wall() {}

    public static String solve(Grid grid) {
        return Cycle.follow(grid).route();
    }
}
