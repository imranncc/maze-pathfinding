package maze;

import static maze.Checks.*;

final class FieldTest {
    public static void main(String[] args) throws Exception {
        Field f = new Field(new Grid("S9E\n..."));
        eq(1, f.at(1));
        eq(4, f.at(0));
        eq(0, f.at(2));
        eq(-1, new Field(new Grid("S#E")).at(0));
    }
}
