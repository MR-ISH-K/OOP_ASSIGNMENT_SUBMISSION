package buses;

import abstraction.Vehicle;
import interfaces.Bookable;
import interfaces.Trackable;
import core.Booking;
import core.Passenger;
import core.Route;

public class BusManager extends Vehicle implements Bookable, Trackable {

    private String driverName;
    private String busNumber;
    private String routeAssigned;

    // Simple fixed-size arrays - no data structures
    private int[]     bookedSeats  = new int[100];
    private int       seatCount    = 0;
    private String[]  bookingIds   = new String[100];
    private Booking[] bookingObjs  = new Booking[100];
    private int       bookingCount = 0;

    // Default constructor
    public BusManager() {
        super();
        driverName    = "Unassigned";
        busNumber     = "BUS000";
        routeAssigned = "None";
    }

    // Parameterized constructor
    public BusManager(String vehicleId, String vehicleName, int capacity, String fuelType,
                      String currentLocation, String status,
                      String driverName, String busNumber, String routeAssigned) {
        super(vehicleId, vehicleName, capacity, fuelType, currentLocation, status);
        this.driverName    = driverName;
        this.busNumber     = busNumber;
        this.routeAssigned = routeAssigned;
    }

    // Getters
    public String getDriverName()    { return driverName; }
    public String getBusNumber()     { return busNumber; }
    public String getRouteAssigned() { return routeAssigned; }
    public int    getSeatCount()     { return seatCount; }

    // Setters
    public void setDriverName(String driverName)     { this.driverName = driverName; }
    public void setBusNumber(String busNumber)       { this.busNumber = busNumber; }
    public void setRouteAssigned(String route)       { this.routeAssigned = route; }

    // Check if a seat is already booked
    public boolean isSeatTaken(int seat) {
        for (int i = 0; i < seatCount; i++) {
            if (bookedSeats[i] == seat) return true;
        }
        return false;
    }

    // Store a booking on this bus
    public void storeBooking(String bookingId, Booking booking) {
        bookingIds[bookingCount]  = bookingId;
        bookingObjs[bookingCount] = booking;
        bookingCount++;
    }

    public Booking findBookingById(String id) {
        for (int i = 0; i < bookingCount; i++) {
            if (bookingIds[i].equals(id)) return bookingObjs[i];
        }
        return null;
    }

    // ---- Vehicle abstract implementations ----
    @Override
    public void startVehicle() {
        setStatus("Running");
        System.out.println("Bus " + busNumber + " has STARTED.");
    }

    @Override
    public void stopVehicle() {
        setStatus("Stopped");
        System.out.println("Bus " + busNumber + " has STOPPED.");
    }

    @Override
    public double calculateFuelConsumption(double distance) {
        double consumption = distance * 0.15;
        System.out.println("Fuel used for " + distance + " km: " + consumption + " liters");
        return consumption;
    }

    @Override
    public boolean checkAvailability() {
        return seatCount < getCapacity();
    }

    @Override
    public void assignRoute(Route route) {
        routeAssigned = route.getRouteId();
        System.out.println("Route " + route.getRouteId() + " assigned to bus " + busNumber);
    }

    @Override
    public void updateLocation(String location) {
        setCurrentLocation(location);
        System.out.println("Bus " + busNumber + " is now at: " + location);
    }

    @Override
    public void performMaintenanceCheck() {
        System.out.println("Maintenance check on bus " + busNumber + " - All OK.");
    }

    @Override
    public String generateVehicleReport() {
        return toString() + "\nSeats Booked: " + seatCount + "/" + getCapacity();
    }

    // ---- Bookable implementations ----
    @Override
    public void bookSeat(Passenger passenger, int seatNumber) {
        if (seatNumber < 1 || seatNumber > getCapacity()) {
            System.out.println("ERROR: Seat " + seatNumber + " does not exist.");
            return;
        }
        if (isSeatTaken(seatNumber)) {
            System.out.println("ERROR: Seat " + seatNumber + " is already booked.");
            return;
        }
        if (!checkAvailability()) {
            System.out.println("ERROR: Bus is fully booked.");
            return;
        }
        bookedSeats[seatCount] = seatNumber;
        seatCount++;
        System.out.println("Seat " + seatNumber + " booked for " + passenger.getName());
    }

    @Override
    public void cancelBooking(String bookingId) {
        Booking b = findBookingById(bookingId);
        if (b != null) {
            int seat = b.getTicket().getSeatNumber();
            // remove the seat from booked array by shifting
            for (int i = 0; i < seatCount; i++) {
                if (bookedSeats[i] == seat) {
                    for (int j = i; j < seatCount - 1; j++) {
                        bookedSeats[j] = bookedSeats[j + 1];
                    }
                    seatCount--;
                    break;
                }
            }
            b.setStatus("Cancelled");
            System.out.println("Booking " + bookingId + " cancelled. Seat " + seat + " is now free.");
        } else {
            System.out.println("Booking " + bookingId + " not found on this bus.");
        }
    }

    @Override
    public double calculateFare() {
        return 5.00;
    }

    // ---- Trackable implementations ----
    @Override
    public String trackLocation() {
        System.out.println("Bus " + busNumber + " is currently at: " + getCurrentLocation());
        return getCurrentLocation();
    }

    @Override
    public void updateStatus(String newStatus) {
        setStatus(newStatus);
        System.out.println("Bus " + busNumber + " status -> " + newStatus);
    }

    @Override
    public String toString() {
        return super.toString()
             + "\nDriver     : " + driverName
             + "\nBus Number : " + busNumber
             + "\nRoute      : " + routeAssigned;
    }
}
