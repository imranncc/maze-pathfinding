package maze;

import static maze.Checks.*;

final class CheckpointTest {
    public static void main(String[] args) throws Exception {
        Grid g = new Grid("S.E\n.##");
        eq(java.util.List.of(0,3,0,1,2),Replay.verify(g,Planner.via(g,3)).cells());
        eq(true,Planner.via(new Grid("SE."),2)==null);
        eq("2F",Planner.via(g,g.end));
        rejects(() -> Planner.via(g,4));
    }
}
