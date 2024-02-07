package maze;

public final class Runs {
    private Runs() {}

    public record Span(int source, int first, int count, char op) {}
    public static java.util.List<Span> parse(String text) {
        if (text.length() > 3 * Commands.MAX) throw new IllegalArgumentException("input too long");
        var spans = new java.util.ArrayList<Span>();
        int total = 0;
        for (int i = 0; i < text.length();) {
            if (text.charAt(i) == ' ') { i++; continue; }
            int begin = i, n = 0;
            while (i < text.length() && text.charAt(i) >= '0' && text.charAt(i) <= '9') {
                n = n * 10 + text.charAt(i++) - '0';
                if (n == 0 || n > Commands.MAX) throw new IllegalArgumentException("count at " + (begin+1));
            }
            if (i == text.length() || "LRF".indexOf(text.charAt(i)) < 0)
                throw new IllegalArgumentException("instruction at " + (i+1));
            n = Math.max(1,n);
            if (n > Commands.MAX-total) throw new IllegalArgumentException("expansion at " + (begin+1));
            spans.add(new Span(begin+1,total+1,n,text.charAt(i++)));
            total += n;
        }
        if (total == 0) throw new IllegalArgumentException("empty walk");
        return java.util.List.copyOf(spans);
    }
}
