package maze;

import static maze.Checks.*;

final class TradeoffsTest {
    public static void main(String[] args) throws Exception {
        Grid g = new Grid("S9E\n.5.\n...");
        var offers = Planner.offers(g);
        eq(java.util.List.of(10L,8L,6L),offers.stream().map(Planner.Result::score).toList());
        eq(java.util.List.of(2,4,6),offers.stream().map(x -> Replay.verify(g,x.route()).moves()).toList());
        eq(1,Planner.offers(new Grid("S.E\n...")).size());
        rejects(() -> Planner.offers(new Grid("S"+".".repeat(128)+"E")));
    }
}
