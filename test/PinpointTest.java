package maze;

import static maze.Checks.*;

final class PinpointTest {
    public static void main(String[] args) throws Exception {
        eq(new Runs.Stop("blocked",5,3,7,2),Runs.locate(new Grid("S..#E"),"4L  9F"));
        eq(new Runs.Stop("past exit",1,3,3,2),Runs.locate(new Grid("S.E"),"3F"));
        eq("valid",Runs.locate(new Grid("SE"),"786428RF").status());
    }
}
