// OffRoadFactory.java
// Concrete Factory for creating heavy-duty off-road components.
public class OffRoadFactory implements VehicleFactory {
    @Override
    public String createEngine() {
        return "Diesel V8 (High Torque)";
    }

    @Override
    public String createChassis() {
        return "Heavy-Duty Steel (Off-Road Suspension)";
    }
}
