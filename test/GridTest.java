package maze;

import static maze.Checks.*;

final class GridTest {
    public static void main(String[] args) throws Exception {
        Grid g = new Grid("S9\r\n#E\r\n");
        eq(9, g.cost(1));
        eq(-1, new Grid("S.\n.E").next(1, 0));
        eq(-1, new Grid("S.\n.E").next(2, 2));
        eq(-1, g.next(0, 1));
        for (String bad : new String[]{"S\nEE", "SSE", "SE\n\n", "S0E", "S", "S E", "S" + ".".repeat(65535) + "E"})
            rejects(() -> new Grid(bad));
    }
}
