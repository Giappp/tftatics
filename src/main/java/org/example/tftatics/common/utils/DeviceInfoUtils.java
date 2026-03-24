package org.example.tftatics.common.utils;

import jakarta.servlet.http.HttpServletRequest;
import org.example.tftatics.common.dtos.DeviceInfo;
import org.springframework.stereotype.Component;

@Component
public class DeviceInfoUtils {
    private DeviceInfoUtils() {
        /* This utility class should not be instantiated */
    }

    public static DeviceInfo getDeviceInfo(HttpServletRequest request) {
        String ipv4 = request.getRemoteAddr();
        String device = request.getHeader("User-Agent");
        return new DeviceInfo(ipv4, device);
    }
}
