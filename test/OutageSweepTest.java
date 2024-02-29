package maze;

import static maze.Checks.*;

final class OutageSweepTest {
    public static void main(String[] args) throws Exception {
        Grid g = new Grid(Sites.warehouse(4,5,1));
        var risks = Sites.risks(g);
        for (int i=0;i<g.size;i++) if (g.at(i)=='1' || g.at(i)=='.') {
            int p=i;
            eq(Network.afterClosure(g,p)!=6,risks.stream().anyMatch(x -> x.cell()==p));
        }
        eq(new Sites.Impact(1,true,0),Sites.risks(new Grid("S..E")).getFirst());
        rejects(() -> Sites.risks(new Grid(Sites.snake(100,20))));
    }
}
