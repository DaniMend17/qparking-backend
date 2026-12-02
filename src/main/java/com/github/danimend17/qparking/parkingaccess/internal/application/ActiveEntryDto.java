package com.github.danimend17.qparking.parkingaccess.internal.application;

import java.time.LocalDateTime;

record ActiveEntryDto(
        Long activeEntryId,
        String readerName,
        LocalDateTime scanTime
) {
}
