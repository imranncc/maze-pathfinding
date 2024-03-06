package maze;

import static maze.Checks.*;

final class WalkthroughTest {
    public static void main(String[] args) throws Exception {
        var files=java.nio.file.Path.of("examples");
        eq(java.nio.file.Files.readString(files.resolve("study.tsv")),Study.run());
        eq("Delta[wins=25, ties=5, losses=0, best=square, worst=-]",Bench.run("ties"));
        String trap=java.nio.file.Files.readString(files.resolve("trap.map"));
        eq(1,Study.effect(java.util.Map.of("held",trap)).losses());
        eq(Bench.run("import","examples/gates.txt"),java.nio.file.Files.readString(files.resolve("gates.map")).stripTrailing());
        eq(6L,Bench.run("batch","examples/toll.map","examples/walks.txt").lines().count());
    }
}
