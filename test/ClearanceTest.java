package maze;

import static maze.Checks.*;

final class ClearanceTest {
    public static void main(String[] args) throws Exception {
        eq("2F",Planner.clearance(new Grid(".....\n.S.E.\n....."),1));
        eq(true,Planner.clearance(new Grid("..#..\n.S.E.\n....."),1)==null);
        eq(true,Planner.clearance(new Grid("SE"),1)==null);
        eq("F",Planner.clearance(new Grid("SE"),0));
    }
}
