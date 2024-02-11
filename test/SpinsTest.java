package maze;

import static maze.Checks.*;

final class SpinsTest {
    public static void main(String[] args) throws Exception {
        eq(4,Trail.extraTurns(new Grid("SE"),"4LF"));
        eq(2,Trail.extraTurns(new Grid("E\nS"),"3RF"));
        eq(0,Trail.extraTurns(new Grid("ES"),"2LF"));
    }
}
