package org.vendor.devices;

import org.vendor.devices.protocol.ResponseDecoder;
import org.vendor.units.TemperatureUnit;

public class DeviceClient {

    private final ResponseDecoder decoder = new ResponseDecoder();

    public double readTemperature() {
        return decoder.decodeTemperature();
    }

    public TemperatureUnit temperatureUnit() {
        return TemperatureUnit.CELSIUS;
    }
}