package maze;

import static maze.Checks.*;

final class DeadlineTest {
    public static void main(String[] args) throws Exception {
        Grid g = new Grid("S9E\n...");
        eq(true,Planner.deadline(g,1)==null);
        eq(10L,Planner.deadline(g,3).score());
        eq(4,Replay.verify(g,Planner.deadline(g,4).route()).cost());
        rejects(() -> Planner.deadline(new Grid("S"+".".repeat(2000)+"E"),2000));
    }
}
