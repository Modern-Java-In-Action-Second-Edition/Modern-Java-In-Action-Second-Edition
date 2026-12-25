module org.vendor.devices {
    requires transitive org.vendor.units;

    exports org.vendor.devices;

    exports org.vendor.devices.protocol to org.vendor.diagnostics;
}
