package core;

public class Driver {

    private String driverId;
    private String name;
    private String licenseNumber;
    private int    experience;

    public Driver() {
        driverId      = "D000";
        name          = "Unknown";
        licenseNumber = "LIC000";
        experience    = 0;
    }

    public Driver(String driverId, String name, String licenseNumber, int experience) {
        this.driverId      = driverId;
        this.name          = name;
        this.licenseNumber = licenseNumber;
        this.experience    = experience;
    }

    public String getDriverId()      { return driverId; }
    public String getName()          { return name; }
    public String getLicenseNumber() { return licenseNumber; }
    public int    getExperience()    { return experience; }

    public void setDriverId(String driverId)           { this.driverId = driverId; }
    public void setName(String name)                   { this.name = name; }
    public void setLicenseNumber(String licenseNumber) { this.licenseNumber = licenseNumber; }
    public void setExperience(int experience)          { this.experience = experience; }

    @Override
    public String toString() {
        return "Driver[ ID: " + driverId
             + " | Name: " + name
             + " | License: " + licenseNumber
             + " | Experience: " + experience + " yrs ]";
    }
}
