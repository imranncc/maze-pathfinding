package maze;

import static maze.Checks.*;

final class CommandsTest {
    public static void main(String[] args) throws Exception {
        eq("12F2LR", Commands.compact("10F FF LLR"));
        eq("FFR", Commands.expand("2F R"));
        for (String bad : new String[]{"", "0F", "02F", "3", "1 2F", "999999999999F", "786432FR", "X"})
            rejects(() -> Commands.expand(bad));
    }
}
