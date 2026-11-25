package com.github.danimend17.qparking.parkingaccess.internal;

import com.github.danimend17.qparking.parking.ParkingDto;
import com.github.danimend17.qparking.parking.UserParkingService;
import com.github.danimend17.qparking.shared.enums.CommissionRate;
import com.github.danimend17.qparking.user.UserDto;
import com.github.danimend17.qparking.user.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class PhoneNumberAccessServiceImpl implements PhoneNumberAccessService {

    private final ActiveEntryRepository activeEntryRepository;
    private final UserParkingService userParkingService;
    private final UserService userService;

    @Override
    public void registerParkingAccess(PhoneNumberAccessRequest phoneNumberRequest) {
        final ParkingDto parking = userParkingService.getUserParking();
        final UserDto user = userService.getUserByPhoneNumber(phoneNumberRequest.phoneNumber());

    }

    private boolean validateUserAccess(BigDecimal userCredit, ParkingDto parking) {
        if (CommissionRate.HOURLY == parking.commissionRate()) {
            return userCredit.compareTo(parking.hourlyRate()) > 0;
        }
        return userCredit.compareTo(parking.flatRate()) > 0;
    }
}
