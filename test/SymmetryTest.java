package maze;

import static maze.Checks.*;

final class SymmetryTest {
    public static void main(String[] args) throws Exception {
        for (int seed = 0; seed < 20; seed++) {
            Grid g = new Grid(Terrain.price(new Grid(Braid.make(7,3,seed,45)),seed,9));
            Choices expected = Choices.analyze(g);
            int best = new Field(g).at(g.start);
            for (int spin = 0; spin < 4; spin++) {
                int h = g.size / g.width;
                char[] cells = new char[g.size];
                for (int p = 0; p < g.size; p++) cells[(p % g.width) * h + h - 1 - p / g.width] = g.at(p);
                String text = Carve.render(cells,h);
                String route = Compass.cardinal(Cheapest.solve(g));
                StringBuilder rotated = new StringBuilder();
                for (char c : route.toCharArray()) rotated.append("SWNE".charAt("ESWN".indexOf(c)));
                g = new Grid(text);
                eq(best, Replay.verify(g, Compass.relative(rotated.toString())).cost());
                Grid reverse = new Grid(text.replace('S','x').replace('E','S').replace('x','E'));
                for (Grid variant : new Grid[]{g,reverse}) {
                    eq(expected.paths(),Choices.analyze(variant).paths());
                    eq(expected.moves(),Choices.analyze(variant).moves());
                    eq(best,new Field(variant).at(variant.start));
                }
            }
        }
    }
}
