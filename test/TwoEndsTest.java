package maze;

import static maze.Checks.*;

final class TwoEndsTest {
    public static void main(String[] args) throws Exception {
        eq("3F",Search.meet(new Grid("S..E")));
        eq("2RF",Search.meet(new Grid("ES")));
        eq("FRF",Search.meet(new Grid("S.\n#E")));
        eq(true,Search.meet(new Grid("S#E"))==null);
    }
}
