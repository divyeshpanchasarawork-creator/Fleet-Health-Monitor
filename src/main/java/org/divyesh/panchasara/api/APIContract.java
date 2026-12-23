package org.divyesh.panchasara.api;

import java.time.LocalDateTime;
import java.util.UUID;

public interface APIContract {
    public void addDevice(UUID uuid, String zone);

    public void addSample(UUID deviceId, String metric, LocalDateTime timeStamp, Double value);

    public void getZoneSummary(String zone);
}
