package maze;

import static maze.Checks.*;

final class SingleFaultTest {
    public static void main(String[] args) throws Exception {
        for (String text : new String[]{Sites.tree(4,3,9),Sites.warehouse(4,5,2),Sites.courts(3,2)}) {
            Grid base = new Grid(text);
            var cuts = Network.cuts(base);
            int initial = new Field(base).at(base.start);
            char[] raw = text.replace("\n","").toCharArray();
            for (int p=0;p<raw.length;p++) if (p!=base.start && p!=base.end) {
                char old=raw[p];
                raw[p]=old=='#' ? '.' : '#';
                Grid edit=new Grid(Carve.render(raw,base.width));
                raw[p]=old;
                int price=new Field(edit).at(edit.start);
                eq(cuts.contains(p),price<0);
                if (price<0) continue;
                eq(true,old=='#' ? price<=initial : price>=initial);
                eq(price,Replay.verify(edit,Search.junctions(edit).route()).cost());
            }
        }
    }
}
