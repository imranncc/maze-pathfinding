package maze;

public final class Overlay {
    private Overlay() {}

    public static String draw(Grid g, String route) {
        var cells = Replay.verify(g, route).cells();
        char[] marks = new char[g.size];
        for (int i = 1; i + 1 < cells.size(); i++) {
            int p = cells.get(i), before = cells.get(i - 1), after = cells.get(i + 1);
            if (marks[p] != 0) marks[p] = '*';
            else if (before == after) marks[p] = 'U';
            else if (before / g.width == after / g.width) marks[p] = '-';
            else if (before % g.width == after % g.width) marks[p] = '|';
            else marks[p] = '+';
        }
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < g.size; i++) {
            if (i > 0 && i % g.width == 0) out.append('\n');
            out.append(marks[i] == 0 || i == g.start ? g.at(i) : marks[i]);
        }
        return out.toString();
    }
}
