package maze;

public final class Study {
    private Study() {}

    public static final String HEADER = "case\tfloor\tedges\tcycles\tcuts\tsteps\tprice\tmarked\tplain\tdeep\tindex\tarcs\tjunctions";
    public static String row(String id, Grid g) {
        if (!id.matches("[a-z][a-z0-9_-]*")) throw new IllegalArgumentException("invalid case");
        var shape=Network.shape(g);
        if (!shape.connected()) throw new IllegalArgumentException("disconnected study case");
        int price=new Field(g).at(g.start);
        var plain=Frontier.measure(g,false);
        var deep=Search.guided(g,true,g.size);
        var index=Search.guided(g,false,g.size);
        var compressed=Search.junctions(g);
        if (price!=deep.cost() || price!=index.cost()) throw new IllegalStateException("queue price");
        for (String route : new String[]{plain.route(),compressed.route(),Search.buckets(g),Cheapest.solve(g)})
            if (Replay.verify(g,route).cost()!=price) throw new IllegalStateException("replay price");
        int moves=Replay.verify(g,Search.meet(g)).moves();
        if (moves!=Choices.analyze(g).moves()) throw new IllegalStateException("distance");
        return String.join("\t",id,""+shape.cells(),""+shape.edges(),""+shape.cycles(),""+Network.cuts(g).size(),
                ""+moves,""+price,""+Replay.verify(g,Marks.solve(g)).moves(),""+plain.settled(),
                ""+deep.settled(),""+index.settled(),""+Search.corridors(g).size(),""+compressed.settled());
    }
}
