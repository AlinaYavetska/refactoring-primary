package example;

import java.util.List;

import static example.Movie.PriceCategory.*;

/**
 * Demo application showing the video rental system with multiple movie genres.
 */
public class Main {
    // Movies of different genres
    public static final Movie RAMBO = new Movie("Rambo", REGULAR);
    public static final Movie AVATAR = new Movie("Avatar 2", NEW_RELEASE);
    public static final Movie FINDING_NEMO = new Movie("Finding Nemo", CHILDRENS);
    public static final Movie HANGOVER = new Movie("The Hangover", COMEDY);
    public static final Movie TITANIC = new Movie("Titanic", DRAMA);
    public static final Movie INCEPTION = new Movie("Inception", THRILLER);
    public static final Movie SCREAM = new Movie("Scream", HORROR);
    public static final Movie PLANET_EARTH = new Movie("Planet Earth", DOCUMENTARY);

    public static void main(String[] args) {
        // Create rentals with various movie genres
        List<Rental> rentals = List.of(
                new Rental(RAMBO, 3),
                new Rental(AVATAR, 2),
                new Rental(FINDING_NEMO, 4),
                new Rental(HANGOVER, 5),
                new Rental(TITANIC, 2),
                new Rental(INCEPTION, 4),
                new Rental(SCREAM, 3),
                new Rental(PLANET_EARTH, 7)
        );

        Customer customer = new Customer("John Doe", rentals);

        // Print text statement
        System.out.println("=== TEXT STATEMENT ===");
        System.out.println(customer.statement());

        System.out.println("\n");

        // Print HTML statement
        System.out.println("=== HTML STATEMENT ===");
        System.out.println(customer.htmlStatement());
    }
}
