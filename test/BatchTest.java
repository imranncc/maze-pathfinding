package maze;

import static maze.Checks.*;

final class BatchTest {
    public static void main(String[] args) throws Exception {
        Grid g=new Grid("SE");
        eq("line\tstatus\tcommand\tprice\n1\tsyntax\t-\t-\n2\tblocked\t2\t0\n3\tsyntax\t-\t-\n4\tvalid\t1\t1",
                Bench.batch(g,"0F\nLF\n\nF\n"));
        rejects(() -> Bench.batch(g,"500000L\n500000R"));
        rejects(() -> Bench.batch(g,"F\n".repeat(257)));
    }
}
