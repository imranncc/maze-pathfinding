package maze;

import static maze.Checks.*;

final class PerturbTest {
    public static void main(String[] args) throws Exception {
        int accepted = 0, rejected = 0;
        for (int seed = 0; seed < 12; seed++) {
            Grid g = new Grid(Braid.make(4,3,seed,50));
            String path = Commands.expand(Fewest.solve(g));
            eq("past exit", Trace.inspect(g,path + "R").status());
            rejects(() -> Replay.verify(g,path + "R"));
            for (int i = 0; i < path.length(); i++) {
                for (String edit : new String[]{"F","R","L","","4R" + path.charAt(i)}) {
                    if (edit.equals(path.substring(i,i+1))) continue;
                    String candidate = path.substring(0,i) + edit + path.substring(i+1);
                    Trace t = Trace.inspect(g,candidate);
                    try {
                        Replay r = Replay.verify(g,candidate);
                        eq("valid", t.status());
                        eq(r.cost(), t.paid());
                        accepted++;
                    } catch (IllegalArgumentException error) {
                        eq(false, t.status().equals("valid"));
                        rejected++;
                    }
                }
            }
        }
        eq(true, accepted > 0 && rejected > 0);
    }
}
