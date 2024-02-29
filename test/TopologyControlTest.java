package maze;

import static maze.Checks.*;

final class TopologyControlTest {
    public static void main(String[] args) throws Exception {
        int differences=0;
        for (int seed=0;seed<16;seed++) {
            Grid a=new Grid(Carve.tree(12,9,seed)), b=new Grid(Sites.tree(12,9,seed));
            eq(Network.shape(a),Network.shape(b));
            for (Grid g : new Grid[]{a,b}) {
                Choices c=Choices.analyze(g);
                eq(1L,c.paths());
                eq(c.moves()-1,Network.cuts(g).size());
                eq(c.moves(),Replay.verify(g,Search.junctions(g).route()).cost());
                eq(c.moves(),Replay.verify(g,Search.buckets(g)).cost());
                eq(true,Trail.count(g,Marks.solve(g)).peak()<=2);
            }
            if (Replay.verify(a,Marks.solve(a)).moves()!=Replay.verify(b,Marks.solve(b)).moves()) differences++;
        }
        eq(true,differences>0);
    }
}
