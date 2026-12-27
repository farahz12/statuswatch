package com.example.statuswatch;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record MonitorRequest(
        @NotBlank @Size(max = 255) String name,
        @NotBlank @Size(max = 255) String url) {
}