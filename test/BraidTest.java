package maze;

import static maze.Checks.*;

final class BraidTest {
    public static void main(String[] args) throws Exception {
        for (int seed = 0; seed < 16; seed++) {
            eq(Carve.tree(5,4,seed), Braid.make(5,4,seed,0));
            Grid prev = new Grid(Braid.make(5,4,seed,0));
            for (int percent : new int[]{25,50,100}) {
                Grid next = new Grid(Braid.make(5,4,seed,percent));
                for (int i = 0; i < next.size; i++) if (prev.at(i) != '#') eq(prev.at(i),next.at(i));
                eq(true, Choices.analyze(next).moves() <= Choices.analyze(prev).moves());
                prev = next;
            }
            eq(14, Choices.analyze(prev).moves());
            eq(35L, Choices.analyze(prev).paths());
            eq('#', prev.at(0));
        }
        rejects(() -> Braid.make(2,2,0,101));
    }
}
