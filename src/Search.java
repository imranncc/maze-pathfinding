package maze;

public final class Search {
    private Search() {}

    public static String meet(Grid g) {
        int[][] dist = new int[2][g.size], dir = new int[2][g.size], queue = new int[2][g.size];
        int[] head = {0,0}, tail = {1,1};
        for (int s = 0; s < 2; s++) {
            java.util.Arrays.fill(dist[s],-1);
            queue[s][0] = s == 0 ? g.start : g.end;
            dist[s][queue[s][0]] = 0;
        }
        int join = -1, best = Integer.MAX_VALUE;
        for (int s = 0; join < 0 && head[s] < tail[s]; s = 1-s) {
            int stop = tail[s];
            while (head[s] < stop) {
                int p = queue[s][head[s]++];
                for (int d = 0; d < 4; d++) {
                    int q = g.next(p,d);
                    if (q < 0 || dist[s][q] >= 0) continue;
                    dist[s][q] = dist[s][p]+1;
                    dir[s][q] = d;
                    queue[s][tail[s]++] = q;
                    if (dist[1-s][q] >= 0 && dist[0][q]+dist[1][q] < best) {
                        join = q;
                        best = dist[0][q]+dist[1][q];
                    }
                }
            }
        }
        if (join < 0) return null;
        var prefix = new java.util.ArrayDeque<Integer>();
        for (int p = join; p != g.start; p = g.next(p,(dir[0][p]+2)%4)) prefix.push(dir[0][p]);
        Walk walk = new Walk();
        for (int d : prefix) walk.step(d);
        for (int p = join; p != g.end;) {
            int d = (dir[1][p]+2)%4;
            walk.step(d);
            p = g.next(p,d);
        }
        return walk.route();
    }

    public static String ranked(Grid g, long rank) {
        int[] depth = new int[g.size], order = new int[g.size];
        long[] count = new long[g.size];
        java.util.Arrays.fill(depth,-1);
        depth[g.end] = 0;
        count[g.end] = 1;
        order[0] = g.end;
        int tail = 1;
        for (int i = 0; i < tail; i++) {
            int p = order[i];
            for (int d = 0; d < 4; d++) {
                int q = g.next(p,d);
                if (q < 0) continue;
                if (depth[q] < 0) {
                    depth[q] = depth[p]+1;
                    order[tail++] = q;
                }
                if (depth[q] == depth[p]+1) count[q] += Math.min(count[p],Long.MAX_VALUE-count[q]);
            }
        }
        if (rank < 0 || rank >= count[g.start]) throw new IllegalArgumentException("rank outside shortest routes");
        Walk walk = new Walk();
        for (int p = g.start; p != g.end;) {
            for (int d = 0; d < 4; d++) {
                int q = g.next(p,d);
                if (q < 0 || depth[q]+1 != depth[p]) continue;
                if (rank >= count[q]) rank -= count[q];
                else { walk.step(d); p = q; break; }
            }
        }
        return walk.route();
    }

    public static long cheapestCount(Grid g) {
        Field f = new Field(g);
        Integer[] order = java.util.stream.IntStream.range(0,g.size).filter(p -> f.at(p) >= 0)
                .boxed().sorted(java.util.Comparator.comparingInt(f::at)).toArray(Integer[]::new);
        long[] ways = new long[g.size];
        ways[g.end] = 1;
        for (int p : order) for (int d = 0; d < 4; d++) {
            int q = g.next(p,d);
            if (q >= 0 && f.at(q) >= 0 && f.at(q)+g.cost(q) == f.at(p))
                ways[p] += Math.min(ways[q],Long.MAX_VALUE-ways[p]);
        }
        return ways[g.start];
    }

    public static String buckets(Grid g) {
        var queues = new java.util.ArrayList<java.util.ArrayDeque<Integer>>();
        for (int k = 0; k < 10; k++) queues.add(new java.util.ArrayDeque<>());
        int[] best = new int[g.size], dir = new int[g.size];
        java.util.Arrays.fill(best,Integer.MAX_VALUE);
        queues.get(0).add(g.start);
        best[g.start] = 0;
        int price = 0, pending = 1;
        while (pending > 0) {
            while (queues.get(price%10).isEmpty()) price++;
            int p = queues.get(price%10).remove();
            pending--;
            if (best[p] != price) continue;
            if (p == g.end) return Fewest.restore(g,dir);
            for (int d = 0; d < 4; d++) {
                int q = g.next(p,d);
                if (q < 0) continue;
                int value = price+g.cost(q);
                if (value >= best[q]) continue;
                best[q] = value;
                dir[q] = d;
                queues.get(value%10).add(q);
                pending++;
            }
        }
        return null;
    }

