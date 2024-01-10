package maze;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public final class Main {
    private Main() {}

    static String run(String... args) throws IOException {
        if (!(args.length == 2 && args[0].equals("compare")
                || args.length == 3 && (args[0].equals("verify") || args[0].equals("draw"))))
            throw new IllegalArgumentException("usage: compare MAP | verify MAP ROUTE | draw MAP ROUTE");
        Path file = Path.of(args[1]);
        if (!Files.isRegularFile(file)) throw new IOException("regular file required");
        byte[] bytes;
        try (var in = Files.newInputStream(file)) {
            bytes = in.readNBytes(3 * Grid.LIMIT + 1);
        }
        Grid grid = new Grid(new String(bytes, StandardCharsets.US_ASCII));
        if (args[0].equals("compare")) return Compare.table(grid);
        if (args[0].equals("draw")) return Overlay.draw(grid, args[2]) + "\n";
        Replay r = Replay.verify(grid, args[2]);
        return "valid moves=" + r.moves() + " turns=" + r.turns() + " cost=" + r.cost() + "\n";
    }

    public static void main(String[] args) {
        try {
            System.out.print(run(args));
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
            System.exit(2);
        } catch (IOException e) {
            System.err.println("cannot read map");
            System.exit(3);
        }
    }
}
