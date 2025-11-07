package visitors;

import devices.Light;
import devices.Thermostat;
import devices.SecurityCamera;

public class StatusReportVisitor implements DeviceVisitor {

    @Override
    public void visit(Light light) {
        System.out.println("Light " + light.getId() + " is " + (light.isOn() ? "ON" : "OFF"));
    }

    @Override
    public void visit(Thermostat thermostat) {
        System.out.println("Thermostat " + thermostat.getId() +
                " temperature: " + thermostat.getCurrentTemperature() +
                "°C → Target: " + thermostat.getTargetTemperature() + "°C");
    }

    @Override
    public void visit(SecurityCamera camera) {
        System.out.println("Camera " + camera.getId() + " is " +
                (camera.isRecording() ? "Recording" : "Idle"));
    }
}
