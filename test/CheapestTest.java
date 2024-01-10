package maze;

import static maze.Checks.*;

final class CheapestTest {
    public static void main(String[] args) throws Exception {
        Grid g = new Grid("S9E\n...");
        eq(4, Replay.verify(g, Cheapest.solve(g)).cost());
        eq(10, Replay.verify(g, Fewest.solve(g)).cost());
        eq("2F", Cheapest.solve(new Grid("S2E\n...")));
    }
}
