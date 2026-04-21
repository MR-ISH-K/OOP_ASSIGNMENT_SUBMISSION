package utils;

import buses.BusManager;
import core.Booking;
import core.Passenger;
import core.Payment;

public class ReportGenerator {

    private Booking[]    bookings;
    private int          bookingCount;
    private BusManager[] buses;
    private int          busCount;
    private Passenger[]  passengers;
    private int          passengerCount;
    private Payment[]    payments;
    private int          paymentCount;

    public ReportGenerator(Booking[] bookings, int bookingCount,
                           BusManager[] buses, int busCount,
                           Passenger[] passengers, int passengerCount,
                           Payment[] payments, int paymentCount) {
        this.bookings       = bookings;
        this.bookingCount   = bookingCount;
        this.buses          = buses;
        this.busCount       = busCount;
        this.passengers     = passengers;
        this.passengerCount = passengerCount;
        this.payments       = payments;
        this.paymentCount   = paymentCount;
    }

    public void generateDailyBookingReport() {
        System.out.println("\n==========================================");
        System.out.println("         DAILY BOOKING REPORT            ");
        System.out.println("  Total Bookings: " + bookingCount);
        System.out.println("------------------------------------------");
        if (bookingCount == 0) {
            System.out.println("  No bookings found.");
        } else {
            for (int i = 0; i < bookingCount; i++) {
                System.out.println("  " + bookings[i]);
                System.out.println("  ------");
            }
        }
        System.out.println("==========================================\n");
    }

    public void generateRevenueReport() {
        System.out.println("\n==========================================");
        System.out.println("            REVENUE REPORT               ");
        System.out.println("------------------------------------------");
        double total = 0;
        int found = 0;
        for (int i = 0; i < paymentCount; i++) {
            if (payments[i].getPaymentStatus().equals("Completed")) {
                System.out.println("  " + payments[i]);
                total += payments[i].getAmount();
                found++;
            }
        }
        if (found == 0) {
            System.out.println("  No completed payments yet.");
        }
        System.out.println("------------------------------------------");
        System.out.println("  TOTAL REVENUE: $" + total);
        System.out.println("==========================================\n");
    }

    public void generateBusUsageReport() {
        System.out.println("\n==========================================");
        System.out.println("           BUS USAGE REPORT              ");
        System.out.println("------------------------------------------");
        if (busCount == 0) {
            System.out.println("  No buses registered.");
        } else {
            for (int i = 0; i < busCount; i++) {
                BusManager b = buses[i];
                System.out.println("  Bus: " + b.getBusNumber()
                        + " | " + b.getVehicleName()
                        + " | Booked: " + b.getSeatCount()
                        + "/" + b.getCapacity());
            }
        }
        System.out.println("==========================================\n");
    }

    public void generatePassengerStatisticsReport() {
        System.out.println("\n==========================================");
        System.out.println("       PASSENGER STATISTICS REPORT       ");
        System.out.println("  Total Passengers: " + passengerCount);
        System.out.println("------------------------------------------");
        if (passengerCount == 0) {
            System.out.println("  No passengers registered.");
        } else {
            for (int i = 0; i < passengerCount; i++) {
                System.out.println("  " + passengers[i]);
            }
        }
        System.out.println("==========================================\n");
    }

    public void generateAllReports() {
        generateDailyBookingReport();
        generateRevenueReport();
        generateBusUsageReport();
        generatePassengerStatisticsReport();
    }
}
