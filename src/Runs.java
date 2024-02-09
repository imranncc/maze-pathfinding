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

    public record Stop(String status, int source, int occurrence, int command, int cell) {}
    public static Stop locate(Grid g, String text) {
        int p = g.start, d = 0, total = 0;
        for (Span s : parse(text)) {
            if (p == g.end) return new Stop("past exit",s.source(),1,s.first(),p);
            total += s.count();
            if (s.op() != 'F') {
                d = Math.floorMod(d + (s.op() == 'R' ? s.count() : -s.count()),4);
                continue;
            }
            for (int j = 0; j < s.count(); j++) {
                int next = g.next(p,d);
                if (p == g.end || next < 0) return new Stop(p == g.end ? "past exit" : "blocked",
                        s.source(),j+1,s.first()+j,p);
                p = next;
            }
        }
        return new Stop(p == g.end ? "valid" : "unfinished",0,0,total,p);
    }

    public static String slice(String text, int first, int last) {
        if (first < 1 || first > last) throw new IllegalArgumentException("invalid interval");
        StringBuilder out = new StringBuilder();
        int end = 0;
        for (Span s : parse(text)) {
            end = s.first()+s.count()-1;
            int n = Math.min(end,last)-Math.max(first,s.first())+1;
            if (n <= 0) continue;
            if (n > 1) out.append(n);
            out.append(s.op());
        }
        if (last > end) throw new IllegalArgumentException("interval exceeds route");
        return out.toString();
    }

    public static int difference(String a, String b) {
        var left = parse(a);
        var right = parse(b);
        int i = 0, j = 0, p = 1;
        while (i < left.size() && j < right.size()) {
            Span x = left.get(i), y = right.get(j);
            if (x.op() != y.op()) return p;
            int endX = x.first()+x.count(), endY = y.first()+y.count();
            p = Math.min(endX,endY);
            if (p == endX) i++;
            if (p == endY) j++;
        }
        return i == left.size() && j == right.size() ? 0 : p;
    }
}
