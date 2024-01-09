package maze;

import static maze.Checks.*;

final class MarksTest {
    public static void main(String[] args) throws Exception {
        Grid g = new Grid("S..\nE##");
        eq(5, Replay.verify(g, Marks.solve(g)).moves());
        eq(true, Marks.solve(new Grid("S.#E\n..##")) == null);
    }
}
