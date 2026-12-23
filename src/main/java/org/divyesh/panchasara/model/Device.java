package org.divyesh.panchasara.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class Device {
    private final UUID deviceId;
    private final String zone;
    private final Map<String, ArrayList<Sample>> readings;
    private LocalDateTime lastReceivedAt;
    private DeviceStatus status;

    public Device(UUID deviceId, String zone) {
        this.deviceId = deviceId;
        this.zone = zone;
        this.readings = new HashMap<>();
        readings.put("TEMP", new ArrayList<>());
        readings.put("ERR", new ArrayList<>());
        status = DeviceStatus.HEALTHY;
        lastReceivedAt = LocalDateTime.now();
    }

    public UUID getDeviceId() {
        return deviceId;
    }

    public String getZone() {
        return zone;
    }

    public Map<String, ArrayList<Sample>> getReadings() {
        return readings;
    }

    public LocalDateTime getLastReceivedAt() {
        return lastReceivedAt;
    }

    public void setLastReceivedAt(LocalDateTime lastReceivedAt) {
        this.lastReceivedAt = lastReceivedAt;
    }

    public DeviceStatus getStatus() {
        return status;
    }

    public void setStatus(DeviceStatus status) {
        this.status = status;
    }
}
