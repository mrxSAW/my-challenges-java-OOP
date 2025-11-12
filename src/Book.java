public class Book {
    // Attributes
    private String title;
    private String author;
    private double price;

    // Constructor for initialization
    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    // Method to display book information
    public void display() {
        System.out.println("Title : " + title);
        System.out.println("Author: " + author);
        System.out.println("Price : $" + price);
        System.out.println("------------------------");
    }

    // Main method to test with 3 book objects
    public static void main(String[] args) {
        Book book1 = new Book("1984", "George Orwell", 15.99);
        Book book2 = new Book("To Kill a Mockingbird", "Harper Lee", 12.49);
        Book book3 = new Book("The Great Gatsby", "F. Scott Fitzgerald", 10.75);

        book1.display();
        book2.display();
        book3.display();
    }
}
