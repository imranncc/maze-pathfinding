package maze;

import static maze.Checks.*;

final class RepriceTest {
    public static void main(String[] args) throws Exception {
        eq(4,Sites.divert(5,9));
        eq(0,Sites.divert(2,15));
        for (int n=2;n<=10;n++) for (int h=5;h<=17;h+=2) {
            int first = (h-1)/(n-1)+2;
            eq(first<=9 ? first : 0,Sites.divert(n,h));
        }
    }
}
