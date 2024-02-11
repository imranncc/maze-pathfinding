package maze;

import static maze.Checks.*;

final class PeelTest {
    public static void main(String[] args) throws Exception {
        eq("S.E\n###\n###",Network.peel(new Grid("S.E\n#.#\n#.#")));
        eq("S..E",Network.peel(new Grid("S..E")));
        eq("S.\n.E",Network.peel(new Grid("S.\n.E")));
    }
}
