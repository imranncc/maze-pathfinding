package maze;

final class Walk {
    private int facing;
    private final StringBuilder raw = new StringBuilder();

    void step(int direction) {
        switch ((direction - facing + 4) % 4) {
            case 1 -> raw.append('R');
            case 2 -> raw.append("RR");
            case 3 -> raw.append('L');
        }
        raw.append('F');
        facing = direction;
    }

    String route() { return Commands.compact(raw.toString()); }
}
