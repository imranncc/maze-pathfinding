package maze;

import static maze.Checks.*;

final class EraseTest {
    public static void main(String[] args) throws Exception {
        Grid g = new Grid("S..\nE##");
        eq("RF",Trail.erase(g,Marks.solve(g)));
        eq("2RF",Trail.erase(new Grid("ES.\n#.."),Compass.relative("ESWNW")));
        eq("RFL2FLF",Trail.erase(new Grid("S9E\n..."),"RFL2FLF"));
    }
}