    public record Attempt(String status, int cost, int settled) {}
    private record Label(int cell, int paid, int estimate) {}
    public static Attempt guided(Grid g, boolean deeper, int limit) {
        if (limit < 0) throw new IllegalArgumentException("negative limit");
        var cmp = java.util.Comparator.comparingInt(Label::estimate);
        if (deeper) cmp = cmp.thenComparingInt(entry -> -entry.paid());
        var heap = new java.util.PriorityQueue<>(cmp.thenComparingInt(Label::cell));
        heap.add(new Label(g.start,0,0));
        int[] costs = new int[g.size];
        java.util.Arrays.fill(costs,Integer.MAX_VALUE);
        costs[g.start] = 0;
        int settled = 0;
        while (!heap.isEmpty()) {
            Label current = heap.remove();
            int p = current.cell();
            if (current.paid() != costs[p]) continue;
            if (settled == limit) return new Attempt("limit",-1,settled);
            settled++;
            if (p == g.end) return new Attempt("exit",costs[p],settled);
            for (int d = 0; d < 4; d++) {
                int q = g.next(p,d);
                if (q < 0 || costs[p]+g.cost(q) >= costs[q]) continue;
                costs[q] = costs[p]+g.cost(q);
                int h = Math.abs(q%g.width-g.end%g.width)+Math.abs(q/g.width-g.end/g.width);
                heap.add(new Label(q,costs[q],costs[q]+h));
            }
        }
        return new Attempt("unreachable",-1,settled);
    }

    public record Repair(int openings, String drawing) {}
    public static Repair connect(Grid g) {
        int[] cost = new int[g.size], parent = new int[g.size];
        java.util.Arrays.fill(cost,Integer.MAX_VALUE);
        cost[g.start] = 0;
        var queue = new java.util.ArrayDeque<Integer>();
        queue.add(g.start);
        int[] delta = {1,g.width,-1,-g.width};
        boolean[] done = new boolean[g.size];
        while (!queue.isEmpty()) {
            int p = queue.remove();
            if (done[p]) continue;
            done[p] = true;
            for (int d = 0; d < 4; d++) {
                int q = p+delta[d];
                if (q<0 || q>=g.size || d%2==0 && p/g.width!=q/g.width) continue;
                int edge = g.at(q)=='#' ? 1 : 0;
                if (cost[q] <= cost[p]+edge) continue;
                cost[q] = cost[p]+edge;
                parent[q] = p;
                if (edge==0) queue.addFirst(q);
                else queue.addLast(q);
            }
        }
        char[] cells = new char[g.size];
        for (int p = 0; p < g.size; p++) cells[p] = g.at(p);
        for (int p = g.end; p != g.start; p = parent[p]) if (cells[p]=='#') cells[p]='.';
        return new Repair(cost[g.end],Carve.render(cells,g.width));
    }

    public record Edge(int from, int to, int steps, int cost, int direction) {}
    public static java.util.List<Edge> corridors(Grid g) {
        boolean[] node = new boolean[g.size];
        for (int p = 0; p < g.size; p++) if (g.at(p) != '#') {
            int degree = 0;
            for (int d = 0; d < 4; d++) if (g.next(p,d) >= 0) degree++;
            node[p] = p == g.start || p == g.end || degree != 2;
        }
        var edges = new java.util.ArrayList<Edge>();
        for (int p = 0; p < g.size; p++) if (node[p]) for (int d = 0; d < 4; d++) {
            int prev = p, q = g.next(p,d), price = 0, n = 0;
            if (q < 0) continue;
            while (true) {
                price += g.cost(q);
                n++;
                if (node[q]) break;
                int k = 0;
                while (g.next(q,k) < 0 || g.next(q,k) == prev) k++;
                int next = g.next(q,k);
                prev = q;
                q = next;
            }
            edges.add(new Edge(p,q,n,price,d));
        }
        return java.util.List.copyOf(edges);
    }

    public record Compressed(String route, int settled) {}
    public static Compressed junctions(Grid g) {
        var outgoing = new java.util.HashMap<Integer,java.util.List<Edge>>();
        for (Edge e : corridors(g)) outgoing.computeIfAbsent(e.from(),k -> new java.util.ArrayList<>()).add(e);
        int[] cost = new int[g.size];
        java.util.Arrays.fill(cost,Integer.MAX_VALUE);
        Edge[] parent = new Edge[g.size];
        var heap = new java.util.PriorityQueue<>(java.util.Comparator.comparingInt(Label::paid)
                .thenComparingInt(Label::cell));
        cost[g.start] = 0;
        heap.add(new Label(g.start,0,0));
        int settled = 0;
        while (!heap.isEmpty()) {
            Label here = heap.remove();
            if (cost[here.cell()] != here.paid()) continue;
            settled++;
            if (here.cell() == g.end) break;
            for (Edge e : outgoing.getOrDefault(here.cell(),java.util.List.of())) {
                int price = here.paid()+e.cost();
                if (price >= cost[e.to()]) continue;
                cost[e.to()] = price;
                parent[e.to()] = e;
                heap.add(new Label(e.to(),price,0));
            }
        }
        if (parent[g.end] == null) return new Compressed(null,settled);
        var stack = new java.util.ArrayDeque<Edge>();
        for (int p = g.end; p != g.start; p = parent[p].from()) stack.push(parent[p]);
        Walk walk = new Walk();
        for (Edge edge : stack) {
            int p = edge.from(), d = edge.direction();
            for (int i = 0; i < edge.steps(); i++) {
                walk.step(d);
                int q = g.next(p,d);
                if (i+1 < edge.steps()) {
                    d = 0;
                    while (g.next(q,d) < 0 || g.next(q,d) == p) d++;
                }
                p = q;
            }
        }
        return new Compressed(walk.route(),settled);
    }
}
