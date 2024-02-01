package maze;

import static maze.Checks.*;

final class CorpusTest {
    public static void main(String[] args) throws Exception {
        String report = Lab.run("corpus");
        eq(java.nio.file.Files.readString(java.nio.file.Path.of("examples/results.tsv")), report);
        eq(java.nio.file.Files.readString(java.nio.file.Path.of("examples/seed.map")),
                Lab.run("generate","5","3","19","35","9"));
        int[] plain = new int[2], guided = new int[2];
        int extra = 0, larger = 0;
        for (String line : report.lines().skip(1).toList()) {
            String[] fields = line.split("\t");
            int group = fields[0].endsWith("_w1") ? 0 : 1;
            plain[group] += Integer.parseInt(fields[9]);
            guided[group] += Integer.parseInt(fields[10]);
            if (group == 1) extra += Integer.parseInt(fields[12]) - Integer.parseInt(fields[11]);
            if (Integer.parseInt(fields[14]) > Integer.parseInt(fields[13])) larger++;
        }
        eq(2371,plain[0]);
        eq(796,guided[0]);
        eq(2339,plain[1]);
        eq(2277,guided[1]);
        eq(20,extra);
        eq(18,larger);
    }
}
