package maze;

import static maze.Checks.*;

final class SteeringTest {
    public static void main(String[] args) throws Exception {
        Grid g = new Grid("S9E\n...");
        eq(4L,Planner.steer(g,0).score());
        eq("2F",Planner.steer(g,3).route());
        eq(4294967295L,Planner.steer(new Grid("ES"),Integer.MAX_VALUE).score());
        rejects(() -> Planner.steer(g,-1));
    }
}
