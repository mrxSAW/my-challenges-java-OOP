public class Car {
    // Attributs
    private String brand;
    private String model;
    private int year;

    // Constructeur par défaut
    public Car() {
        this.brand = "Unknown";
        this.model = "Unknown";
        this.year = 0;
    }

    // Constructeur paramétré
    public Car(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;
    }

    // Méthode pour afficher les détails
    public void displayCar() {
        System.out.println("Marque : " + brand);
        System.out.println("Modèle : " + model);
        System.out.println("Année : " + year);
    }

    // Programme principal pour tester
    public static void main(String[] args) {
        // Voiture avec constructeur par défaut
        Car car1 = new Car();
        car1.displayCar();

        System.out.println("-----");

        // Voiture avec constructeur paramétré
        Car car2 = new Car("Toyota", "Corolla", 2022);
        car2.displayCar();
    }
}
