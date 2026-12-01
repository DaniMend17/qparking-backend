package com.github.danimend17.qparking.parkingaccess.internal;

public interface ParkingCheckoutService {

    ParkingCheckoutResponse checkout(Long readerId, PhoneNumberAccessRequest phoneNumberRequest);

}
