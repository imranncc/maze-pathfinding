package maze;

public final class Planner {
    private Planner() {}

    public record Result(String route, long score) {}
    private record State(int pose, long price) {}
    public static Result steer(Grid g, int penalty) {
        if (penalty < 0) throw new IllegalArgumentException("negative turn price");
        long[] best = new long[g.size*4];
        int[] parent = new int[best.length];
        java.util.Arrays.fill(best,Long.MAX_VALUE);
        var queue = new java.util.PriorityQueue<>(java.util.Comparator.comparingLong(State::price)
                .thenComparingInt(State::pose));
        int start = g.start*4;
        best[start] = 0;
        queue.add(new State(start,0));
        while (!queue.isEmpty()) {
            State state = queue.remove();
            int pose = state.pose();
            if (state.price() != best[pose]) continue;
            if (pose/4 == g.end) {
                var reverse = new java.util.ArrayDeque<Integer>();
                for (int p = pose; p != start; p = parent[p]) reverse.push(p%4);
                Walk walk = new Walk();
                for (int d : reverse) walk.step(d);
                return new Result(walk.route(),best[pose]);
            }
            for (int d = 0; d < 4; d++) {
                int q = g.next(pose/4,d);
                if (q < 0) continue;
                int diff = Math.abs(d-pose%4);
                long score = best[pose] + g.cost(q) + (long) penalty * Math.min(diff,4-diff);
                int next = q*4+d;
                if (score >= best[next]) continue;
                parent[next] = pose;
                best[next] = score;
                queue.add(new State(next,score));
            }
        }
        return null;
    }

    public static int switchPrice(Grid g, int ceiling) {
        if (ceiling < 0) throw new IllegalArgumentException("negative ceiling");
        Result base = steer(g,0);
        if (base == null) throw new IllegalArgumentException("unreachable");
        int turns = Replay.verify(g,base.route()).turns();
        int lo = 1, hi = ceiling, found = -1;
        while (lo <= hi) {
            int mid = lo + (hi-lo)/2;
            if (Replay.verify(g,steer(g,mid).route()).turns() < turns) {
                found = mid;
                hi = mid-1;
            } else {
                if (mid == ceiling) break;
                lo = mid+1;
            }
        }
        return found;
    }
}
