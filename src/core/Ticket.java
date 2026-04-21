package core;

import buses.BusManager;

public class Ticket {

    private String     ticketId;
    private Passenger  passenger;
    private BusManager bus;
    private int        seatNumber;
    private double     price;

    public Ticket() {
        ticketId   = "T000";
        seatNumber = 0;
        price      = 0.0;
    }

    public Ticket(String ticketId, Passenger passenger, BusManager bus, int seatNumber) {
        this.ticketId   = ticketId;
        this.passenger  = passenger;
        this.bus        = bus;
        this.seatNumber = seatNumber;
        this.price      = calculateTicketPrice();
    }

    public String     getTicketId()   { return ticketId; }
    public Passenger  getPassenger()  { return passenger; }
    public BusManager getBus()        { return bus; }
    public int        getSeatNumber() { return seatNumber; }
    public double     getPrice()      { return price; }

    public void setTicketId(String ticketId)      { this.ticketId = ticketId; }
    public void setPassenger(Passenger passenger) { this.passenger = passenger; }
    public void setBus(BusManager bus)            { this.bus = bus; }
    public void setSeatNumber(int seatNumber)     { this.seatNumber = seatNumber; }
    public void setPrice(double price)            { this.price = price; }

    public double calculateTicketPrice() {
        if (bus != null) {
            return bus.calculateFare();
        }
        return 5.00;
    }

    @Override
    public String toString() {
        return "Ticket[ ID: " + ticketId
             + " | Passenger: " + (passenger != null ? passenger.getName() : "N/A")
             + " | Bus: " + (bus != null ? bus.getBusNumber() : "N/A")
             + " | Seat: " + seatNumber
             + " | Price: $" + price + " ]";
    }
}
