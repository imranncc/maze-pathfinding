package maze;

import static maze.Checks.*;

final class TerrainTest {
    public static void main(String[] args) throws Exception {
        Grid plain = new Grid(Braid.make(9,6,12,60));
        int length = Choices.analyze(plain).moves();
        eq(length, new Field(new Grid(Terrain.price(plain,7,1))).at(plain.start));
        for (int seed = 0; seed < 24; seed++) {
            Grid g = new Grid(Terrain.price(plain, seed, 9));
            for (int p = 0; p < g.size; p++) if (plain.at(p) != '.') eq(plain.at(p),g.at(p));
            eq(length, Choices.analyze(g).moves());
            eq(new Field(g).at(g.start), Replay.verify(g, Cheapest.solve(g)).cost());
        }
        rejects(() -> Terrain.price(plain,0,10));
    }
}
