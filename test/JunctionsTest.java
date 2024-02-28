package maze;

import static maze.Checks.*;

final class JunctionsTest {
    public static void main(String[] args) throws Exception {
        Grid ring = new Grid("S9\n.E");
        eq("RFLF",Search.junctions(ring).route());
        Grid bend = new Grid("S....\n####.\nE....");
        eq(10,Replay.verify(bend,Search.junctions(bend).route()).moves());
        eq(2,Search.junctions(bend).settled());
        eq(true,Search.junctions(new Grid("S#E")).route()==null);
    }
}
