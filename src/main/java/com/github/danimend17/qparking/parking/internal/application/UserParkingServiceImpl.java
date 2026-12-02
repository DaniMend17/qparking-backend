package com.github.danimend17.qparking.parking.internal.application;

import com.github.danimend17.qparking.parking.*;
import com.github.danimend17.qparking.parking.internal.infrastructure.persistence.ParkingRepository;
import com.github.danimend17.qparking.parking.internal.web.mapper.ParkingMapper;
import com.github.danimend17.qparking.shared.identity.CurrentUserProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class UserParkingServiceImpl implements UserParkingService {

    private final CurrentUserProvider currentUserProvider;
    private final ParkingRepository parkingRepository;
    private final ParkingMapper mapper;

    @Override
    public ParkingDto getUserParking() {
        final Long userId = getUserId();
        return parkingRepository.findByUserId(userId)
                .map(mapper::toDto)
                .orElseThrow(() -> new ParkingNotFoundForUserException(userId));
    }

    @Override
    public Long getUserParkingId() {
        final Long userId = getUserId();
        return parkingRepository.findUserParkingId(userId)
                .orElseThrow(() -> new ParkingNotFoundForUserException(userId));
    }

    @Override
    public ParkingAccessInfo getUserParkingAccessInfo(LocalDateTime dateTime) {
        final Long userId = getUserId();
        return parkingRepository.findUserParking(userId)
                .map(parking -> new ParkingAccessInfo(
                        parking.getParkingId(),
                        parking.getParkingName(),
                        parking.checkParkingSchedule(dateTime),
                        parking.getCommissionRate(),
                        parking.getHourlyRate(),
                        parking.getFlatRate()
                ))
                .orElseThrow(() -> new ParkingNotFoundForUserException(userId));
    }

    private Long getUserId() {
        return currentUserProvider.getUserId();
    }
}
