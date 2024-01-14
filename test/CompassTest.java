package maze;

import static maze.Checks.*;

final class CompassTest {
    public static void main(String[] args) throws Exception {
        for (char a : "NESW".toCharArray()) for (char b : "NESW".toCharArray()) {
            String path = "" + a + b;
            eq(path, Compass.cardinal(Compass.relative(path)));
        }
        eq("2RF", Compass.relative("W"));
        eq("E", Compass.cardinal("4RF"));
        rejects(() -> Compass.relative("EX"));
        eq(2, Replay.verify(new Grid("E.\n.S"), Compass.relative("WN")).moves());
    }
}
