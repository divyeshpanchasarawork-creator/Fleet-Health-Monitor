package org.divyesh.panchasara.manager;

import org.divyesh.panchasara.model.Device;
import org.divyesh.panchasara.model.DeviceStatus;
import org.divyesh.panchasara.model.Sample;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class DeviceManager {
    private final Map<UUID, Device> devicePool;
    private final ZoneManager zoneManager;

    public DeviceManager() {
        this.devicePool = new HashMap<>();
        this.zoneManager = new ZoneManager();
    }

    public UUID addDevice(UUID deviceId, String zone) {
        if (devicePool.containsKey(deviceId)) {
            return null;
        }

        Device device = new Device(deviceId, zone);

        devicePool.put(deviceId, device);
        zoneManager.add(device);

        return deviceId;
    }

    public boolean removeDevice(UUID deviceId) {
        Device device = devicePool.getOrDefault(deviceId, null);
        if (device == null) return false;

        zoneManager.remove(device);
        devicePool.remove(deviceId);

        return true;
    }

    public void addSample(UUID deviceId, String metric, LocalDateTime timeStamp, Double value) {
        Device device = devicePool.getOrDefault(deviceId, null);

        if (device == null) return;;

        ArrayList<Sample> readings = device.getReadings().get(metric);
        Sample sample = new Sample(timeStamp, value);

        readings.add(sample);

        if (timeStamp.minusSeconds(60).isBefore(device.getLastReceivedAt())) {
            int n = readings.size();
            int ptr = n - 1;

            boolean isAbove95 = true;

            while (ptr >= 0 && ptr >= n - 3) {
                if (readings.get(ptr).getValue() < 95) {
                    isAbove95 = false;
                    break;
                }
                ptr--;
            }

            DeviceStatus prev = device.getStatus();

            if (isAbove95) {
                zoneManager.updateStatus(device.getZone(), prev, DeviceStatus.UN_HEALTHY);
                device.setStatus(DeviceStatus.UN_HEALTHY);

                sendAlert(device, prev, DeviceStatus.UN_HEALTHY, timeStamp);
            } else if (value > 85) {
                zoneManager.updateStatus(device.getZone(), prev, DeviceStatus.DEGRADED);
                device.setStatus(DeviceStatus.DEGRADED);

                sendAlert(device, prev, DeviceStatus.DEGRADED, timeStamp);
            } else if (prev != DeviceStatus.HEALTHY){
                zoneManager.updateStatus(device.getZone(), prev, DeviceStatus.HEALTHY);
                device.setStatus(DeviceStatus.HEALTHY);

                sendAlert(device, prev, DeviceStatus.HEALTHY, timeStamp);
            }

        } else {
            DeviceStatus status = device.getStatus();
            DeviceStatus latest = DeviceStatus.UN_HEALTHY;

            zoneManager.updateStatus(device.getZone(), status, latest);
            device.setStatus(latest);

            if (status != latest) sendAlert(device, status, latest, timeStamp);
        }

        device.setLastReceivedAt(timeStamp);
    }

    public void getZoneSummary(String zone) {
        Map<DeviceStatus, Integer> zoneSummary =  zoneManager.getZoneSummary(zone);
        System.out.println(zoneSummary);
    }

    private void sendAlert(Device device, DeviceStatus curr, DeviceStatus latest, LocalDateTime timeStamp) {
        if (latest == curr) return;

        String message = "[ALERT] " + timeStamp + " " + device.getDeviceId() +" " + curr + " -> " + latest;

        System.out.println(message);
    }
}
