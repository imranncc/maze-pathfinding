package maze;

public final class Compass {
    private Compass() {}
    private static final String DIRECTIONS = "ESWN";

    public static String relative(String directions) {
        if (directions.length() > Commands.MAX) throw new IllegalArgumentException("too many steps");
        Walk walk = new Walk();
        for (char c : directions.toCharArray()) {
            int d = DIRECTIONS.indexOf(c);
            if (d < 0) throw new IllegalArgumentException("expected E, S, W or N");
            walk.step(d);
        }
        return walk.route();
    }

    public static String cardinal(String route) {
        int heading = 0;
        StringBuilder out = new StringBuilder();
        for (char op : Commands.expand(route).toCharArray()) {
            if (op == 'F') out.append(DIRECTIONS.charAt(heading));
            else heading = Math.floorMod(heading + (op == 'R' ? 1 : -1), 4);
        }
        return out.toString();
    }
}
