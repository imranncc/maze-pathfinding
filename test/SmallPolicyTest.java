package maze;

import static maze.Checks.*;

final class SmallPolicyTest {
    public static void main(String[] args) throws Exception {
        for (int mask = 0; mask < 128; mask++) {
            char[] map = "S2345678E".toCharArray();
            for (int p = 1; p < 8; p++) map[p] = (mask & (1<<(p-1))) == 0 ? (char)('1'+(p+mask)%9) : '#';
            int[] opt = new int[12];
            java.util.Arrays.fill(opt,999);
            class Enumerate {
                void visit(int p,int used,int facing,int cost,int turns,int peak,int length) {
                    if (p == 8) {
                        opt[0] = Math.min(opt[0],cost+3*turns);
                        opt[1] = Math.min(opt[1],cost-peak);
                        opt[2] = Math.min(opt[2],peak);
                        for (int i = length; i <= 8; i++) opt[i+3] = Math.min(opt[i+3],cost);
                        return;
                    }
                    int[] delta = {1,3,-1,-3};
                    for (int d = 0; d < 4; d++) {
                        int q = p+delta[d];
                        if (q<0 || q>8 || d%2==0 && p/3!=q/3 || map[q]=='#' || (used & (1<<q))!=0) continue;
                        int toll = q==8 ? 1 : map[q]-'0';
                        int bend = new int[]{0,1,2,1}[(4+d-facing)%4];
                        visit(q,used|(1<<q),d,cost+toll,turns+bend,Math.max(peak,toll),length+1);
                    }
                }
            }
            new Enumerate().visit(0,1,0,0,0,0,0);
            Grid g = new Grid(Carve.render(map,3));
            for (int k = 0; k < 12; k++) {
                Planner.Result result = switch (k) {
                    case 0 -> Planner.steer(g,3);
                    case 1 -> Planner.coupon(g);
                    case 2 -> Planner.peak(g);
                    default -> Planner.deadline(g,k-3);
                };
                eq(opt[k] == 999,result == null);
                if (result == null) continue;
                eq((long)opt[k],result.score());
                Replay r = Replay.verify(g,result.route());
                int highest = r.cells().stream().mapToInt(g::cost).max().orElseThrow();
                long score = switch (k) {
                    case 0 -> r.cost()+3L*r.turns();
                    case 1 -> r.cost()-highest;
                    case 2 -> highest;
                    default -> r.cost();
                };
                eq(score,result.score());
                if (k >= 3) eq(true,r.moves() <= k-3);
            }
        }
    }
}
