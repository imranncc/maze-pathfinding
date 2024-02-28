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
}
