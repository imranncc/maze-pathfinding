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
}
