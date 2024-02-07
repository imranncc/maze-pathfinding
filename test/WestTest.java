package maze;

import static maze.Checks.*;

final class WestTest {
    public static void main(String[] args) throws Exception {
        Grid g = new Grid("S3#\n#.E");
        Replay r = Gates.west(g,"FRFLF");
        eq(java.util.List.of(5,4,1,0),r.cells());
        eq(5,r.cost());
        rejects(() -> Gates.west(g,"FLFRF"));
    }
}
