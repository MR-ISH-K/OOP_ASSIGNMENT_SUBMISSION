package buses;

public class CityBus extends BusManager {

    private boolean hasAirConditioning;

    public CityBus() {
        super();
        hasAirConditioning = false;
    }

    public CityBus(String vehicleId, String vehicleName, int capacity, String fuelType,
                   String currentLocation, String status, String driverName,
                   String busNumber, String routeAssigned, boolean hasAirConditioning) {
        super(vehicleId, vehicleName, capacity, fuelType,
              currentLocation, status, driverName, busNumber, routeAssigned);
        this.hasAirConditioning = hasAirConditioning;
    }

    public boolean isHasAirConditioning()            { return hasAirConditioning; }
    public void setHasAirConditioning(boolean value) { this.hasAirConditioning = value; }

    @Override
    public void startVehicle() {
        setStatus("Running");
        System.out.println("[CityBus] " + getBusNumber() + " started. AC: " + (hasAirConditioning ? "ON" : "OFF"));
    }

    @Override
    public double calculateFuelConsumption(double distance) {
        double c = distance * 0.12;
        System.out.println("[CityBus] Fuel: " + c + " L for " + distance + " km");
        return c;
    }

    @Override
    public String generateVehicleReport() {
        return super.generateVehicleReport() + "\nType: City Bus | AC: " + (hasAirConditioning ? "Yes" : "No");
    }

    @Override
    public String toString() {
        return "[ CITY BUS ]\n" + super.toString()
             + "\nAC         : " + (hasAirConditioning ? "Yes" : "No");
    }
}
