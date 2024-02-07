package maze;

import static maze.Checks.*;

final class EitherTest {
    public static void main(String[] args) throws Exception {
        eq("both",Gates.classify(new Grid("S.E"),"2F"));
        Grid g = new Grid("S.\n#E");
        eq("east",Gates.classify(g,"FRF"));
        eq("west",Gates.classify(g,"RFLF"));
        eq("neither",Gates.classify(g,"F"));
        rejects(() -> Gates.classify(g,"3"));
    }
}
