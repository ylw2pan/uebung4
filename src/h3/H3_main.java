package h3;

public class H3_main {
    public static void main(String[] args) {
        float celsiusFloat = 14.2f;
        float  fahrenheitFloat = 20.6f;
        double celsiusDouble = 14.2;
        double fahrenheitDouble = 20.6;
    
        fahrenheitFloat = (celsiusFloat * 9 / 5) + 32;
        fahrenheitDouble = (celsiusDouble * 9 / 5) + 32;

        System.out.println("Fahrenheit (float): " + fahrenheitFloat);
        System.out.println("Fahrenheit (double): " + fahrenheitDouble);


    }
}