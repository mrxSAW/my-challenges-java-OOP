public class Temperature {
    // Attribute
    private double celsius;

    // Constructor
    public Temperature(double celsius) {
        this.celsius = celsius;
    }

    // Method convert Celsius to Fahrenheit
    public double toFahrenheit() {
        return (celsius * 9 / 5) + 32;
    }

    // Method  display
    public void display() {
        System.out.println("Temperature in Celsius   : " + celsius);
        System.out.println("Temperature in Fahrenheit: " + toFahrenheit());
    }

    // Main method
    public static void main(String[] args) {
        Temperature temp1 = new Temperature(25.0);
        temp1.display();

        System.out.println();

        Temperature temp2 = new Temperature(-5.0);
        temp2.display();
    }
}

