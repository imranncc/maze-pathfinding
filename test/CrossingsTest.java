package maze;

import static maze.Checks.*;

final class CrossingsTest {
    public static void main(String[] args) throws Exception {
        Grid g = new Grid("S..\nE##");
        eq(new Trail.Crossings(4,3,2,2),Trail.count(g,Marks.solve(g)));
        eq(new Trail.Crossings(5,5,0,1),Trail.count(new Grid("ES.\n#.."),Compass.relative("ESWNW")));
    }
}
