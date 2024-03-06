package maze;

public final class Bench {
    private Bench() {}

    private static String read(String file) throws java.io.IOException {
        return Inspect.read(java.nio.file.Path.of(file),3*Grid.LIMIT);
    }
    public static String gates(String action,String file,String route) throws java.io.IOException {
        String text=read(file);
        if (action.equals("import")) return Gates.parse(text);
        Grid grid=new Grid(text);
        return switch (action) {
            case "export" -> Gates.drawing(grid);
            case "direction" -> Gates.classify(grid,route);
            case "return" -> Gates.back(grid,route);
            case "locate" -> Runs.locate(grid,route).toString();
            default -> throw new IllegalArgumentException("unknown gate action");
        };
    }
    public static void main(String[] args) {
        try { System.out.println(run(args)); }
        catch (NumberFormatException e) { System.err.println("expected decimal number"); System.exit(2); }
        catch (IllegalArgumentException e) { System.err.println(e.getMessage()); System.exit(2); }
        catch (java.io.IOException e) { System.err.println("cannot read file"); System.exit(3); }
    }
    static String run(String... a) throws java.io.IOException {
        if (a.length==2 && java.util.Set.of("import","export").contains(a[0])) return gates(a[0],a[1],"");
        if (a.length==3 && java.util.Set.of("direction","return","locate").contains(a[0]))
            return gates(a[0],a[1],a[2]);
        if (a.length==3 && a[0].equals("batch")) return batch(new Grid(read(a[1])),read(a[2]));
        if (a.length==3 && a[0].equals("coach")) return coach(new Grid(read(a[1])),a[2]);
        if (a.length==2 && java.util.Set.of("peak","offers","coupon").contains(a[0]))
            return policy(new Grid(read(a[1])),a[0],0);
        if (a.length==3 && java.util.Set.of("steer","deadline").contains(a[0]))
            return policy(new Grid(read(a[1])),a[0],Integer.parseInt(a[2]));
        if (a.length==2 && a[0].equals("impact")) return impact(new Grid(read(a[1])));
        if (a.length==3 && java.util.Set.of("via","rank","clearance").contains(a[0]))
            return path(new Grid(read(a[1])),a[0],a[2]);
        if (a.length==1 && a[0].equals("study")) return Study.run().stripTrailing();
        if (a.length==1 && a[0].equals("ties")) return Study.effect(Study.cases()).toString();
        if (a.length==2 && a[0].equals("map")) return sample(a[1]);
        if (a.length==2 && a[0].equals("row")) return Study.row(a[1],studyGrid(a[1]));
        if (a.length==3 && a[0].equals("time"))
            return Study.timing(studyGrid(a[1]),Integer.parseInt(a[2])).stripTrailing();
        if (a.length==2 && a[0].equals("summary")) return summarize(read(a[1]));
        throw new IllegalArgumentException("unknown command or wrong argument count");
    }

    public static String batch(Grid g,String input) {
        if (input.length()>3*Grid.LIMIT) throw new IllegalArgumentException("batch too large");
        String[] rows=input.replace("\r\n","\n").replaceFirst("\\n\\z","").split("\n",-1);
        if (rows.length>256) throw new IllegalArgumentException("too many rows");
        int left=Commands.MAX;
        StringBuilder out=new StringBuilder("line\tstatus\tcommand\tprice");
        for (int i=0;i<rows.length;i++) {
            out.append('\n').append(i+1).append('\t');
            java.util.List<Runs.Span> tokens;
            try { tokens=Runs.parse(rows[i]); }
            catch (IllegalArgumentException e) { out.append("syntax\t-\t-"); continue; }
            for (var token : tokens) left-=token.count();
            if (left<0) throw new IllegalArgumentException("batch expansion limit");
            Trace t=Trace.inspect(g,rows[i]);
            out.append(t.status()).append('\t').append(t.command()).append('\t').append(t.paid());
        }
        return out.toString();
    }

    public static String coach(Grid g,String route) {
        Runs.Stop stop=Runs.locate(g,route);
        if (stop.status().equals("unfinished")) {
            String answer=Trail.finish(g,route);
            if (answer==null) return "unreachable";
            Replay.verify(g,answer);
            return "completion="+answer;
        }
        if (!stop.status().equals("valid")) return stop.toString();
        return "spins="+Trail.extraTurns(g,route)+" repeated="+Trail.count(g,route).repeated()
                +" excess="+Regret.explain(g,route).excess()+" simple="+Trail.erase(g,route);
    }

