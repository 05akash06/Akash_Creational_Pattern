// VehicleBuilder.java
// Interface defining the steps to construct a Vehicle. (Builder Pattern)
public interface VehicleBuilder {
    void buildEngine(String engineType);
    void buildChassis(String chassisType);
    void setEnvironment(String environment);
    Vehicle getResult();
}
