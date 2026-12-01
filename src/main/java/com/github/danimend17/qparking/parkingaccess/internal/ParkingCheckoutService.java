package com.github.danimend17.qparking.parkingaccess.internal;

public interface ParkingCheckoutService {

    ParkingCheckoutSummaryDto checkout(Long readerId, PhoneNumberAccessRequest phoneNumberRequest);

}
