public class Rectangle {
    // Attributs
    private double length;
    private double width;

    // Constructeur avec deux paramètres
    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    // Méthode pour calculer l'aire
    public double calculateArea() {
        return length * width;
    }

    // Méthode pour afficher les dimensions et l'aire
    public void display() {
        System.out.println("Longueur : " + length);
        System.out.println("Largeur : " + width);
        System.out.println("Aire : " + calculateArea());
    }

    // Programme principal pour tester
    public static void main(String[] args) {
        Rectangle r1 = new Rectangle(10.0, 5.0);
        r1.display();
    }
}
