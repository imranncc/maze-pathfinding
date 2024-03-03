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
        throw new IllegalArgumentException("unknown command or wrong argument count");
    }
}
