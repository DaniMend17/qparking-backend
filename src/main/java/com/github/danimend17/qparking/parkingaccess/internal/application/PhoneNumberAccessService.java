package com.github.danimend17.qparking.parkingaccess.internal.application;

import com.github.danimend17.qparking.parkingaccess.internal.web.ParkingAccessResponse;
import com.github.danimend17.qparking.parkingaccess.internal.web.PhoneNumberAccessRequest;

public interface PhoneNumberAccessService {

    ParkingAccessResponse registerParkingAccess(Long readerId, PhoneNumberAccessRequest phoneNumberRequest);

}
