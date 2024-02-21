package maze;

import static maze.Checks.*;

final class CouponTest {
    public static void main(String[] args) throws Exception {
        eq(new Planner.Result("2F",1),Planner.coupon(new Grid("S9E\n...")));
        eq(2L,Planner.coupon(new Grid("S.E")).score());
        eq(8L,Planner.coupon(new Grid("S79E")).score());
    }
}
