package maze;

import java.util.ArrayList;
import java.util.List;

public record Replay(List<Integer> cells, int cost, int turns) {
    public Replay { cells = List.copyOf(cells); }
    public int moves() { return cells.size() - 1; }

    public static Replay verify(Grid grid, String input) {
        var path = new ArrayList<Integer>();
        int pos = grid.start, heading = 0, cost = 0, turns = 0, index = 0;
        path.add(pos);
        for (char op : Commands.expand(input).toCharArray()) {
            index++;
            if (pos == grid.end) throw new IllegalArgumentException("past exit at command " + index);
            if (op == 'F') {
                pos = grid.next(pos, heading);
                if (pos < 0) throw new IllegalArgumentException("blocked at command " + index);
                path.add(pos);
                cost += grid.cost(pos);
            } else {
                heading = (heading + (op == 'R' ? 1 : 3)) % 4;
                turns++;
            }
        }
        if (pos != grid.end) throw new IllegalArgumentException("exit not reached");
        return new Replay(path, cost, turns);
    }
}
