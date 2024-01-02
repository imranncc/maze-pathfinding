package maze;

import static maze.Checks.*;

final class ReplayTest {
    public static void main(String[] args) throws Exception {
        Grid g = new Grid("S9\n.E");
        eq(10, Replay.verify(g, "FRF").cost());
        eq(2, Replay.verify(g, "RFLF").cost());
        for (String bad : new String[]{"LF", "F", "FRFR", "2F"})
            rejects(() -> Replay.verify(g, bad));
    }
}
