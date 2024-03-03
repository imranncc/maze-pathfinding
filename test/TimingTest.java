package maze;

import static maze.Checks.*;

final class TimingTest {
    public static void main(String[] args) throws Exception {
        Grid g=new Grid("S9E\n...");
        var slots=new java.util.HashSet<String>();
        for (String row : Study.timing(g,3).lines().skip(1).toList()) {
            String[] f=row.split("\t");
            slots.add(f[1]+f[2]);
            eq(true,Long.parseLong(f[3])>=0);
            eq("4",f[4]);
        }
        eq(9,slots.size());
        rejects(() -> Study.timing(g,31));
    }
}
