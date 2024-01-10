package maze;

import static maze.Checks.*;

final class LocationTest {
    public static void main(String[] args) throws Exception {
        String[] maps = {"S.\n. ", "S.\nE", "S\rE", "S\u00a0E", "S.\n.E\n\n"};
        String[] errors = {"invalid cell at 2,2", "row 2 has width 1, expected 2",
                "invalid cell at 1,2", "invalid cell at 1,2", "row 3 has width 0, expected 2"};
        for (int i = 0; i < maps.length; i++) {
            try { new Grid(maps[i]); throw new AssertionError(); }
            catch (IllegalArgumentException e) { eq(errors[i], e.getMessage()); }
        }
        eq(3, new Grid("S.\r\n.E\r\n").end);
    }
}
