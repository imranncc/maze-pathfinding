package maze;

public final class Gates {
    private Gates() {}

    public static String parse(String text) {
        if (text.length() > 3 * Grid.LIMIT) throw new IllegalArgumentException("oversized drawing");
        String[] rows = text.replace("\r\n","\n").replaceFirst("\\n\\z","").split("\n",-1);
        int w = rows[0].length();
        if (w < 3 || rows.length < 3 || (long) w * rows.length > Grid.LIMIT)
            throw new IllegalArgumentException("invalid drawing size");
        StringBuilder out = new StringBuilder();
        for (int y = 0; y < rows.length; y++) {
            if (rows[y].length() != w) throw new IllegalArgumentException("width at row " + (y+1));
            if (y > 0) out.append('\n');
            for (int x = 0; x < w; x++) {
                char c = rows[y].charAt(x);
                if (c == '#') out.append(c);
                else if (c != ' ' || y == 0 || y == rows.length-1)
                    throw new IllegalArgumentException("invalid drawing at " + (y+1) + "," + (x+1));
                else out.append(x == 0 ? 'S' : x == w-1 ? 'E' : '.');
            }
        }
        String result = out.toString();
        new Grid(result);
        return result;
    }
}
