package system;

import buses.BusManager;
import core.*;
import utils.*;

import java.util.Scanner;

public class BusSystem {

    // ── Fixed arrays (no data structures) ──────────────────────────
    static BusManager[]  buses       = new BusManager[50];
    static Passenger[]   passengers  = new Passenger[50];
    static Driver[]      drivers     = new Driver[50];
    static Route[]       routes      = new Route[50];
    static Booking[]     bookings    = new Booking[50];
    static Payment[]     payments    = new Payment[50];
    static Schedule[]    schedules   = new Schedule[50];
    static Maintenance[] maintenances = new Maintenance[50];

    // ── Counters ────────────────────────────────────────────────────
    static int busCount         = 0;
    static int passengerCount   = 0;
    static int driverCount      = 0;
    static int routeCount       = 0;
    static int bookingCount     = 0;
    static int paymentCount     = 0;
    static int scheduleCount    = 0;
    static int maintenanceCount = 0;

    static Scanner sc = new Scanner(System.in);

    // ================================================================
    //  MAIN
    // ================================================================
    public static void main(String[] args) {
        System.out.println("============================================");
        System.out.println("    NATIONAL BUS MANAGEMENT SYSTEM         ");
        System.out.println("============================================");

        boolean running = true;
        while (running) {
            printMenu();
            System.out.print("Enter choice: ");
            String choice = sc.nextLine().trim();

            if      (choice.equals("1"))  addBus();
            else if (choice.equals("2"))  addPassenger();
            else if (choice.equals("3"))  addDriver();
            else if (choice.equals("4"))  addRoute();
            else if (choice.equals("5"))  addSchedule();
            else if (choice.equals("6"))  makeBooking();
            else if (choice.equals("7"))  cancelBooking();
            else if (choice.equals("8"))  processPayment();
            else if (choice.equals("9"))  trackBus();
            else if (choice.equals("10")) scheduleMaintenance();
            else if (choice.equals("11")) viewBuses();
            else if (choice.equals("12")) viewPassengers();
            else if (choice.equals("13")) viewDrivers();
            else if (choice.equals("14")) viewRoutes();
            else if (choice.equals("15")) viewBookings();
            else if (choice.equals("16")) viewSchedules();
            else if (choice.equals("17")) reportsMenu();
            else if (choice.equals("0")) {
                System.out.println("Goodbye!");
                running = false;
            } else {
                System.out.println("Invalid choice. Try again.");
            }
        }
        sc.close();
    }

    // ================================================================
    //  MENU
    // ================================================================
    static void printMenu() {
        System.out.println("\n--------------------------------------------");
        System.out.println("                 MAIN MENU                  ");
        System.out.println("--------------------------------------------");
        System.out.println(" 1.  Add Bus");
        System.out.println(" 2.  Add Passenger");
        System.out.println(" 3.  Add Driver");
        System.out.println(" 4.  Add Route");
        System.out.println(" 5.  Add Schedule");
        System.out.println(" 6.  Make Booking");
        System.out.println(" 7.  Cancel Booking");
        System.out.println(" 8.  Process Payment");
        System.out.println(" 9.  Track Bus");
        System.out.println("10.  Schedule Maintenance");
        System.out.println("11.  View All Buses");
        System.out.println("12.  View All Passengers");
        System.out.println("13.  View All Drivers");
        System.out.println("14.  View All Routes");
        System.out.println("15.  View All Bookings");
        System.out.println("16.  View All Schedules");
        System.out.println("17.  Reports");
        System.out.println(" 0.  Exit");
        System.out.println("--------------------------------------------");
    }

