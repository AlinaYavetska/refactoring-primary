package example;

import java.util.List;

/**
 * Represents a customer who rents movies.
 * Provides methods to generate rental statements in different formats.
 */
public class Customer {
    private final String name;
    private final List<Rental> rentals;

    public Customer(String name, List<Rental> rentals) {
        this.name = name;
        this.rentals = rentals;
    }

    public String getName() {
        return name;
    }

    public List<Rental> getRentals() {
        return rentals;
    }

    /**
     * Calculates total amount owed for all rentals.
     */
    public double calculateTotalAmount() {
        return rentals.stream()
                .mapToDouble(Rental::calculateAmount)
                .sum();
    }

    /**
     * Calculates total frequent renter points earned.
     */
    public int calculateTotalFrequentRenterPoints() {
        return rentals.stream()
                .mapToInt(Rental::calculateFrequentRenterPoints)
                .sum();
    }

    /**
     * Generates a plain text statement for all rentals.
     */
    public String statement() {
        StringBuilder result = new StringBuilder();
        result.append("Rental Record for ").append(getName()).append("\n");

        for (Rental rental : rentals) {
            result.append("\t")
                  .append(rental.getMovie().getTitle())
                  .append("\t")
                  .append(rental.calculateAmount())
                  .append("\n");
        }

        result.append("Amount owed is ").append(calculateTotalAmount()).append("\n");
        result.append("You earned ").append(calculateTotalFrequentRenterPoints()).append(" frequent renter points");

        return result.toString();
    }

    /**
     * Generates an HTML statement for all rentals.
     */
    public String htmlStatement() {
        StringBuilder result = new StringBuilder();

        result.append("<html>\n");
        result.append("<head><title>Rental Statement</title></head>\n");
        result.append("<body>\n");
        result.append("<h1>Rental Record for <em>").append(getName()).append("</em></h1>\n");

        result.append("<table border=\"1\">\n");
        result.append("<tr><th>Movie</th><th>Days</th><th>Amount</th></tr>\n");

        for (Rental rental : rentals) {
            result.append("<tr>")
                  .append("<td>").append(rental.getMovie().getTitle()).append("</td>")
                  .append("<td>").append(rental.getDaysRented()).append("</td>")
                  .append("<td>").append(String.format("%.2f", rental.calculateAmount())).append("</td>")
                  .append("</tr>\n");
        }

        result.append("</table>\n");
        result.append("<p><strong>Amount owed:</strong> ").append(String.format("%.2f", calculateTotalAmount())).append("</p>\n");
        result.append("<p><strong>Frequent renter points:</strong> ").append(calculateTotalFrequentRenterPoints()).append("</p>\n");
        result.append("</body>\n");
        result.append("</html>");

        return result.toString();
    }
}
