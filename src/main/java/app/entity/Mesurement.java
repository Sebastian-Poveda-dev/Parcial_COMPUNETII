package app.entity;

public class Mesurement {
    private Integer id;
    private long timestamp;
    private double value;
    private Integer deviceId;

    public Mesurement(Integer id, long timestamp, double value, Integer deviceId) {
        this.id = id;
        this.timestamp = timestamp;
        this.value = value;
        this.deviceId = deviceId;
    }

    public Mesurement() {}

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }

    public double getValue() {
        return value;
    }

    public void setValue(double value) {
        this.value = value;
    }

    public Integer getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(Integer deviceId) {
        this.deviceId = deviceId;
    }

    @Override
    public String toString() {
        return "Device ID:" + deviceId + " Timestamp:" + timestamp + " Value:" + value;
    }
}
