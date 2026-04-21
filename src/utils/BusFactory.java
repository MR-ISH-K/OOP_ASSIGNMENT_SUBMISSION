package utils;

import buses.*;

public class BusFactory {

    public static BusManager createBus(String type, String vehicleId, String vehicleName,
                                       int capacity, String currentLocation,
                                       String driverName, String busNumber, String routeAssigned) {
        if (type.equalsIgnoreCase("CityBus")) {
            return new CityBus(vehicleId, vehicleName, capacity, "Diesel",
                    currentLocation, "Idle", driverName, busNumber, routeAssigned, true);
        }
        if (type.equalsIgnoreCase("ExpressBus")) {
            return new ExpressBus(vehicleId, vehicleName, capacity, "Diesel",
                    currentLocation, "Idle", driverName, busNumber, routeAssigned, 130);
        }
        if (type.equalsIgnoreCase("LuxuryBus")) {
            return new LuxuryBus(vehicleId, vehicleName, capacity, "Diesel",
                    currentLocation, "Idle", driverName, busNumber, routeAssigned, true);
        }
        if (type.equalsIgnoreCase("SchoolBus")) {
            return new SchoolBus(vehicleId, vehicleName, capacity, "Diesel",
                    currentLocation, "Idle", driverName, busNumber, routeAssigned, "Local School");
        }
        if (type.equalsIgnoreCase("TouristBus")) {
            return new TouristBus(vehicleId, vehicleName, capacity, "Diesel",
                    currentLocation, "Idle", driverName, busNumber, routeAssigned, "City Tour");
        }
        if (type.equalsIgnoreCase("ElectricBus")) {
            return new ElectricBus(vehicleId, vehicleName, capacity,
                    currentLocation, "Idle", driverName, busNumber, routeAssigned, 300.0);
        }
        System.out.println("ERROR: Unknown bus type.");
        return null;
    }
}
