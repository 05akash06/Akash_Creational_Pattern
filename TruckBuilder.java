// TruckBuilder.java
// Concrete Builder for constructing a Truck object. (Builder Pattern)
public class TruckBuilder implements VehicleBuilder {
    private String environment;
    private String engineType;
    private String chassisType;

    @Override
    public void setEnvironment(String environment) {
        this.environment = environment;
    }

    @Override
    public void buildEngine(String engineType) {
        this.engineType = engineType;
    }

    @Override
    public void buildChassis(String chassisType) {
        this.chassisType = chassisType;
    }

    // Returns the fully constructed Truck object.
    @Override
    public Vehicle getResult() {
        if (environment == null || engineType == null || chassisType == null) {
            throw new IllegalStateException("Truck components must be fully assembled.");
        }
        return new Truck(environment, engineType, chassisType);
    }
}
