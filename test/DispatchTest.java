package maze;

import static maze.Checks.*;

final class DispatchTest {
    public static void main(String[] args) throws Exception {
        Grid g=new Grid("S.E\n.##");
        eq(true,Bench.path(g,"via","2,1").endsWith("moves=4 price=4"));
        eq("infeasible",Bench.path(g,"clearance","1"));
        eq("2F moves=2 price=2",Bench.path(g,"rank","0"));
        rejects(() -> Bench.path(g,"via","1,4"));
        rejects(() -> Bench.path(g,"via","0,2"));
    }
}
