package maze;

public final class Sites {
    private Sites() {}

    private static char[] floor(int w,int h) {
        if (w < 2 || h < 2 || (long)w*h > Grid.LIMIT) throw new IllegalArgumentException("site size");
        char[] cells = new char[w*h];
        java.util.Arrays.fill(cells,'#');
        return cells;
    }
    public static String warehouse(int aisles,int height,int toll) {
        if (aisles < 2 || aisles > Grid.LIMIT/2 || height < 5 || height%2 == 0 || toll < 1 || toll > 9)
            throw new IllegalArgumentException("aisles, odd height or toll");
        int w = aisles*2-1, center = height/2;
        char[] cells = floor(w,height);
        for (int i=0;i<cells.length;i++) {
            int y = i/w;
            if (i%w%2==0 || y==0 || y==height-1) cells[i]='.';
            else if (y==center) cells[i]=(char)('0'+toll);
        }
        cells[center*w]='S';
        cells[center*w+w-1]='E';
        return Carve.render(cells,w);
    }

    public static String snake(int width,int runs) {
        if (runs < 2 || runs > Grid.LIMIT/2) throw new IllegalArgumentException("runs");
        char[] cells = floor(width,2*runs-1);
        for (int i=0;i<runs;i++) {
            int row = 2*i*width;
            java.util.Arrays.fill(cells,row,row+width,'.');
            if (i+1 < runs) cells[row+width+(i%2==0 ? width-1 : 0)]='.';
        }
        cells[0]='S';
        cells[cells.length-(runs%2==0 ? width : 1)]='E';
        return Carve.render(cells,width);
    }

    public static String courts(int radius,int doors) {
        if (radius < 2 || radius > 127 || doors < 0 || doors > 2) throw new IllegalArgumentException("court size or doors");
        int w = 2*radius+1;
        char[] cells = floor(w,w);
        java.util.Arrays.fill(cells,'.');
        for (int y=0;y<w;y++) cells[y*w+radius]='#';
        if (doors >= 1) cells[w+radius]='.';
        if (doors == 2) cells[(w-2)*w+radius]='.';
        cells[radius*w]='S';
        cells[radius*w+w-1]='E';
        return Carve.render(cells,w);
    }

    private static int root(int[] parents,int x) {
        while (parents[x]>=0) x=parents[x];
        return x;
    }
    public static String tree(int cols,int rows,long seed) {
        if (cols<1 || rows<1 || cols>Grid.LIMIT || rows>Grid.LIMIT || cols==1 && rows==1)
            throw new IllegalArgumentException("room count");
        int w=2*cols+1;
        char[] cells = floor(w,2*rows+1);
        int[] parent = new int[rows*cols];
        java.util.Arrays.fill(parent,-1);
        var walls = new java.util.ArrayList<Integer>();
        for (int i=0;i<parent.length;i++) {
            int p=(2*(i/cols)+1)*w+2*(i%cols)+1;
            cells[p]='.';
            if (i%cols!=0) walls.add(p-1);
            if (i>=cols) walls.add(p-w);
        }
        java.util.Collections.shuffle(walls,new java.util.Random(seed));
        for (int p : walls) {
            int b=(p/w/2)*cols+(p%w/2);
            int a=b-(p%w%2==0 ? 1 : cols);
            int x=root(parent,a), y=root(parent,b);
            if (x==y) continue;
            if (parent[x]>parent[y]) { int swap=x; x=y; y=swap; }
            parent[x]+=parent[y];
            parent[y]=x;
            cells[p]='.';
        }
        cells[w+1]='S';
        cells[cells.length-w-2]='E';
        return Carve.render(cells,w);
    }

    public static Grid close(Grid g, int... positions) {
        char[] cells = new char[g.size];
        for (int i=0;i<g.size;i++) cells[i]=g.at(i);
        for (int p : positions) {
            if (p<0 || p>=g.size || p==g.start || p==g.end || cells[p]=='#')
                throw new IllegalArgumentException("invalid closure");
            cells[p]='#';
        }
        return new Grid(Carve.render(cells,g.width));
    }

    public record Impact(int cell, boolean disconnected, int extra) {}
    public static java.util.List<Impact> risks(Grid g) {
        String route = Cheapest.solve(g);
        if (route==null) throw new IllegalArgumentException("unreachable");
        Replay r = Replay.verify(g,route);
        if ((long)r.moves()*g.size>2000000) throw new IllegalArgumentException("outage sweep too large");
        var risks = new java.util.ArrayList<Impact>();
        for (int i=1;i<r.moves();i++) {
            int p=r.cells().get(i);
            int after=Network.afterClosure(g,p);
            if (after<0 || after>r.cost()) risks.add(new Impact(p,after<0,after<0 ? 0 : after-r.cost()));
        }
        risks.sort(java.util.Comparator.comparing(Impact::disconnected).reversed()
                .thenComparingInt(x -> -x.extra()).thenComparingInt(Impact::cell));
        return java.util.List.copyOf(risks);
    }

    public static int divert(int aisles,int height) {
        for (int toll=1;toll<=9;toll++) {
            Grid g = new Grid(warehouse(aisles,height,toll));
            int direct=Replay.verify(g,(g.width-1)+"F").cost();
            if (direct>new Field(g).at(g.start)) return toll;
        }
        return 0;
    }
}
