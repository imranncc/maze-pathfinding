package maze;

import static maze.Checks.*;

final class MinimaxTest {
    public static void main(String[] args) throws Exception {
        Grid g = new Grid("S3E\n222");
        eq(2L,Planner.peak(g).score());
        eq(7,Replay.verify(g,Planner.peak(g).route()).cost());
        eq(4,Replay.verify(g,Cheapest.solve(g)).cost());
        eq(true,Planner.peak(new Grid("S#E"))==null);
    }
}
