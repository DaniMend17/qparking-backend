package com.github.danimend17.qparking.parking.internal.web;

import jakarta.validation.constraints.NotNull;

import java.time.DayOfWeek;
import java.time.LocalTime;

@DifferentOpeningAndClosingTime
public record ParkingScheduleRequest(
        @NotNull(message = "Weekday value is mandatory")
        DayOfWeek weekday,
        @NotNull(message = "Is open value is mandatory")
        Boolean isOpen,
        @NotNull(message = "Opening time value is mandatory")
        LocalTime openingTime,
        @NotNull(message = "Closing time value is mandatory")
        LocalTime closingTime
) {
}
