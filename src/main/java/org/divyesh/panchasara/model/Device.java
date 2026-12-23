package org.divyesh.panchasara.model;

import java.time.LocalDateTime;
import java.util.*;

public class Device {
    private final UUID deviceId;
    private final String zone;
    private final Map<LocalDateTime, Double> temperatureReading;
    private final Map<LocalDateTime, Double> errorReading;
    private int deviceState;

    public Device(UUID deviceId, String zone) {
        this.deviceId = deviceId;
        this.zone = zone;
        this.temperatureReading = new TreeMap<>(Collections.reverseOrder());
        this.errorReading = new TreeMap<>(Collections.reverseOrder());
    }

    public UUID getDeviceId() {
        return deviceId;
    }

    public String getZone() {
        return zone;
    }

    public Map<LocalDateTime, Double> getTemperatureReading() {
        return temperatureReading;
    }


    public Map<LocalDateTime, Double> getErrorReading() {
        return errorReading;
    }

    public int getDeviceState() {
        return deviceState;
    }

    public void setDeviceState(int deviceState) {
        this.deviceState = deviceState;
    }
}
