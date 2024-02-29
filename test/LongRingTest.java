package maze;

import static maze.Checks.*;

final class LongRingTest {
    public static void main(String[] args) throws Exception {
        char[] cells=new char[65536];
        java.util.Arrays.fill(cells,'#');
        for (int i=0;i<256;i++) {
            cells[i]=cells[65280+i]=cells[i*256]=cells[i*256+255]='.';
        }
        cells[0]='S';
        cells[65535]='E';
        for (int n=0;n<2;n++) {
            Grid g=new Grid(Carve.render(cells,256));
            eq(2L,Choices.analyze(g).paths());
            eq(2L-n,Search.cheapestCount(g));
            eq(510,Replay.verify(g,Search.junctions(g).route()).cost());
            eq(510,Replay.verify(g,Search.meet(g)).moves());
            eq(0,Network.cuts(g).size());
            cells[1]='9';
        }
    }
}
