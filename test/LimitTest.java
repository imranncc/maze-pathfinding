package maze;

import static maze.Checks.*;

final class LimitTest {
    public static void main(String[] args) {
        String line = "S" + "9".repeat(65534) + "E";
        Grid grid = new Grid(line);
        String report = Compare.table(grid);
        eq(6, report.lines().toList().size());
        for (String row : report.lines().skip(1).toList())
            eq(true, row.endsWith("\t65535\t0\t589807\t65535F"));
        rejects(() -> new Grid(line + "."));
    }
}
