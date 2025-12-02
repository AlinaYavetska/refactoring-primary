package example;

/**
 * Represents a rental transaction of a movie for a specific number of days.
 */
public class Rental {
    private final Movie movie;
    private final int daysRented;

    public Rental(Movie movie, int daysRented) {
        this.movie = movie;
        this.daysRented = daysRented;
    }

    public int getDaysRented() {
        return daysRented;
    }

    public Movie getMovie() {
        return movie;
    }

    /**
     * Calculates the rental amount for this rental.
     * Delegates to the movie's price category.
     */
    public double calculateAmount() {
        return movie.calculateAmount(daysRented);
    }

    /**
     * Calculates frequent renter points for this rental.
     * Delegates to the movie's price category.
     */
    public int calculateFrequentRenterPoints() {
        return movie.calculateFrequentRenterPoints(daysRented);
    }
}
