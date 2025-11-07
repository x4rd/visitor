package visitors;

import devices.Light;
import devices.Thermostat;
import devices.SecurityCamera;

public class EnergyUsageVisitor implements DeviceVisitor {
    private double totalUsage = 0.0;

    @Override
    public void visit(Light light) {
        if (light.isOn()) totalUsage += light.getPowerWatts() * 1.0;
    }

    @Override
    public void visit(Thermostat thermostat) {
        totalUsage += Math.abs(thermostat.getTargetTemperature() - thermostat.getCurrentTemperature()) * 5;
    }

    @Override
    public void visit(SecurityCamera camera) {
        if (camera.isRecording()) totalUsage += 15;
    }

    public double getTotalUsage() {
        return totalUsage;
    }
}
