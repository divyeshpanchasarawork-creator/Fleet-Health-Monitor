package org.divyesh.panchasara.api;

import org.divyesh.panchasara.manager.DeviceManager;

import java.time.LocalDateTime;
import java.util.UUID;

public class ApiContractImpl implements ApiContract {
    private final DeviceManager deviceManager;

    public ApiContractImpl() {
        this.deviceManager = new DeviceManager();
    }

    @Override
    public void addDevice(UUID deviceId, String zone) {
        deviceManager.addDevice(deviceId, zone);
    }

    @Override
    public void addSample(UUID deviceId, String metric, LocalDateTime timeStamp, Double value) {
        deviceManager.addSample(deviceId, metric, timeStamp, value);
    }

    @Override
    public void getZoneSummary(String zone) {
        deviceManager.getZoneSummary(zone);
    }
}
