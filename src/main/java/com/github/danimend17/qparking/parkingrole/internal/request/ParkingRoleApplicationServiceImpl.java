package com.github.danimend17.qparking.parkingrole.internal.request;

import com.github.danimend17.qparking.parking.ParkingDto;
import com.github.danimend17.qparking.parking.ParkingQueryService;
import com.github.danimend17.qparking.parkingrole.ParkingRoleDto;
import com.github.danimend17.qparking.parkingrole.ParkingRoleQueryService;
import com.github.danimend17.qparking.shared.models.PageResult;
import com.github.danimend17.qparking.user.UserDto;
import com.github.danimend17.qparking.user.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class ParkingRoleApplicationServiceImpl implements ParkingRoleApplicationService {

    private final ParkingRoleApplicationRepository parkingRoleApplicationRepository;
    private final UserService userService;
    private final ParkingQueryService parkingQueryService;
    private final ParkingRoleQueryService parkingRoleQueryService;

    @Override
    public ParkingRoleApplicationDto createParkingRoleApplication(ParkingRoleApplicationRequest applicationRequest) {
        final UserDto user = userService.getUserByPhoneNumber(applicationRequest.phoneNumber());

        final ParkingDto parking = parkingQueryService.getParkingByName(applicationRequest.parkingName());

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

    @Override
    public void approveParkingRoleApplication() {

    }

    @Override
    public PageResult<ParkingRoleApplicationDto> getParkingRoleApplications() {
        return null;
    }
}
