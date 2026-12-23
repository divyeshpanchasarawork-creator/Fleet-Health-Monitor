package org.divyesh.panchasara.api;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;

public interface DeviceAPIContract {
    public UUID addDevice(String zone);

    public void addSample(UUID deviceId, String metric, Double value, LocalDateTime timeStamp);

    public Map<LocalDateTime, Double> getRecentSamples(UUID deviceId, String metric, long count);

    public void getZoneSummary(String zone);
}
