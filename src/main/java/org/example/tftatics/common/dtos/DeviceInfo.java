package org.example.tftatics.common.dtos;

import jakarta.validation.constraints.NotNull;

public record DeviceInfo(@NotNull String ipv4, String device) {
}
