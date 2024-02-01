package maze;

import java.io.IOException;
import java.nio.file.Path;

public final class Lab {
    private Lab() {}

    static String corpus() {
        StringBuilder out = new StringBuilder(Trial.HEADER).append('\n');
        for (int seed : new int[]{7,19,41,83}) {
            for (int pct : new int[]{0,35,100}) {
                Grid base = new Grid(Braid.make(12,8,seed,pct));
                for (int max : new int[]{1,9}) {
                    Grid g = new Grid(Terrain.price(base,seed + 1000, max));
                    out.append(Trial.row("s" + seed + "_p" + pct + "_w" + max,g)).append('\n');
                }
            }
        }
        return out.toString();
    }

    static String run(String... args) throws IOException {
        if (args.length == 1 && args[0].equals("corpus")) return corpus();
        if (args.length == 6 && args[0].equals("generate")) {
            int w = Integer.parseInt(args[1]), h = Integer.parseInt(args[2]);
            long seed = Long.parseLong(args[3]);
            Grid g = new Grid(Braid.make(w,h,seed,Integer.parseInt(args[4])));
            return Terrain.price(g,seed + 1000,Integer.parseInt(args[5])) + "\n";
        }
        if (args.length == 2 && args[0].equals("relative")) return Compass.relative(args[1]) + "\n";
        if (args.length == 3 && args[0].equals("explain") || args.length == 2
                && (args[0].equals("choices") || args[0].equals("trial") || args[0].equals("wall"))) {
            Grid g = new Grid(Inspect.read(Path.of(args[1]),3 * Grid.LIMIT));
            return switch (args[0]) {
                case "explain" -> Regret.explain(g,args[2]) + "\n";
                case "wall" -> Cycle.follow(g) + "\n";
                case "choices" -> {
                    Choices c = Choices.analyze(g);
                    yield "moves=" + c.moves() + " paths=" + c.paths() + "\n" + c.map() + "\n";
                }
                default -> Trial.HEADER + "\n" + Trial.row("input",g) + "\n";
            };
        }
        throw new IllegalArgumentException("usage: corpus | generate COLS ROWS SEED PERCENT MAX"
                + " | relative NESW | choices MAP | trial MAP | wall MAP | explain MAP ROUTE");
    }

    public static void main(String[] args) {
        try { System.out.print(run(args)); }
        catch (NumberFormatException e) { System.err.println("expected decimal number"); System.exit(2); }
        catch (IllegalArgumentException e) { System.err.println(e.getMessage()); System.exit(2); }
        catch (IOException e) { System.err.println("cannot read map"); System.exit(3); }
    }
}
