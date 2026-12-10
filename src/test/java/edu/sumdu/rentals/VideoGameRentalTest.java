package edu.sumdu.rentals;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class VideoGameRentalTest {

    @Test
    void ps3FiveDaysWithoutConsoleCostsFivePointTwentyFive() {
        VideoGameRental rental = new VideoGameRental(new Ps3Game("Little Big Planet"), 5, false);
        assertEquals(5.25, rental.getCharge(), 1e-9);
        assertEquals(2, rental.getFrequentRenterPoints());
    }

    @Test
    void wiiFiveDaysWithConsoleAddsFeeAndBonus() {
        VideoGameRental rental = new VideoGameRental(new WiiGame("Family game"), 5, true);
        assertEquals(40.24, rental.getCharge(), 1e-9);
        assertEquals(6, rental.getFrequentRenterPoints());
    }

    // --- 4 власні сценарії тестування ---

    @Test
    void ps3FourDaysWithConsoleAtBoundaryCostsThirtySevenPointNinetyNine() {
        // База 4 дні = 4.0 + консоль (29.99 + 4) = 37.99; бали = 2 (понад 4 дні немає)
        VideoGameRental rental = new VideoGameRental(new Ps3Game("God of War"), 4, true);
        assertEquals(37.99, rental.getCharge(), 1e-9);
        assertEquals(2, rental.getFrequentRenterPoints());
    }

    @Test
    void xboxThreeDaysWithoutConsoleAtBoundaryCostsThreePointFive() {
        // База 3 дні = 3.5; бали = 2
        VideoGameRental rental = new VideoGameRental(new Xbox360Game("Halo 3"), 3, false);
        assertEquals(3.5, rental.getCharge(), 1e-9);
        assertEquals(2, rental.getFrequentRenterPoints());
    }

    @Test
    void xboxFourDaysWithConsoleAddsExtraDayAndBonusPoint() {
        // База 3.5 + 1*1.5 + консоль (29.99 + 4) = 38.99; бали = 2 + (4 - 3) = 3
        VideoGameRental rental = new VideoGameRental(new Xbox360Game("Gears of War"), 4, true);
        assertEquals(38.99, rental.getCharge(), 1e-9);
        assertEquals(3, rental.getFrequentRenterPoints());
    }

    @Test
    void wiiFourDaysWithoutConsoleAtBoundaryCostsThree() {
        // База 4 дні = 3.0; бали = 1
        VideoGameRental rental = new VideoGameRental(new WiiGame("Mario Kart"), 4, false);
        assertEquals(3.0, rental.getCharge(), 1e-9);
        assertEquals(1, rental.getFrequentRenterPoints());
    }
}