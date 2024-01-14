package maze;

import static maze.Checks.*;

final class FrontierTest {
    public static void main(String[] args) throws Exception {
        Grid open = new Grid("S..\n...\n..E");
        eq(5, Frontier.measure(open, true).settled());
        eq(9, Frontier.measure(open, false).settled());
        Grid toll = new Grid("S9E\n...");
        for (boolean guided : new boolean[]{false,true}) {
            eq(4, Replay.verify(toll, Frontier.measure(toll, guided).route()).cost());
            eq(true, Frontier.measure(new Grid("S#E"), guided).route() == null);
        }
    }
}
