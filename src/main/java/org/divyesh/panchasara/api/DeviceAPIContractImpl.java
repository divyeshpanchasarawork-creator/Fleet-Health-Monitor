package org.divyesh.panchasara.api;

import org.divyesh.panchasara.devicepool.DevicePool;
import org.divyesh.panchasara.model.Device;

import java.time.LocalDateTime;
import java.util.*;

public class DeviceAPIContractImpl implements DeviceAPIContract{

    private static DevicePool devicePool;

    public DeviceAPIContractImpl() {
        devicePool = new DevicePool();
    }

    @Override
    public UUID addDevice(String zone) {
        Device device = new Device(UUID.randomUUID(), zone);
        devicePool.addDevice(device);
        return device.getDeviceId();
    }

    @Override
    public void addSample(UUID deviceId, String metric, Double value, LocalDateTime timeStamp) {
        Device device = devicePool.getDevice(deviceId);
        Map<LocalDateTime, Double> map = null;

        if (metric.equals("TEMP")) {
            map = device.getTemperatureReading();
        }
        if (metric.equals("ERR")) {
            map = device.getErrorReading();
        }

        map.put(timeStamp, value);
    }

    @Override
    public Map<LocalDateTime, Double> getRecentSamples(UUID deviceId, String metric, long count) {
        Device device = devicePool.getDevice(deviceId);

        Map<LocalDateTime, Double> map = null;

        if (metric.equals("TEMP")) {
            map = device.getTemperatureReading();
        }
        if (metric.equals("ERR")) {
            map = device.getErrorReading();
        }

        Map<LocalDateTime, Double> result = new TreeMap<>(Collections.reverseOrder());

        Iterator<Map.Entry<LocalDateTime, Double>> iterator = result.entrySet().iterator();

        while (iterator.hasNext() && count-- > 0) {
            Map.Entry<LocalDateTime, Double> entry = iterator.next();
            result.put(entry.getKey(), entry.getValue());
        }

        return result;
    }

    @Override
    public void getZoneSummary(String zone) {
        int[] summary =  devicePool.getZoneSummary(zone);

        System.out.println("Healthy : " + summary[0]);
        System.out.println("Degraded : " + summary[1]);
        System.out.println("UnHealthy : " + summary[2]);
    }
}
