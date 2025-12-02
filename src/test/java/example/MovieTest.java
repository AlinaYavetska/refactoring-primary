package example;

import org.junit.Test;

import static example.Movie.PriceCategory.*;
import static org.junit.Assert.*;

/**
 * Tests for Movie class with all price categories
 */
public class MovieTest {

    // ==================== Constructor Tests ====================

    @Test
    public void testCreateRegularMovie() {
        Movie movie = new Movie("Rambo", REGULAR);
        assertEquals("Rambo", movie.getTitle());
        assertEquals(REGULAR, movie.getPriceCategory());
    }

    @Test
    public void testCreateNewReleaseMovie() {
        Movie movie = new Movie("Avatar 2", NEW_RELEASE);
        assertEquals("Avatar 2", movie.getTitle());
        assertEquals(NEW_RELEASE, movie.getPriceCategory());
    }

    @Test
    public void testCreateChildrensMovie() {
        Movie movie = new Movie("Finding Nemo", CHILDRENS);
        assertEquals("Finding Nemo", movie.getTitle());
        assertEquals(CHILDRENS, movie.getPriceCategory());
    }

    @Test
    public void testCreateComedyMovie() {
        Movie movie = new Movie("The Hangover", COMEDY);
        assertEquals("The Hangover", movie.getTitle());
        assertEquals(COMEDY, movie.getPriceCategory());
    }

    @Test
    public void testCreateDramaMovie() {
        Movie movie = new Movie("Titanic", DRAMA);
        assertEquals("Titanic", movie.getTitle());
        assertEquals(DRAMA, movie.getPriceCategory());
    }

    @Test
    public void testCreateThrillerMovie() {
        Movie movie = new Movie("Inception", THRILLER);
        assertEquals("Inception", movie.getTitle());
        assertEquals(THRILLER, movie.getPriceCategory());
    }

    @Test
    public void testCreateHorrorMovie() {
        Movie movie = new Movie("Scream", HORROR);
        assertEquals("Scream", movie.getTitle());
        assertEquals(HORROR, movie.getPriceCategory());
    }

    @Test
    public void testCreateDocumentaryMovie() {
        Movie movie = new Movie("Planet Earth", DOCUMENTARY);
        assertEquals("Planet Earth", movie.getTitle());
        assertEquals(DOCUMENTARY, movie.getPriceCategory());
    }

    // ==================== Price Category Enum Tests ====================

    @Test
    public void testAllPriceCategoriesExist() {
        Movie.PriceCategory[] categories = Movie.PriceCategory.values();
        assertEquals(8, categories.length);
    }

    // ==================== Calculate Amount Tests ====================

    @Test
    public void testRegularPricingBaseCase() {
        Movie movie = new Movie("Test", REGULAR);
        assertEquals(2.0, movie.calculateAmount(1), 0.01);
        assertEquals(2.0, movie.calculateAmount(2), 0.01);
    }

    @Test
    public void testRegularPricingExtraDays() {
        Movie movie = new Movie("Test", REGULAR);
        assertEquals(3.5, movie.calculateAmount(3), 0.01);  // 2 + 1.5
        assertEquals(6.5, movie.calculateAmount(5), 0.01);  // 2 + 4.5
    }

    @Test
    public void testNewReleasePricing() {
        Movie movie = new Movie("Test", NEW_RELEASE);
        assertEquals(3.0, movie.calculateAmount(1), 0.01);
        assertEquals(6.0, movie.calculateAmount(2), 0.01);
        assertEquals(15.0, movie.calculateAmount(5), 0.01);
    }

    @Test
    public void testChildrensPricingBaseCase() {
        Movie movie = new Movie("Test", CHILDRENS);
        assertEquals(1.5, movie.calculateAmount(1), 0.01);
        assertEquals(1.5, movie.calculateAmount(3), 0.01);
    }

    @Test
    public void testChildrensPricingExtraDays() {
        Movie movie = new Movie("Test", CHILDRENS);
        assertEquals(3.0, movie.calculateAmount(4), 0.01);  // 1.5 + 1.5
        assertEquals(6.0, movie.calculateAmount(6), 0.01);  // 1.5 + 4.5
    }

    @Test
    public void testComedyPricing() {
        Movie movie = new Movie("Test", COMEDY);
        assertEquals(2.0, movie.calculateAmount(2), 0.01);
        assertEquals(5.0, movie.calculateAmount(5), 0.01);  // 2 + 3*1
    }

    @Test
    public void testDramaPricing() {
        Movie movie = new Movie("Test", DRAMA);
        assertEquals(2.5, movie.calculateAmount(2), 0.01);
        assertEquals(7.0, movie.calculateAmount(5), 0.01);  // 2.5 + 3*1.5
    }

    @Test
    public void testThrillerPricing() {
        Movie movie = new Movie("Test", THRILLER);
        assertEquals(3.0, movie.calculateAmount(1), 0.01);
        assertEquals(9.0, movie.calculateAmount(4), 0.01);  // 3 + 3*2
    }

    @Test
    public void testHorrorPricing() {
        Movie movie = new Movie("Test", HORROR);
        assertEquals(2.5, movie.calculateAmount(2), 0.01);
        assertEquals(5.5, movie.calculateAmount(4), 0.01);  // 2.5 + 2*1.5
    }

    @Test
    public void testDocumentaryPricing() {
        Movie movie = new Movie("Test", DOCUMENTARY);
        assertEquals(1.0, movie.calculateAmount(4), 0.01);
        assertEquals(2.5, movie.calculateAmount(7), 0.01);  // 1 + 3*0.5
    }

    // ==================== Frequent Renter Points Tests ====================

    @Test
    public void testFrequentRenterPointsRegular() {
        Movie movie = new Movie("Test", REGULAR);
        assertEquals(1, movie.calculateFrequentRenterPoints(5));
    }

    @Test
    public void testFrequentRenterPointsNewReleaseOneDay() {
        Movie movie = new Movie("Test", NEW_RELEASE);
        assertEquals(1, movie.calculateFrequentRenterPoints(1));
    }

    @Test
    public void testFrequentRenterPointsNewReleaseTwoDays() {
        Movie movie = new Movie("Test", NEW_RELEASE);
        assertEquals(2, movie.calculateFrequentRenterPoints(2));
    }

    @Test
    public void testFrequentRenterPointsThrillerBonus() {
        Movie movie = new Movie("Test", THRILLER);
        assertEquals(1, movie.calculateFrequentRenterPoints(3));
        assertEquals(2, movie.calculateFrequentRenterPoints(4));
    }
}
