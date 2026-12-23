package org.divyesh.panchasara.devicepool;

import org.divyesh.panchasara.model.Device;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class DevicePool {
    private Map<UUID, Device> pool;

    public DevicePool() {
        this.pool = new HashMap<>();
    }

    public void addDevice(Device device) {
        pool.put(device.getDeviceId(), device);
        System.out.println("New Device Registered ID: " + device.getDeviceId());
    }

    public Device getDevice(UUID id) {
        return pool.get(id);
    }

    public int[] getZoneSummary(String zone) {
        int[] summary = new int[3];

        for (UUID key : pool.keySet()) {
            Device d = pool.get(key);
            if (d.getZone().equals(zone)) {
                int state = d.getDeviceState();

                if (state == 0) summary[0]++;
                if (state == 1) summary[1]++;
                if (state == 2) summary[2]++;
            }
        }

        return  summary;
    }
}
