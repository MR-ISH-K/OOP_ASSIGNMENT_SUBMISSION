package buses;

public class ElectricBus extends BusManager {

    private double batteryCapacity;

    public ElectricBus() {
        super();
        batteryCapacity = 200.0;
        setFuelType("Electric");
    }

    public ElectricBus(String vehicleId, String vehicleName, int capacity,
                       String currentLocation, String status, String driverName,
                       String busNumber, String routeAssigned, double batteryCapacity) {
        super(vehicleId, vehicleName, capacity, "Electric",
              currentLocation, status, driverName, busNumber, routeAssigned);
        this.batteryCapacity = batteryCapacity;
    }

    public double getBatteryCapacity()           { return batteryCapacity; }
    public void   setBatteryCapacity(double kWh) { this.batteryCapacity = kWh; }

    @Override
    public void startVehicle() {
        setStatus("Running");
        System.out.println("[ElectricBus] " + getBusNumber() + " started silently. Battery: " + batteryCapacity + " kWh");
    }

    @Override
    public double calculateFuelConsumption(double distance) {
        double e = distance * 0.5;
        System.out.println("[ElectricBus] Energy used: " + e + " kWh for " + distance + " km");
        return e;
    }

    @Override
    public void performMaintenanceCheck() {
        System.out.println("[ElectricBus] Battery & motor check complete. " + batteryCapacity + " kWh.");
    }

    @Override
    public String toString() {
        return "[ ELECTRIC BUS ]\n" + super.toString()
             + "\nBattery    : " + batteryCapacity + " kWh";
    }
}
