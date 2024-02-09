package maze;

import static maze.Checks.*;

final class DifferenceTest {
    public static void main(String[] args) throws Exception {
        eq(0,Runs.difference("5F2L","2F3F L L"));
        eq(700001,Runs.difference("700000FR","700000FL"));
        eq(3,Runs.difference("2F","3F"));
    }
}
