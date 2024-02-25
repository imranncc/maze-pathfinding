package maze;

import static maze.Checks.*;

final class BreachTest {
    public static void main(String[] args) throws Exception {
        eq(new Search.Repair(2,"S...E"),Search.connect(new Grid("S#.#E")));
        eq(new Search.Repair(0,"S#E\n.9."),Search.connect(new Grid("S#E\n.9.")));
        eq(1,Search.connect(new Grid("S\n#\nE")).openings());
    }
}
