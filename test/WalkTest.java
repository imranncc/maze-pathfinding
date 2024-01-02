package maze;

import static maze.Checks.*;

final class WalkTest {
    public static void main(String[] args) throws Exception {
        for (int a = 0; a < 4; a++) for (int b = 0; b < 4; b++) {
            Walk walk = new Walk();
            walk.step(a);
            walk.step(b);
            String tail = Commands.expand(walk.route()).split("F", -1)[1];
            eq(new String[]{"", "R", "RR", "L"}[(4 + b - a) % 4], tail);
        }
        eq(2, Replay.verify(new Grid("ES"), "2RF").turns());
    }
}
