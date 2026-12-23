package org.divyesh.panchasara.manager;

import org.divyesh.panchasara.model.Device;
import org.divyesh.panchasara.model.DeviceStatus;

import java.util.*;

public class ZoneManager {
    private final Map<String, Set<UUID>> zonePool;
    private final Map<String, Map<DeviceStatus, Integer>> zoneHealths;

    public ZoneManager() {
        this.zonePool = new HashMap<>();
        this.zoneHealths = new HashMap<>();
    }

    public void add(Device device) {
        String zone = device.getZone();
        UUID deviceId = device.getDeviceId();

        zonePool.putIfAbsent(zone, new HashSet<>());
        zoneHealths.putIfAbsent(zone, defaultZoneHealth(zone));

        if (zonePool.get(zone).add(deviceId)) {
            Map<DeviceStatus, Integer> health = zoneHealths.get(zone);

            health.merge(device.getStatus(), 1, Integer::sum);
        }
    }

    public void remove(Device device) {
        String zone = device.getZone();
        UUID deviceId = device.getDeviceId();

        Set<UUID> devices = zonePool.get(zone);

        if (devices == null || !devices.remove(deviceId)) {
            return;
        }

        Map<DeviceStatus, Integer> health = zoneHealths.get(zone);
        health.put(device.getStatus(), health.get(device.getStatus()) - 1);
    }

    public Map<DeviceStatus, Integer> getZoneSummary(String zone) {
        return zoneHealths.get(zone);
    }

    public void updateStatus(String zone, DeviceStatus currentStatus, DeviceStatus latestStatus) {
        if (currentStatus == latestStatus) return;

        Map<DeviceStatus, Integer> health = zoneHealths.get(zone);

        health.put(currentStatus, health.get(currentStatus) - 1);
        health.put(latestStatus, health.get(latestStatus) + 1);
    }

    private Map<DeviceStatus, Integer> defaultZoneHealth(String zone) {
        Map<DeviceStatus, Integer> health = new HashMap<>();

        health.put(DeviceStatus.HEALTHY, 0);
        health.put(DeviceStatus.DEGRADED, 0);
        health.put(DeviceStatus.UN_HEALTHY, 0);

        return health;
    }
}
