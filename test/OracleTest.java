package maze;

import static maze.Checks.eq;

final class OracleTest {
    private int goal = 8;
    private long count;
    private int moves = 99, turns = 99, cost = 999;
    private final char[] map = "S2345678E".toCharArray();

    private void visit(int cell, int mask, int facing, int n, int bends, int price) {
        if (cell == goal) {
            if (n < moves) { count = 1; moves = n; turns = bends; }
            else if (n == moves) { count++; turns = Math.min(turns, bends); }
            cost = Math.min(cost, price);
            return;
        }
        int[] dx = {1, 0, -1, 0}, dy = {0, 1, 0, -1};
        int[][] change = {{0,1,2,1}, {1,0,1,2}, {2,1,0,1}, {1,2,1,0}};
        for (int d = 0; d < 4; d++) {
            int x = cell % 3 + dx[d], y = cell / 3 + dy[d];
            if (x < 0 || x > 2 || y < 0 || y > 2) continue;
            int dest = 3 * y + x;
            if (map[dest] == '#' || (mask & (1 << dest)) != 0) continue;
            visit(dest, mask | (1 << dest), d, n + 1, bends + change[facing][d],
                    price + (dest == goal ? 1 : map[dest] - '0'));
        }
    }

    private void verify(int walls) {
        for (int i = 1; i <= 7; i++) if ((walls & (1 << i)) != 0) map[i] = '#';
        check(0);
    }

    void pair(int start, int end, int mask) {
        goal = end;
        int bit = 0;
        for (int i = 0; i < 9; i++) {
            if (i == start) map[i] = 'S';
            else if (i == end) map[i] = 'E';
            else map[i] = (mask & (1 << bit++)) != 0 ? '#' : (char) ('1' + (i + start + mask) % 9);
        }
        check(start);
    }

    private void check(int start) {
        visit(start, 1 << start, 0, 0, 0, 0);
        Grid g = new Grid(new String(map,0,3) + "\n" + new String(map,3,3) + "\n" + new String(map,6,3));
        String shortest = Fewest.solve(g), smooth = Smooth.solve(g), cheap = Cheapest.solve(g);
        String marked = Marks.solve(g), local = Wall.solve(g);
        for (String path : new String[]{shortest, smooth, cheap, marked}) {
            eq(moves == 99, path == null);
            if (path != null) Replay.verify(g, path);
        }
        if (local != null) Replay.verify(g, local);
        eq(count, Choices.analyze(g).paths());
        eq(moves == 99 ? -1 : cost, new Field(g).at(start));
        String guided = Frontier.measure(g, true).route();
        eq(moves == 99, guided == null);
        if (moves == 99) return;
        eq(cost, Replay.verify(g, guided).cost());
        eq(moves, Replay.verify(g, shortest).moves());
        eq(moves, Replay.verify(g, smooth).moves());
        eq(turns, Replay.verify(g, smooth).turns());
        eq(cost, Replay.verify(g, cheap).cost());
    }

    public static void main(String[] args) {
        for (int mask = 0; mask < 128; mask++) new OracleTest().verify(mask << 1);
    }
}
