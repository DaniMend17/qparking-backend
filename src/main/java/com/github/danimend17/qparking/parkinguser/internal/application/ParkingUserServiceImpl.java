package com.github.danimend17.qparking.parkinguser.internal.application;

import com.github.danimend17.qparking.parkingrole.ParkingRoleDto;
import com.github.danimend17.qparking.parkingrole.ParkingRoleQueryService;
import com.github.danimend17.qparking.parkinguser.ParkingUserService;
import com.github.danimend17.qparking.parkinguser.ParkingUserSummaryDto;
import com.github.danimend17.qparking.parkinguser.internal.domain.ParkingUser;
import com.github.danimend17.qparking.parkinguser.internal.infrastructure.persistence.ParkingUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@Transactional
@RequiredArgsConstructor
public class ParkingUserServiceImpl implements ParkingUserService {

    private final ParkingUserRepository parkingUserRepository;
    private final ParkingRoleQueryService parkingRoleQueryService;

    @Override
    public void assignUserParkingRole(Long userId, Long parkingId, Long parkingRoleId) {
        parkingUserRepository.save(ParkingUser.builder()
                .userId(userId)
                .parkingId(parkingId)
                .parkingRoleId(parkingRoleId)
                .build()
        );
    }

    @Override
    @Transactional(readOnly = true)
    public boolean hasAParkingRole(Long userId, Long parkingId) {
        return parkingUserRepository.existsByUserIdAndParkingId(userId, parkingId);
    }

    @Override
    public Optional<ParkingUserSummaryDto> getParkingUserSummary(Long userId, Long parkingId) {
        return parkingUserRepository
                .findByUserIdAndParkingId(userId, parkingId)
                .map(parkingUser -> {
                    final ParkingRoleDto parkingRole = parkingRoleQueryService
                            .getParkingRoleById(parkingUser.getParkingRoleId());
                    return new ParkingUserSummaryDto(
                            parkingUser.getParkingUserId(),
                            parkingRole.roleName(),
                            parkingRole.commissionPeriod(),
                            parkingRole.commissionValue()
                    );
                });
    }

}
