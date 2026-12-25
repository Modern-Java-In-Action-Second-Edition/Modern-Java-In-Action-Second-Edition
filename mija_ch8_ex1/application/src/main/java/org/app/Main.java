package org.app;

import org.vendor.devices.DeviceClient;
import org.vendor.units.TemperatureUnit;
//import org.vendor.devices.protocol.ResponseDecoder;

public class Main {

    static void main() {
        var client = new DeviceClient();
//        var decoder = new ResponseDecoder();

        TemperatureUnit unit = client.temperatureUnit();

        IO.println(client.readTemperature());
    }
}