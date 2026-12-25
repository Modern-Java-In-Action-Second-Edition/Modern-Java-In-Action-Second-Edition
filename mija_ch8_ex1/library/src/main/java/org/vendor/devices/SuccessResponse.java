package org.vendor.devices;

public record SuccessResponse(double temperature)
        implements DeviceResponse {
}