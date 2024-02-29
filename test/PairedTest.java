package maze;

import static maze.Checks.*;

final class PairedTest {
    public static void main(String[] args) throws Exception {
        eq("line\t5\t4\t0\t3\t4\t4\t4\t5\t5\t5\t2\t2",Study.row("line",new Grid("S...E")));
        eq("4",Study.row("toll",new Grid("S9E\n...")).split("\t")[6]);
        rejects(() -> Study.row("bad",new Grid("S#E")));
    }
}
