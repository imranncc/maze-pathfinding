package maze;

import static maze.Checks.*;

final class TrialTest {
    public static void main(String[] args) throws Exception {
        eq("line\t2\t2\t0\t0\t2\t2\t2\texit\t3\t3\t3\t3\t1\t1",Trial.row("line",new Grid("S.E")));
        String[] row = Trial.row("toll",new Grid("S9E\n...")).split("\t");
        eq("4",row[5]);
        eq("4",row[6]);
        eq("10",row[2]);
        rejects(() -> Trial.row("split",new Grid("S#E")));
        rejects(() -> Trial.row("bad\tname",new Grid("SE")));
    }
}
