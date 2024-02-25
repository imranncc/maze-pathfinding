package maze;

import static maze.Checks.*;

final class CheapCountTest {
    public static void main(String[] args) throws Exception {
        eq(1L,Search.cheapestCount(new Grid("S9\n.E")));
        eq(2L,Search.cheapestCount(new Grid("S3E\n...")));
        eq(0L,Search.cheapestCount(new Grid("S#E")));
        eq(6L,Search.cheapestCount(new Grid("S..\n...\n..E")));
    }
}
