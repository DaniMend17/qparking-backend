package com.github.danimend17.qparking.parking;

import java.time.DayOfWeek;
import java.time.LocalTime;

public record ParkingScheduleDto(
        DayOfWeek weekday,
        Boolean isOpen,
        LocalTime openingTime,
        LocalTime closingTime
) {
}
