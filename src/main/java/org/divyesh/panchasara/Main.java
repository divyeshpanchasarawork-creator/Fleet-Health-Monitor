package org.divyesh.panchasara;

import org.divyesh.panchasara.api.DeviceAPIContractImpl;
import org.divyesh.panchasara.model.Device;

import java.util.UUID;

public class Main {
    private static final DeviceAPIContractImpl api = new DeviceAPIContractImpl();

    public static void main(String[] args) {
        System.out.println("Welcome to Fleet Health Monitor");

        // generating random number od devices wrt to a zone;
        for (int i = 0; i < 26; i++) {
            String zone = (char)('a' + i) + "";
            int num = (int)(Math.random() * 20) + 1;

            for (int j = 0; j < num; j++) api.addDevice(zone);
        }

        api.getZoneSummary("a");
    }
}