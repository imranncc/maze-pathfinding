package maze;

import static maze.Checks.*;

final class ExportTest {
    public static void main(String[] args) throws Exception {
        String s = "####\n   #\n##  \n####";
        eq(s,Gates.drawing(new Grid(Gates.parse(s))));
        for (String bad : new String[]{"###\nS9E\n###","###\nE.S\n###","###\nS.E\n..#\n###"})
            rejects(() -> Gates.drawing(new Grid(bad)));
    }
}
