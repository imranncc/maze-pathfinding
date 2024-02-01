package maze;

import static maze.Checks.*;

final class LabTest {
    public static void main(String[] args) throws Exception {
        eq("#####\n#S1E#\n#####\n", Lab.run("generate","2","1","7","0","1"));
        eq("RFL2FLF\n", Lab.run("relative","SEEN"));
        eq("Regret[optimum=4, excess=6, firstLoss=1]\n", Lab.run("explain","examples/toll.map","2F"));
        eq(25L, Lab.run("corpus").lines().count());
        eq(Lab.run("corpus"),Lab.run("corpus"));
        try { Lab.run("generate","1"); throw new AssertionError(); }
        catch (IllegalArgumentException expected) { eq(true,expected.getMessage().contains("usage")); }
    }
}
