package maze;

import static maze.Checks.*;

final class ResumeTest {
    public static void main(String[] args) throws Exception {
        Grid g = new Grid("S9E\n...");
        eq("RFL2FLF",Trail.finish(g,"R"));
        eq("2F",Trail.finish(g,"F"));
        eq(true,Trail.finish(new Grid("S#E"),"") == null);
        rejects(() -> Trail.finish(g,"LF"));
    }
}
