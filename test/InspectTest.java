package maze;

import static maze.Checks.*;

final class InspectTest {
    public static void main(String[] args) throws Exception {
        var map = java.nio.file.Files.createTempFile("grid", ".map");
        var file = java.nio.file.Files.createTempFile("walk", ".txt");
        try {
            java.nio.file.Files.writeString(map, "SE");
            java.nio.file.Files.writeString(file, "R".repeat(160000) + "F\r\n");
            eq("valid", Inspect.check(map, file).status());
            for (String bad : new String[]{"F\n\n", "", "F".repeat(Commands.MAX * 3 + 3)}) {
                java.nio.file.Files.writeString(file, bad);
                try { Inspect.check(map, file); throw new AssertionError(); }
                catch (IllegalArgumentException expected) { /* rejected */ }
            }
        } finally {
            java.nio.file.Files.delete(file);
            java.nio.file.Files.delete(map);
        }
    }
}
