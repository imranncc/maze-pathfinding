package maze;

public final class Grid {
    public static final int LIMIT = 65536;
    public final int width, size, start, end;
    private final String cells;

    public Grid(String text) {
        if (text.length() > LIMIT * 3) throw new IllegalArgumentException("map too large");
        String[] rows = text.replace("\r\n", "\n").replaceFirst("\\n\\z", "").split("\n", -1);
        width = rows[0].length();
        if (width == 0 || (long) width * rows.length > LIMIT)
            throw new IllegalArgumentException("expected 1 to 65536 cells");
        for (int i = 0; i < rows.length; i++) {
            String row = rows[i];
            if (row.length() != width)
                throw new IllegalArgumentException("row " + (i + 1) + " has width " + row.length()
                        + ", expected " + width);
            for (int j = 0; j < width; j++)
                if (".#SE123456789".indexOf(row.charAt(j)) < 0)
                    throw new IllegalArgumentException("invalid cell at " + (i + 1) + "," + (j + 1));
        }
        cells = String.join("", rows);
        size = cells.length();
        start = unique('S');
        end = unique('E');
    }

    private int unique(char mark) {
        int first = cells.indexOf(mark);
        if (first < 0 || first != cells.lastIndexOf(mark))
            throw new IllegalArgumentException("expected one " + mark);
        return first;
    }

    public char at(int cell) { return cells.charAt(cell); }

    public int cost(int cell) {
        char c = at(cell);
        if (c == '#') throw new IllegalArgumentException("wall");
        return c >= '1' && c <= '9' ? c - '0' : 1;
    }

    // Clockwise from east. A blocked edge always returns -1.
    public int next(int cell, int heading) {
        int dest = switch (heading) {
            case 0 -> cell % width == width - 1 ? -1 : cell + 1;
            case 1 -> cell + width;
            case 2 -> cell % width == 0 ? -1 : cell - 1;
            case 3 -> cell - width;
            default -> throw new IllegalArgumentException("invalid heading");
        };
        return dest < 0 || dest >= size || at(dest) == '#' ? -1 : dest;
    }
}
