package p3;

public class P3_main {
    public static void main(String[] args) {
    	
        boolean x, y;

        // (a)
        x = true;  y = true;
        System.out.println(x + "\t" + y + "\t" + (!(x != y && x == y)) + "\t" + (x || true) + "\t" + (x && false) + "\t" + ((x && !y) || (!x)));

        // (b)
        x = true;  y = false;
        System.out.println(x + "\t" + y + "\t" + (!(x != y && x == y)) + "\t" + (x || true) + "\t" + (x && false) + "\t" + ((x && !y) || (!x)));

        // (c)
        x = false; y = true;
        System.out.println(x + "\t" + y + "\t" + (!(x != y && x == y)) + "\t" + (x || true) + "\t" + (x && false) + "\t" + ((x && !y) || (!x)));

        // (d)
        x = false; y = false;
        System.out.println(x + "\t" + y + "\t" + (!(x != y && x == y)) + "\t" + (x || true) + "\t" + (x && false) + "\t" + ((x && !y) || (!x)));
    }
}
// "\t" = Abstand/Spalten-macher 