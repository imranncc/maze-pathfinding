package maze;

import static maze.Checks.*;

final class CrossoverTest {
    public static void main(String[] args) throws Exception {
        eq(new Study.Delta(1,1,0,"open","-"),Study.effect(java.util.Map.of("line","SE","open","S..\n...\n..E")));
        var sample=new java.util.LinkedHashMap<String,String>();
        for (int i=0;i<100;i++) sample.put("seed"+i,Braid.make(6,5,i,40));
        var effect=Study.effect(sample);
        eq(100,effect.wins()+effect.ties()+effect.losses());
        String trap="...E.\n.####\n.S.#.\n.#...\n.....";
        eq(10,Search.guided(new Grid(trap),true,25).settled());
        eq(8,Search.guided(new Grid(trap),false,25).settled());
        eq(new Study.Delta(0,0,1,"-","trap"),Study.effect(java.util.Map.of("trap",trap)));
    }
}
