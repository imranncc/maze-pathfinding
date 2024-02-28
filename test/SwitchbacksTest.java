package maze;

import static maze.Checks.*;

final class SwitchbacksTest {
    public static void main(String[] args) throws Exception {
        for (int runs : new int[]{2,3,128}) {
            Grid g = new Grid(Sites.snake(255,runs));
            Search.Compressed result = Search.junctions(g);
            eq(2,result.settled());
            Replay r = Replay.verify(g,result.route());
            eq(256*runs-2,r.moves());
            eq(2*(runs-1),r.turns());
        }
    }
}
