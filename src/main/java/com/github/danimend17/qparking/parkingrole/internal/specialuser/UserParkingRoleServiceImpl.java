package com.github.danimend17.qparking.parkingrole.internal.specialuser;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class UserParkingRoleServiceImpl implements UserParkingRoleService {

    private final ParkingUserRepository parkingUserRepository;

    @Override
    public boolean hasAParkingRole(Long userId, Long parkingId) {
        return parkingUserRepository.existsByUserIdAndParkingId(userId, parkingId);
    }

}
