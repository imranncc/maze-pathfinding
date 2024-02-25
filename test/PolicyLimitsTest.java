package maze;

import static maze.Checks.*;

final class PolicyLimitsTest {
    public static void main(String[] args) throws Exception {
        Grid line = new Grid("S"+".".repeat(1998)+"E");
        eq(true,Planner.deadline(line,999)==null);
        rejects(() -> Planner.deadline(line,1000));
        eq(2L,Planner.deadline(new Grid("S.E"),Integer.MAX_VALUE).score());
        rejects(() -> Planner.deadline(line,-1));
        eq(true,Planner.via(new Grid("S#E"),0)==null);
        eq(true,Planner.coupon(new Grid("S#E"))==null);
    }
}
