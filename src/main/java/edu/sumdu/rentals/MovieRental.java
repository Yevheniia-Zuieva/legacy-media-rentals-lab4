package edu.sumdu.rentals;

public class MovieRental {
    private static final double REGULAR_BASE_PRICE = 2.0;
    private static final int REGULAR_BASE_DAYS = 2;
    private static final double REGULAR_EXTRA_PRICE = 1.5;

    private static final double NEW_RELEASE_PRICE_PER_DAY = 3.0;

    private static final double CHILDRENS_BASE_PRICE = 1.5;
    private static final int CHILDRENS_BASE_DAYS = 3;
    private static final double CHILDRENS_EXTRA_PRICE = 1.25;

    private final Movie movie;
    private final int daysRented;

    public MovieRental(Movie movie, int daysRented) {
        this.movie = movie;
        this.daysRented = daysRented;
    }

    public Movie getMovie() {
        return movie;
    }

    public int getDaysRented() {
        return daysRented;
    }

    public double getCharge() {
        double thisAmount = 0;
        switch (movie.getPriceCode()) {
            case Movie.REGULAR:
                thisAmount += REGULAR_BASE_PRICE;
                if (daysRented > REGULAR_BASE_DAYS) {
                    thisAmount += (daysRented - REGULAR_BASE_DAYS) * REGULAR_EXTRA_PRICE;
                }
                break;
            case Movie.NEW_RELEASE:
                thisAmount += daysRented * NEW_RELEASE_PRICE_PER_DAY;
                break;
            case Movie.CHILDRENS:
                thisAmount += CHILDRENS_BASE_PRICE;
                if (daysRented > CHILDRENS_BASE_DAYS) {
                    thisAmount += (daysRented - CHILDRENS_BASE_DAYS) * CHILDRENS_EXTRA_PRICE;
                }
                break;
            default:
                // Deliberate legacy behavior: unknown price code silently costs zero.
                break;
        }
        return thisAmount;
    }

    public int getFrequentRenterPoints() {
        if (movie.getPriceCode() == Movie.NEW_RELEASE && daysRented > 1) {
            return 2;
        }
        return 1;
    }
}