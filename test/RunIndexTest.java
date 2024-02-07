package maze;

import static maze.Checks.*;

final class RunIndexTest {
    public static void main(String[] args) throws Exception {
        eq(new Runs.Span(4,2,12,'F'),Runs.parse("L  12F").get(1));
        for (String bad : new String[]{"0F","02L","2 3F","3","786432RL","9999999999F"," "})
            rejects(() -> Runs.parse(bad));
    }
}
