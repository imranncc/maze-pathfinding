package maze;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.charset.StandardCharsets;

public final class Inspect {
    private Inspect() {}

    static String read(Path file, int limit) throws IOException {
        if (!Files.isRegularFile(file)) throw new IOException("regular file required");
        try (var input = Files.newInputStream(file)) {
            byte[] data = input.readNBytes(limit + 1);
            if (data.length > limit) throw new IllegalArgumentException("file too large");
            return new String(data, StandardCharsets.US_ASCII);
        }
    }

    public static Trace check(Path map, Path file) throws IOException {
        Grid g = new Grid(read(map, 3 * Grid.LIMIT));
        String route = read(file, Commands.MAX * 3 + 2).replaceFirst("\\r?\\n\\z", "");
        return Trace.inspect(g, route);
    }

    public static void main(String[] args) {
        try {
            if (args.length != 2) throw new IllegalArgumentException("usage: Inspect MAP ROUTE_FILE");
            Trace result = check(Path.of(args[0]), Path.of(args[1]));
            System.out.println(result);
            if (!result.status().equals("valid")) System.exit(1);
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
            System.exit(2);
        } catch (IOException e) {
            System.err.println("cannot read regular file");
            System.exit(3);
        }
    }
}
