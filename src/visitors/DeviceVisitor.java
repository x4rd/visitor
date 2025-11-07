package visitors;

import devices.Light;
import devices.Thermostat;
import devices.SecurityCamera;

public interface DeviceVisitor {
    void visit(Light light);
    void visit(Thermostat thermostat);
    void visit(SecurityCamera camera);
}