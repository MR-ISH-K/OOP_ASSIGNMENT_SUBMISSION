package buses;

public class SchoolBus extends BusManager {

    private String schoolName;

    public SchoolBus() {
        super();
        schoolName = "Unknown School";
    }

    public SchoolBus(String vehicleId, String vehicleName, int capacity, String fuelType,
                     String currentLocation, String status, String driverName,
                     String busNumber, String routeAssigned, String schoolName) {
        super(vehicleId, vehicleName, capacity, fuelType,
              currentLocation, status, driverName, busNumber, routeAssigned);
        this.schoolName = schoolName;
    }

    public String getSchoolName()            { return schoolName; }
    public void   setSchoolName(String name) { this.schoolName = name; }

    @Override
    public void startVehicle() {
        setStatus("Running");
        System.out.println("[SchoolBus] " + getBusNumber() + " started for " + schoolName);
    }

    @Override
    public void performMaintenanceCheck() {
        System.out.println("[SchoolBus] Child safety check complete. Bus " + getBusNumber() + " is safe.");
    }

    @Override
    public double calculateFare() { return 1.50; }

    @Override
    public String toString() {
        return "[ SCHOOL BUS ]\n" + super.toString()
             + "\nSchool     : " + schoolName;
    }
}
