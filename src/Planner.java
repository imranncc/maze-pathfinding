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

    public static Result deadline(Grid g, int moves) {
        if (moves < 0) throw new IllegalArgumentException("negative deadline");
        moves = Math.min(moves,g.size-1);
        if ((moves+1L)*g.size > 2000000) throw new IllegalArgumentException("deadline state budget");
        byte[] parent = new byte[(moves+1)*g.size];
        int[] before = new int[g.size], after = new int[g.size];
        java.util.Arrays.fill(before,Integer.MAX_VALUE);
        before[g.start] = 0;
        int best = Integer.MAX_VALUE, length = 0;
        for (int t = 1; t <= moves; t++) {
            java.util.Arrays.fill(after,Integer.MAX_VALUE);
            for (int p = 0; p < g.size; p++) if (p != g.end && before[p] < best) {
                for (int d = 0; d < 4; d++) {
                    int q = g.next(p,d);
                    if (q < 0) continue;
                    int price = before[p]+g.cost(q);
                    if (price < after[q]) {
                        after[q] = price;
                        parent[t*g.size+q] = (byte)d;
                    }
                }
            }
            if (after[g.end] < best) { best = after[g.end]; length = t; }
            int[] tmp = after;
            after = before;
            before = tmp;
        }
        if (length == 0) return null;
        int[] dirs = new int[length];
        int p = g.end;
        for (int t = length; t > 0; t--) {
            int d = parent[t*g.size+p];
            dirs[t-1] = d;
            p = g.next(p,(d+2)%4);
        }
        Walk walk = new Walk();
        for (int d : dirs) walk.step(d);
        return new Result(walk.route(),best);
    }

    public static java.util.List<Result> offers(Grid g) {
        if (g.size > 128) throw new IllegalArgumentException("offer sweep limited to 128 cells");
        var out = new java.util.ArrayList<Result>();
        long last = Long.MAX_VALUE;
        for (int n = 1; n < g.size; n++) {
            Result r = deadline(g,n);
            if (r != null && r.score() < last) {
                out.add(r);
                last = r.score();
            }
        }
        return java.util.List.copyOf(out);
    }

    public static Result peak(Grid g) {
        for (int k = 1; k <= 9; k++) {
            char[] cells = new char[g.size];
            for (int p = 0; p < g.size; p++)
                cells[p] = g.at(p) == '#' || g.cost(p) > k ? '#' : g.at(p);
            String path = Fewest.solve(new Grid(Carve.render(cells,g.width)));
            if (path != null) return new Result(path,k);
        }
        return null;
    }

    public static String via(Grid g, int checkpoint) {
        if (checkpoint < 0 || checkpoint >= g.size || g.at(checkpoint) == '#')
            throw new IllegalArgumentException("invalid checkpoint");
        int[] parent = new int[g.size*2], dir = new int[parent.length], queue = new int[parent.length];
        java.util.Arrays.fill(parent,-1);
        int start = g.start + (g.start == checkpoint ? g.size : 0);
        queue[0] = parent[start] = start;
        int tail = 1;
        for (int i = 0; i < tail; i++) {
            int state = queue[i];
            if (state == g.size+g.end) {
                var stack = new java.util.ArrayDeque<Integer>();
                for (int p = state; p != start; p = parent[p]) stack.push(dir[p]);
                Walk walk = new Walk();
                for (int d : stack) walk.step(d);
                return walk.route();
            }
            for (int d = 0; d < 4; d++) {
                int q = g.next(state%g.size,d);
                if (q < 0) continue;
                boolean seen = state >= g.size || q == checkpoint;
                if (!seen && q == g.end) continue;
                int next = q + (seen ? g.size : 0);
                if (parent[next] != -1) continue;
                queue[tail++] = next;
                parent[next] = state;
                dir[next] = d;
            }
        }
        return null;
    }

    public static String clearance(Grid g, int radius) {
        if (radius < 0) throw new IllegalArgumentException("negative radius");
        int[] dist = new int[g.size];
        java.util.Arrays.fill(dist,Integer.MAX_VALUE);
        var queue = new java.util.ArrayDeque<Integer>();
        for (int p = 0; p < g.size; p++) if (g.at(p) != '#') {
            for (int d = 0; d < 4; d++) if (g.next(p,d) < 0) {
                dist[p] = 1;
                queue.add(p);
                break;
            }
        }
        while (!queue.isEmpty()) {
            int p = queue.remove();
            for (int d = 0; d < 4; d++) {
                int q = g.next(p,d);
                if (q >= 0 && dist[q] > dist[p]+1) {
                    dist[q] = dist[p]+1;
                    queue.add(q);
                }
            }
        }
        if (dist[g.start] <= radius || dist[g.end] <= radius) return null;
        char[] cells = new char[g.size];
        for (int p = 0; p < g.size; p++) cells[p] = dist[p] <= radius ? '#' : g.at(p);
        return Fewest.solve(new Grid(Carve.render(cells,g.width)));
    }

    public static Result coupon(Grid g) {
        int n = g.size;
        int[] parent = new int[2*n], direction = new int[2*n];
        long[] best = new long[2*n];
        java.util.Arrays.fill(best,Long.MAX_VALUE);
        var queue = new java.util.PriorityQueue<>(java.util.Comparator.comparingLong(State::price)
                .thenComparingInt(State::pose));
        best[g.start] = 0;
        queue.add(new State(g.start,0));
        while (!queue.isEmpty()) {
            State node = queue.remove();
            int p = node.pose();
            if (node.price() != best[p]) continue;
            if (p%n == g.end) {
                var reverse = new java.util.ArrayDeque<Integer>();
                for (int a = p; a != g.start; a = parent[a]) reverse.push(direction[a]);
                Walk walk = new Walk();
                for (int d : reverse) walk.step(d);
                return new Result(walk.route(),best[p]);
            }
            for (int d = 0; d < 4; d++) {
                int q = g.next(p%n,d);
                if (q < 0) continue;
                for (int spend = 0; spend <= 1; spend++) {
                    if (spend == 1 && (p >= n || !Character.isDigit(g.at(q)))) continue;
                    int next = q+(p/n+spend)*n;
                    long price = best[p]+(spend == 1 ? 0 : g.cost(q));
                    if (price >= best[next]) continue;
                    best[next] = price;
                    parent[next] = p;
                    direction[next] = d;
                    queue.add(new State(next,price));
                }
            }
        }
        return null;
    }
}
