package maze;

import static maze.Checks.*;

final class OffersTest {
    public static void main(String[] args) throws Exception {
        Grid g=new Grid("S9E\n.5.\n...");
        eq(4L,Bench.policy(g,"offers",0).lines().count());
        eq("infeasible",Bench.policy(g,"deadline",1));
        eq(true,Bench.policy(g,"steer",3).endsWith("2\t0\t10\t10\t2F"));
        eq(true,Bench.policy(g,"coupon",0).endsWith("10\t1\t2F"));
    }
}
