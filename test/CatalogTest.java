package maze;

import static maze.Checks.*;

final class CatalogTest {
    public static void main(String[] args) throws Exception {
        var cases=Study.cases();
        eq(30,cases.size());
        eq(cases,Study.cases());
        for (String id : cases.keySet()) if (id.startsWith("union_")) {
            var g=Network.shape(new Grid(cases.get(id)));
            eq(g,Network.shape(new Grid(cases.get(id.replace("union","depth")))));
            eq(true,Network.shape(new Grid(cases.get(id.replace("union","loops")))).cycles()>0);
        }
        eq(31L,Study.run().lines().count());
    }
}
