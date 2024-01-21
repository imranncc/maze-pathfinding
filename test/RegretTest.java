package maze;

import static maze.Checks.*;

final class RegretTest {
    public static void main(String[] args) throws Exception {
        Grid g = new Grid("S9E\n...");
        eq(new Regret(4,6,1), Regret.explain(g, "2F"));
        eq(new Regret(4,0,0), Regret.explain(g, Cheapest.solve(g)));
        eq(new Regret(2,2,2), Regret.explain(new Grid("S.E"), "F2RF2R2F"));
        rejects(() -> Regret.explain(g, "F"));
    }
}
