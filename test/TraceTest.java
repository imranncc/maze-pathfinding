package maze;

import static maze.Checks.*;

final class TraceTest {
    public static void main(String[] args) throws Exception {
        Grid g = new Grid("S9\n.E");
        eq(new Trace("blocked", 2, 1, 2, 'E', 9), Trace.inspect(g, "2F"));
        eq("unfinished", Trace.inspect(g, "F").status());
        eq("past exit", Trace.inspect(g, "FRFL").status());
        eq(20, Trace.inspect(g, "F2RF2RFRF").paid());
        eq("valid", Trace.inspect(g, "RFLF").status());
    }
}
