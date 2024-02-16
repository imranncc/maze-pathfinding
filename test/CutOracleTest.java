package maze;

import static maze.Checks.*;

final class CutOracleTest {
    public static void main(String[] args) throws Exception {
        for (int i = 0; i < 176; i++) {
            StringBuilder map = new StringBuilder("S");
            for (int j = 0; j < 7; j++) {
                if (j == 2 || j == 5) map.append('\n');
                map.append((i & (1<<j)) == 0 ? '.' : '#');
            }
            Grid g = new Grid(i < 128 ? map.append('E').toString() : Braid.make(5,4,i,30));
            if (Fewest.solve(g) == null) continue;
            var cuts = Network.cuts(g);
            for (int p = 0; p < g.size; p++) if (p != g.start && p != g.end && g.at(p) != '#')
                eq(cuts.contains(p),Network.afterClosure(g,p) == -1);
            Grid reduced = new Grid(Network.peel(g));
            eq(new Field(g).at(g.start),Replay.verify(g,Cheapest.solve(reduced)).cost());
        }
    }
}
