package maze;

import static maze.Checks.*;

final class QuantilesTest {
    public static void main(String[] args) throws Exception {
        String input="round\tslot\tmethod\tnanos\tprice\n0\t0\theap\t99\t4\n0\t1\tbuckets\t3\t4\n0\t2\tjunctions\t4\t4"
                +"\n1\t0\tbuckets\t1\t4\n1\t1\tjunctions\t4\t4\n1\t2\theap\t2\t4";
        eq(true,Bench.summarize(input).contains("heap\t2\t2\t99\t99"));
        rejects(() -> Bench.summarize(input.substring(0,input.lastIndexOf('\n'))));
        eq(Bench.summarize(input),Bench.summarize((input+"\n").replace("\n","\r\n")));
        rejects(() -> Bench.summarize(input+"\n\n"));
        rejects(() -> Bench.summarize(input+"\r"));
        rejects(() -> Bench.summarize(input+"5"));
        rejects(() -> Bench.summarize(input.replace("buckets","heap")));
    }
}
