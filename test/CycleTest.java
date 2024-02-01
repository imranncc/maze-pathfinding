package maze;

import static maze.Checks.*;

final class CycleTest {
    public static void main(String[] args) throws Exception {
        Grid loop = new Grid("S..\n.E.\n...");
        eq(new Cycle("cycle",null,9,1,8), Cycle.follow(loop));
        eq(new Cycle("isolated",null,0,0,0), Cycle.follow(new Grid("S#E")));
        eq(new Cycle("exit","2RF",1,1,0), Cycle.follow(new Grid("ES")));
        eq(true, Fewest.solve(loop) != null);
    }
}
