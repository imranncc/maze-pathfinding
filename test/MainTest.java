package maze;

import static maze.Checks.*;

final class MainTest {
    public static void main(String[] args) throws Exception {
        var file = java.nio.file.Files.createTempFile("terrain", ".txt");
        try {
            try {
                Main.run("compare", file.getParent().toString());
                throw new AssertionError("directory accepted as a map");
            } catch (java.io.IOException invalid) {
                eq("regular file required", invalid.getMessage());
            }
            java.nio.file.Files.writeString(file, "SE");
            eq("valid moves=1 turns=0 cost=1\n", Main.run("verify", file.toString(), "F"));
            try {
                Main.run("verify", file.toString(), "L");
                throw new AssertionError();
            } catch (IllegalArgumentException expected) { eq("exit not reached", expected.getMessage()); }
            java.nio.file.Files.writeString(file, "S" + ".".repeat(200000) + "E");
            try {
                Main.run("compare", file.toString());
                throw new AssertionError();
            } catch (IllegalArgumentException expected) { eq("map too large", expected.getMessage()); }
        } finally { java.nio.file.Files.delete(file); }
        try {
            Main.run("compare", file.toString());
            throw new AssertionError();
        } catch (java.io.IOException expected) { /* missing input */ }
    }
}
