package com.github.danimend17.qparking.parkingaccess.internal.application;

import com.github.danimend17.qparking.parkingaccess.internal.web.ParkingCheckoutResponse;
import com.github.danimend17.qparking.parkingaccess.internal.web.PhoneNumberAccessRequest;

public interface ParkingCheckoutService {

    ParkingCheckoutResponse checkout(Long readerId, PhoneNumberAccessRequest phoneNumberRequest);

}
