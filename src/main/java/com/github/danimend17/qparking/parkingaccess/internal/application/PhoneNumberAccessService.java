package com.github.danimend17.qparking.parkingaccess.internal.application;

import com.github.danimend17.qparking.parkingaccess.internal.ParkingAccessResponse;
import com.github.danimend17.qparking.parkingaccess.internal.PhoneNumberAccessRequest;

public interface PhoneNumberAccessService {

    ParkingAccessResponse registerParkingAccess(Long readerId, PhoneNumberAccessRequest phoneNumberRequest);

}
