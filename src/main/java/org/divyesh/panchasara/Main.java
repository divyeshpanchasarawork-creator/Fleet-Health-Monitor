package org.divyesh.panchasara;

import org.divyesh.panchasara.api.ApiContractImpl;

import java.util.UUID;

public class Main {
    private static final ApiContractImpl api = new ApiContractImpl();

    public static void main(String[] args) {
        System.out.println("Welcome to Fleet Health Monitor");

        for (int i = 0; i < 26; i++) {
            String zone = (char)('a' + i) + "";
            int num = (int)(Math.random() * 20) + 1;

            for (int j = 0; j < num; j++) {
                api.addDevice(UUID.randomUUID(), zone);
            }
        }

        for (int i = 0; i < 26; i++) {
            String zone = (char)('a' + i) + "";

            System.out.print(zone + " ");
            api.getZoneSummary(zone);
        }
    }
}