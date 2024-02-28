package maze;

import static maze.Checks.*;

final class GraphOracleTest {
    public static void main(String[] args) throws Exception {
        for (int seed = 0; seed < 240; seed++) {
            var random = new java.util.Random(seed);
            int start = seed%12, end = (start+1+seed%11)%12;
            char[] map = new char[12];
            for (int i = 0; i < 12; i++) map[i] = random.nextInt(3)==0 ? '#' : (char)('1'+random.nextInt(9));
            map[start]='S';
            map[end]='E';
            Grid g = new Grid(Carve.render(map,4));
            for (int mode = 0; mode < 3; mode++) {
                int[][] matrix = new int[12][12];
                for (int i = 0; i < 12; i++) for (int j = 0; j < 12; j++) {
                    matrix[i][j] = i==j ? 0 : 999;
                    if (Math.abs(i/4-j/4)+Math.abs(i%4-j%4)!=1) continue;
                    if (mode == 2) matrix[i][j] = map[j]=='#' ? 1 : 0;
                    else if (map[i]!='#' && map[j]!='#')
                        matrix[i][j] = mode==0 || map[j]>'9' ? 1 : map[j]-'0';
                }
                for (int k=0;k<12;k++) for (int i=0;i<12;i++) for (int j=0;j<12;j++)
                    matrix[i][j] = Math.min(matrix[i][j],matrix[i][k]+matrix[k][j]);
                int expected = matrix[start][end];
                if (mode == 2) {
                    Search.Repair repair = Search.connect(g);
                    eq(expected,repair.openings());
                    Grid repaired = new Grid(repair.drawing());
                    eq(g.width,repaired.width);
                    eq(g.size,repaired.size);
                    int changed = 0;
                    for (int p = 0; p < map.length; p++) {
                        if (repaired.at(p) == map[p]) continue;
                        eq('#',map[p]);
                        eq('.',repaired.at(p));
                        changed++;
                    }
                    eq(expected,changed);
                    eq(true,Fewest.solve(repaired)!=null);
                } else if (mode == 0) {
                    String path = Search.meet(g);
                    eq(expected,path==null ? 999 : Replay.verify(g,path).moves());
                } else {
                    Field field = new Field(g);
                    for (int p = 0; p < map.length; p++) {
                        int remaining = matrix[p][end];
                        eq(remaining == 999 ? -1 : remaining,field.at(p));
                    }
                    for (String path : new String[]{Search.buckets(g),Search.junctions(g).route()})
                        eq(expected,path==null ? 999 : Replay.verify(g,path).cost());
                    for (boolean deep : new boolean[]{true,false})
                        eq(expected==999 ? -1 : expected,Search.guided(g,deep,g.size).cost());
                }
            }
        }
    }
}