    // ================================================================
    //  1. ADD BUS
    // ================================================================
    static void addBus() {
        System.out.println("\n--- ADD BUS ---");
        System.out.println("Types: CityBus | ExpressBus | LuxuryBus | SchoolBus | TouristBus | ElectricBus");

        System.out.print("Bus Type   : ");
        String type = sc.nextLine().trim();
        if (!InputValidator.isValidBusType(type)) {
            System.out.println("ERROR: Invalid bus type.");
            return;
        }

        System.out.print("Bus Name   : ");
        String name = sc.nextLine().trim();
        if (InputValidator.isEmpty(name)) {
            System.out.println("ERROR: Bus name cannot be empty.");
            return;
        }

        System.out.print("Capacity   : ");
        String capInput = sc.nextLine().trim();
        if (!InputValidator.isPositiveInt(capInput)) {
            System.out.println("ERROR: Capacity must be a positive number.");
            return;
        }
        int capacity = Integer.parseInt(capInput);

        System.out.print("Location   : ");
        String location = sc.nextLine().trim();
        if (InputValidator.isEmpty(location)) {
            System.out.println("ERROR: Location cannot be empty.");
            return;
        }

        System.out.print("Driver Name: ");
        String driverName = sc.nextLine().trim();
        if (InputValidator.isEmpty(driverName)) {
            System.out.println("ERROR: Driver name cannot be empty.");
            return;
        }

        System.out.print("Bus Number : ");
        String busNumber = sc.nextLine().trim();
        if (InputValidator.isEmpty(busNumber)) {
            System.out.println("ERROR: Bus number cannot be empty.");
            return;
        }

        // Check duplicate bus number
        for (int i = 0; i < busCount; i++) {
            if (buses[i].getBusNumber().equalsIgnoreCase(busNumber)) {
                System.out.println("ERROR: Bus number already exists.");
                return;
            }
        }

        String busId = "V" + (busCount + 1);
        BusManager bus = BusFactory.createBus(type, busId, name, capacity,
                                              location, driverName, busNumber, "None");
        if (bus == null) return;

        buses[busCount] = bus;
        busCount++;

        System.out.println("\nBus added successfully!");
        System.out.println(bus);
    }

    // ================================================================
    //  2. ADD PASSENGER
    // ================================================================
    static void addPassenger() {
        System.out.println("\n--- ADD PASSENGER ---");

        System.out.print("Name       : ");
        String name = sc.nextLine().trim();
        if (InputValidator.isEmpty(name)) {
            System.out.println("ERROR: Name cannot be empty.");
            return;
        }

        System.out.print("Phone      : ");
        String phone = sc.nextLine().trim();
        if (!InputValidator.isValidPhone(phone)) {
            System.out.println("ERROR: Phone must be 10-15 digits.");
            return;
        }

        System.out.print("Email      : ");
        String email = sc.nextLine().trim();
        if (!InputValidator.isValidEmail(email)) {
            System.out.println("ERROR: Invalid email format.");
            return;
        }

        String passId = "P" + (passengerCount + 1);
        Passenger p = new Passenger(passId, name, phone, email);
        passengers[passengerCount] = p;
        passengerCount++;

        System.out.println("\nPassenger added successfully!");
        System.out.println(p);
    }

    // ================================================================
    //  3. ADD DRIVER
    // ================================================================
    static void addDriver() {
        System.out.println("\n--- ADD DRIVER ---");

        System.out.print("Name           : ");
        String name = sc.nextLine().trim();
        if (InputValidator.isEmpty(name)) {
            System.out.println("ERROR: Name cannot be empty.");
            return;
        }

        System.out.print("License Number : ");
        String license = sc.nextLine().trim();
        if (InputValidator.isEmpty(license)) {
            System.out.println("ERROR: License number cannot be empty.");
            return;
        }

        System.out.print("Experience(yrs): ");
        String expInput = sc.nextLine().trim();
        if (!InputValidator.isPositiveInt(expInput)) {
            System.out.println("ERROR: Experience must be a positive number.");
            return;
        }
        int experience = Integer.parseInt(expInput);

        String driverId = "D" + (driverCount + 1);
        Driver d = new Driver(driverId, name, license, experience);
        drivers[driverCount] = d;
        driverCount++;

        System.out.println("\nDriver added successfully!");
        System.out.println(d);
    }

