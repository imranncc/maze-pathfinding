package maze;

import static maze.Checks.*;

final class CourtyardsTest {
    public static void main(String[] args) throws Exception {
        eq(1,Search.connect(new Grid(Sites.courts(5,0))).openings());
        eq(true,Network.cuts(new Grid(Sites.courts(5,1))).contains(16));
        eq(0,Network.cuts(new Grid(Sites.courts(5,2))).size());
        rejects(() -> Sites.courts(128,0));
    }
}
