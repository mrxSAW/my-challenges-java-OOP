public class Movie {
    // Attributes
    private String title;
    private double rating;

    // Constructor to set values
    public Movie(String title, double rating) {
        this.title = title;
        this.rating = rating;
    }

    // Method to display rating message
    public void displayRating() {
        System.out.println("Movie: " + title);
        System.out.println("Rating: " + rating);

        if (rating > 8) {
            System.out.println("Review: Excellent");
        } else if (rating >= 5) {
            System.out.println("Review: Good");
        } else {
            System.out.println("Review: Poor");
        }
    }

    // Main method to test the class
    public static void main(String[] args) {
        Movie m1 = new Movie("Inception", 9.0);
        m1.displayRating();

        System.out.println();

        Movie m2 = new Movie("Jumanji", 6.5);
        m2.displayRating();

        System.out.println();

        Movie m3 = new Movie("Cats", 3.2);
        m3.displayRating();
    }
}
