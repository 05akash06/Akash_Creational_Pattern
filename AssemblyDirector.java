// AssemblyDirector.java
// Director: Manages the construction process using the Builder.
// Main App: Demonstrates both the Abstract Factory and Builder patterns.

public class AssemblyDirector {

    // Method to construct any vehicle type using a specific factory (Abstract Factory)
    public static Vehicle assembleVehicle(VehicleBuilder builder, VehicleFactory factory, String vehicleType) {
        System.out.println("\n--- Starting Assembly: " + vehicleType + " ---");

        // 1. Get Environment-specific parts from the Abstract Factory
        String engine = factory.createEngine();
        String chassis = factory.createChassis();
        
        // 2. Use the Builder to assemble the parts
        // Determine environment name based on the Factory class name
        String environmentName = factory.getClass().getSimpleName().replace("Factory", "");
        builder.setEnvironment(environmentName);
        builder.buildEngine(engine);
        builder.buildChassis(chassis);

        System.out.println("  * Parts Sourced: Engine (" + engine + "), Chassis (" + chassis + ")");
        System.out.println("  * Assembly Complete.");
        
        return builder.getResult();
    }

    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("EXERCISE 1, PART 1: CREATIONAL PATTERNS DEMO");
        System.out.println("Patterns: Abstract Factory & Builder");
        System.out.println("==================================================");
        
        // --- 1. URBAN MANUFACTURING USE CASE (Car) ---
        
        // Abstract Factory Setup: Choose the Urban Parts Family
        VehicleFactory urbanFactory = new UrbanFactory();
        
        // Builder Setup: Define the Car product builder
        VehicleBuilder carBuilder = new CarBuilder();

        // Director (Main App) Assembles the Car using Urban Parts
        Vehicle urbanCar = assembleVehicle(carBuilder, urbanFactory, "Urban Car");
        
        // Display Final Product
        System.out.println("\n✅ Final Product Details (Urban Car):");
        urbanCar.displayVehicleDetails();
        System.out.println("--------------------------------------------------");


        // --- 2. OFF-ROAD MANUFACTURING USE CASE (Truck) ---
        
        // Abstract Factory Setup: Choose the Off-Road Parts Family
        VehicleFactory offRoadFactory = new OffRoadFactory(); // Now correctly uses the new file
        
        // Builder Setup: Define the Truck product builder
        VehicleBuilder truckBuilder = new TruckBuilder(); // Now correctly uses the new file

        // Director (Main App) Assembles the Truck using Off-Road Parts
        Vehicle offRoadTruck = assembleVehicle(truckBuilder, offRoadFactory, "Off-Road Truck");

        // Display Final Product
        System.out.println("\n✅ Final Product Details (Off-Road Truck):");
        offRoadTruck.displayVehicleDetails();
        System.out.println("--------------------------------------------------");
    }
}