    public static String policy(Grid g,String kind,int value) {
        java.util.List<Planner.Result> results;
        if (kind.equals("offers")) results=Planner.offers(g);
        else {
            Planner.Result choice=switch(kind) {
                case "deadline" -> Planner.deadline(g,value);
                case "steer" -> Planner.steer(g,value);
                case "coupon" -> Planner.coupon(g);
                case "peak" -> Planner.peak(g);
                default -> throw new IllegalArgumentException("unknown policy");
            };
            results=choice==null ? java.util.List.of() : java.util.List.of(choice);
        }
        if (results.isEmpty()) return "infeasible";
        StringBuilder out=new StringBuilder("moves\tturns\tprice\tscore\troute");
        for (var choice : results) {
            Replay r=Replay.verify(g,choice.route());
            out.append('\n').append(r.moves()).append('\t').append(r.turns()).append('\t')
                    .append(r.cost()).append('\t').append(choice.score()).append('\t').append(choice.route());
        }
        return out.toString();
    }

    public static String impact(Grid g) {
        Network.Shape shape=Network.shape(g);
        if (!shape.connected()) {
            Search.Repair proposed=Search.connect(g);
            return "openings="+proposed.openings()+"\n"+proposed.drawing();
        }
        StringBuilder out=new StringBuilder("cuts="+Network.cuts(g).size());
        if ((long)Replay.verify(g,Cheapest.solve(g)).moves()*g.size>2000000)
            return out.append("\nsweep exceeds budget").toString();
        for (var risk : Sites.risks(g)) out.append('\n').append(risk.cell()/g.width+1)
                .append(',').append(risk.cell()%g.width+1).append('\t')
                .append(risk.disconnected() ? "blocked" : "+"+risk.extra());
        return out.toString();
    }

    public static String path(Grid g,String mode,String arg) {
        String result;
        if (mode.equals("via")) {
            String[] xy=arg.split(",",-1);
            if (xy.length!=2) throw new IllegalArgumentException("expected row,column");
            int r=Integer.parseInt(xy[0]), c=Integer.parseInt(xy[1]);
            if (r<1 || r>g.size/g.width || c<1 || c>g.width) throw new IllegalArgumentException("outside map");
            result=Planner.via(g,(r-1)*g.width+c-1);
        } else if (mode.equals("rank")) result=Search.ranked(g,Long.parseLong(arg));
        else if (mode.equals("clearance")) result=Planner.clearance(g,Integer.parseInt(arg));
        else throw new IllegalArgumentException("unknown route mode");
        if (result==null) return "infeasible";
        Replay r=Replay.verify(g,result);
        return result+" moves="+r.moves()+" price="+r.cost();
    }

    private static Grid studyGrid(String id) {
        String text=Study.cases().get(id);
        if (text==null) throw new IllegalArgumentException("unknown case");
        return new Grid(text);
    }
    static String sample(String id) {
        Grid g=studyGrid(id);
        char[] cells=new char[g.size];
        for (int i=0;i<g.size;i++) cells[i]=g.at(i);
        return Carve.render(cells,g.width);
    }

    public static String summarize(String input) {
        String[] lines=input.replace("\r\n","\n").replaceFirst("\\n\\z","").split("\n",-1);
        String[] names={"heap","buckets","junctions"};
        if (lines.length<4 || lines.length>91 || (lines.length-1)%3!=0
                || !lines[0].equals("round\tslot\tmethod\tnanos\tprice"))
            throw new IllegalArgumentException("incomplete timing data");
        int n=(lines.length-1)/3;
        long[][] samples=new long[3][n];
        int expected=-1;
        for (int i=0;i<3*n;i++) {
            String[] f=lines[i+1].split("\t",-1);
            int r=i/3, slot=i%3, method=(r+slot)%3;
            if (f.length!=5 || Integer.parseInt(f[0])!=r || Integer.parseInt(f[1])!=slot
                    || !names[method].equals(f[2])) throw new IllegalArgumentException("invalid rotation");
            long nanos=Long.parseLong(f[3]);
            int price=Integer.parseInt(f[4]);
            if (price<1 || nanos<0 || i>0 && price!=expected) throw new IllegalArgumentException("invalid sample");
            expected=price;
            samples[method][r]=nanos;
        }
        StringBuilder out=new StringBuilder("method\tn\tp50_ns\tp90_ns\tmax_ns");
        for (int m=0;m<3;m++) {
            long[] values=samples[m];
            java.util.Arrays.sort(values);
            out.append('\n').append(names[m]).append('\t').append(n).append('\t')
                    .append(values[(n-1)/2]).append('\t').append(values[(9*n-1)/10]).append('\t').append(values[n-1]);
        }
        return out.toString();
    }
}
