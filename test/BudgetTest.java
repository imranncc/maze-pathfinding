package maze;

import static maze.Checks.*;

final class BudgetTest {
    public static void main(String[] args) throws Exception {
        Grid g = new Grid("S9E");
        eq(new Trail.Balance(0,0,0),Trail.budget(g,"2F",10));
        eq(new Trail.Balance(2,0,1),Trail.budget(g,"2F",9));
        eq(new Trail.Balance(2,0,1),Trail.budget(g,"F2RF2R2F",9));
        rejects(() -> Trail.budget(g,"3F",0));
    }
}
