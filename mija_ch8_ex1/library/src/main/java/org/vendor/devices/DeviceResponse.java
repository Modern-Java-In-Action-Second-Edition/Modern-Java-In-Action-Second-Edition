package org.vendor.devices;

public sealed interface DeviceResponse permits SuccessResponse, ErrorResponse {
}
