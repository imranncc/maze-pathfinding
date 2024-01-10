package maze;

import static maze.Checks.*;

final class CompareTest {
    public static void main(String[] args) throws Exception {
        String report = Compare.table(new Grid("S..\n.E.\n..."));
        eq(true, report.contains("stopped"));
        eq(true, report.contains("steps\t2\t1\t2\tFRF"));
        eq(true, Compare.table(new Grid("S#E")).contains("unreachable"));
    }
}
