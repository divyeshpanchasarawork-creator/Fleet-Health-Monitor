package org.divyesh.panchasara;

import org.divyesh.panchasara.api.DeviceAPIContractImpl;

public class Main {
    private static final DeviceAPIContractImpl api = new DeviceAPIContractImpl();

    public static void main(String[] args) {
        System.out.println("Welcome to Fleet Health Monitor");
    }
}