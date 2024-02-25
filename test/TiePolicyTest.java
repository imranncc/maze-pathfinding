package maze;

import static maze.Checks.*;

final class TiePolicyTest {
    public static void main(String[] args) throws Exception {
        Grid open = new Grid("S..\n...\n..E");
        eq(new Search.Attempt("exit",4,5),Search.guided(open,true,9));
        eq(new Search.Attempt("exit",4,9),Search.guided(open,false,9));
        eq("limit",Search.guided(open,true,4).status());
        eq("unreachable",Search.guided(new Grid("S#E"),true,1).status());
    }
}
