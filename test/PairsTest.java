package maze;

import static maze.Checks.*;

final class PairsTest {
    public static void main(String[] args) throws Exception {
        int checked = 0;
        for (int start = 0; start < 9; start++) for (int end = 0; end < 9; end++) {
            if (start == end) continue;
            for (int mask = 0; mask < 128; mask++) {
                try { new OracleTest().pair(start, end, mask); }
                catch (RuntimeException | AssertionError e) {
                    throw new AssertionError(start + " to " + end + " mask " + mask, e);
                }
                checked++;
            }
        }
        eq(9216, checked);
    }
}