    // ================================================================
    //  4. ADD ROUTE
    // ================================================================
    static void addRoute() {
        System.out.println("\n--- ADD ROUTE ---");

        System.out.print("Start Location : ");
        String from = sc.nextLine().trim();
        if (InputValidator.isEmpty(from)) {
            System.out.println("ERROR: Start location cannot be empty.");
            return;
        }

        System.out.print("Destination    : ");
        String to = sc.nextLine().trim();
        if (InputValidator.isEmpty(to)) {
            System.out.println("ERROR: Destination cannot be empty.");
            return;
        }

        System.out.print("Distance (km)  : ");
        String distInput = sc.nextLine().trim();
        if (!InputValidator.isPositiveDouble(distInput)) {
            System.out.println("ERROR: Distance must be a positive number.");
            return;
        }
        double distance = Double.parseDouble(distInput);

        System.out.print("Est. Time      : ");
        String eta = sc.nextLine().trim();
        if (InputValidator.isEmpty(eta)) {
            System.out.println("ERROR: Estimated time cannot be empty.");
            return;
        }

        String routeId = "R" + (routeCount + 1);
        Route r = new Route(routeId, from, to, distance, eta);
        routes[routeCount] = r;
        routeCount++;

        System.out.println("\nRoute added successfully!");
        System.out.println(r);
    }

    // ================================================================
    //  5. ADD SCHEDULE
    // ================================================================
    static void addSchedule() {
        System.out.println("\n--- ADD SCHEDULE ---");

        if (busCount == 0) {
            System.out.println("ERROR: No buses available. Add a bus first.");
            return;
        }
        if (routeCount == 0) {
            System.out.println("ERROR: No routes available. Add a route first.");
            return;
        }

        System.out.println("Available Buses:");
        for (int i = 0; i < busCount; i++) {
            System.out.println("  " + (i + 1) + ". " + buses[i].getBusNumber()
                    + " - " + buses[i].getVehicleName());
        }
        System.out.print("Select Bus (number): ");
        String biInput = sc.nextLine().trim();
        if (!InputValidator.isPositiveInt(biInput)) {
            System.out.println("ERROR: Invalid input.");
            return;
        }
        int bi = Integer.parseInt(biInput) - 1;
        if (bi < 0 || bi >= busCount) {
            System.out.println("ERROR: Invalid bus selection.");
            return;
        }

        System.out.println("Available Routes:");
        for (int i = 0; i < routeCount; i++) {
            System.out.println("  " + (i + 1) + ". " + routes[i].getRouteId()
                    + " | " + routes[i].getStartLocation()
                    + " -> " + routes[i].getDestination());
        }
        System.out.print("Select Route (number): ");
        String riInput = sc.nextLine().trim();
        if (!InputValidator.isPositiveInt(riInput)) {
            System.out.println("ERROR: Invalid input.");
            return;
        }
        int ri = Integer.parseInt(riInput) - 1;
        if (ri < 0 || ri >= routeCount) {
            System.out.println("ERROR: Invalid route selection.");
            return;
        }

        System.out.print("Departure Time : ");
        String departure = sc.nextLine().trim();
        if (InputValidator.isEmpty(departure)) {
            System.out.println("ERROR: Departure time cannot be empty.");
            return;
        }

        System.out.print("Arrival Time   : ");
        String arrival = sc.nextLine().trim();
        if (InputValidator.isEmpty(arrival)) {
            System.out.println("ERROR: Arrival time cannot be empty.");
            return;
        }

        String schedId = "SCH" + (scheduleCount + 1);
        Schedule s = new Schedule(schedId, buses[bi], departure, arrival, routes[ri]);
        schedules[scheduleCount] = s;
        scheduleCount++;

        buses[bi].assignRoute(routes[ri]);

        System.out.println("\nSchedule added successfully!");
        System.out.println(s);
    }

