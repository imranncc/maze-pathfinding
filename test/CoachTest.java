package maze;

import static maze.Checks.*;

final class CoachTest {
    public static void main(String[] args) throws Exception {
        Grid g=new Grid("S9E\n...");
        eq("spins=4 repeated=0 excess=6 simple=2F",Bench.coach(g,"4R2F"));
        eq("completion=RFL2FLF",Bench.coach(g,"R"));
        eq(true,Bench.coach(g,"LF").contains("blocked"));
    }
}
