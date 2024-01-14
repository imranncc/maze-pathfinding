package maze;

import static maze.Checks.*;

final class CodecTest {
    public static void main(String[] args) throws Exception {
        int checked = 0;
        for (int length = 1, count = 3; length <= 8; length++, count *= 3) {
            for (int value = 0; value < count; value++) {
                StringBuilder raw = new StringBuilder();
                int v = value;
                for (int n = 0; n < length; n++, v /= 3) raw.append("LRF".charAt(v % 3));
                String compact = Commands.compact(raw.toString());
                eq(raw.toString(), Commands.expand(compact));
                eq(compact, Commands.compact(compact));
                checked++;
            }
        }
        eq(9840, checked);
        eq(Commands.MAX, Commands.expand(Commands.MAX + "F").length());
        rejects(() -> Commands.expand(Commands.MAX + "F L"));
        rejects(() -> Commands.expand("١F"));
        rejects(() -> Commands.expand("12\tF"));
    }
}
