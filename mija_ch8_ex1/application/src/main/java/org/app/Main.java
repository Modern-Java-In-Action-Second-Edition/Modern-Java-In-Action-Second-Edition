package org.app;

import org.vendor.devices.DeviceClient;
//import org.vendor.devices.protocol.ResponseDecoder;

public class Main {

    static void main() {
        var client = new DeviceClient();
//        var decoder = new ResponseDecoder();

        IO.println(client.readTemperature());
    }
}