// CarBuilder.java
// Concrete Builder for constructing a Car object. (Builder Pattern)
public class CarBuilder implements VehicleBuilder {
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

    // Returns the fully constructed Car object.
    @Override
    public Vehicle getResult() {
        if (environment == null || engineType == null || chassisType == null) {
            throw new IllegalStateException("Car components must be fully assembled.");
        }
        return new Car(environment, engineType, chassisType);
    }
}
