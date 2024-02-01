package maze;

import static maze.Checks.*;

final class ScaleTest {
    public static void main(String[] args) throws Exception {
        String text = "S" + ".".repeat(255) + "\n" + (".".repeat(256) + "\n").repeat(254)
                + ".".repeat(255) + "E";
        Grid open = new Grid(text);
        for (boolean guided : new boolean[]{true,false}) {
            Frontier work = Frontier.measure(open,guided);
            eq(guided ? 511 : 65536, work.settled());
            eq(510, Replay.verify(open,work.route()).moves());
            eq(true, work.pushes() <= 1 + work.settled() * 4);
        }
        Grid tall = new Grid("S\n" + ".\n".repeat(65534) + "E");
        eq("R65535F", Fewest.solve(tall));
        Grid split = new Grid(text.substring(0,128 * 257) + "#".repeat(256) + text.substring(128 * 257 + 256));
        Frontier failed = Frontier.measure(split,true);
        eq(32768, failed.settled());
        eq(true, failed.route() == null);
    }
}
