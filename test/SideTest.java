package maze;

import static maze.Checks.*;

final class SideTest {
    public static void main(String[] args) throws Exception {
        eq("###\nS.E\n###", Gates.parse("###\r\n   \r\n###\r\n"));
        for (String s : new String[]{"###\n   \n  #\n###"," ##\n   \n###","###\n  \n###","###\n \t \n###"})
            rejects(() -> Gates.parse(s));
    }
}
