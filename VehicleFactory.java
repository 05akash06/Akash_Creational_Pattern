// VehicleFactory.java
// Abstract Factory interface for creating families of related parts. (Abstract Factory Pattern)
public interface VehicleFactory {
    // Defines the factory method for creating the engine part.
    String createEngine();
    
    // Defines the factory method for creating the chassis part.
    String createChassis();
}
