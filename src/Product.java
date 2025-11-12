public class Product {
    // Attributs
    private int id;
    private String name;
    private double price;

    // Constructeur paramétré
    public Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    // Méthode pour afficher les informations du produit
    public void displayProduct() {
        System.out.println("ID : " + id);
        System.out.println("Nom : " + name);
        System.out.println("Prix : " + price + " MAD");
    }

    // Programme principal pour tester
    public static void main(String[] args) {
        Product p1 = new Product(101, "Laptop", 8500.0);
        p1.displayProduct();
    }
}
