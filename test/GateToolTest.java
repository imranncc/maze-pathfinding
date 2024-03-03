package maze;

import static maze.Checks.*;

final class GateToolTest {
    public static void main(String[] args) throws Exception {
        var file=java.nio.file.Files.createTempFile("gate",".map");
        try {
            String s="###\n   \n###";
            java.nio.file.Files.writeString(file,s);
            String grid=Bench.run("import",file.toString());
            java.nio.file.Files.writeString(file,grid);
            eq(s,Bench.run("export",file.toString()));
            eq("both",Bench.run("direction",file.toString(),"2F"));
            eq(true,Bench.run("locate",file.toString(),"3F").contains("past exit"));
        } finally { java.nio.file.Files.delete(file); }
    }
}
