package maze;

public record Regret(int optimum, int excess, int firstLoss) {
    public static Regret explain(Grid g, String route) {
        Replay replay = Replay.verify(g, route);
        Field f = new Field(g);
        int loss = 0, first = 0;
        for (int i = 1; i < replay.cells().size(); i++) {
            int prev = replay.cells().get(i - 1), next = replay.cells().get(i);
            int delta = g.cost(next) + f.at(next) - f.at(prev);
            if (delta > 0 && first == 0) first = i;
            loss += delta;
        }
        return new Regret(f.at(g.start), loss, first);
    }
}
