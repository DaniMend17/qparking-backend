package com.github.danimend17.qparking.parkinguser.internal.application;

import com.github.danimend17.qparking.parkinguser.UserParkingRoleService;
import com.github.danimend17.qparking.parkinguser.internal.domain.ParkingUser;
import com.github.danimend17.qparking.parkinguser.internal.infrastructure.persistence.ParkingUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class UserParkingRoleServiceImpl implements UserParkingRoleService {

    private final ParkingUserRepository parkingUserRepository;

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

}
