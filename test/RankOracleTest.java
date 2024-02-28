package maze;

import static maze.Checks.*;

final class RankOracleTest {
    public static void main(String[] args) throws Exception {
        Grid g = new Grid("S....\n.....\n.....\n....E");
        var expected = new java.util.HashSet<String>();
        for (int bits = 0; bits < 128; bits++) if (Integer.bitCount(bits)==3) {
            StringBuilder route = new StringBuilder();
            for (int k=0;k<7;k++) route.append((bits & (1<<k))==0 ? 'E' : 'S');
            expected.add(route.toString());
        }
        eq(35L,Choices.analyze(g).paths());
        for (int i=0;i<35;i++) {
            String route = Search.ranked(g,i);
            eq(7,Replay.verify(g,route).moves());
            eq(true,expected.remove(Compass.cardinal(route)));
        }
        eq(true,expected.isEmpty());
        rejects(() -> Search.ranked(g,35));
        rejects(() -> Search.ranked(new Grid("S#E"),0));
    }
}
