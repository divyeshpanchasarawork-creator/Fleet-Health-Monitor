package org.divyesh.panchasara.model;

import java.time.LocalDateTime;

public class Sample {
    private final LocalDateTime timeStamp;
    private final Double value;

    public Sample(LocalDateTime timeStamp, Double value) {
        this.timeStamp = timeStamp;
        this.value = value;
    }

    public LocalDateTime getTimeStamp() {
        return timeStamp;
    }

    public Double getValue() {
        return value;
    }
}
