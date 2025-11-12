public class Student {
    // Attributs
    private String name;
    private int age;
    private String grade;

    // Constructeur
    public Student(String name, int age, String grade) {
        this.name = name;
        this.age = age;
        this.grade = grade;
    }

    // Méthode pour afficher les informations
    public void displayInfo() {
        System.out.println("Nom : " + name);
        System.out.println("Âge : " + age);
        System.out.println("Note : " + grade);
    }

    // Programme principal pour tester
    public static void main(String[] args) {
        Student s1 = new Student("Ali", 20, "A");
        s1.displayInfo();
    }
}
