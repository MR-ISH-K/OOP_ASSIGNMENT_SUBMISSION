package buses;

public class TouristBus extends BusManager {

    private String tourPackage;

    public TouristBus() {
        super();
        tourPackage = "Standard Tour";
    }

    public TouristBus(String vehicleId, String vehicleName, int capacity, String fuelType,
                      String currentLocation, String status, String driverName,
                      String busNumber, String routeAssigned, String tourPackage) {
        super(vehicleId, vehicleName, capacity, fuelType,
              currentLocation, status, driverName, busNumber, routeAssigned);
        this.tourPackage = tourPackage;
    }

    public String getTourPackage()           { return tourPackage; }
    public void   setTourPackage(String pkg) { this.tourPackage = pkg; }

    @Override
    public void startVehicle() {
        setStatus("Running");
        System.out.println("[TouristBus] " + getBusNumber() + " started. Tour: " + tourPackage);
    }

    @Override
    public double calculateFuelConsumption(double distance) {
        double c = distance * 0.14;
        System.out.println("[TouristBus] Fuel: " + c + " L for " + distance + " km");
        return c;
    }

    @Override
    public double calculateFare() { return 30.00; }

    @Override
    public String toString() {
        return "[ TOURIST BUS ]\n" + super.toString()
             + "\nTour Pkg   : " + tourPackage;
    }
}
