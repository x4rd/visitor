package devices;

import visitors.DeviceVisitor;

public interface Device {
    void accept(DeviceVisitor visitor);
}
