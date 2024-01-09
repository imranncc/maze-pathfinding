package maze;

import static maze.Checks.*;

final class FewestTest {
    public static void main(String[] args) throws Exception {
        eq("2F", Fewest.solve(new Grid("S9E\n...")));
        eq("FRF", Fewest.solve(new Grid("S.\n.E")));
        eq(true, Fewest.solve(new Grid("S#E")) == null);
    }
}
