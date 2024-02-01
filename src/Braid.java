package maze;

import java.util.Random;

public final class Braid {
    private Braid() {}

    public static String make(int columns, int rows, long seed, int percent) {
        if (percent < 0 || percent > 100) throw new IllegalArgumentException("percentage out of range");
        Grid g = new Grid(Carve.tree(columns, rows, seed));
        char[] out = new char[g.size];
        Random dice = new Random(seed ^ 0x73fadeL);
        for (int i = 0; i < g.size; i++) {
            int x = i % g.width, y = i / g.width;
            out[i] = g.at(i);
            if (x > 0 && y > 0 && x < 2 * columns && y < 2 * rows && (x + y) % 2 == 1
                    && out[i] == '#' && dice.nextInt(100) < percent) out[i] = '.';
        }
        return Carve.render(out, g.width);
    }
}
