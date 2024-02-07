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

    public static String drawing(Grid g) {
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < g.size; i++) {
            int x = i % g.width;
            if (i > 0 && x == 0) out.append('\n');
            char c = g.at(i);
            if (c == '#') out.append('#');
            else if (c == (x == 0 ? 'S' : x == g.width-1 ? 'E' : '.')) out.append(' ');
            else throw new IllegalArgumentException("cannot encode cell " + i);
        }
        String text = out.toString();
        parse(text);
        return text;
    }

    public static Replay west(Grid g, String route) {
        char[] rotated = new char[g.size];
        for (int i = 0; i < g.size; i++)
            rotated[g.size-1-i] = i == g.start ? 'E' : i == g.end ? 'S' : g.at(i);
        Replay r = Replay.verify(new Grid(Carve.render(rotated,g.width)),route);
        return new Replay(r.cells().stream().map(i -> g.size-1-i).toList(),r.cost(),r.turns());
    }

    public static String classify(Grid g, String route) {
        Commands.expand(route);
        boolean east = false, west = false;
        try { Replay.verify(g,route); east = true; }
        catch (IllegalArgumentException blocked) { /* try the other side */ }
        try { west(g,route); west = true; }
        catch (IllegalArgumentException blocked) { /* no westward walk */ }
        return east ? (west ? "both" : "east") : (west ? "west" : "neither");
    }

    public static String back(Grid g, String route) {
        Replay.verify(g,route);
        String reverse = new StringBuilder(Compass.cardinal(route)).reverse().toString();
        String result = Compass.relative(reverse);
        west(g,result);
        return result;
    }
}
