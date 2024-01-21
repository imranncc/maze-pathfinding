package maze;

import java.util.Random;

public final class Carve {
    private Carve() {}

    public static String tree(int columns, int rows, long seed) {
        if (columns < 1 || rows < 1 || columns > Grid.LIMIT || rows > Grid.LIMIT
                || (2L * columns + 1) * (2L * rows + 1) > Grid.LIMIT || columns * rows < 2)
            throw new IllegalArgumentException("expected at least two rooms within 65536 cells");
        int w = 2 * columns + 1, h = 2 * rows + 1;
        char[] cells = new char[w * h];
        java.util.Arrays.fill(cells, '#');
        int[] stack = new int[columns * rows], options = new int[4];
        int[] offset = {1,w,-1,-w};
        int depth = 1;
        stack[0] = w + 1;
        cells[w + 1] = 'S';
        Random random = new Random(seed);
        while (depth > 0) {
            int p = stack[depth - 1], count = 0;
            for (int step : offset) {
                int q = p + step * 2;
                if (q >= w && q < cells.length - w && Math.abs(q % w - p % w) <= 2
                        && q % w > 0 && q % w < w - 1 && cells[q] == '#')
                    options[count++] = step;
            }
            if (count == 0) { depth--; continue; }
            int step = options[random.nextInt(count)];
            cells[p + step] = cells[p + 2 * step] = '.';
            stack[depth++] = p + 2 * step;
        }
        cells[cells.length - w - 2] = 'E';
        return render(cells, w);
    }

    static String render(char[] cells, int width) {
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < cells.length; i += width) {
            if (i != 0) out.append('\n');
            out.append(cells, i, width);
        }
        return out.toString();
    }
}
