package maze;

import static maze.Checks.*;

final class OverlayTest {
    public static void main(String[] args) throws Exception {
        Grid g = new Grid("S..\nE##");
        eq("S*U\nE##", Overlay.draw(g, Marks.solve(g)));
        eq("S9E\n+-+", Overlay.draw(new Grid("S9E\n..."), "RFL2FLF"));
        rejects(() -> Overlay.draw(g, "FRF"));
    }
}
