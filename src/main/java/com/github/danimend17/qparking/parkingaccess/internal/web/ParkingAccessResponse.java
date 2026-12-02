package com.github.danimend17.qparking.parkingaccess.internal.web;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;

public record ParkingAccessResponse(
        String parkingName,
        String readerName,
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "HH:mm:ss")
        LocalDateTime scanTime
) {
}
