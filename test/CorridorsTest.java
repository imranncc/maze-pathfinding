package maze;

import static maze.Checks.*;

final class CorridorsTest {
    public static void main(String[] args) throws Exception {
        eq(2,Search.corridors(new Grid("S.\n#E")).size());
        eq(4,Search.corridors(new Grid("S.\n.E")).size());
        var edges = Search.corridors(new Grid("S9E\n#.#"));
        eq(true,edges.contains(new Search.Edge(0,1,1,9,0)));
        eq(true,edges.contains(new Search.Edge(1,0,1,1,2)));
    }
}
