package com.github.danimend17.qparking.parkingroleapplication.internal.application;

import com.github.danimend17.qparking.parking.ParkingDto;
import com.github.danimend17.qparking.parking.ParkingQueryService;
import com.github.danimend17.qparking.parkingrole.ParkingRoleDto;
import com.github.danimend17.qparking.parkingrole.ParkingRoleQueryService;
import com.github.danimend17.qparking.parkinguser.UserParkingRoleService;
import com.github.danimend17.qparking.parkingroleapplication.internal.domain.DuplicatedParkingRoleApplicationException;
import com.github.danimend17.qparking.parkingroleapplication.internal.domain.InvalidParkingRoleAssignmentException;
import com.github.danimend17.qparking.parkingroleapplication.internal.domain.ParkingRoleApplication;
import com.github.danimend17.qparking.parkingroleapplication.internal.infrastructure.persistence.ParkingRoleApplicationRepository;
import com.github.danimend17.qparking.parkingroleapplication.internal.web.ParkingRoleApplicationDto;
import com.github.danimend17.qparking.parkingroleapplication.internal.web.ParkingRoleApplicationMapper;
import com.github.danimend17.qparking.parkingroleapplication.internal.web.ParkingRoleApplicationRequest;
import com.github.danimend17.qparking.user.UserDto;
import com.github.danimend17.qparking.user.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class CreateParkingRoleApplicationServiceImpl implements CreateParkingRoleApplicationService {

    private final ParkingRoleApplicationRepository parkingRoleApplicationRepository;
    private final UserService userService;
    private final ParkingQueryService parkingQueryService;
    private final ParkingRoleQueryService parkingRoleQueryService;
    private final UserParkingRoleService userParkingRoleService;

    @Override
    public ParkingRoleApplicationDto createParkingRoleApplication(ParkingRoleApplicationRequest applicationRequest) {
        final UserDto user = userService.getUserByPhoneNumber(applicationRequest.phoneNumber());

        final ParkingDto parking = parkingQueryService.getParkingByName(applicationRequest.parkingName());

        if (userParkingRoleService.hasAParkingRole(user.userId(), parking.parkingId())) {
            throw new InvalidParkingRoleAssignmentException();
        }

        final ParkingRoleDto parkingRole = parkingRoleQueryService
                .getParkingRoleByName(parking.parkingId(), applicationRequest.roleName());

        if (parkingRoleApplicationRepository.existsPendingApplication(
                parking.parkingId(), user.userId(), parkingRole.parkingRoleId())) {
            throw new DuplicatedParkingRoleApplicationException();
        }
        final ParkingRoleApplication parkingRoleApplication = ParkingRoleApplication.builder()
                .parkingId(parking.parkingId())
                .userId(user.userId())
                .parkingRoleId(parkingRole.parkingRoleId())
                .build();

        final ParkingRoleApplication saved = parkingRoleApplicationRepository.save(parkingRoleApplication);

        return ParkingRoleApplicationMapper.toDto(saved, user, parkingRole);
    }

}
