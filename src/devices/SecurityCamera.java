package devices;

import visitors.DeviceVisitor;

public class SecurityCamera implements Device {
    private String id;
    private boolean isRecording;
    private int resolution;

    public SecurityCamera(String id, boolean isRecording, int resolution) {
        this.id = id;
        this.isRecording = isRecording;
        this.resolution = resolution;
    }

    public String getId() {
        return id;
    }

    public boolean isRecording() {
        return isRecording;
    }

    public int getResolution() {
        return resolution;
    }

    @Override
    public void accept(DeviceVisitor visitor) {
        visitor.visit(this);
    }
}
