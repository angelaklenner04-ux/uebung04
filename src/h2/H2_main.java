package h2;

public class H2_main {
    public static void main(String[] args) {

        int input = 11;
        boolean x, y, a, b, c;

        // x bestimmen 
        switch (input) {
            case 10:
            case 11:
                x = true;
                break;
            default:
                x = false;
                break;
        }
        // y bestimmen 
        switch (input) {
            case 1:
            case 11:
                y = true;
                break;
            default:
                y = false;
                break;
        }
        // a, b, c berechnen 
        a = x && y; //a true wenn E1 und E2 erfüllt sind
        b = x || (x != y);   // b ist true wenn x true ist oder wenn x und y unterschiedlich sind
        c = (!y); // nach Tabelle: y = true -> c = false, y = false -> c = true
        
        // Ausgabe
        System.out.println("input = " + input);
        System.out.println("x = " + x);
        System.out.println("y = " + y);
        System.out.println("a = " + a);
        System.out.println("b = " + b);
        System.out.println("c = " + c);
    }
}
