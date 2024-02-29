package maze;

import static maze.Checks.*;

final class BarrierTest {
    public static void main(String[] args) throws Exception {
        Grid g = new Grid(Sites.warehouse(3,5,1));
        int[] closed = {11,1,21};
        int[] expected = {4,8,8,-1};
        for (int i=0;i<=3;i++)
            eq(expected[i],new Field(Sites.close(g,java.util.Arrays.copyOf(closed,i))).at(g.start));
        eq(4,new Field(g).at(g.start));
        rejects(() -> Sites.close(g,1,1));
    }
}
