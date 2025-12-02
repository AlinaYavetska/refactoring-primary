package example;

/**
 * Represents a movie available for rental.
 * Each movie has a title and a price category that determines rental pricing.
 */
public class Movie {
    private final String title;
    private final PriceCategory priceCategory;

    /**
     * Movie price categories with different pricing strategies.
     */
    public enum PriceCategory {
        REGULAR(2.0, 2, 1.5),
        NEW_RELEASE(0.0, 0, 3.0),
        CHILDRENS(1.5, 3, 1.5),
        COMEDY(2.0, 2, 1.0),
        DRAMA(2.5, 2, 1.5),
        THRILLER(3.0, 1, 2.0),
        HORROR(2.5, 2, 1.5),
        DOCUMENTARY(1.0, 4, 0.5);

        private final double basePrice;
        private final int baseDays;
        private final double pricePerExtraDay;

        PriceCategory(double basePrice, int baseDays, double pricePerExtraDay) {
            this.basePrice = basePrice;
            this.baseDays = baseDays;
            this.pricePerExtraDay = pricePerExtraDay;
        }

        public double getBasePrice() {
            return basePrice;
        }

        public int getBaseDays() {
            return baseDays;
        }

        public double getPricePerExtraDay() {
            return pricePerExtraDay;
        }

        /**
         * Calculates the rental amount for given days.
         */
        public double calculateAmount(int daysRented) {
            if (this == NEW_RELEASE) {
                return daysRented * pricePerExtraDay;
            }
            double amount = basePrice;
            if (daysRented > baseDays) {
                amount += (daysRented - baseDays) * pricePerExtraDay;
            }
            return amount;
        }

        /**
         * Calculates frequent renter points for this category.
         */
        public int calculateFrequentRenterPoints(int daysRented) {
            int points = 1;
            // Bonus for new release rented more than 1 day
            if (this == NEW_RELEASE && daysRented > 1) {
                points++;
            }
            // Bonus for thriller rented more than 3 days
            if (this == THRILLER && daysRented > 3) {
                points++;
            }
            return points;
        }
    }

    public Movie(String title, PriceCategory priceCategory) {
        this.title = title;
        this.priceCategory = priceCategory;
    }

    public PriceCategory getPriceCategory() {
        return priceCategory;
    }

    public String getTitle() {
        return title;
    }

    /**
     * Calculates the rental amount for given days.
     */
    public double calculateAmount(int daysRented) {
        return priceCategory.calculateAmount(daysRented);
    }

    /**
     * Calculates frequent renter points for given rental days.
     */
    public int calculateFrequentRenterPoints(int daysRented) {
        return priceCategory.calculateFrequentRenterPoints(daysRented);
    }
}