    // ================================================================
    //  6. MAKE BOOKING
    // ================================================================
    static void makeBooking() {
        System.out.println("\n--- MAKE BOOKING ---");

        if (busCount == 0) {
            System.out.println("ERROR: No buses available. Add a bus first.");
            return;
        }
        if (passengerCount == 0) {
            System.out.println("ERROR: No passengers registered. Add a passenger first.");
            return;
        }

        // Select bus
        System.out.println("Available Buses:");
        for (int i = 0; i < busCount; i++) {
            System.out.println("  " + (i + 1) + ". " + buses[i].getBusNumber()
                    + " | " + buses[i].getVehicleName()
                    + " | Seats: " + buses[i].getSeatCount() + "/" + buses[i].getCapacity()
                    + " | Status: " + buses[i].getStatus());
        }
        System.out.print("Select Bus (number): ");
        String biInput = sc.nextLine().trim();
        if (!InputValidator.isPositiveInt(biInput)) {
            System.out.println("ERROR: Invalid input.");
            return;
        }
        int bi = Integer.parseInt(biInput) - 1;
        if (bi < 0 || bi >= busCount) {
            System.out.println("ERROR: Invalid bus selection.");
            return;
        }
        BusManager selectedBus = buses[bi];

        if (!selectedBus.checkAvailability()) {
            System.out.println("ERROR: Bus is fully booked.");
            return;
        }

        // Select passenger
        System.out.println("Registered Passengers:");
        for (int i = 0; i < passengerCount; i++) {
            System.out.println("  " + (i + 1) + ". " + passengers[i].getName()
                    + " (" + passengers[i].getPassengerId() + ")");
        }
        System.out.print("Select Passenger (number): ");
        String piInput = sc.nextLine().trim();
        if (!InputValidator.isPositiveInt(piInput)) {
            System.out.println("ERROR: Invalid input.");
            return;
        }
        int pi = Integer.parseInt(piInput) - 1;
        if (pi < 0 || pi >= passengerCount) {
            System.out.println("ERROR: Invalid passenger selection.");
            return;
        }
        Passenger selectedPassenger = passengers[pi];

        // Select seat
        System.out.println("Bus capacity: " + selectedBus.getCapacity() + " seats");
        System.out.print("Enter Seat Number: ");
        String seatInput = sc.nextLine().trim();
        if (!InputValidator.isPositiveInt(seatInput)) {
            System.out.println("ERROR: Seat number must be a positive number.");
            return;
        }
        int seat = Integer.parseInt(seatInput);
        if (seat < 1 || seat > selectedBus.getCapacity()) {
            System.out.println("ERROR: Seat must be between 1 and " + selectedBus.getCapacity());
            return;
        }
        if (selectedBus.isSeatTaken(seat)) {
            System.out.println("ERROR: Seat " + seat + " is already taken.");
            return;
        }

        // Book the seat
        selectedBus.bookSeat(selectedPassenger, seat);

        String ticketId  = "T"  + (bookingCount + 1);
        String bookingId = "B"  + (bookingCount + 1);

        Ticket  ticket  = new Ticket(ticketId, selectedPassenger, selectedBus, seat);
        Booking booking = new Booking(bookingId, selectedPassenger, ticket, "2026-04-21");

        bookings[bookingCount] = booking;
        selectedBus.storeBooking(bookingId, booking);
        bookingCount++;

        System.out.println("\n========== BOOKING CONFIRMED ==========");
        System.out.println(booking);
        System.out.println("Fare: $" + ticket.getPrice());
        System.out.println("========================================");
    }

