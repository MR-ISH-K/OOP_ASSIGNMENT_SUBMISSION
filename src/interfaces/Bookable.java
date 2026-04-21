package interfaces;

import core.Passenger;

public interface Bookable {
    void bookSeat(Passenger passenger, int seatNumber);
    void cancelBooking(String bookingId);
    double calculateFare();
}
