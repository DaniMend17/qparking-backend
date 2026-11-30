package com.github.danimend17.qparking.parkingaccess.internal;

public interface PhoneNumberAccessService {
    ParkingAccessResponse registerParkingAccess(Long readerId, PhoneNumberAccessRequest phoneNumberRequest);

    void registerParkingExit(Long readerId, PhoneNumberAccessRequest phoneNumberRequest);
}