    // ================================================================
    //  7. CANCEL BOOKING
    // ================================================================
    static void cancelBooking() {
        System.out.println("\n--- CANCEL BOOKING ---");

        if (bookingCount == 0) {
            System.out.println("No bookings to cancel.");
            return;
        }

        System.out.println("Current Bookings:");
        for (int i = 0; i < bookingCount; i++) {
            System.out.println("  " + bookings[i].getBookingId()
                    + " | " + bookings[i].getPassenger().getName()
                    + " | Seat: " + bookings[i].getTicket().getSeatNumber()
                    + " | Status: " + bookings[i].getStatus());
        }

        System.out.print("Enter Booking ID to cancel: ");
        String bid = sc.nextLine().trim().toUpperCase();

        boolean found = false;
        for (int i = 0; i < bookingCount; i++) {
            if (bookings[i].getBookingId().equalsIgnoreCase(bid)) {
                if (bookings[i].getStatus().equals("Cancelled")) {
                    System.out.println("Booking already cancelled.");
                } else {
                    bookings[i].cancelBooking();
                    // free seat on bus
                    BusManager bus = bookings[i].getTicket().getBus();
                    bus.cancelBooking(bid);
                }
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("ERROR: Booking ID '" + bid + "' not found.");
        }
    }

    // ================================================================
    //  8. PROCESS PAYMENT
    // ================================================================
    static void processPayment() {
        System.out.println("\n--- PROCESS PAYMENT ---");

        if (bookingCount == 0) {
            System.out.println("No bookings available.");
            return;
        }

        System.out.println("Confirmed Bookings:");
        int count = 0;
        int[] confirmedIndex = new int[50];
        for (int i = 0; i < bookingCount; i++) {
            if (bookings[i].getStatus().equals("Confirmed")) {
                count++;
                confirmedIndex[count - 1] = i;
                System.out.println("  " + count + ". " + bookings[i].getBookingId()
                        + " | " + bookings[i].getPassenger().getName()
                        + " | Fare: $" + bookings[i].getTicket().getPrice());
            }
        }

        if (count == 0) {
            System.out.println("No confirmed bookings to pay for.");
            return;
        }

        System.out.print("Select booking (number): ");
        String bInput = sc.nextLine().trim();
        if (!InputValidator.isPositiveInt(bInput)) {
            System.out.println("ERROR: Invalid input.");
            return;
        }
        int sel = Integer.parseInt(bInput) - 1;
        if (sel < 0 || sel >= count) {
            System.out.println("ERROR: Invalid selection.");
            return;
        }

        System.out.println("Payment Methods: Cash | Card | MobilePay");
        System.out.print("Payment Method : ");
        String method = sc.nextLine().trim();
        if (!InputValidator.isValidPaymentMethod(method)) {
            System.out.println("ERROR: Invalid payment method.");
            return;
        }

        Booking chosen = bookings[confirmedIndex[sel]];
        double amount  = chosen.getTicket().getPrice();
        String payId   = "PAY" + (paymentCount + 1);

        Payment payment = new Payment(payId, amount, method);
        payment.processPayment();
        payments[paymentCount] = payment;
        paymentCount++;

        System.out.println(payment);
    }

    // ================================================================
    //  9. TRACK BUS
    // ================================================================
    static void trackBus() {
        System.out.println("\n--- TRACK BUS ---");

        if (busCount == 0) {
            System.out.println("No buses available.");
            return;
        }

        System.out.println("Buses:");
        for (int i = 0; i < busCount; i++) {
            System.out.println("  " + (i + 1) + ". " + buses[i].getBusNumber()
                    + " - " + buses[i].getVehicleName());
        }
        System.out.print("Select Bus (number): ");
        String biInput = sc.nextLine().trim();
        if (!InputValidator.isPositiveInt(biInput)) {
            System.out.println("ERROR: Invalid input.");
            return;
        }
        int bi = Integer.parseInt(biInput) - 1;
        if (bi < 0 || bi >= busCount) {
            System.out.println("ERROR: Invalid selection.");
            return;
        }

        BusManager bus = buses[bi];
        bus.trackLocation();
        System.out.println("Status : " + bus.getStatus());

        System.out.print("Update location? (yes/no): ");
        String ans = sc.nextLine().trim();
        if (ans.equalsIgnoreCase("yes")) {
            System.out.print("New Location: ");
            String loc = sc.nextLine().trim();
            if (InputValidator.isEmpty(loc)) {
                System.out.println("ERROR: Location cannot be empty.");
            } else {
                bus.updateLocation(loc);
            }
        }
    }

    // ================================================================
    //  10. SCHEDULE MAINTENANCE
    // ================================================================
    static void scheduleMaintenance() {
        System.out.println("\n--- SCHEDULE MAINTENANCE ---");

        if (busCount == 0) {
            System.out.println("No buses available.");
            return;
        }

        System.out.println("Buses:");
        for (int i = 0; i < busCount; i++) {
            System.out.println("  " + (i + 1) + ". " + buses[i].getBusNumber()
                    + " - " + buses[i].getVehicleName());
        }
        System.out.print("Select Bus (number): ");
        String biInput = sc.nextLine().trim();
        if (!InputValidator.isPositiveInt(biInput)) {
            System.out.println("ERROR: Invalid input.");
            return;
        }
        int bi = Integer.parseInt(biInput) - 1;
        if (bi < 0 || bi >= busCount) {
            System.out.println("ERROR: Invalid selection.");
            return;
        }

        System.out.print("Description: ");
        String desc = sc.nextLine().trim();
        if (InputValidator.isEmpty(desc)) {
            System.out.println("ERROR: Description cannot be empty.");
            return;
        }

        String mid = "M" + (maintenanceCount + 1);
        Maintenance m = new Maintenance(mid, buses[bi], "2026-04-21", desc);
        m.scheduleMaintenance();
        maintenances[maintenanceCount] = m;
        maintenanceCount++;

        buses[bi].performMaintenanceCheck();
        buses[bi].updateStatus("Under Maintenance");
    }

    // ================================================================
    //  VIEW METHODS
    // ================================================================
    static void viewBuses() {
        System.out.println("\n--- ALL BUSES (" + busCount + ") ---");
        if (busCount == 0) { System.out.println("None."); return; }
        for (int i = 0; i < busCount; i++) {
            System.out.println("[" + (i + 1) + "]\n" + buses[i]);
            System.out.println("Seats Booked: " + buses[i].getSeatCount() + "/" + buses[i].getCapacity());
            System.out.println("------");
        }
    }

    static void viewPassengers() {
        System.out.println("\n--- ALL PASSENGERS (" + passengerCount + ") ---");
        if (passengerCount == 0) { System.out.println("None."); return; }
        for (int i = 0; i < passengerCount; i++) {
            System.out.println("[" + (i + 1) + "] " + passengers[i]);
        }
    }

    static void viewDrivers() {
        System.out.println("\n--- ALL DRIVERS (" + driverCount + ") ---");
        if (driverCount == 0) { System.out.println("None."); return; }
        for (int i = 0; i < driverCount; i++) {
            System.out.println("[" + (i + 1) + "] " + drivers[i]);
        }
    }

    static void viewRoutes() {
        System.out.println("\n--- ALL ROUTES (" + routeCount + ") ---");
        if (routeCount == 0) { System.out.println("None."); return; }
        for (int i = 0; i < routeCount; i++) {
            System.out.println("[" + (i + 1) + "] " + routes[i]);
        }
    }

    static void viewBookings() {
        System.out.println("\n--- ALL BOOKINGS (" + bookingCount + ") ---");
        if (bookingCount == 0) { System.out.println("None."); return; }
        for (int i = 0; i < bookingCount; i++) {
            System.out.println("[" + (i + 1) + "]\n" + bookings[i]);
            System.out.println("------");
        }
    }

    static void viewSchedules() {
        System.out.println("\n--- ALL SCHEDULES (" + scheduleCount + ") ---");
        if (scheduleCount == 0) { System.out.println("None."); return; }
        for (int i = 0; i < scheduleCount; i++) {
            System.out.println("[" + (i + 1) + "] " + schedules[i]);
        }
    }

    // ================================================================
    //  17. REPORTS MENU
    // ================================================================
    static void reportsMenu() {
        ReportGenerator rg = new ReportGenerator(
                bookings,    bookingCount,
                buses,       busCount,
                passengers,  passengerCount,
                payments,    paymentCount);

        System.out.println("\n--- REPORTS ---");
        System.out.println("1. Daily Booking Report");
        System.out.println("2. Revenue Report");
        System.out.println("3. Bus Usage Report");
        System.out.println("4. Passenger Statistics");
        System.out.println("5. All Reports");
        System.out.print("Choose: ");
        String c = sc.nextLine().trim();

        if      (c.equals("1")) rg.generateDailyBookingReport();
        else if (c.equals("2")) rg.generateRevenueReport();
        else if (c.equals("3")) rg.generateBusUsageReport();
        else if (c.equals("4")) rg.generatePassengerStatisticsReport();
        else if (c.equals("5")) rg.generateAllReports();
        else System.out.println("Invalid choice.");
    }
}
