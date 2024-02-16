package maze;

import static maze.Checks.*;

final class OutageTest {
    public static void main(String[] args) throws Exception {
        Grid g = new Grid("S9E\n...");
        eq(10,Network.afterClosure(g,4));
        eq(4,new Field(g).at(g.start));
        eq(-1,Network.afterClosure(new Grid("S.E"),1));
        rejects(() -> Network.afterClosure(g,0));
    }
}
