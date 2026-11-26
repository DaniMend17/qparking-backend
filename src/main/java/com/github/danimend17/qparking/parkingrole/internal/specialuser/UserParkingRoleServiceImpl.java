package com.github.danimend17.qparking.parkingrole.internal.specialuser;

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
