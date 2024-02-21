package maze;

import static maze.Checks.*;

final class SwitchPointTest {
    public static void main(String[] args) throws Exception {
        Grid g = new Grid("S9E\n...");
        eq(2,Planner.switchPrice(g,9));
        eq(-1,Planner.switchPrice(g,1));
        eq(-1,Planner.switchPrice(new Grid("SE"),Integer.MAX_VALUE));
        rejects(() -> Planner.switchPrice(new Grid("S#E"),4));
    }
}
