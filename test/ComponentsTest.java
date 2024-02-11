package maze;

import static maze.Checks.*;

final class ComponentsTest {
    public static void main(String[] args) throws Exception {
        eq(new Network.Shape(4,4,1,1,true),Network.shape(new Grid("S.\n.E")));
        eq(new Network.Shape(2,0,2,0,false),Network.shape(new Grid("S#E")));
        eq(new Network.Shape(3,1,2,0,true),Network.shape(new Grid("SE#.")));
    }
}
