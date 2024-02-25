package maze;

import static maze.Checks.*;

final class BucketsTest {
    public static void main(String[] args) throws Exception {
        eq("6F",Search.buckets(new Grid("S99999E")));
        Grid g = new Grid("S9E\n...");
        eq(4,Replay.verify(g,Search.buckets(g)).cost());
        eq(true,Search.buckets(new Grid("S#E"))==null);
    }
}
