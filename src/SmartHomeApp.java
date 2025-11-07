import devices.*;
import visitors.*;

import java.util.List;

public class SmartHomeApp {
    public static void main(String[] args) {
        List<Device> devices = List.of(
                new Light("Light1", 60, true),
                new Thermostat("Thermostat1", 20.5, 23.0),
                new SecurityCamera("Camera1", true, 1080)
        );

        DeviceVisitor statusVisitor = new StatusReportVisitor();
        EnergyUsageVisitor energyVisitor = new EnergyUsageVisitor();

        System.out.println("Device Status Report:");
        devices.forEach(device -> device.accept(statusVisitor));

        devices.forEach(device -> device.accept(energyVisitor));
        System.out.println("\nTotal Energy Usage: " + energyVisitor.getTotalUsage() + " W");
    }
}
