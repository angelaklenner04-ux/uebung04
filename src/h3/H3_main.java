package h3;

public class H3_main {
    public static void main(String[] args) {

        // beliebige Celsius-Werte
        float celsiusFloat = 14.2f;   // weniger Kommastellen
        double celsiusDouble = 14.2;  // Kommazahl

        // Ergebnisvariablen
        float fahrenheitFloat;
        double fahrenheitDouble;

        // Konvertierung Celsius -> Fahrenheit
        fahrenheitFloat = celsiusFloat * 9f / 5f + 32f;
        fahrenheitDouble = celsiusDouble * 9.0 / 5.0 + 32.0;

        // Ausgabe
        System.out.println("Celsius (float):      " + celsiusFloat);
        System.out.println("Fahrenheit (float):   " + fahrenheitFloat);

        System.out.println("Celsius (double):     " + celsiusDouble);
        System.out.println("Fahrenheit (double):  " + fahrenheitDouble);
    }
}