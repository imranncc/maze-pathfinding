package maze;

public final class Trial {
    private Trial() {}
    public static final String HEADER = "case\tsteps\tstep_cost\tstep_turns\tsmooth_turns\tcheap_moves"
            + "\toptimum\tmarks_moves\twall\td_settled\ta_settled\td_pushes\ta_pushes\td_peak\ta_peak";

    public static String row(String label, Grid g) {
        if (!label.matches("[a-z0-9_-]+")) throw new IllegalArgumentException("invalid case name");
        int optimum = new Field(g).at(g.start);
        if (optimum < 0) throw new IllegalArgumentException("trial needs a connected endpoint pair");
        Frontier plain = Frontier.measure(g,false), guided = Frontier.measure(g,true);
        Replay steps = Replay.verify(g,Fewest.solve(g));
        Replay smooth = Replay.verify(g,Smooth.solve(g));
        Replay cheap = Replay.verify(g,Cheapest.solve(g));
        Replay marks = Replay.verify(g,Marks.solve(g));
        Cycle wall = Cycle.follow(g);
        if (wall.route() != null) Replay.verify(g,wall.route());
        if (smooth.moves() != steps.moves() || smooth.turns() > steps.turns()
                || cheap.cost() != optimum || Replay.verify(g,plain.route()).cost() != optimum
                || Replay.verify(g,guided.route()).cost() != optimum)
            throw new IllegalStateException("search disagreement on " + label);
        return String.join("\t",label, "" + steps.moves(), "" + steps.cost(), "" + steps.turns(),
                "" + smooth.turns(), "" + cheap.moves(), "" + optimum, "" + marks.moves(), wall.status(),
                "" + plain.settled(), "" + guided.settled(), "" + plain.pushes(), "" + guided.pushes(),
                "" + plain.peak(), "" + guided.peak());
    }
}
