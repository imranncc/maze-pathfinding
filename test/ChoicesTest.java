package maze;

import static maze.Checks.*;

final class ChoicesTest {
    public static void main(String[] args) throws Exception {
        Choices choice = Choices.analyze(new Grid("S.#\n..E"));
        eq(2L, choice.paths());
        eq("S?#\n?!E", choice.map());
        eq(0L, Choices.analyze(new Grid("S#E")).paths());
        String open = "S" + ".".repeat(34) + "\n" + (".".repeat(35) + "\n").repeat(33) + ".".repeat(34) + "E";
        eq(Long.MAX_VALUE, Choices.analyze(new Grid(open)).paths());
    }
}
