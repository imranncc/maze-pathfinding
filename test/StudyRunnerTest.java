package maze;

import static maze.Checks.*;

final class StudyRunnerTest {
    public static void main(String[] args) throws Exception {
        eq(Study.row("snake",new Grid(Bench.run("map","snake"))),Bench.run("row","snake"));
        eq(10L,Bench.run("time","one_gate","3").lines().count());
        eq(31L,Bench.run("study").lines().count());
        rejects(() -> Bench.sample("missing"));
    }
}
