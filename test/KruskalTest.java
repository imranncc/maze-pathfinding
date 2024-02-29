package maze;

import static maze.Checks.*;

final class KruskalTest {
    public static void main(String[] args) throws Exception {
        for (int seed=0;seed<32;seed++) {
            String s = Sites.tree(8,7,seed);
            eq(s,Sites.tree(8,7,seed));
            eq(new Network.Shape(111,110,1,0,true),Network.shape(new Grid(s)));
        }
        eq(8,Choices.analyze(new Grid(Sites.tree(1,5,7))).moves());
    }
}
