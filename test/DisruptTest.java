package maze;

import static maze.Checks.*;

final class DisruptTest {
    public static void main(String[] args) throws Exception {
        eq("openings=2\nS..E",Bench.impact(new Grid("S##E")));
        eq("cuts=1\n1,2\tblocked",Bench.impact(new Grid("S.E")));
        eq("cuts=0",Bench.impact(new Grid("S.\n.E")));
        eq(true,Bench.impact(new Grid("S9E\n...")).contains("2,2\t+6"));
    }
}
