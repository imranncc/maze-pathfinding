package maze;

import static maze.Checks.*;

final class GrammarTest {
    public static void main(String[] args) throws Exception {
        var grammar = java.util.regex.Pattern.compile(" *(?:([1-9][0-9]*)?[FLR] *)+");
        int checked = 0;
        for (int length = 0, n = 1; length <= 5; length++, n *= 7) {
            for (int i = 0; i < n; i++) {
                StringBuilder b = new StringBuilder();
                int k = i;
                for (int j = 0; j < length; j++, k /= 7) b.append(" 02FLRX".charAt(k%7));
                String text = b.toString();
                if (grammar.matcher(text).matches()) {
                    StringBuilder decoded = new StringBuilder();
                    for (Runs.Span s : Runs.parse(text)) decoded.append((""+s.op()).repeat(s.count()));
                    eq(Commands.expand(text),decoded.toString());
                } else {
                    rejects(() -> Runs.parse(text));
                    rejects(() -> Commands.expand(text));
                }
                checked++;
            }
        }
        eq(19608,checked);
    }
}
