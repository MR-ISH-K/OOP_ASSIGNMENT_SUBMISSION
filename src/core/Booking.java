package core;

public class Booking {

    private String    bookingId;
    private Passenger passenger;
    private Ticket    ticket;
    private String    bookingDate;
    private String    status;

    public Booking() {
        bookingId   = "B000";
        bookingDate = "2026-01-01";
        status      = "Pending";
    }

    public Booking(String bookingId, Passenger passenger, Ticket ticket, String bookingDate) {
        this.bookingId   = bookingId;
        this.passenger   = passenger;
        this.ticket      = ticket;
        this.bookingDate = bookingDate;
        this.status      = "Confirmed";
    }

    public String    getBookingId()   { return bookingId; }
    public Passenger getPassenger()   { return passenger; }
    public Ticket    getTicket()      { return ticket; }
    public String    getBookingDate() { return bookingDate; }
    public String    getStatus()      { return status; }

    public void setBookingId(String bookingId)     { this.bookingId = bookingId; }
    public void setPassenger(Passenger passenger)  { this.passenger = passenger; }
    public void setTicket(Ticket ticket)           { this.ticket = ticket; }
    public void setBookingDate(String bookingDate) { this.bookingDate = bookingDate; }
    public void setStatus(String status)           { this.status = status; }

    public void confirmBooking() {
        status = "Confirmed";
        System.out.println("Booking " + bookingId + " is CONFIRMED.");
    }

    public void cancelBooking() {
        status = "Cancelled";
        System.out.println("Booking " + bookingId + " is CANCELLED.");
    }

    @Override
    public String toString() {
        return "Booking[ ID: " + bookingId
             + " | Passenger: " + (passenger != null ? passenger.getName() : "N/A")
             + " | Date: " + bookingDate
             + " | Status: " + status + " ]"
             + "\n         -> " + (ticket != null ? ticket.toString() : "No Ticket");
    }
}
