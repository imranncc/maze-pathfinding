package maze;

public final class Trail {
    private Trail() {}

    public record Crossings(int distinctCells, int passages, int repeated, int peak) {}
    public static Crossings count(Grid g, String route) {
        var cells = Replay.verify(g,route).cells();
        var uses = new java.util.HashMap<Long,Integer>();
        int peak = 0;
        for (int i = 1; i < cells.size(); i++) {
            int a = cells.get(i-1), b = cells.get(i);
            long key = (long) Math.min(a,b) * g.size + Math.max(a,b);
            peak = Math.max(peak,uses.merge(key,1,Integer::sum));
        }
        return new Crossings(new java.util.HashSet<>(cells).size(),uses.size(),cells.size()-1-uses.size(),peak);
    }

    public static String erase(Grid g, String route) {
        int[] index = new int[g.size], stack = new int[g.size];
        java.util.Arrays.fill(index,-1);
        int n = 0;
        for (int p : Replay.verify(g,route).cells()) {
            if (index[p] >= 0) {
                while (n > index[p]+1) index[stack[--n]] = -1;
            } else {
                index[p] = n;
                stack[n++] = p;
            }
        }
        Walk walk = new Walk();
        for (int i = 1; i < n; i++) {
            int d = 0;
            while (g.next(stack[i-1],d) != stack[i]) d++;
            walk.step(d);
        }
        return walk.route();
    }

    public static int extraTurns(Grid g, String route) {
        Replay before = Replay.verify(g,route);
        Replay after = Replay.verify(g,Compass.relative(Compass.cardinal(route)));
        if (!before.cells().equals(after.cells())) throw new IllegalStateException("changed walk");
        return before.turns()-after.turns();
    }

    public record Balance(int move, int left, int required) {}
    public static Balance budget(Grid g, String route, int funds) {
        if (funds < 0) throw new IllegalArgumentException("negative budget");
        var cells = Replay.verify(g,route).cells();
        for (int i = 1; i < cells.size(); i++) {
            int toll = g.cost(cells.get(i));
            if (toll > funds) return new Balance(i,funds,toll);
            funds -= toll;
        }
        return new Balance(0,funds,0);
    }

    public static String finish(Grid g, String prefix) {
        String raw = prefix.isEmpty() ? "" : Commands.expand(prefix);
        int p = g.start, d = 0;
        StringBuilder out = new StringBuilder(raw);
        for (char c : raw.toCharArray()) {
            if (p == g.end) throw new IllegalArgumentException("past exit");
            if (c == 'F') p = g.next(p,d);
            else d = Math.floorMod(d + (c == 'R' ? 1 : -1),4);
            if (p < 0) throw new IllegalArgumentException("blocked prefix");
        }
        Field field = new Field(g);
        if (field.at(p) < 0) return null;
        while (p != g.end) {
            for (int k = 0; k < 4; k++) {
                int q = g.next(p,k);
                if (q < 0 || field.at(q) < 0 || field.at(q)+g.cost(q) != field.at(p)) continue;
                out.append(new String[]{"","R","RR","L"}[(k-d+4)%4]).append('F');
                p = q;
                d = k;
                break;
            }
            if (out.length() > Commands.MAX) throw new IllegalArgumentException("completion too long");
        }
        return Commands.compact(out.toString());
    }
}
