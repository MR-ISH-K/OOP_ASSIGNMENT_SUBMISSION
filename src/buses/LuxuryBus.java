package buses;

public class LuxuryBus extends BusManager {

    private boolean hasWifi;

    public LuxuryBus() {
        super();
        hasWifi = true;
    }

    public LuxuryBus(String vehicleId, String vehicleName, int capacity, String fuelType,
                     String currentLocation, String status, String driverName,
                     String busNumber, String routeAssigned, boolean hasWifi) {
        super(vehicleId, vehicleName, capacity, fuelType,
              currentLocation, status, driverName, busNumber, routeAssigned);
        this.hasWifi = hasWifi;
    }

    public boolean isHasWifi()           { return hasWifi; }
    public void    setHasWifi(boolean w) { this.hasWifi = w; }

    @Override
    public void startVehicle() {
        setStatus("Running");
        System.out.println("[LuxuryBus] " + getBusNumber() + " started. WiFi: " + (hasWifi ? "ON" : "OFF"));
    }

    @Override
    public double calculateFuelConsumption(double distance) {
        double c = distance * 0.20;
        System.out.println("[LuxuryBus] Fuel: " + c + " L for " + distance + " km");
        return c;
    }

    @Override
    public double calculateFare() { return 25.00; }

    @Override
    public String toString() {
        return "[ LUXURY BUS ]\n" + super.toString()
             + "\nWiFi       : " + (hasWifi ? "Yes" : "No");
    }
}
