// Truck.java
// A concrete implementation of the Vehicle product.
public class Truck implements Vehicle {
    private final String engineType;
    private final String chassisType;
    private final String environment;

    // Constructor populated by the Builder
    public Truck(String environment, String engineType, String chassisType) {
        this.environment = environment;
        this.engineType = engineType;
        this.chassisType = chassisType;
    }

    @Override
    public void displayVehicleDetails() {
        System.out.println("  - Vehicle Type: Pickup Truck");
        System.out.println("  - Environment: " + environment);
        System.out.println("  - Engine Type: " + engineType);
        System.out.println("  - Chassis Type: " + chassisType);
    }
}
