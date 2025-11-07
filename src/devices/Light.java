package devices;

import visitors.DeviceVisitor;

public class Light implements Device {
    private String id;
    private int powerWatts;
    private boolean isOn;

    public Light(String id, int powerWatts, boolean isOn) {
        this.id = id;
        this.powerWatts = powerWatts;
        this.isOn = isOn;
    }

    public String getId() {
        return id;
    }

    public int getPowerWatts() {
        return powerWatts;
    }

    public boolean isOn() {
        return isOn;
    }

    @Override
    public void accept(DeviceVisitor visitor) {
        visitor.visit(this);
    }
}
