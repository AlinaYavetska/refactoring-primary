package example;

import org.junit.Test;

import static example.Movie.PriceCategory.*;
import static org.junit.Assert.*;

/**
 * Tests for Rental class
 */
public class RentalTest {

    // ==================== Constructor Tests ====================

    @Test
    public void testCreateRental() {
        Movie movie = new Movie("Test", REGULAR);
        Rental rental = new Rental(movie, 3);
        assertNotNull(rental);
        assertEquals(movie, rental.getMovie());
        assertEquals(3, rental.getDaysRented());
    }

    // ==================== GetDaysRented Tests ====================

    @Test
    public void testGetDaysRented() {
        Movie movie = new Movie("Test", REGULAR);
        Rental rental = new Rental(movie, 5);
        assertEquals(5, rental.getDaysRented());
    }

    // ==================== GetMovie Tests ====================

    @Test
    public void testGetMovie() {
        Movie movie = new Movie("Test Movie", NEW_RELEASE);
        Rental rental = new Rental(movie, 2);
        assertSame(movie, rental.getMovie());
        assertEquals("Test Movie", rental.getMovie().getTitle());
    }

    // ==================== CalculateAmount Tests ====================

    @Test
    public void testCalculateAmountRegular() {
        Movie movie = new Movie("Test", REGULAR);
        Rental rental = new Rental(movie, 3);
        assertEquals(3.5, rental.calculateAmount(), 0.01);
    }

    @Test
    public void testCalculateAmountNewRelease() {
        Movie movie = new Movie("Test", NEW_RELEASE);
        Rental rental = new Rental(movie, 2);
        assertEquals(6.0, rental.calculateAmount(), 0.01);
    }

    @Test
    public void testCalculateAmountChildrens() {
        Movie movie = new Movie("Test", CHILDRENS);
        Rental rental = new Rental(movie, 4);
        assertEquals(3.0, rental.calculateAmount(), 0.01);
    }

    @Test
    public void testCalculateAmountComedy() {
        Movie movie = new Movie("Test", COMEDY);
        Rental rental = new Rental(movie, 5);
        assertEquals(5.0, rental.calculateAmount(), 0.01);
    }

    @Test
    public void testCalculateAmountDrama() {
        Movie movie = new Movie("Test", DRAMA);
        Rental rental = new Rental(movie, 3);
        assertEquals(4.0, rental.calculateAmount(), 0.01);
    }

    @Test
    public void testCalculateAmountThriller() {
        Movie movie = new Movie("Test", THRILLER);
        Rental rental = new Rental(movie, 4);
        assertEquals(9.0, rental.calculateAmount(), 0.01);
    }

    @Test
    public void testCalculateAmountHorror() {
        Movie movie = new Movie("Test", HORROR);
        Rental rental = new Rental(movie, 3);
        assertEquals(4.0, rental.calculateAmount(), 0.01);
    }

    @Test
    public void testCalculateAmountDocumentary() {
        Movie movie = new Movie("Test", DOCUMENTARY);
        Rental rental = new Rental(movie, 5);
        assertEquals(1.5, rental.calculateAmount(), 0.01);
    }

    // ==================== CalculateFrequentRenterPoints Tests ====================

    @Test
    public void testCalculatePointsRegular() {
        Movie movie = new Movie("Test", REGULAR);
        Rental rental = new Rental(movie, 5);
        assertEquals(1, rental.calculateFrequentRenterPoints());
    }

    @Test
    public void testCalculatePointsNewReleaseBonus() {
        Movie movie = new Movie("Test", NEW_RELEASE);
        Rental rental = new Rental(movie, 2);
        assertEquals(2, rental.calculateFrequentRenterPoints());
    }

    @Test
    public void testCalculatePointsThrillerBonus() {
        Movie movie = new Movie("Test", THRILLER);
        Rental rental = new Rental(movie, 4);
        assertEquals(2, rental.calculateFrequentRenterPoints());
    }
}
