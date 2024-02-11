package maze;

import static maze.Checks.*;

final class ClosuresTest {
    public static void main(String[] args) throws Exception {
        eq(java.util.Set.of(1,2),Network.cuts(new Grid("S..E")));
        eq(java.util.Set.of(),Network.cuts(new Grid("S9E\n...")));
        eq(65534,Network.cuts(new Grid("S"+".".repeat(65534)+"E")).size());
        rejects(() -> Network.cuts(new Grid("S#E")));
    }
}
