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
}
