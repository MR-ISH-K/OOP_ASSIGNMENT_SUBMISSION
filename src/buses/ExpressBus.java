package buses;

public class ExpressBus extends BusManager {

    private int maxSpeed;

    public ExpressBus() {
        super();
        maxSpeed = 120;
    }

    public ExpressBus(String vehicleId, String vehicleName, int capacity, String fuelType,
                      String currentLocation, String status, String driverName,
                      String busNumber, String routeAssigned, int maxSpeed) {
        super(vehicleId, vehicleName, capacity, fuelType,
              currentLocation, status, driverName, busNumber, routeAssigned);
        this.maxSpeed = maxSpeed;
    }

    public int  getMaxSpeed()       { return maxSpeed; }
    public void setMaxSpeed(int ms) { this.maxSpeed = ms; }

    @Override
    public void startVehicle() {
        setStatus("Running");
        System.out.println("[ExpressBus] " + getBusNumber() + " started. Max speed: " + maxSpeed + " km/h");
    }

    @Override
    public double calculateFuelConsumption(double distance) {
        double c = distance * 0.18;
        System.out.println("[ExpressBus] Fuel: " + c + " L for " + distance + " km");
        return c;
    }

    @Override
    public double calculateFare() { return 10.00; }

    @Override
    public String toString() {
        return "[ EXPRESS BUS ]\n" + super.toString()
             + "\nMax Speed  : " + maxSpeed + " km/h";
    }
}
