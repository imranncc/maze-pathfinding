package maze;

import static maze.Checks.*;

final class AislesTest {
    public static void main(String[] args) throws Exception {
        Grid g = new Grid(Sites.warehouse(5,7,9));
        eq(8,Replay.verify(g,Fewest.solve(g)).moves());
        eq(14,Replay.verify(g,Cheapest.solve(g)).cost());
        eq(8,new Field(new Grid(Sites.warehouse(5,7,1))).at(g.start));
        rejects(() -> Sites.warehouse(2,4,1));
    }
}
