package org.vendor.devices;

import org.vendor.devices.protocol.ResponseDecoder;

public class DeviceClient {

    private final ResponseDecoder decoder = new ResponseDecoder();

    public double readTemperature() {
        return decoder.decodeTemperature();
    }
}