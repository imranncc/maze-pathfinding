package maze;

import static maze.Checks.*;

final class ReturnTripTest {
    public static void main(String[] args) throws Exception {
        Grid g = new Grid("S.\n#E");
        eq("RFLF",Gates.back(g,"FRF"));
        rejects(() -> Gates.back(new Grid("S.E"),"F2RF2R2F"));
    }
}
