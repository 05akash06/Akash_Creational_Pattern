// UrbanFactory.java
// Concrete Factory for creating lightweight urban components.
public class UrbanFactory implements VehicleFactory {
    @Override
    public String createEngine() {
        return "Electric (High Efficiency)";
    }

    @Override
    public String createChassis() {
        return "Lightweight Aluminum (City Optimized)";
    }
}
