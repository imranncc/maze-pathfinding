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
}
