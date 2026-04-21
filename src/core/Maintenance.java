package core;

import abstraction.Vehicle;

public class Maintenance {

    private String  maintenanceId;
    private Vehicle vehicle;
    private String  maintenanceDate;
    private String  description;

    public Maintenance() {
        maintenanceId   = "M000";
        maintenanceDate = "2026-01-01";
        description     = "Routine Check";
    }

    public Maintenance(String maintenanceId, Vehicle vehicle,
                       String maintenanceDate, String description) {
        this.maintenanceId   = maintenanceId;
        this.vehicle         = vehicle;
        this.maintenanceDate = maintenanceDate;
        this.description     = description;
    }

    public String  getMaintenanceId()   { return maintenanceId; }
    public Vehicle getVehicle()         { return vehicle; }
    public String  getMaintenanceDate() { return maintenanceDate; }
    public String  getDescription()     { return description; }

    public void setMaintenanceId(String maintenanceId)   { this.maintenanceId = maintenanceId; }
    public void setVehicle(Vehicle vehicle)              { this.vehicle = vehicle; }
    public void setMaintenanceDate(String date)          { this.maintenanceDate = date; }
    public void setDescription(String description)       { this.description = description; }

    public void scheduleMaintenance() {
        System.out.println("Maintenance [" + maintenanceId + "] on "
                         + maintenanceDate + " for vehicle "
                         + (vehicle != null ? vehicle.getVehicleId() : "N/A")
                         + " : " + description);
    }

    @Override
    public String toString() {
        return "Maintenance[ ID: " + maintenanceId
             + " | Vehicle: " + (vehicle != null ? vehicle.getVehicleId() : "N/A")
             + " | Date: " + maintenanceDate
             + " | Desc: " + description + " ]";
    }
}
