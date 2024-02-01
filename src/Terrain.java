package maze;

public final class Terrain {
    private Terrain() {}

    public static String price(Grid grid, long seed, int ceiling) {
        if (ceiling < 1 || ceiling > 9) throw new IllegalArgumentException("ceiling must be 1 through 9");
        var random = new java.util.Random(seed);
        char[] cells = new char[grid.size];
        for (int p = 0; p < grid.size; p++) {
            char c = grid.at(p);
            cells[p] = c == '.' || Character.isDigit(c) ? (char) ('1' + random.nextInt(ceiling)) : c;
        }
        return Carve.render(cells, grid.width);
    }
}
