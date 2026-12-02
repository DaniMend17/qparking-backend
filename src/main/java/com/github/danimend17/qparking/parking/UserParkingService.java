package com.github.danimend17.qparking.parking;

import java.time.LocalDateTime;

public interface UserParkingService {
    ParkingDto getUserParking();

    Long getUserParkingId();

    ParkingAccessInfo getUserParkingAccessInfo(LocalDateTime dateTime);
}
