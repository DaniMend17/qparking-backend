package com.github.danimend17.qparking.parkingaccess.internal;

import java.time.LocalDateTime;

public record ActiveEntryDto(
        Long activeEntryId,
        String readerName,
        LocalDateTime scanTime
) {
}
