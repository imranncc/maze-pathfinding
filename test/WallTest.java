package maze;

import static maze.Checks.*;

final class WallTest {
    public static void main(String[] args) throws Exception {
        eq(true, Wall.solve(new Grid("S..\n.E.\n...")) == null);
        eq(true, Wall.solve(new Grid("S#E")) == null);
        eq("2RF", Wall.solve(new Grid("ES")));
    }
}
