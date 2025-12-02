package example;

import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import static example.Movie.PriceCategory.*;
import static org.junit.Assert.*;

/**
 * Tests for Customer class - covers text and HTML statements
 */
public class CustomerTest {

    // ==================== Constructor and GetName Tests ====================

    @Test
    public void testCreateCustomer() {
        Customer customer = new Customer("John Doe", new ArrayList<>());
        assertEquals("John Doe", customer.getName());
    }

    @Test
    public void testGetRentals() {
        Movie movie = new Movie("Test", REGULAR);
        Rental rental = new Rental(movie, 1);
        Customer customer = new Customer("John", List.of(rental));
        assertEquals(1, customer.getRentals().size());
    }

    // ==================== CalculateTotalAmount Tests ====================

    @Test
    public void testCalculateTotalAmountEmpty() {
        Customer customer = new Customer("John", new ArrayList<>());
        assertEquals(0.0, customer.calculateTotalAmount(), 0.01);
    }

    @Test
    public void testCalculateTotalAmountSingleRental() {
        Movie movie = new Movie("Test", REGULAR);
        Rental rental = new Rental(movie, 3);
        Customer customer = new Customer("John", List.of(rental));
        assertEquals(3.5, customer.calculateTotalAmount(), 0.01);
    }

    @Test
    public void testCalculateTotalAmountMultipleRentals() {
        List<Rental> rentals = List.of(
                new Rental(new Movie("M1", REGULAR), 3),      // 3.5
                new Rental(new Movie("M2", NEW_RELEASE), 2),  // 6.0
                new Rental(new Movie("M3", CHILDRENS), 4)     // 3.0
        );
        Customer customer = new Customer("John", rentals);
        assertEquals(12.5, customer.calculateTotalAmount(), 0.01);
    }

    // ==================== CalculateTotalFrequentRenterPoints Tests ====================

    @Test
    public void testCalculateTotalPointsEmpty() {
        Customer customer = new Customer("John", new ArrayList<>());
        assertEquals(0, customer.calculateTotalFrequentRenterPoints());
    }

    @Test
    public void testCalculateTotalPointsMultipleRentals() {
        List<Rental> rentals = List.of(
                new Rental(new Movie("M1", REGULAR), 3),      // 1 point
                new Rental(new Movie("M2", NEW_RELEASE), 2),  // 2 points (bonus)
                new Rental(new Movie("M3", THRILLER), 4)      // 2 points (bonus)
        );
        Customer customer = new Customer("John", rentals);
        assertEquals(5, customer.calculateTotalFrequentRenterPoints());
    }

    // ==================== Text Statement Tests ====================

    @Test
    public void testStatementHeader() {
        Customer customer = new Customer("John Doe", new ArrayList<>());
        String statement = customer.statement();
        assertTrue(statement.contains("Rental Record for John Doe"));
    }

    @Test
    public void testStatementEmpty() {
        Customer customer = new Customer("John", new ArrayList<>());
        String statement = customer.statement();
        assertTrue(statement.contains("Amount owed is 0.0"));
        assertTrue(statement.contains("You earned 0 frequent renter points"));
    }

    @Test
    public void testStatementWithRentals() {
        List<Rental> rentals = List.of(
                new Rental(new Movie("Rambo", REGULAR), 3),
                new Rental(new Movie("Avatar", NEW_RELEASE), 2)
        );
        Customer customer = new Customer("John", rentals);
        String statement = customer.statement();

        assertTrue(statement.contains("Rambo\t3.5"));
        assertTrue(statement.contains("Avatar\t6.0"));
        assertTrue(statement.contains("Amount owed is 9.5"));
        assertTrue(statement.contains("You earned 3 frequent renter points"));
    }

