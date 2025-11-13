package p2;

public class P2_main {
    public static void main(String[] args) {
    	
    	
    	//Typumwandlungen und Ausdrücke
    	
        int a = 3, b = 5, c = 6;  // int = ganze Zahlen
        double x = 1.5, y = 2.3;  // double = Komma Zahlen
        int intResult;
        double doubleResult;

        // (a)
        intResult = c - a * 3;           // richtig
        System.out.println("(a) intResult = " + intResult);

        // (b)
        intResult = c / b;      
        System.out.println("(b) intResult = " + intResult);
        doubleResult = (double) c / b;  // mach aus c zuerst eine Kommazahl bevor du teilst
        System.out.println("(b) Korrektur: " + doubleResult);
        
        // (c)
        intResult = a + b / c;     
        System.out.println("(c) intResult = " + intResult);
        doubleResult = a + (double) b / c; 
        System.out.println("(c) Korrektur: " + doubleResult);
        
        // (d)
        doubleResult = c / b;
        System.out.println("(d) doubleResult = " + doubleResult);
        doubleResult = (double) c / b;  // mach aus c zuerst eine Kommazahl bevor du teilst
        System.out.println("(d) Korrektur: " + doubleResult);

        // (e)
        doubleResult = c + a / b;
        System.out.println("(e) doubleResult = " + doubleResult);
        doubleResult = c + (double) a / b; 
        System.out.println("(e) Korrektur: " + doubleResult);
        
        // (f)
        doubleResult = x + y * b;    // richtig 
        System.out.println("(f) doubleResult = " + doubleResult);
    }
}
