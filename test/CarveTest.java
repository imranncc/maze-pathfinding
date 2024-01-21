package maze;

import static maze.Checks.*;

final class CarveTest {
    public static void main(String[] args) throws Exception {
        for (int seed = 0; seed < 32; seed++) {
            String map = Carve.tree(6,5,seed);
            eq(map, Carve.tree(6,5,seed));
            eq(59L, map.chars().filter(c -> c != '#' && c != '\n').count());
            eq(1L, Choices.analyze(new Grid(map)).paths());
        }
        eq("###\n#S#\n#.#\n#E#\n###", Carve.tree(1,2,99));
        rejects(() -> Carve.tree(1,1,0));
        rejects(() -> Carve.tree(Integer.MAX_VALUE,Integer.MAX_VALUE,0));
    }
}