    @Test
    public void testStatementAllGenres() {
        List<Rental> rentals = List.of(
                new Rental(new Movie("M1", REGULAR), 1),
                new Rental(new Movie("M2", NEW_RELEASE), 1),
                new Rental(new Movie("M3", CHILDRENS), 1),
                new Rental(new Movie("M4", COMEDY), 1),
                new Rental(new Movie("M5", DRAMA), 1),
                new Rental(new Movie("M6", THRILLER), 1),
                new Rental(new Movie("M7", HORROR), 1),
                new Rental(new Movie("M8", DOCUMENTARY), 1)
        );
        Customer customer = new Customer("John", rentals);
        String statement = customer.statement();

        assertTrue(statement.contains("M1"));
        assertTrue(statement.contains("M2"));
        assertTrue(statement.contains("M3"));
        assertTrue(statement.contains("M4"));
        assertTrue(statement.contains("M5"));
        assertTrue(statement.contains("M6"));
        assertTrue(statement.contains("M7"));
        assertTrue(statement.contains("M8"));
    }

    // ==================== HTML Statement Tests ====================

    @Test
    public void testHtmlStatementContainsHtmlTags() {
        Customer customer = new Customer("John", new ArrayList<>());
        String html = customer.htmlStatement();

        assertTrue(html.contains("<html>"));
        assertTrue(html.contains("</html>"));
        assertTrue(html.contains("<body>"));
        assertTrue(html.contains("</body>"));
    }

    @Test
    public void testHtmlStatementContainsTitle() {
        Customer customer = new Customer("John Doe", new ArrayList<>());
        String html = customer.htmlStatement();

        assertTrue(html.contains("<title>Rental Statement</title>"));
        assertTrue(html.contains("<h1>Rental Record for <em>John Doe</em></h1>"));
    }

    @Test
    public void testHtmlStatementContainsTable() {
        List<Rental> rentals = List.of(
                new Rental(new Movie("Test Movie", REGULAR), 3)
        );
        Customer customer = new Customer("John", rentals);
        String html = customer.htmlStatement();

        assertTrue(html.contains("<table"));
        assertTrue(html.contains("</table>"));
        assertTrue(html.contains("<th>Movie</th>"));
        assertTrue(html.contains("<th>Days</th>"));
        assertTrue(html.contains("<th>Amount</th>"));
        assertTrue(html.contains("<td>Test Movie</td>"));
        assertTrue(html.contains("<td>3</td>"));
        assertTrue(html.contains("<td>3.50</td>"));
    }

    @Test
    public void testHtmlStatementContainsSummary() {
        List<Rental> rentals = List.of(
                new Rental(new Movie("Test", REGULAR), 3)
        );
        Customer customer = new Customer("John", rentals);
        String html = customer.htmlStatement();

        assertTrue(html.contains("<strong>Amount owed:</strong> 3.50"));
        assertTrue(html.contains("<strong>Frequent renter points:</strong> 1"));
    }

    @Test
    public void testHtmlStatementMultipleRentals() {
        List<Rental> rentals = List.of(
                new Rental(new Movie("Movie1", REGULAR), 2),
                new Rental(new Movie("Movie2", NEW_RELEASE), 3),
                new Rental(new Movie("Movie3", COMEDY), 4)
        );
        Customer customer = new Customer("Jane", rentals);
        String html = customer.htmlStatement();

        assertTrue(html.contains("<em>Jane</em>"));
        assertTrue(html.contains("Movie1"));
        assertTrue(html.contains("Movie2"));
        assertTrue(html.contains("Movie3"));
        assertTrue(html.contains("<tr>"));
    }

    // ==================== Edge Cases ====================

    @Test
    public void testLongRentalPeriod() {
        Movie movie = new Movie("Test", REGULAR);
        Rental rental = new Rental(movie, 30);
        Customer customer = new Customer("John", List.of(rental));

        assertEquals(44.0, customer.calculateTotalAmount(), 0.01);
    }

    @Test
    public void testManyRentals() {
        List<Rental> rentals = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            rentals.add(new Rental(new Movie("Movie" + i, REGULAR), 1));
        }
        Customer customer = new Customer("John", rentals);

        assertEquals(20.0, customer.calculateTotalAmount(), 0.01);  // 10 * 2
        assertEquals(10, customer.calculateTotalFrequentRenterPoints());
    }
}
