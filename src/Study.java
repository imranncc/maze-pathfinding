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

    public static java.util.Map<String,String> cases() {
        var maps=new java.util.LinkedHashMap<String,String>();
        for (int seed : new int[]{3,7,11,19,23,31,41,53}) {
            maps.put("depth_"+seed,Carve.tree(24,16,seed));
            maps.put("union_"+seed,Sites.tree(24,16,seed));
            Grid grid=new Grid(Braid.make(24,16,seed,35));
            maps.put("loops_"+seed,Terrain.price(grid,1000+seed,9));
        }
        maps.put("racks_low",Sites.warehouse(16,21,1));
        maps.put("racks_high",Sites.warehouse(16,21,9));
        maps.put("one_gate",Sites.courts(16,1));
        maps.put("two_gates",Sites.courts(16,2));
        maps.put("snake",Sites.snake(65,17));
        maps.put("square","S"+".".repeat(31)+"\n"+(".".repeat(32)+"\n").repeat(30)+".".repeat(31)+"E");
        return java.util.Collections.unmodifiableMap(maps);
    }
    public static String run() {
        StringBuilder report = new StringBuilder(HEADER).append('\n');
        cases().forEach((id,text) -> report.append(row(id,new Grid(text))).append('\n'));
        return report.toString();
    }

    public static String timing(Grid g,int rounds) {
        if (rounds<1 || rounds>30) throw new IllegalArgumentException("rounds from 1 to 30");
        int optimum=new Field(g).at(g.start);
        if (optimum<0) throw new IllegalArgumentException("disconnected timing case");
        String[] names={"heap","buckets","junctions"};
        StringBuilder out=new StringBuilder("round\tslot\tmethod\tnanos\tprice\n");
        for (int r=-3;r<rounds;r++) for (int slot=0;slot<3;slot++) {
            int m=Math.floorMod(r+slot,3);
            long begin=System.nanoTime();
            String route=switch (m) {
                case 0 -> Cheapest.solve(g);
                case 1 -> Search.buckets(g);
                default -> Search.junctions(g).route();
            };
            long elapsed=System.nanoTime()-begin;
            if (Replay.verify(g,route).cost()!=optimum) throw new IllegalStateException("wrong price");
            if (r>=0) out.append(r).append('\t').append(slot).append('\t').append(names[m])
                    .append('\t').append(elapsed).append('\t').append(optimum).append('\n');
        }
        return out.toString();
    }

    public record Delta(int wins,int ties,int losses,String best,String worst) {}
    public static Delta effect(java.util.Map<String,String> cases) {
        int wins=0,ties=0,losses=0,high=0,low=0;
        String best="-",worst="-";
        for (var e : cases.entrySet()) {
            Grid g=new Grid(e.getValue());
            var deep=Search.guided(g,true,g.size);
            var index=Search.guided(g,false,g.size);
            if (deep.cost()<0 || deep.cost()!=index.cost()) throw new IllegalArgumentException("unpaired result");
            int saved=index.settled()-deep.settled();
            if (saved>0) wins++;
            else if (saved<0) losses++;
            else ties++;
            if (saved>high) { high=saved; best=e.getKey(); }
            if (saved<low) { low=saved; worst=e.getKey(); }
        }
        return new Delta(wins,ties,losses,best,worst);
    }
}
