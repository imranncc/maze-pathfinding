package maze;

import static maze.Checks.*;

final class SmoothTest {
    public static void main(String[] args) throws Exception {
        Grid g = new Grid("S#..\n....\n....\n...E");
        eq(2, Replay.verify(g, Smooth.solve(g)).turns());
        eq(3, Replay.verify(g, Fewest.solve(g)).turns());
        eq(6, Replay.verify(g, Smooth.solve(g)).moves());
        Grid west = new Grid("ES");
        eq(2, Replay.verify(west, Smooth.solve(west)).turns());
    }
}
