package maze;

public final class Commands {
    public static final int MAX = Grid.LIMIT * 12;
    private Commands() {}

    public static String expand(String input) {
        if (input.length() > MAX * 3) throw new IllegalArgumentException("input too long");
        StringBuilder out = new StringBuilder();
        int count = 0;
        for (char c : input.toCharArray()) {
            if (c == ' ' && count == 0) continue;
            if (c >= '0' && c <= '9') {
                count = count * 10 + c - '0';
                if (count == 0 || count > MAX) throw new IllegalArgumentException("invalid count");
            } else {
                if ("FLR".indexOf(c) < 0) throw new IllegalArgumentException("expected F, L or R");
                int n = Math.max(1, count);
                if (out.length() + n > MAX) throw new IllegalArgumentException("route too long");
                out.append(String.valueOf(c).repeat(n));
                count = 0;
            }
        }
        if (count != 0 || out.isEmpty()) throw new IllegalArgumentException("incomplete route");
        return out.toString();
    }

    public static String compact(String input) {
        String raw = expand(input);
        StringBuilder out = new StringBuilder();
        for (int i = 0, j; i < raw.length(); i = j) {
            j = i + 1;
            while (j < raw.length() && raw.charAt(j) == raw.charAt(i)) j++;
            if (j > i + 1) out.append(j - i);
            out.append(raw.charAt(i));
        }
        return out.toString();
    }
}
