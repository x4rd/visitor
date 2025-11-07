package devices;

import visitors.DeviceVisitor;

public class Thermostat implements Device {
    private String id;
    private double currentTemperature;
    private double targetTemperature;

    public Thermostat(String id, double currentTemperature, double targetTemperature) {
        this.id = id;
        this.currentTemperature = currentTemperature;
        this.targetTemperature = targetTemperature;
    }

    public String getId() {
        return id;
    }

    public double getCurrentTemperature() {
        return currentTemperature;
    }

    public double getTargetTemperature() {
        return targetTemperature;
    }

    @Override
    public void accept(DeviceVisitor visitor) {
        visitor.visit(this);
    }
}
