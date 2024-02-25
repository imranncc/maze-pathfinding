package maze;

import static maze.Checks.*;

final class RankTest {
    public static void main(String[] args) throws Exception {
        Grid g = new Grid("S.\n.E");
        eq("FRF",Search.ranked(g,0));
        eq("RFLF",Search.ranked(g,1));
        rejects(() -> Search.ranked(g,2));
        Grid wide = new Grid("S"+".".repeat(34)+"\n"+(".".repeat(35)+"\n").repeat(33)+".".repeat(34)+"E");
        eq(68,Replay.verify(wide,Search.ranked(wide,Long.MAX_VALUE-1)).moves());
    }
}
