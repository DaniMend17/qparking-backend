package com.github.danimend17.qparking.parkingaccess.internal;

import com.github.danimend17.qparking.parking.ParkingDto;
import com.github.danimend17.qparking.user.UserDto;

public interface ParkingCheckoutService {

    ParkingCheckoutSummaryDto checkout(UserDto user, ParkingDto parking, Long readerId);

}
