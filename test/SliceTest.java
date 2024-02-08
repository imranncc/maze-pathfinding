package maze;

import static maze.Checks.*;

final class SliceTest {
    public static void main(String[] args) throws Exception {
        eq("2F2R3L",Runs.slice("15F 2R 9L",14,20));
        eq("F",Runs.slice("786432F",786432,786432));
        rejects(() -> Runs.slice("F",0,1));
        rejects(() -> Runs.slice("F",1,2));
    }
}
